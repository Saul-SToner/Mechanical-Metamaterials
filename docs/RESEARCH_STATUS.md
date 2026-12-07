# Research status

This snapshot collects completed studies rather than claiming an exact reproduction of every paper figure. All finite-element responses were computed with real COMSOL 6.4. Python handles geometry preparation, data reduction and plotting.

| Study | Existing evidence | Main restriction |
|---|---|---|
| Official incremental arc-length example | 168 computed points; snap-back and a negative-load branch; normalized distance to the model's stored reference about 5.28e-5 RMS | Learning/solver exercise, not an independent experiment; vendor MPH excluded |
| Isolated horseshoe members | Nonlinear solid-element tensile calculations for selected widths and strain measures | Not a topology survey or full material identification |
| Triangular periodic beam | Nonlinear tension to40%; two meshes; compression to1% | Ideal in-plane periodic model |
| Finite triangular arrays | Original clipped and complete-edge/end-tab models, 2D and selected3D states | Free boundaries change kinematics; exact source CAD unavailable |
| Material comparison | Homogeneous coupons, measured-curve interpretations, constant-Poisson and constant-bulk alternatives | Constitutive assumptions remain; no material fitting to lattice curves |
|4x4 compression stability |5% state contains a514.18iHz out-of-plane tangent mode | Not a stable postbuckling path or a located critical load |
|2x2 tensile stability | Selected0%,2%,10% preload states and returned eigenmodes examined | Does not establish compression stability or all-mode/global stability |

No completed Kagome, honeycomb, kirigami or electromagnetic model was identified in the reviewed local results. These are future directions, not current simulation achievements. Geometry variants, array sizes and discretizations within the triangular family are not different lattice topologies.

## Literature comparisons retained

The original2015 S18 comparison is still unresolved:95.392kPa versus a digitized77.804kPa at10% tension (+22.6%). Complete-edge reconstructions change the transverse response but have approximately+50% to+58% axial stress differences. These are different models, not a single evolving error statistic.

For the2016 independent beam benchmark, the10–40% normalized curve has an estimated relative L2 difference of1.69% against Fig8 horizontal FEA and15.91% against Fig6. Two-mesh stress differences are about0.0103%. Fig5b and Fig8 agree closely at30–40%, while Fig6 differs. All references and the verification record are retained. Graph reading uncertainty is not a statistical confidence interval. The Fig6 discrepancy is deferred, with origin unresolved; it is not declared a paper error.

## Incomplete and unsuccessful studies

T_S7Full requested60% tension and retained a final partial equilibrium near37.8125%. Saved states from30% exceed the material table;25% is the last saved state within the table, not proof of multiaxial constitutive validity. Solver failure does not identify physical buckling. Early beam attempts with automatic variable scaling failed; later successful studies used explicit displacement, rotation and global-variable scales. Earlier contact/API and postprocessing errors remain in the local research archive. A failed run is never relabelled as a successful full-range simulation.

Raw personal-machine and license logs are not shared; selected numerical summaries and an unsuccessful-case index preserve scientific context. The full original archive remains local.
