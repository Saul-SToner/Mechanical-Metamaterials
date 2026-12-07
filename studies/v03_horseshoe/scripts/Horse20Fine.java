import com.comsol.model.*;
import com.comsol.model.util.*;
import java.util.*;
public class Horse20Fine {
 static final String ROOT=System.getProperty("metamaterials.root", ".")+"/studies/v03_horseshoe", NAME="Horse20Fine";
 static Model m;static GeomSequence g;
 static String sector(String name,String cx,String rot,String ri,String ro){
  for(String side:new String[]{"o","i"}){String tag=name+side;g.create(tag,"Circle");g.feature(tag).set("r",side.equals("o")?ro:ri);g.feature(tag).set("pos",new String[]{cx,"0"});g.feature(tag).set("angle",180);g.feature(tag).set("rot",rot);}
  g.create(name,"Difference");g.feature(name).selection("input").set(name+"o");g.feature(name).selection("input2").set(name+"i");return name;
 }
 static void point(String name,String xx){
  double x=m.param().evaluate(xx),tol=1e-9;m.component("c").selection().create(name,"Box");m.component("c").selection(name).geom("g",0);m.component("c").selection(name).set("xmin",x-tol);m.component("c").selection(name).set("xmax",x+tol);m.component("c").selection(name).set("ymin",-tol);m.component("c").selection(name).set("ymax",tol);int[] ids=m.component("c").selection(name).entities();if(ids.length!=1)throw new RuntimeException("Expected one point "+name+Arrays.toString(ids));System.out.println("SUPPORT="+name+Arrays.toString(ids));
 }
 public static void main(String[]args)throws Exception{
  m=ModelUtil.create(NAME);m.label(NAME+".mph");m.modelPath(ROOT+"/models");
  m.param().set("R","400[um]");m.param().set("bw","80[um]");m.param().set("t","55[um]");m.param().set("L","4*R");m.param().set("E0","3.23[GPa]");m.param().set("nu0","0.3");m.param().set("strainLoad","0");m.param().set("hmax","13.333333333333334[um]");
  m.component().create("c",true);m.component("c").geom().create("g",2);g=m.component("c").geom("g");
  String[] parts={sector("a1","R","180","R-bw/2","R"),sector("a2","R","180","R","R+bw/2"),sector("b1","3*R","0","R-bw/2","R"),sector("b2","3*R","0","R","R+bw/2")};
  g.create("wire","Union");g.feature("wire").selection("input").set(parts);g.feature("wire").set("intbnd",true);g.run();System.out.println("DOMAINS="+g.getNDomains());
  g.measureFinal().selection().geom(2);g.measureFinal().selection().all();double area=g.measureFinal().getArea();System.out.println("AREA="+area+" EXPECTED="+m.param().evaluate("2*pi*R*bw"));
  point("left","0");point("right","L");
  m.component("c").material().create("mat","Common");m.component("c").material("mat").propertyGroup("def").set("youngsmodulus","E0");m.component("c").material("mat").propertyGroup("def").set("poissonsratio","nu0");m.component("c").material("mat").propertyGroup("def").set("density","1400[kg/m^3]");
  m.component("c").physics().create("solid","SolidMechanics","g");m.component("c").physics("solid").prop("Type2D").set("Type2D","PlaneStress");m.component("c").physics("solid").prop("d").set("d","t");
  for(String name:new String[]{"left","right"}){m.component("c").physics("solid").create(name,"Displacement0",0);m.component("c").physics("solid").feature(name).selection().named(name);m.component("c").physics("solid").feature(name).set("Direction",new String[]{"prescribed","prescribed","free"});m.component("c").physics("solid").feature(name).set("U0",new String[]{name.equals("right")?"strainLoad*L":"0","0","0"});}
  m.component("c").cpl().create("intAll","Integration");m.component("c").cpl("intAll").selection().all();m.component("c").cpl().create("maxAll","Maximum");m.component("c").cpl("maxAll").selection().all();
  m.component("c").mesh().create("mesh");m.component("c").mesh("mesh").feature("size").set("custom",true);m.component("c").mesh("mesh").feature("size").set("hmax","hmax");m.component("c").mesh("mesh").feature("size").set("hmin","hmax/4");m.component("c").mesh("mesh").create("free","FreeTri");m.component("c").mesh("mesh").run();System.out.println("MESH_BUILT=true");
  m.study().create("std");m.study("std").create("stat","Stationary");m.study("std").feature("stat").set("geometricNonlinearity",true);m.study("std").feature("stat").set("useparam",true);m.study("std").feature("stat").set("pname",new String[]{"strainLoad"});m.study("std").feature("stat").set("plistarr",new String[]{"0 0.001 0.005 0.01 range(0.025,0.025,0.7)"});m.study("std").feature("stat").set("punit",new String[]{""});
  m.save(ROOT+"/models/"+NAME+"_built.mph");boolean complete=false;try{m.study("std").run();complete=true;System.out.println("REAL_COMSOL_SOLVE_COMPLETED=true");}catch(Exception e){System.out.println("SOLVER_EXCEPTION="+e.getMessage());m.save(ROOT+"/models/"+NAME+"_failed_partial.mph");if(m.sol("sol1").getPVals().length==0)return;}
  m.save(ROOT+"/models/"+NAME+"_solved.mph");
  m.result().dataset().create("states","Solution");m.result().dataset("states").set("solution","sol1");double[] pv=m.sol("sol1").getPVals();
  double[][][] rf=new double[2][][];int si=0;for(String name:new String[]{"right","left"}){m.result().numerical().create("rf"+name,"EvalPoint");m.result().numerical("rf"+name).set("data","states");m.result().numerical("rf"+name).selection().named(name);m.result().numerical("rf"+name).set("expr",new String[]{"solid.RFx","solid.RFy"});rf[si++]=m.result().numerical("rf"+name).getReal();}
  m.result().numerical().create("global","EvalGlobal");m.result().numerical("global").set("data","states");m.result().numerical("global").set("expr",new String[]{"intAll(solid.Ws)*t","maxAll(solid.mises)"});double[][] gd=m.result().numerical("global").getReal();
  m.result().table().create("response","Table");m.result().table("response").setColumnHeaders(new String[]{"strain","right_Fx_N","left_Fx_N","right_Fy_N","left_Fy_N","nominal_Pa","normalized_stress","energy_J","max_mises_support_singular_Pa"});
  m.result().table().create("curve","Table");m.result().table("curve").setColumnHeaders(new String[]{"Engineering strain","Nominal stress / E"});
  for(int k=0;k<pv.length;k++){double sig=rf[0][0][k]/m.param().evaluate("bw*t");m.result().table("response").addRow(new double[]{pv[k],rf[0][0][k],rf[1][0][k],rf[0][1][k],rf[1][1][k],sig,sig/m.param().evaluate("E0"),gd[0][k],gd[1][k]});m.result().table("curve").addRow(new double[]{pv[k],sig/m.param().evaluate("E0")});}
  m.result().table("response").save(ROOT+"/results/"+NAME+"_response.txt");
  m.result().numerical().create("field","Eval");m.result().numerical("field").set("data","states");m.result().numerical("field").set("expr",new String[]{"X","Y","u","v","solid.mises","solid.FdxX","solid.FdxY","solid.FdyX","solid.FdyY"});double[][][] f=m.result().numerical("field").getData();int[][] conn=m.result().numerical("field").getElements();double[][] er=new double[conn[0].length][conn.length];for(int j=0;j<er.length;j++)for(int k=0;k<conn.length;k++)er[j][k]=conn[k][j];m.result().table().create("elements","Table");m.result().table("elements").setTableData(er);m.result().table("elements").save(ROOT+"/results/"+NAME+"_elements.txt");
  for(int step=0;step<pv.length;step++){if(step!=0&&Math.abs(pv[step]-.1)>1e-8&&Math.abs(pv[step]-.5)>1e-8&&step!=pv.length-1)continue;double[][] rows=new double[f[0][step].length][10];for(int k=0;k<rows.length;k++){rows[k][0]=k;for(int j=0;j<9;j++)rows[k][j+1]=f[j][step][k];}String tag="field"+step;m.result().table().create(tag,"Table");m.result().table(tag).setTableData(rows);m.result().table(tag).save(ROOT+"/results/"+NAME+"_field_"+step+".txt");}
  m.result().create("stress_curve","PlotGroup1D");m.result("stress_curve").label("Single horseshoe: nominal stress divided by E");m.result("stress_curve").create("table","Table");m.result("stress_curve").feature("table").set("table","curve");
  for(String name:new String[]{"initial_shape","deformed_shape"}){m.result().create(name,"PlotGroup2D");m.result(name).set("data","states");m.result(name).set("solnum",name.equals("initial_shape")?1:pv.length);m.result(name).create("surf","Surface");m.result(name).feature("surf").set("expr","solid.disp");if(name.equals("deformed_shape")){m.result(name).feature("surf").create("def","Deform");m.result(name).feature("surf").feature("def").set("scaleactive",true);m.result(name).feature("surf").feature("def").set("scale",1);}}
  m.save(ROOT+"/models/"+NAME+(complete?".mph":"_partial.mph"));System.out.println(complete?"MODEL_AND_EXPORT_COMPLETE=true":"PARTIAL_RESULTS_EXPORTED=true");
 }
}
