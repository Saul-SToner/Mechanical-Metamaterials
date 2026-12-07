import com.comsol.model.*;
import com.comsol.model.util.*;
import java.util.*;
public class TensileS7Elastic {
 static final String ROOT=System.getProperty("metamaterials.root", ".")+"/studies/v02",NAME="TensileS7Elastic";
 static final int ncellx=10,ncelly=6,DIM=2;
 static final boolean PRIMITIVE=false;
 static Model m;
 public static void main(String[] args)throws Exception {
  long start=System.currentTimeMillis();
  m=ModelUtil.load("s7check",ROOT+"/models/Tensile10x6_built.mph");
  m.label(NAME+".mph");
  m.param().set("E0","5528601845.106771[Pa]","Independent S7 low-strain digitization; not fitted to lattice data");
  double aval=.0016,bval=Math.sqrt(3)*aval/2,cellWidth=ncellx*aval,H=ncelly*bval,tol=1e-9;
  m.save(ROOT+"/models/"+NAME+"_built.mph");
  m.study("std").run();System.out.println("GATE_REAL_SOLVE=true");
  m.save(ROOT+"/models/"+NAME+"_solved.mph");
  m.result().table().create("curve","Table");m.result().numerical().create("glob","EvalGlobal");
  String vol=DIM==2?"cellWidth*H":"cellWidth*H*thick";
  m.result().numerical("glob").set("expr",new String[]{"strainLoad","intAll(solid.PxX)/("+vol+")","intAll(solid.Ws)"+(DIM==2?"*thick":""),"maxAll(solid.mises)","maxAll(solid.eXX)","maxAll(solid.eYY)","intAll(1)/("+vol+")"});
  m.result().numerical("glob").set("table","curve");m.result().numerical("glob").setResult();m.result().table("curve").save(ROOT+"/results/"+NAME+"_curve.txt");
  ArrayList<double[]> coords=new ArrayList<double[]>();
  for(int j=0;j<=ncelly;j++)for(int i=0;i<=ncellx;i++){double x=(i+(PRIMITIVE?j:j%2)*.5)*aval,y=j*bval;if(PRIMITIVE||x<=cellWidth+tol)coords.add(new double[]{x,y,DIM==3?27.5e-6:0});}
  double[][] xyz=new double[DIM][coords.size()];for(int k=0;k<coords.size();k++)for(int d=0;d<DIM;d++)xyz[d][k]=coords.get(k)[d];
  m.result().numerical().create("nodes","Interp");m.result().numerical("nodes").set("expr",DIM==2?new String[]{"u","v"}:new String[]{"u","v","w"});m.result().numerical("nodes").set("coord",xyz);
  double[][][] data=m.result().numerical("nodes").getData();System.out.println("INTERP_SHAPE="+data.length+","+data[0].length+","+data[0][0].length);
  m.result().table().create("nodetable","Table");m.result().table("nodetable").setColumnHeaders(new String[]{"step","node","X_m","Y_m","u_m","v_m","w_m"});
  for(int s=0;s<data[0].length;s++)for(int k=0;k<coords.size();k++)m.result().table("nodetable").addRow(new double[]{s,k,xyz[0][k],xyz[1][k],data[0][s][k],data[1][s][k],DIM==3?data[2][s][k]:0});
  m.result().table("nodetable").save(ROOT+"/results/"+NAME+"_nodes.txt");
  m.result().numerical().create("junctionF","Interp");m.result().numerical("junctionF").set("coord",xyz);
  m.result().numerical("junctionF").set("expr",DIM==2?new String[]{"solid.FdxX","solid.FdxY","solid.FdyX","solid.FdyY"}:new String[]{"solid.FdxX","solid.FdxY","solid.FdxZ","solid.FdyX","solid.FdyY","solid.FdyZ","solid.FdzX","solid.FdzY","solid.FdzZ"});
  double[][][] fd=m.result().numerical("junctionF").getData();
  m.result().table().create("ftable","Table");m.result().table("ftable").setColumnHeaders(new String[]{"step","node","Fxx","Fxy","Fxz","Fyx","Fyy","Fyz","Fzx","Fzy","Fzz"});
  for(int s=0;s<fd[0].length;s++)for(int k=0;k<coords.size();k++)m.result().table("ftable").addRow(DIM==2?new double[]{s,k,fd[0][s][k],fd[1][s][k],0,fd[2][s][k],fd[3][s][k],0,0,0,1}:new double[]{s,k,fd[0][s][k],fd[1][s][k],fd[2][s][k],fd[3][s][k],fd[4][s][k],fd[5][s][k],fd[6][s][k],fd[7][s][k],fd[8][s][k]});
  m.result().table("ftable").save(ROOT+"/results/"+NAME+"_junctionF.txt");
  m.result().export().create("fields","Data");m.result().export("fields").set("expr",DIM==2?new String[]{"u","v","solid.mises"}:new String[]{"u","v","w","solid.mises"});m.result().export("fields").set("innerinput","manual");m.result().export("fields").set("solnum",new int[]{data[0].length});m.result().export("fields").set("filename",ROOT+"/results/"+NAME+"_fields_last.txt");m.result().export("fields").run();
  try {
   m.result().create("plot",DIM==2?"PlotGroup2D":"PlotGroup3D");m.result("plot").set("solnum",data[0].length);m.result("plot").create("surf","Surface");m.result("plot").feature("surf").set("expr","solid.disp");m.result("plot").feature("surf").create("def","Deform");m.result("plot").feature("surf").feature("def").set("scaleactive",true);m.result("plot").feature("surf").feature("def").set("scale",1);
   m.result().export().create("image","Image");m.result().export("image").set("plotgroup","plot");m.result().export("image").set("imagetype","png");m.result().export("image").set("pngfilename",ROOT+"/results/"+NAME+"_deformed.png");m.result().export("image").run();
   m.result("plot").set("solnum",1);m.result().export("image").set("pngfilename",ROOT+"/results/"+NAME+"_initial.png");m.result().export("image").run();
  }catch(Exception e){System.out.println("IMAGE_ERROR="+e.getMessage());}
  m.save(ROOT+"/models/"+NAME+".mph");
  System.out.println("GATE_EXPORT_COMPLETE=true elapsed_ms="+(System.currentTimeMillis()-start));
 }
}
