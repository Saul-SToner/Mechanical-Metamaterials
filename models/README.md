# COMSOL model index / 模型索引

[Release v0.1.0](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/tag/v0.1.0) · [Opening/re-solving instructions](../docs/REPRODUCIBILITY.md)

All ten are self-built research MPH files with saved real COMSOL solutions. Files require COMSOL6.4 and suitable licensed modules. Nonlinear-material cases additionally record Nonlinear Structural Materials features, and several3D geometries record CAD-kernel requirements. Reduced license bundles were not tested. They are distributed as private Release assets. The original official commercial example is intentionally excluded. Figures and conclusions retain their physical limits.

| Model | Purpose | Size | Download |
|---|---|---:|---|
| Horse20Fine | Isolated horseshoe tensile member | 8.3 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/Horse20Fine.mph) |
| MaTimoshenko256 | Periodic triangular tensile beam benchmark | 1.7 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/MaTimoshenko256.mph) |
| CompressionFine | Periodic triangular small-compression beam | 0.6 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/CompressionFine.mph) |
| T_EndTabs | 10x6 complete-edge triangular tensile array with tabs | 57.6 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/T_EndTabs.mph) |
| C_S7 | 4x4 complete-edge triangular compression array with tabs | 10.1 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/C_S7.mph) |
| C_S7_3D | 3D4x4 compressed complete-edge array | 43.6 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/C_S7_3D.mph) |
| C_S7_Tangent | Prestressed3D4x4 compression stability | 113.0 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/C_S7_Tangent.mph) |
| T_S7Full_partial | Partial10x6 nonlinear tensile extension | 85.7 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/T_S7Full_partial.mph) |
| ModesClamped10 | 2x2 clipped3D array,10%tension stability screen | 23.7 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/ModesClamped10.mph) |
| S7ConstantBulk3D_energy_checked | Homogeneous3D constitutive coupon | 0.6 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/S7ConstantBulk3D_energy_checked.mph) |

## Horse20Fine

**Structure and purpose:** Isolated horseshoe tensile member.

**Material/geometry:** Two semicircular arcs; R400um,w80um,t55um,theta180deg; E3.23GPa,nu0.3.

**Loading and constraints:** Prescribed end-to-end extension to70%; simply supported in-plane end-point translations, rotations free.

**COMSOL and physics:** 6.4.0.293; Plane-stress solid.

**Modules:** COMSOL Multiphysics; Structural Mechanics Module. Native reopening used the current licensed installation; operation with a reduced module bundle was not tested. Recorded product strings may contain alternative feature entitlements.

**Stored results:** included; native reopening and saved-solution identity checked. See [manifest.json](manifest.json) for states, DOFs and checksums.

**Limits:** Geometric benchmark, not calibrated PI failure behavior; no out-of-plane motion or fracture.

**Rebuild:** [Horse20Fine.java](../studies/v03_horseshoe/scripts/Horse20Fine.java); dependent stability/energy postprocessing cases are explained in the reproduction guide.

## MaTimoshenko256

**Structure and purpose:** Periodic triangular tensile beam benchmark.

**Material/geometry:** R400um,w60um,t55um,theta180deg; E3.23GPa,nu0.3;256segments/arc.

**Loading and constraints:** Horizontal engineering strain0..40%; affine periodic endpoint translations; free transverse strain/shear; common node section angle.

**COMSOL and physics:** 6.4.0.293; Timoshenko beam + Global Equations.

**Modules:** COMSOL Multiphysics; Structural Mechanics Module. Native reopening used the current licensed installation; operation with a reduced module bundle was not tested. Recorded product strings may contain alternative feature entitlements.

**Stored results:** included; native reopening and saved-solution identity checked. See [manifest.json](manifest.json) for states, DOFs and checksums.

**Limits:** Ideal in-plane periodic model; literature figure inconsistency retained; not2015S18 or finite-array validation.

**Rebuild:** [MaTimoshenko256.java](../studies/v03_external_recheck/scripts/MaTimoshenko256.java); dependent stability/energy postprocessing cases are explained in the reproduction guide.

## CompressionFine

**Structure and purpose:** Periodic triangular small-compression beam.

**Material/geometry:** R400um,w60um,t55um,theta180deg; E5.528601845GPa,nu0.3;128segments/arc.

**Loading and constraints:** Engineering strain0..−1%; affine periodic endpoints; free transverse strain/shear and common section rotation.

**COMSOL and physics:** 6.4.0.293; Euler-Bernoulli beam + Global Equations.

