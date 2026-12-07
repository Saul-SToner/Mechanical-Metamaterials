# Mechanical-Metamaterials

[中文 README](README_CN.md) · [Physical insights](docs/PHYSICAL_INSIGHTS.md) · [Model index](models/README.md) · [Releases](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases)

Computational modeling and structural design of mechanical metamaterials, with an emphasis on nonlinear deformation, lattice rotation, buckling stability, and mechanically reconfigurable photonic structures.

This private research repository starts from nonlinear curved-beam triangular lattices and is intended to support longer-term structural design. Its present results are mechanical; photonic and electromagnetic applications are future research directions. All finite-element results presented here come from **real COMSOL Multiphysics 6.4** calculations. Python is used for preparation, extraction and plotting.

## 1. Research Background

Curved ligaments allow a network to deform through bending, unfolding and local rotation before axial stretching becomes dominant. The resulting nonlinear response offers a basis for compliant, auxetic and mechanically reconfigurable structures. Literature benchmarks help assess the modeling choices; exact reproduction of every historical figure is not the project's final objective.

The collection includes an official arc-length learning exercise, isolated horseshoe members, periodic beam models, finite triangular arrays, material-law checks and selected three-dimensional stability analyses. [Current research status](docs/RESEARCH_STATUS.md) identifies what is completed, partial or unresolved.

## 2. Structural Design

![Actual finite-element geometry, loading boundaries and mesh](assets/figures/model_and_boundary.png)

**Actual geometry and boundary conditions.** Left: original rectangular clipping. Center: reconstructed complete free edges and same-material end tabs. Right: native mesh near an end connection. Coordinates are in mm. The illustrated tensile model has a 16 mm network gauge length; the left tab is fixed and the right tab has prescribed axial displacement and restrained transverse motion. This is a reconstruction, not the original authors' CAD.

Representative parameters are arc radius R=400 μm, width w=60 μm, thickness t=55 μm, arc angle 180° and pitch a=4R=1.6 mm. Solved network studies use triangular connectivity. Array size, edge geometry and beam/solid discretization vary; **completed Kagome, honeycomb or kirigami simulations are not claimed**.

## 3. Numerical Modeling

- COMSOL 6.4.0.293, Structural Mechanics Module, Java API and native batch interface.
- Geometric nonlinearity; planar Timoshenko beam, 2D plane-stress solid and selected 3D solid formulations.
- Periodic representative models and finite arrays with explicitly different end constraints.
- Linear-elastic and independently digitized material-curve interpretations, including homogeneous coupon checks. Material assumptions are not fitted to target lattice curves.

Nominal lattice stress is reaction divided by initial gross cross-sectional area; alternative centerline-height normalization is retained separately where available. Engineering load strain, local Green strain, material rotation and beam section rotation are distinct quantities. [Reproduction guide](docs/REPRODUCIBILITY.md).

The official incremental arc-length exercise recovered snap-back and a negative-load branch, using 168 computed points. Comparison with the reference table stored in that official model gave about 5.28×10⁻⁵ RMS normalized distance. This is a software-learning benchmark, not independent experimental validation. Its vendor MPH and exported model source are excluded.

## 4. Nonlinear Mechanical Response

![Existing finite-array tensile comparisons](assets/figures/tensile_curves.png)

**Tension and retained literature differences.** Nominal stress in MPa versus engineering strain in %. Left: full reference curve and calculated ranges. Center: 0–10%. Right: pointwise deviations. The dotted, cross-marked material-extrapolation segment is a diagnostic partial result, not a validated constitutive prediction.

The original 2015 S18 comparison gives 95.392 kPa versus a digitized 77.804 kPa at 10% tension (+22.6%). Complete-edge reconstructions improve aspects of transverse motion while giving larger axial stress differences, approximately +50% to +58%; both favourable and unfavourable comparisons remain available.

A separate 2016 periodic-beam benchmark reached 40% tension. Two meshes differ by about 0.0103% in peak-normalized stress. The 10–40% curve difference is about 1.69% relative L2 against Fig.8 horizontal FEA, but 15.91% against Fig.6. Fig.5(b) and Fig.8 agree closely at 30–40%, while Fig.6 differs. This unresolved reference-data inconsistency is retained in [the verification record](data/v03_external_recheck/reference_verification.json), not resolved by choosing the closer curve. Graphical reading uncertainty limits numerical precision.

## 5. Rotation and Lattice Deformation

![Material rotation, lattice rotation and cell angle](assets/figures/compression_rotation_maps.png)

**Finite 4×4 array at 5% compression.** The panels show material polar rotation, lattice-basis polar rotation and the included angle between two local lattice vectors, all in degrees; coordinates are in mm. The near-planar state shown has a corresponding 3D stability limitation below.

