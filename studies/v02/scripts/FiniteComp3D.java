import com.comsol.model.*;
import com.comsol.model.util.*;
import java.util.*;
public class FiniteComp3D {
 static final String ROOT=System.getProperty("metamaterials.root", ".")+"/studies/v02", NAME="FiniteComp3D";
 static final int ncellx=2, ncelly=2, DIM=3;
 static final boolean PERIODIC=false;
 static final boolean PRIMITIVE=false;
 static Model m;
 static GeomSequence g;
 static String n(double x){return String.format(java.util.Locale.US,"%.14g",x);}
 static String[] pos(String x,String y){return new String[]{x,y};}
 static void box(String tag,double xmin,double xmax,double ymin,double ymax,int dim) {
  m.component("c").selection().create(tag,"Box");
  m.component("c").selection(tag).geom("g",dim);
  m.component("c").selection(tag).set("xmin",xmin);
  m.component("c").selection(tag).set("xmax",xmax);
  m.component("c").selection(tag).set("ymin",ymin);
  m.component("c").selection(tag).set("ymax",ymax);
  if(DIM==3){m.component("c").selection(tag).set("zmin",-1e-8);m.component("c").selection(tag).set("zmax",55e-6+1e-8);}
  m.component("c").selection(tag).set("condition","inside");
 }
 static String arc(String prefix,String cx,String cy,String rot){
  g.create(prefix+"o","Circle");g.feature(prefix+"o").set("r","R+beamWidth/2");
  g.feature(prefix+"o").set("pos",pos(cx,cy));g.feature(prefix+"o").set("angle","thetaDeg");g.feature(prefix+"o").set("rot",rot);
  g.create(prefix+"i","Circle");g.feature(prefix+"i").set("r","R-beamWidth/2");
  g.feature(prefix+"i").set("pos",pos(cx,cy));g.feature(prefix+"i").set("angle","thetaDeg");g.feature(prefix+"i").set("rot",rot);
  g.create(prefix,"Difference");g.feature(prefix).selection("input").set(prefix+"o");g.feature(prefix).selection("input2").set(prefix+"i");
  return prefix;
 }
 public static void main(String[] args) throws Exception {
  long start=System.currentTimeMillis();
  m=ModelUtil.create(NAME);m.label(NAME+".mph");m.modelPath(ROOT+"/models");
  m.param().set("R","400[um]","Literature Fig.1/S1");
  m.param().set("beamWidth","0.15*R");m.param().set("thick","55[um]");m.param().set("thetaDeg","180");
  m.param().set("a","4*R*sin(thetaDeg*pi/360)","Dependent lattice spacing, not independent of R/theta");
  m.param().set("b","sqrt(3)*a/2");m.param().set("ncellx",n(ncellx));m.param().set("ncelly",n(ncelly));
  m.param().set("cellWidth","ncellx*a");m.param().set("H","ncelly*b");
  m.param().set("E0","2.5[GPa]","Literature Fig.5; linear low local strain approximation");
  m.param().set("nu0","0.34","ASSUMPTION: not reported in paper");m.param().set("strainLoad","0");
  m.param().set("hmax","40.0[um]");
  m.component().create("c",true);m.component("c").geom().create("g",DIM);
  if(DIM==3){m.component("c").geom("g").create("wp","WorkPlane");m.component("c").geom("g").feature("wp").set("unite",true);g=m.component("c").geom("g").feature("wp").geom();}
  else g=m.component("c").geom("g");
  ArrayList<String> pieces=new ArrayList<String>();int count=0;
  double aval=.0016,bval=Math.sqrt(3)*aval/2;
  for(int j=-2;j<=ncelly+2;j++) for(int i=-ncelly-3;i<=ncellx+3;i++) for(int d=0;d<3;d++) {
   double phi=d*Math.PI/3,dx=Math.cos(phi),dy=Math.sin(phi),x0=(i+j*.5)*aval,y0=j*bval;
   double x1=x0+aval*dx,y1=y0+aval*dy;
   // Conservative bounding box for two arcs, so boundary-crossing ligaments are retained.
   if(Math.max(x0,x1)+.0005<0 || Math.min(x0,x1)-.0005>(ncellx+(PRIMITIVE?ncelly*.5:0))*aval || Math.max(y0,y1)+.0005<0 || Math.min(y0,y1)-.0005>ncelly*bval)continue;
   String xx="("+n(i+j*.5)+"*a)",yy="("+n(j)+"*b)";
   String c1x=xx+"+"+n(dx)+"*R*sin(thetaDeg*pi/360)-"+n(dy)+"*R*cos(thetaDeg*pi/360)";
   String c1y=yy+"+"+n(dy)+"*R*sin(thetaDeg*pi/360)+"+n(dx)+"*R*cos(thetaDeg*pi/360)";
   String c2x=xx+"+"+n(3*dx)+"*R*sin(thetaDeg*pi/360)+"+n(dy)+"*R*cos(thetaDeg*pi/360)";
   String c2y=yy+"+"+n(3*dy)+"*R*sin(thetaDeg*pi/360)-"+n(dx)+"*R*cos(thetaDeg*pi/360)";
   pieces.add(arc("ar"+count++,c1x,c1y,n(d*60-90)+"-thetaDeg/2"));
   pieces.add(arc("ar"+count++,c2x,c2y,n(d*60+90)+"-thetaDeg/2"));
  }
  System.out.println("ARC_COUNT="+count);
  g.create("network","Union");g.feature("network").selection("input").set(pieces.toArray(new String[0]));g.feature("network").set("intbnd",false);
  if(PRIMITIVE){g.create("clip","Polygon");g.feature("clip").set("x",new String[]{"0","cellWidth","cellWidth+ncelly*a/2","ncelly*a/2"});g.feature("clip").set("y",new String[]{"0","0","H","H"});}
  else {g.create("clip","Rectangle");g.feature("clip").set("size",new String[]{"cellWidth","H"});}
  g.create("cell","Intersection");g.feature("cell").selection("input").set("network","clip");g.feature("cell").set("intbnd",false);
  g.run();
  if(DIM==2 && !PERIODIC && g.getNDomains()>1){
   int largest=1;double area=-1;int nd=g.getNDomains();
   for(int q=1;q<=nd;q++){g.measureFinal().selection().geom(2);g.measureFinal().selection().set(q);double ar=g.measureFinal().getArea();System.out.println("DOMAIN_AREA="+q+","+ar);if(ar>area){area=ar;largest=q;}}
   int[] remove=new int[nd-1];int k=0;for(int q=1;q<=nd;q++)if(q!=largest)remove[k++]=q;
   g.create("removeScraps","Delete");g.feature("removeScraps").selection("input").init(2);g.feature("removeScraps").selection("input").set("cell",remove);g.run();
   System.out.println("CLIPPED_DISCONNECTED_SCRAPS_REMOVED="+(nd-1));
  }
  if(DIM==3){m.component("c").geom("g").create("ext","Extrude");m.component("c").geom("g").feature("ext").set("distance","thick");m.component("c").geom("g").feature("ext").selection("input").set("wp");m.component("c").geom("g").run();}
  if(DIM==3 && !PERIODIC && m.component("c").geom("g").getNDomains()>1){
   GeomSequence rootg=m.component("c").geom("g");int nd=rootg.getNDomains(),largest=1;double vmax=-1;
   for(int q=1;q<=nd;q++){rootg.measureFinal().selection().geom(3);rootg.measureFinal().selection().set(q);double volume=rootg.measureFinal().getVolume();System.out.println("DOMAIN_VOLUME="+q+","+volume);if(volume>vmax){vmax=volume;largest=q;}}
   int[] remove=new int[nd-1];int k=0;for(int q=1;q<=nd;q++)if(q!=largest)remove[k++]=q;
   rootg.create("removeScraps3D","Delete");rootg.feature("removeScraps3D").selection("input").init(3);rootg.feature("removeScraps3D").selection("input").set("ext",remove);rootg.run();System.out.println("CLIPPED_DISCONNECTED_3D_SCRAPS_REMOVED="+(nd-1));
  }
  System.out.println("GEOMETRY_BUILT=true domains="+m.component("c").geom("g").getNDomains());
  double cellWidth=ncellx*aval,H=ncelly*bval,tol=1e-9;
  if(PRIMITIVE){
   ArrayList<Integer> ls=new ArrayList<Integer>(),rs=new ArrayList<Integer>(),bs=new ArrayList<Integer>(),ts=new ArrayList<Integer>();
   double[][] vertices=m.component("c").geom("g").getVertexCoord();
   for(int edge=1;edge<=m.component("c").geom("g").getNBoundaries();edge++){
    int[] vtx=m.component("c").geom("g").getAdj(1,0,edge);if(vtx.length!=2)continue;
    double x1=vertices[0][vtx[0]-1],y1=vertices[1][vtx[0]-1],x2=vertices[0][vtx[1]-1],y2=vertices[1][vtx[1]-1];
    double chord=Math.hypot(x1-x2,y1-y2);m.component("c").geom("g").measureFinal().selection().geom(1);m.component("c").geom("g").measureFinal().selection().set(edge);double length=m.component("c").geom("g").measureFinal().getLength();
    if(chord<1e-12 || Math.abs(length-chord)>1e-6*chord)continue;
    if(Math.abs(x1-y1/Math.sqrt(3))<tol && Math.abs(x2-y2/Math.sqrt(3))<tol)ls.add(edge);
    if(Math.abs(x1-y1/Math.sqrt(3)-cellWidth)<tol && Math.abs(x2-y2/Math.sqrt(3)-cellWidth)<tol)rs.add(edge);
    if(Math.abs(y1)<tol&&Math.abs(y2)<tol)bs.add(edge);
    if(Math.abs(y1-H)<tol&&Math.abs(y2-H)<tol)ts.add(edge);
   }
   String[] tags={"left","right","bottom","top"};ArrayList[] lists={ls,rs,bs,ts};
   for(int k=0;k<4;k++){m.component("c").selection().create(tags[k],"Explicit");m.component("c").selection(tags[k]).geom("g",1);int[] ids=new int[lists[k].size()];for(int q=0;q<ids.length;q++)ids[q]=(Integer)lists[k].get(q);m.component("c").selection(tags[k]).set(ids);System.out.println("PRIMITIVE_SIDE="+tags[k]+Arrays.toString(ids));}
  }else{
   box("left",-tol,tol,-tol,H+tol,DIM-1);box("right",cellWidth-tol,cellWidth+tol,-tol,H+tol,DIM-1);
   box("bottom",-tol,cellWidth+tol,-tol,tol,DIM-1);box("top",-tol,cellWidth+tol,H-tol,H+tol,DIM-1);
  }
  int[] left=m.component("c").selection("left").entities(),right=m.component("c").selection("right").entities();
  System.out.println("LEFT="+Arrays.toString(left)+" RIGHT="+Arrays.toString(right));
  m.component("c").material().create("mat","Common");m.component("c").material("mat").propertyGroup("def").set("youngsmodulus","E0");
  m.component("c").material("mat").propertyGroup("def").set("poissonsratio","nu0");m.component("c").material("mat").propertyGroup("def").set("density","1400[kg/m^3]");
  m.component("c").physics().create("solid","SolidMechanics","g");
  if(DIM==2){m.component("c").physics("solid").prop("Type2D").set("Type2D","PlaneStress");m.component("c").physics("solid").prop("d").set("d","thick");}
  if(PERIODIC){
   m.component("c").physics("solid").create("cp","CellPeriodicity",DIM);
   m.component("c").physics("solid").feature("cp").selection().all();
   m.component("c").physics("solid").feature("cp").set("Formulation","LargeStrains");
   m.component("c").physics("solid").feature("cp").set("BoundaryExpansion","AverageDeformationGradient");
   if(DIM==2)m.component("c").physics("solid").feature("cp").set("Favg2D",new String[]{"1+strainLoad","0","0","1"});
   else m.component("c").physics("solid").feature("cp").set("Favg",new String[]{"1+strainLoad","0","0","0","1","0","0","0","1"});
   for(String[] pair:new String[][]{{"left","right"},{"bottom","top"}}){
    String tag="bp"+pair[0];int[] a=m.component("c").selection(pair[0]).entities(),b=m.component("c").selection(pair[1]).entities(),both=new int[a.length+b.length];System.arraycopy(a,0,both,0,a.length);System.arraycopy(b,0,both,a.length,b.length);
    m.component("c").physics("solid").feature("cp").create(tag,"BoundaryPair",DIM-1);m.component("c").physics("solid").feature("cp").feature(tag).selection().set(both);
   }
  } else {
   m.component("c").physics("solid").create("fix","Fixed",DIM-1);m.component("c").physics("solid").feature("fix").selection().named("left");
   m.component("c").physics("solid").create("disp",DIM==2?"Displacement1":"Displacement2" ,DIM-1);m.component("c").physics("solid").feature("disp").selection().named("right");
   m.component("c").physics("solid").feature("disp").set("Direction",new String[]{"prescribed","prescribed","prescribed"});
   m.component("c").physics("solid").feature("disp").set("U0",new String[]{"strainLoad*cellWidth","0","0"});
  }
  m.component("c").cpl().create("intAll","Integration");m.component("c").cpl("intAll").selection().geom("g",DIM);m.component("c").cpl("intAll").selection().all();
  m.component("c").cpl().create("maxAll","Maximum");m.component("c").cpl("maxAll").selection().geom("g",DIM);m.component("c").cpl("maxAll").selection().all();
  m.component("c").mesh().create("mesh");m.component("c").mesh("mesh").feature("size").set("custom",true);m.component("c").mesh("mesh").feature("size").set("hmax","hmax");m.component("c").mesh("mesh").feature("size").set("hmin","hmax/8");m.component("c").mesh("mesh").feature("size").set("hcurve",0.25);
  m.component("c").mesh("mesh").create("free",DIM==2?"FreeTri":"FreeTet");m.component("c").mesh("mesh").run();
  System.out.println("MESH_BUILT=true");
  m.study().create("std");m.study("std").create("stat","Stationary");m.study("std").feature("stat").set("geometricNonlinearity",true);
  m.study("std").feature("stat").set("useparam",true);m.study("std").feature("stat").set("pname",new String[]{"strainLoad"});m.study("std").feature("stat").set("plistarr",new String[]{"range(0,-0.01,-0.05)"});m.study("std").feature("stat").set("punit",new String[]{""});
  m.save(ROOT+"/models/"+NAME+"_built.mph");System.out.println("GATE_MODEL_BUILT=true");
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
