# Figure provenance and reading guide

All displayed structural/deformation fields are derived from native COMSOL geometry, mesh connectivity or solution fields. Existing figures are retained, including Chinese labels, and explained by English captions in the README. They are not AI-generated structures.

| Asset | Conditions and quantities | Source data |
|---|---|---|
| model_and_boundary.png | Original clipped10x6 and complete-edge/end-tab geometry; coordinates mm; prescribed axial strain and restrained end uy | studies/v03_revision/scripts and released T_EndTabs |
| tensile_curves.png | Nominal stress MPa versus engineering strain%; multiple finite-array reconstructions and digitized S18; extrapolated portion explicitly marked | data/v03_revision/*curve.csv; data/literature/S18* |
| tensile_deformation.png | Actual deformations, scale1, selected tensile states; principal Green strain dimensionless | Existing native field exports retained locally and solution in released partial model |
| compression_deformation.png | Finite-array compression, displacement scale1 | Released finite-array models |
| compression_rotation_maps.png |5% compression; local material angle, lattice polar angle and vector included angle in degrees; coordinates mm | data/v03_revision/C_S7_nodes.csv and C_S7_lattice.csv |
| lattice_and_boundary.png | Lattice lengths mm and boundary/interior comparison; population spatial SD | data/v03_revision/*lattice.csv and analysis.json |
| unstable_mode_shape.png |4x4,5%-compression tangent mode; out-of-plane component normalized to arbitrary maximum; not a physical amplitude | data/v03_revision/C_S7_Tangent_modes.txt and released tangent model |
| threeD_modes.png | All six returned tangent modes, including imaginary frequency | data/v03_revision/C_S7_Tangent_modes.txt |
| tension_stability_screen.png |2x2 tensile preload/eigenmode screening; distinct from4x4 compression | data/v03_tension_stability |

The existing report is a historical snapshot. Later independent2016 comparisons and coupon/material checks are summarized separately and do not retroactively change its contents.
