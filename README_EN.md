# Mechanical Metamaterials

**Nonlinear lattice mechanics, geometric reconfiguration, and structural stability**

[中文](README.md) · [COMSOL models](models/README.md) · [Research report](reports/periodic_lattice_progress_2026-12-05_CN.pdf) · [Physical insights](docs/PHYSICAL_INSIGHTS.md)

## Overview

Mechanical metamaterials use geometry and connectivity to shape their macroscopic response. Networks of curved ligaments accommodate deformation through bending, unfolding and local rotation, providing a basis for compliant mechanisms and reconfigurable periodic structures.

This project studies triangular lattices assembled from horseshoe-shaped ligaments using COMSOL Multiphysics. The central questions are how geometry governs nonlinear response, how local motion is transmitted to the lattice, and whether the desired deformation remains stable. The longer-term aim is to develop a mechanical design basis for reconfigurable photonic structures.

![Finite-element geometry, loading boundaries and connection mesh](assets/figures/model_and_boundary.png)

*Figure 1 | Finite-array geometry and loading. Left: rectangularly clipped edges; centre: complete free edges with same-material end tabs; right: the connection mesh. Coordinates are in mm and the illustrated tensile network has a 16 mm gauge length. The left end is fixed; the right end has prescribed axial displacement and restrained transverse motion. This is a reconstruction based on the literature, not the authors' original CAD.*

## 1. Curved Ligaments and Nonlinear Mechanics

The initial compliance of a curved ligament arises primarily from bending and geometric unfolding. As it straightens, axial stretching contributes more strongly, producing a strain-dependent stiffness. Arc angle controls the available unfolding, while width and thickness affect bending about different axes. Useful deformation range, load capacity and stability therefore need to be considered together.

| Representative geometric parameter | Value |
|---|---:|
| Arc radius $R$ | 400 μm |
| Ligament width $w$ | 60 μm |
| Thickness $t$ | 55 μm |
| Initial arc angle $\theta$ | 180° |
| Initial lattice pitch $a$ | 1.6 mm |

Three scales are considered: individual ligaments resolve bending and unfolding; periodic beam models describe the repeated in-plane network; finite arrays reveal the influence of free edges, connection regions and end constraints. Geometrically nonlinear calculations use beam, two-dimensional plane-stress solid and selected three-dimensional solid models. The table describes a representative network; isolated-member comparisons also use other widths. Materials, constraints and element formulations remain case-specific in the [model index](models/README.md).

![Finite-array tensile response and literature comparisons](assets/figures/tensile_curves.png)

*Figure 2 | Finite-array tensile response. Nominal stress (MPa) versus engineering tensile strain (%). Left: the full reference and calculated ranges; centre: 0–10%; right: pointwise differences. The dotted segment marked with crosses uses extrapolated material data and is retained as a partial calculation record. Nominal stress is reaction divided by the initial gross cross-sectional area.*

An independent periodic-beam case reaches 40% tension and provides a complementary ideal in-plane comparison. It does not validate a finite specimen or predict material fracture. Finite-edge reconstructions affect axial and transverse responses differently, making deformation fields essential to interpreting curve differences.

<details>
<summary>Finite-array tensile deformation fields</summary>

![Tensile deformation of the complete-edge, end-tab and S7-material model](assets/figures/tensile_deformation.png)

*Figure 3 | Complete-edge, end-tab and S7-material model at 0%, 10% and 25% tension, with displacement scale 1. Colour denotes the dimensionless maximum in-plane principal Green strain. The 25% state is the last saved load state within the material table, not proof of a validated multiaxial constitutive law. Saved states at 30% tension and above exceed that table; see [research status](docs/RESEARCH_STATUS.md).*

</details>

## 2. Compression-induced Rotation and Lattice Deformation

For a reconfigurable periodic structure, local rotation is only part of the design problem. The motion must be related to cell orientation, lattice lengths and included angles. The analysis therefore distinguishes motion at material points, beam sections and the cell basis.

![Finite-array compression for the retained edge and material configurations](assets/figures/compression_deformation.png)

*Figure 4 | Configurations of 4×4 finite arrays at 5% compression, with displacement scale 1 and coordinates in mm. Columns compare existing edge, end-tab and material configurations. The physical accessibility of these near-planar equilibria also depends on three-dimensional stability.*