Local material rotation comes from F=RU; lattice rotation comes from the polar decomposition of F_l=[a₁,a₂][A₁,A₂]⁻¹. Vector lengths, directions and included angles are retained separately. Beam section angle is not automatically either polar angle. Spatial standard deviations describe positions within one specimen, not independent experimental replicates.

![Finite-array compression deformation](assets/figures/compression_deformation.png)

**Actual compressed configurations**, displacement scale 1, comparing retained edge/material reconstructions. The data support boundary-sensitive rotation patterns, not strict uniform rotation of the whole finite lattice. Periodic boundary repetition is not evidence of finite-array uniformity.

## 6. Buckling and Stability

![Out-of-plane tangent mode](assets/figures/unstable_mode_shape.png)

**Unstable 4×4 tangent mode at 5% compression.** The colour is normalized out-of-plane modal displacement, dimensionless and arbitrary in amplitude; coordinates are in mm. The returned frequency is approximately 514.18i Hz, with real ω²≈−1.044×10⁷ s⁻² and a predominantly out-of-plane mode. This supports local instability of that computed equilibrium, not a predicted postbuckling amplitude or an identified critical strain.

Selected 2×2 **tensile** preload spectra show no negative ω² among the returned modes. They do not establish stability under compression, in a larger array, or for all possible modes. Initial-defect sensitivity and a stable 3D postbuckling path remain open.

## 7. Physical Insights

- Curved-member unfolding produces geometric nonlinearity; material and boundary assumptions still affect the quantitative response.
- Local material or section rotation can be much larger than the rotation of the lattice basis.
- Complete free edges change transverse motion and interior spatial distributions.
- A planar equilibrium can have small out-of-plane displacement and still be unstable.
- No electromagnetic performance follows from a mechanical rotation curve alone.

[Physical Insights](docs/PHYSICAL_INSIGHTS.md) separates literature conclusions, current simulation evidence and hypotheses, including topology, relative density, width/thickness scaling and potential photonic connections.

## 8. COMSOL Model Downloads

Representative self-built, solved MPH models are distributed through the **private [v0.1.0 Release](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/tag/v0.1.0)**, rather than Git history. [The model index](models/README.md) lists geometry, materials, constraints, saved states, dependencies, limitations and download links. SHA-256 checksums accompany the assets.

Open with COMSOL 6.4 and suitable licensed modules. Beam cases require Structural Mechanics; nonlinear-material cases record additional Nonlinear Structural Materials features, and several 3D geometries record CAD-kernel requirements. Reduced module bundles were not tested. Start by inspecting the stored studies and result plots; do not recompute a model before reading its range and stability notes. Release copies remove machine-specific paths and redundant exported field tables while retaining solution vectors. Native reopening checks are recorded in the model manifest.

## 9. Research Reports

[Chinese progress report, 2026-12-05](reports/periodic_lattice_progress_2026-12-05_CN.pdf) is preserved unchanged as a dated research snapshot. It includes real geometry, boundary conditions, tensile comparisons, compression fields and the 4×4 unstable mode. Later coupon, periodic-beam and reference-figure checks are described by the current documentation and data; they are not retroactively inserted into this PDF.

See [figure provenance](docs/FIGURES.md), [incomplete calculations](docs/FAILURE_RECORDS.md), and [sharing/attribution](docs/ATTRIBUTION.md). All original local research files and failure records remain preserved; this repository is a curated sharing snapshot, not the entire raw archive.

## 10. References

1. Jang et al. *Soft network composite materials with deterministic and bio-inspired designs*. Nature Communications 6, 6566 (2015). [DOI](https://doi.org/10.1038/ncomms7566).
2. Ma et al. *A nonlinear mechanics model of bio-inspired hierarchical lattice materials consisting of horseshoe microstructures*. JMPS 90, 179–202 (2016). [DOI](https://doi.org/10.1016/j.jmps.2016.02.012).
3. COMSOL, [Postbuckling Analysis Using an Incremental Arc Length Method](https://www.comsol.com/model/postbuckling-analysis-using-an-incremental-arc-length-method-119001).
4. Reviewed software: [MPh](https://github.com/MPh-py/MPh), [fenics_arclength](https://github.com/pprachas/fenics_arclength), [DifFlexMM](https://github.com/bertoldi-collab/DifFlexMM), [UnitcellEngine](https://github.com/unitcellhub/unitcellengine), [OpenSG](https://github.com/sichenliuPU/OpenSG-2.0). These repositories are references, not the solvers used to generate the COMSOL results here.

## 11. Future Research

Future directions include chiral and rotating-unit metamaterials, auxetic structures, compliant mechanisms, kirigami-inspired structures, mechanically reconfigurable metasurfaces and tunable topological photonic crystals. These are prospective topics, not completed results. Work should follow a concrete structural requirement from the research team, with defined motion, load range and stability measures. No new parameter scan, optimization, machine learning or electromagnetic simulation is included in this release.

The repository remains private. Collaborator invitations, public sharing and any future open-source license await confirmation of the permitted research scope.