**Modules:** COMSOL Multiphysics; Structural Mechanics Module. Native reopening used the current licensed installation; operation with a reduced module bundle was not tested. Recorded product strings may contain alternative feature entitlements.

**Stored results:** included; native reopening and saved-solution identity checked. See [manifest.json](manifest.json) for states, DOFs and checksums.

**Limits:** Small-compression branch only; no finite-array uniformity, contact or3D stability evidence.

**Rebuild:** [CompressionFine.java](../studies/v03_periodic_compression/scripts/CompressionFine.java); dependent stability/energy postprocessing cases are explained in the reproduction guide.

## T_EndTabs

**Structure and purpose:** 10x6 complete-edge triangular tensile array with tabs.

**Material/geometry:** R400um,w60um,t55um,theta180deg; linear E5.528601845GPa,nu0.34; same-material tabs.

**Loading and constraints:** Engineering strain0..10%; left tab fixed; right ux=strain*W,uy=0; top/bottom edges free.

**COMSOL and physics:** 6.4.0.293; 2D plane-stress solid.

**Modules:** COMSOL Multiphysics; Structural Mechanics Module. Native reopening used the current licensed installation; operation with a reduced module bundle was not tested. Recorded product strings may contain alternative feature entitlements.

**Stored results:** included; native reopening and saved-solution identity checked. See [manifest.json](manifest.json) for states, DOFs and checksums.

**Limits:** Geometry/edge reconstruction, not originalCAD;10%stress differs by about+50% fromS18; no out-of-plane deformation.

**Rebuild:** [T_EndTabs.java](../studies/v03_revision/scripts/T_EndTabs.java); dependent stability/energy postprocessing cases are explained in the reproduction guide.

## C_S7

**Structure and purpose:** 4x4 complete-edge triangular compression array with tabs.

**Material/geometry:** R400um,w60um,t55um; measuredS7-derived uniaxial nonlinear elasticity,nu0.34 assumed.

**Loading and constraints:** Engineering strain0..−5%; left tab fixed; right axial displacement with transverse restraint; free wavy edges.

**COMSOL and physics:** 6.4.0.293; 2D plane-stress solid.

**Modules:** COMSOL Multiphysics; Structural Mechanics Module; Nonlinear Structural Materials Module (recorded nonlinear-material feature). Native reopening used the current licensed installation; operation with a reduced module bundle was not tested. Recorded product strings may contain alternative feature entitlements.

**Stored results:** included; native reopening and saved-solution identity checked. See [manifest.json](manifest.json) for states, DOFs and checksums.

**Limits:** Constitutive multiaxial extension assumed; corresponding3D5%equilibrium is unstable.

**Rebuild:** [C_S7.java](../studies/v03_revision/scripts/C_S7.java); dependent stability/energy postprocessing cases are explained in the reproduction guide.

## C_S7_3D

**Structure and purpose:** 3D4x4 compressed complete-edge array.

**Material/geometry:** Same geometry and S7 law as C_S7; thickness55um; density1400kg/m3 assumed.

**Loading and constraints:** Engineering strain0..−5%; left tab fixed; right ux prescribed,uy=uz=0; no prescribed initial imperfection.

**COMSOL and physics:** 6.4.0.293; 3D solid.

**Modules:** COMSOL Multiphysics; Structural Mechanics Module; Nonlinear Structural Materials Module (recorded nonlinear-material feature); CAD-kernel entitlement recorded; CAD Import/Design or compatible bundle may be required for rebuilding geometry. Native reopening used the current licensed installation; operation with a reduced module bundle was not tested. Recorded product strings may contain alternative feature entitlements.

**Stored results:** included; native reopening and saved-solution identity checked. See [manifest.json](manifest.json) for states, DOFs and checksums.

**Limits:** Near-planar equilibrium branch;5%state has an unstable tangent mode; not a stable postbuckling path.

**Rebuild:** [C_S7_3D.java](../studies/v03_revision/scripts/C_S7_3D.java); dependent stability/energy postprocessing cases are explained in the reproduction guide.

## C_S7_Tangent

**Structure and purpose:** Prestressed3D4x4 compression stability.

**Material/geometry:** C_S7_3D geometry/material; stored5%compression equilibrium; density1400kg/m3.

**Loading and constraints:** Eigenfrequency linearization about saved last sol1 state; six returned modes near zero.

**COMSOL and physics:** 6.4.0.293; 3D solid, prestressed eigenfrequency.

