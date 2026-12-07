# Incomplete and unsuccessful calculations

| Record | Observation | Scientific interpretation |
|---|---|---|
| T_S7Full | Requested60% tension; continuation retained states through about37.8125% | Partial result; not a completed60% simulation |
| Material range | Saved30%,35% and final partial tensile states exceed the input table | Retain as diagnostic data, exclude as validated constitutive predictions |
| Early nonlinear beam setup | Automatic variable scaling caused unsuccessful zero-load/continuation attempts | Explicit displacement/rotation/global-variable scales were required; not proof of a physical instability |
| Geometrically exact2D beam API attempt | Dimension inconsistency occurred | Unsuccessful alternative formulation, not current solved formulation |
|4x4 C_S7_Tangent | Imaginary frequency among all six returned modes | A completed calculation identifying an unstable equilibrium, not solver failure |
| Cut-plane evaluation | Initial evaluation feature used an incompatible dataset; recovered with surface maximum | Postprocessing error, no replacement finite-element solution |

Five original v02 junction/vector CSVs contain no data rows and are retained as empty diagnostic tables, not as completed measurements: FiniteComp2DSmall_primitive_vectors, FiniteComp3D_primitive_vectors, Tensile2DFine_primitive_vectors, Tensile2D_junctions and Tensile2D_primitive_vectors. Later available node/lattice tables have separate filenames and must not be confused with these empty exports.

Full original models and failure logs remain in the local research archive. Raw machine/license logs are intentionally excluded from GitHub. The data summaries retain incomplete-range and material-extrapolation flags. No failed run is replaced by a Python mechanical surrogate.
