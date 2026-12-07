import com.comsol.model.*;
import com.comsol.model.util.*;
import java.util.*;
public class T_EndTabs {
 static final String ROOT=System.getProperty("metamaterials.root", ".")+"/studies/v03_revision", NAME="T_EndTabs";
 static final int ncellx=10, ncelly=6, DIM=2;
 static final boolean PERIODIC=false;
 static final boolean PRIMITIVE=false;
 static final boolean BUILD_ONLY=false;static final boolean TABS=true;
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
  if(DIM==3){m.component("c").selection(tag).set("zmin",-1e-8);m.component("c").selection(tag).set("zmax",m.param().evaluate("thick")+1e-8);}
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
  m.param().set("R","400[um]","Default from literature Fig.1/S1");
  m.param().set("beamWidth","60[um]");m.param().set("thick","55[um]");m.param().set("thetaDeg","180");
  m.param().set("a","4*R*sin(thetaDeg*pi/360)","Dependent lattice spacing, not independent of R/theta");
  m.param().set("b","sqrt(3)*a/2");m.param().set("ncellx",n(ncellx));m.param().set("ncelly",n(ncelly));
  m.param().set("cellWidth","ncellx*a");m.param().set("H","ncelly*b");m.param().set("H0","H+2*R+beamWidth","Initial active network envelope height");
  m.param().set("E0","5528601845.106771[Pa]","Literature Fig.5; linear low local strain approximation");
  m.param().set("nu0","0.34","ASSUMPTION: not reported in paper");m.param().set("strainLoad","0");
  m.param().set("hmax","40[um]");
  m.component().create("c",true);m.component("c").geom().create("g",DIM);
  if(DIM==3){m.component("c").geom("g").create("wp","WorkPlane");m.component("c").geom("g").feature("wp").set("unite",true);g=m.component("c").geom("g").feature("wp").geom();}
  else g=m.component("c").geom("g");
  ArrayList<String> pieces=new ArrayList<String>();int count=0;
  double aval=m.param().evaluate("a"),bval=m.param().evaluate("b"),radius=m.param().evaluate("R"),margin=2*radius+m.param().evaluate("beamWidth")/2;
  System.out.println("GEOMETRY_PARAMETERS_SI R="+radius+" width="+m.param().evaluate("beamWidth")+" thickness="+m.param().evaluate("thick")+" a="+aval+" theta_deg="+m.param().evaluate("thetaDeg"));
  for(int j=0;j<=ncelly;j++) for(int i=-ncelly-3;i<=ncellx+3;i++) for(int d=0;d<3;d++) {
   double phi=d*Math.PI/3,dx=Math.cos(phi),dy=Math.sin(phi),x0=(i+j*.5)*aval,y0=j*bval;
   double x1=x0+aval*dx,y1=y0+aval*dy;
   if(x0< -1e-10 || x0>ncellx*aval+1e-10 || x1< -1e-10 || x1>ncellx*aval+1e-10 || y1< -1e-10 || y1>ncelly*bval+1e-10)continue;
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
  else {g.create("clip","Rectangle");g.feature("clip").set("pos",new String[]{"0","-R-beamWidth/2"});g.feature("clip").set("size",new String[]{"cellWidth","H+2*R+beamWidth"});}
  g.create("cell","Intersection");g.feature("cell").selection("input").set("network","clip");g.feature("cell").set("intbnd",false);
  g.run();
  if(DIM==2 && !PERIODIC && g.getNDomains()>1){
   int largest=1;double area=-1;int nd=g.getNDomains();
   for(int q=1;q<=nd;q++){g.measureFinal().selection().geom(2);g.measureFinal().selection().set(q);double ar=g.measureFinal().getArea();System.out.println("DOMAIN_AREA="+q+","+ar);if(ar>area){area=ar;largest=q;}}
   int[] remove=new int[nd-1];int k=0;for(int q=1;q<=nd;q++)if(q!=largest)remove[k++]=q;
   g.create("removeScraps","Delete");g.feature("removeScraps").selection("input").init(2);g.feature("removeScraps").selection("input").set("cell",remove);g.run();
   System.out.println("CLIPPED_DISCONNECTED_SCRAPS_REMOVED="+(nd-1));
  }

  if(TABS){String net=java.util.Arrays.asList(g.feature().tags()).contains("removeScraps")?"removeScraps":"cell";
   g.create("tabLeft","Rectangle");g.feature("tabLeft").set("pos",new String[]{"-a","-R-beamWidth/2"});g.feature("tabLeft").set("size",new String[]{"a","H+2*R+beamWidth"});
   g.create("tabRight","Rectangle");g.feature("tabRight").set("pos",new String[]{"cellWidth","-R-beamWidth/2"});g.feature("tabRight").set("size",new String[]{"a","H+2*R+beamWidth"});
   g.create("joined","Union");g.feature("joined").selection("input").set(net,"tabLeft","tabRight");g.feature("joined").set("intbnd",true);g.run();}
  if(DIM==3){m.component("c").geom("g").create("ext","Extrude");m.component("c").geom("g").feature("ext").set("distance","thick");m.component("c").geom("g").feature("ext").selection("input").set("wp");m.component("c").geom("g").run();}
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
   box("left",(TABS?-aval:0)-tol,(TABS?-aval:0)+tol,-radius-m.param().evaluate("beamWidth")/2-tol,H+radius+m.param().evaluate("beamWidth")/2+tol,DIM-1);box("right",cellWidth+(TABS?aval:0)-tol,cellWidth+(TABS?aval:0)+tol,-radius-m.param().evaluate("beamWidth")/2-tol,H+radius+m.param().evaluate("beamWidth")/2+tol,DIM-1);
   box("bottom",-tol,cellWidth+tol,-tol,tol,DIM-1);box("top",-tol,cellWidth+tol,H-tol,H+tol,DIM-1);
  }
  int[] left=m.component("c").selection("left").entities(),right=m.component("c").selection("right").entities();
  System.out.println("LEFT="+Arrays.toString(left)+" RIGHT="+Arrays.toString(right));
  box("latticeDomains",-tol,cellWidth+tol,-radius-m.param().evaluate("beamWidth")/2-tol,H+radius+m.param().evaluate("beamWidth")/2+tol,DIM);
  m.component("c").cpl().create("intLattice","Integration");m.component("c").cpl("intLattice").selection().named("latticeDomains");
  if(TABS){box("tabLdomains",-aval-tol,tol,-radius-m.param().evaluate("beamWidth")/2-tol,H+radius+m.param().evaluate("beamWidth")/2+tol,DIM);box("tabRdomains",cellWidth-tol,cellWidth+aval+tol,-radius-m.param().evaluate("beamWidth")/2-tol,H+radius+m.param().evaluate("beamWidth")/2+tol,DIM);m.component("c").selection().create("tabDomains","Union");m.component("c").selection("tabDomains").set("entitydim",DIM);m.component("c").selection("tabDomains").set("input",new String[]{"tabLdomains","tabRdomains"});}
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
  if(TABS){m.component("c").mesh("mesh").create("tabSize","Size");m.component("c").mesh("mesh").feature("tabSize").selection().named("tabDomains");m.component("c").mesh("mesh").feature("tabSize").set("custom",true);m.component("c").mesh("mesh").feature("tabSize").set("hmax","4*hmax");m.component("c").mesh("mesh").feature("tabSize").set("hmin","hmax/2");}
  m.component("c").mesh("mesh").create("free",DIM==2?"FreeTri":"FreeTet");m.component("c").mesh("mesh").run();
  System.out.println("MESH_BUILT=true");
  m.study().create("std");m.study("std").create("stat","Stationary");m.study("std").feature("stat").set("geometricNonlinearity",true);
  m.study("std").feature("stat").set("useparam",true);m.study("std").feature("stat").set("pname",new String[]{"strainLoad"});m.study("std").feature("stat").set("plistarr",new String[]{"range(0,0.01,0.1)"});m.study("std").feature("stat").set("punit",new String[]{""});
  m.save(ROOT+"/models/"+NAME+"_built.mph");System.out.println("GATE_MODEL_BUILT=true");
  if(BUILD_ONLY){System.out.println("GATE_BUILD_ONLY=true");return;}
  boolean solveComplete=false;try{m.study("std").run();solveComplete=true;System.out.println("REAL_COMSOL_SOLVE_COMPLETED=true");}catch(Exception solverError){System.out.println("SOLVER_EXCEPTION="+solverError.getMessage());m.save(ROOT+"/models/"+NAME+"_failed_partial.mph");if(m.sol("sol1").getPVals().length==0)return;}
  m.save(ROOT+"/models/"+NAME+"_solved.mph");