**Modules:** COMSOL Multiphysics; Structural Mechanics Module; Nonlinear Structural Materials Module (recorded nonlinear-material feature); CAD-kernel entitlement recorded; CAD Import/Design or compatible bundle may be required for rebuilding geometry. Native reopening used the current licensed installation; operation with a reduced module bundle was not tested. Recorded product strings may contain alternative feature entitlements.

**Stored results:** included; native reopening and saved-solution identity checked. See [manifest.json](manifest.json) for states, DOFs and checksums.

**Limits:** First mode about514.18iHz; no critical-strain localization, independent mode-mesh convergence or imperfection sensitivity.

**Rebuild:** [C_S7_Tangent.java](../studies/v03_revision/scripts/C_S7_Tangent.java); dependent stability/energy postprocessing cases are explained in the reproduction guide.

## T_S7Full_partial

**Structure and purpose:** Partial10x6 nonlinear tensile extension.

**Material/geometry:** Complete edges/tabs; R400um,w60um,t55um; S7-derived uniaxial law,nu0.34.

**Loading and constraints:** Requested0..60%; saved partial states through37.8125%; left fixed,right ux prescribed,uy=0.

**COMSOL and physics:** 6.4.0.293; 2D plane-stress solid.

**Modules:** COMSOL Multiphysics; Structural Mechanics Module; Nonlinear Structural Materials Module (recorded nonlinear-material feature). Native reopening used the current licensed installation; operation with a reduced module bundle was not tested. Recorded product strings may contain alternative feature entitlements.

**Stored results:** included; native reopening and saved-solution identity checked. See [manifest.json](manifest.json) for states, DOFs and checksums.

**Limits:** PARTIAL: saved30%and higher states exceed material table;25%last saved in-table state, not full constitutive validation. Do not interpret last state as reliable tensile strength.

**Rebuild:** [T_S7Full.java](../studies/v03_revision/scripts/T_S7Full.java); dependent stability/energy postprocessing cases are explained in the reproduction guide.

## ModesClamped10

**Structure and purpose:** 2x2 clipped3D array,10%tension stability screen.

**Material/geometry:** R400um,w60um,t55um; linear E5.528601845GPa,nu0.34; density1400kg/m3;40um mesh.

**Loading and constraints:** Stored base tension states0,2,5,10%; eight near-zero eigenmodes about stored10%preload; both-end transverse/out-of-plane restraints.

**COMSOL and physics:** 6.4.0.293; 3D solid, prestressed eigenfrequency.

**Modules:** COMSOL Multiphysics; Structural Mechanics Module; CAD-kernel entitlement recorded; CAD Import/Design or compatible bundle may be required for rebuilding geometry. Native reopening used the current licensed installation; operation with a reduced module bundle was not tested. Recorded product strings may contain alternative feature entitlements.

**Stored results:** included; native reopening and saved-solution identity checked. See [manifest.json](manifest.json) for states, DOFs and checksums.

**Limits:** No negativeomega2 among returned modes; this is not global stability or compression validation.

**Rebuild:** [ModesClamped10.java](../studies/v03_tension_stability/scripts/ModesClamped10.java); dependent stability/energy postprocessing cases are explained in the reproduction guide.

## S7ConstantBulk3D_energy_checked

**Structure and purpose:** Homogeneous3D constitutive coupon.

**Material/geometry:** 1mm x0.2mm x55um; constant bulk modulus5.981102256GPa; S7-derived shear law; initialnu0.34.

**Loading and constraints:** Uniaxial extension0..5%, free lateral contraction with rigid-body constraints;51saved states.

**COMSOL and physics:** 6.4.0.293; 3D solid, user-specified nonlinear elasticity.

**Modules:** COMSOL Multiphysics; Structural Mechanics Module; Nonlinear Structural Materials Module (recorded nonlinear-material feature); CAD-kernel entitlement recorded; CAD Import/Design or compatible bundle may be required for rebuilding geometry. Native reopening used the current licensed installation; operation with a reduced module bundle was not tested. Recorded product strings may contain alternative feature entitlements.

**Stored results:** included; native reopening and saved-solution identity checked. See [manifest.json](manifest.json) for states, DOFs and checksums.

**Limits:** Alternative physically stated multiaxial extension, not identified actualPI law; energy_checked adds tight energy postprocessing without a new mechanical solve.

**Rebuild:** [S7ConstantBulk3D.java](../studies/v03_material_energy/scripts/S7ConstantBulk3D.java); dependent stability/energy postprocessing cases are explained in the reproduction guide.