- **Material polar rotation** is obtained from the rotational part of the local deformation gradient, $\mathbf F=\mathbf R\mathbf U$.
- **Beam section rotation** is a beam kinematic variable and is interpreted separately from material polar rotation.
- **Lattice-basis polar rotation** is obtained by decomposing $\mathbf F_\ell=[\mathbf a_1,\mathbf a_2][\mathbf A_1,\mathbf A_2]^{-1}$, constructed from joint-to-joint lattice vectors.

Angles refer to the initial global XY frame, with counterclockwise rotation positive. Vector lengths, directions and included angles are retained separately to distinguish rotation, stretch and shear.

![Spatial distributions of material rotation, lattice rotation and included angle](assets/figures/compression_rotation_maps.png)

*Figure 5 | A 4×4 array at 5% compression. Left: material-point polar rotation; centre: lattice-basis polar rotation; right: the included angle between two local lattice vectors. Angles are in degrees and coordinates in mm. Material rotation and lattice-basis rotation have markedly different magnitudes.*

| Matched-location measure at 5% compression | Clipped edges | Complete edges, end tabs and S7 law |
|---|---:|---:|
| Interior material-point rotation: mean ± spatial SD | −2.766 ± 0.469° | −2.110 ± 0.141° |
| Cell lattice-basis rotation: mean | −0.199° | −0.124° |

These are paired comparisons using the same 19 material points and 10 cells; the material-angle statistic is restricted to the interior subset. The interior spatial SD decreases by about 70%, but the configurations differ in several construction and constitutive choices, so this is not a single-factor causal estimate. Spatial SD describes positions within one specimen, not repeat-experiment uncertainty.

Edges and constraints act as design variables in the transmission of motion. A large material-point angle does not imply uniform rigid rotation of the lattice. Synchronous rotation and strict lattice consistency across the finite array have not been established; periodic repetition alone cannot demonstrate them.

<details>
<summary>Lattice lengths and boundary–interior comparison</summary>

![Local lattice lengths and boundary–interior statistics](assets/figures/lattice_and_boundary.png)

*Figure 6 | Local lattice lengths (mm) and boundary–interior statistics. The boundary region uses the initial centreline box and $d/a\leq0.5$, rather than the exact distance to the wavy free surface. Spread is the population spatial SD. Measurement definitions are given in [Physical Insights](docs/PHYSICAL_INSIGHTS.md).*

</details>

## 3. Buckling and Structural Stability

For a rectangular ligament, the two bending moments of inertia are

$$
I_{\mathrm{in}}=\frac{tw^3}{12},\qquad I_{\mathrm{out}}=\frac{wt^3}{12}.
$$

The width-to-thickness ratio changes the relative cost of in-plane and out-of-plane bending, while actual stability also depends on prestress, connections and boundary conditions. A two-dimensional model can identify candidate in-plane motions but cannot determine whether out-of-plane instability interrupts that path.

![Out-of-plane-dominated tangent mode of the compressed 4×4 array](assets/figures/unstable_mode_shape.png)

*Figure 7 | Tangent mode of the saved 4×4 three-dimensional array at 5% compression. Colour denotes a dimensionless out-of-plane modal component with arbitrary amplitude normalization; coordinates are in mm. It is not a physical buckling amplitude.*

The state contains an out-of-plane-dominated mode at approximately $514.18i\,\mathrm{Hz}$, with $\omega^2\approx-1.044\times10^7\,\mathrm{s}^{-2}$. Thus a near-planar equilibrium can be unstable. This observation neither locates the critical load nor establishes a stable postbuckling configuration. Selected 2×2 tensile cases show no negative $\omega^2$ among the returned modes, but their size, loading and edges differ from this compressed structure.

Controllable rotation, cell consistency and out-of-plane stability should be treated as a coupled structural design problem, rather than evaluating a structure by rotation magnitude alone.

## 4. Research Directions

The next studies are guided by requirements arising from the current structure:

- **Controllable compression-induced rotation:** define the moving member or cell and its useful loading range; chiral arrangements, rotating units and compliant connections are candidate designs.
- **Cell geometry consistency:** examine lattice lengths, directions and included angles together with boundary–interior differences.
- **Stability of the deformation path:** understand competition between in-plane response and out-of-plane instability, including sensitivity to initial imperfections.
- **Mechanical inputs to photonic geometry:** map joint orientation, lattice vectors and cell normals to reconfigurable photonic structures.

Electromagnetic coupling and device performance have not yet been evaluated. Literature comparisons support learning structural design methods and testing mechanisms, rather than making complete figure-by-figure reproduction the final objective.

## 5. Models and Resources

| Resource | Contents |
|---|---|
| [COMSOL model index](models/README.md) | Ten self-built models: isolated ligaments, periodic beams, 2D/3D finite arrays and a homogeneous material coupon; parameters, stored states, constraints and limits |
| [Research progress report](reports/periodic_lattice_progress_2026-12-05_CN.pdf) | Chinese PDF dated 2026-12-05, preserved with its original comparisons |
| [Opening and reproduction guide](docs/REPRODUCIBILITY.md) | Module requirements, viewing stored results and using the Java API/batch scripts |
| [Physical Insights](docs/PHYSICAL_INSIGHTS.md) | Literature conclusions, simulation-supported observations and hypotheses |
| [Research status](docs/RESEARCH_STATUS.md) · [Data](data/) | Curves, local rotation, lattice vectors and stability results with their applicable ranges |

**Model availability:** the repository is public, but no Release has been formally published. There are currently **0 publicly downloadable MPH files**. The index records filenames, sizes and SHA-256 checksums for ten prepared models. Public model sharing awaits confirmation of the permitted scope; no speculative or broken download URLs are presented. Existing Release drafts are not published resources.

The calculations use COMSOL 6.4.0.293. Beam models use Structural Mechanics; nonlinear-material cases record additional Nonlinear Structural Materials requirements, and some 3D geometries record CAD-kernel requirements. Reduced module bundles were not tested. The Java API handles parameterized modeling and solver calls; Python supports geometry preparation, extraction and postprocessing. Response data from the official incremental arc-length learning example are retained, while its commercial MPH is excluded.

### Research Notes

- **2015 S18 finite-array comparison:** at 10% tension, the original model gives 95.392 kPa against a digitized 77.804 kPa (+22.6%). Complete-edge models have axial differences of approximately +50% to +58%. These distinct cases are not pooled into one error statistic.
- **2016 periodic-beam comparison:** the 10–40% curve has a relative L2 difference of about 1.69% against horizontal FEA in Fig.8 and 15.91% against Fig.6; the two meshes differ by about 0.0103% in peak-normalized stress. The discrepancy between Fig.6 and the corresponding Fig.5(b)/Fig.8 data remains unexplained. All comparisons are retained pending original data or author clarification; this is not a proven paper error. See the [reference-figure record](data/v03_external_recheck/reference_verification.json).
- **Scope and incomplete calculations:** material-extrapolated partial solutions, three-dimensional stability limits and other incomplete cases remain in [research status](docs/RESEARCH_STATUS.md) and the [calculation records](docs/FAILURE_RECORDS.md). Graph-reading uncertainty is not a statistical confidence interval, and spatial variation is not independent experimental replication.

See [figure provenance](docs/FIGURES.md) and [attribution and redistribution limits](docs/ATTRIBUTION.md). Historical reports, data, model metadata and research scripts remain separate resources and are not rewritten to match the homepage narrative.

## References

1. Jang, K.-I. et al. *Soft network composite materials with deterministic and bio-inspired designs*. Nature Communications **6**, 6566 (2015). [DOI: 10.1038/ncomms7566](https://doi.org/10.1038/ncomms7566).
2. Ma, Q. et al. *A nonlinear mechanics model of bio-inspired hierarchical lattice materials consisting of horseshoe microstructures*. Journal of the Mechanics and Physics of Solids **90**, 179–202 (2016). [DOI: 10.1016/j.jmps.2016.02.012](https://doi.org/10.1016/j.jmps.2016.02.012).
3. COMSOL. [Postbuckling Analysis Using an Incremental Arc Length Method](https://www.comsol.com/model/postbuckling-analysis-using-an-incremental-arc-length-method-119001).