  m.result().dataset().create("states","Solution");m.result().dataset("states").set("solution","sol1");
  double[][][] forces=new double[2][][];
  for(int j=0;j<2;j++){String side=j==0?"right":"left";m.result().numerical().create("rf"+side,DIM==2?"IntLine":"IntSurface");m.result().numerical("rf"+side).set("data","states");m.result().numerical("rf"+side).selection().named(side);m.result().numerical("rf"+side).set("expr",new String[]{"solid.RFx"});m.result().numerical("rf"+side).set("method","summation");forces[j]=m.result().numerical("rf"+side).getReal();}
  m.result().numerical().create("global","EvalGlobal");m.result().numerical("global").set("data","states");m.result().numerical("global").set("expr",new String[]{DIM==2?"intAll(solid.Ws)*thick":"intAll(solid.Ws)",DIM==2?"intLattice(solid.Ws)*thick":"intLattice(solid.Ws)","maxAll(solid.mises)","maxAll(abs(solid.eXX))","maxAll(abs(solid.eYY))","maxAll(abs(solid.eZZ))",false?"maxAll(abs(solid.eax))":"0"});double[][] gd=m.result().numerical("global").getReal();double[] pv=m.sol("sol1").getPVals();
  m.result().table().create("response","Table");m.result().table("response").setColumnHeaders(new String[]{"strain","right_reaction_N","left_reaction_N","nominal_envelope_Pa","nominal_centerline_height_Pa","energy_total_J","energy_network_J","max_mises_Pa","max_abs_E11","max_abs_E22","max_abs_E33","max_equivalent_uniaxial_Green"});
  for(int k=0;k<pv.length;k++)m.result().table("response").addRow(new double[]{pv[k],forces[0][0][k],forces[1][0][k],forces[0][0][k]/m.param().evaluate("H0*thick"),forces[0][0][k]/m.param().evaluate("H*thick"),gd[0][k],gd[1][k],gd[2][k],gd[3][k],gd[4][k],gd[5][k],gd[6][k]});
  m.result().table("response").save(ROOT+"/results/"+NAME+"_response.txt");
  ArrayList<double[]> coords=new ArrayList<double[]>();for(int j=0;j<=ncelly;j++)for(int i=0;i<=ncellx;i++){double x=(i+j%2*.5)*aval,y=j*bval;if(x<=cellWidth+tol)coords.add(new double[]{x,y,DIM==3?m.param().evaluate("thick")/2:0});}
  double[][] xyz=new double[DIM][coords.size()];for(int k=0;k<coords.size();k++)for(int d0=0;d0<DIM;d0++)xyz[d0][k]=coords.get(k)[d0];
  m.result().numerical().create("probes","Interp");m.result().numerical("probes").set("data","states");m.result().numerical("probes").selection().named("latticeDomains");m.result().numerical("probes").set("coord",xyz);
  m.result().numerical("probes").set("expr",new String[]{"u","v",DIM==3?"w":"0","solid.FdxX","solid.FdxY",DIM==3?"solid.FdxZ":"0","solid.FdyX","solid.FdyY",DIM==3?"solid.FdyZ":"0",DIM==3?"solid.FdzX":"0",DIM==3?"solid.FdzY":"0","solid.FdzZ"});double[][][] fd=m.result().numerical("probes").getData();double[][] pr=new double[pv.length*coords.size()][17];int rr=0;
  for(int step=0;step<pv.length;step++)for(int k=0;k<coords.size();k++){pr[rr][0]=step;pr[rr][1]=pv[step];pr[rr][2]=k;pr[rr][3]=xyz[0][k];pr[rr][4]=xyz[1][k];for(int e0=0;e0<12;e0++)pr[rr][5+e0]=fd[e0][step][k];rr++;}
  m.result().table().create("probeTable","Table");m.result().table("probeTable").setTableData(pr);m.result().table("probeTable").save(ROOT+"/results/"+NAME+"_probes.txt");
  m.result().numerical().create("field","Eval");m.result().numerical("field").set("data","states");m.result().numerical("field").set("expr",new String[]{"X","Y",DIM==3?"Z":"0","u","v",DIM==3?"w":"0","solid.mises","solid.FdxX","solid.FdxY","solid.FdyX","solid.FdyY","solid.eXX","solid.eYY","solid.eZZ"});double[][][] f=m.result().numerical("field").getData();
  int[][] elem=m.result().numerical("field").getElements();double[][] er=new double[elem[0].length][elem.length];for(int j=0;j<er.length;j++)for(int k=0;k<elem.length;k++)er[j][k]=elem[k][j];m.result().table().create("meshTable","Table");m.result().table("meshTable").setTableData(er);m.result().table("meshTable").save(ROOT+"/results/"+NAME+"_elements.txt");
  for(int step=0;step<pv.length;step++){if(pv.length>11 && step!=0 && Math.abs(pv[step]-.1)>1e-8 && Math.abs(pv[step]-.3)>1e-8 && step!=pv.length-1)continue;double[][] fr=new double[f[0][step].length][15];for(int k=0;k<fr.length;k++){fr[k][0]=k;for(int j=0;j<14;j++)fr[k][j+1]=f[j][step][k];}String tag="fieldT"+step;m.result().table().create(tag,"Table");m.result().table(tag).setTableData(fr);m.result().table(tag).save(ROOT+"/results/"+NAME+"_field_"+step+".txt");}
  m.result().create("nominal_plot","PlotGroup1D");m.result("nominal_plot").label("Nominal stress versus applied engineering strain");m.result("nominal_plot").create("tb","Table");m.result("nominal_plot").feature("tb").set("table","response");
  m.save(ROOT+"/models/"+NAME+(solveComplete?".mph":"_partial.mph"));System.out.println(solveComplete?"MODEL_AND_EXPORT_COMPLETE=true":"PARTIAL_RESULTS_EXPORTED=true");
 }
}
