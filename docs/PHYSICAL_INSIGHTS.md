# Physical insights

[中文说明](PHYSICAL_INSIGHTS_CN.md) · [Research status](RESEARCH_STATUS.md)

The labels **Literature**, **Current simulation**, and **Hypothesis** distinguish the source of each statement.

## Curved members and nonlinear response

**Literature.** Horseshoe members provide a bending-dominated compliant regime before progressive straightening transfers deformation toward axial stretching. For ideal circular arcs, the geometric transition estimate is theta/[2sin(theta/2)]−1, with theta in radians. It is not a buckling criterion or a material failure strain. [Ma et al.,2016](https://doi.org/10.1016/j.jmps.2016.02.012).

**Current simulation.** Real nonlinear beam and solid calculations support bending/unfolding as a source of nonlinear response. No fitted effective modulus was used to remove the lattice-curve differences.

## Arc angle, width and thickness

**Literature.** Arc angle changes available geometric unfolding. Width affects bending and axial stiffness differently; for a slender rectangular in-plane beam, A=wt and I=t w^3/12. Thickness changes out-of-plane bending stiffness through I_out=w t^3/12. These scaling relations do not quantify a particular finite-junction specimen's critical load.

**Current simulation.** Representative R=400um,w=60um,t=55um,theta=180deg gives an initial pitch of1.6mm. These are reconstruction choices based on cited geometry examples; they are not a recovered S18 CAD. A few widths were examined for isolated members, not a systematic geometric scan.

## Topology and density

**Literature.** Connectivity and member arrangement affect transverse strain, anisotropy and nonlinear response. Jang2015 and Ma2016 examine multiple topologies.

**Current simulation.** The completed network studies use triangular connectivity. No current numerical conclusion compares triangular, Kagome and honeycomb lattices at equal density. Such a comparison remains future work.

## Material rotation is not lattice rotation

**Current simulation.** Let F=RU be the local material deformation gradient's polar decomposition. In2D, material rotation is atan2(R21,R11), relative to initial global XY, counterclockwise positive. Beam section rotation is a separate discrete mechanical variable and is labelled as such.

For reference lattice vectors A1,A2 and deformed joint-to-joint chords a1,a2, define F_l=[a1,a2][A1,A2]^-1. Polar decomposition of F_l separates lattice-basis rotation from stretching/shear. Report vector lengths, directions and included angle as well as the polar angle. Three-dimensional projected angles do not replace a cell-normal tilt measurement.

At1% periodic-beam compression, section rotation is about−0.429deg, macroscopic polar rotation about−0.000174deg, and oblique vector direction changes about+0.204deg/−0.204deg. Thus appreciable local rotation can coexist with almost no macroscopic rigid rotation. This is a specific branch, not a general monotonicity law.

## Finite boundaries and spatial consistency

**Current simulation.** Complete-edge reconstruction changes transverse motion and interior rotation statistics. In the matched19-node comparison at5% compression, the original clipped-array interior material angle is about−2.7655±0.4685deg; the complete-edge/end-tab/S7 counterpart about−2.1101±0.1413deg. The spread is a spatial population SD, not experimental repeatability. The matched10-cell lattice-basis mean changes from about−0.1991deg to−0.1235deg.

These results support sensitivity to finite boundaries. They do not establish strict periodicity or uniform rotation. Boundary classification uses the initial centerline box with distance/pitch<=0.5, not the exact distance to a wavy free surface. Compare the same points before interpreting a change in variance.

## In-plane response and out-of-plane stability

**Current simulation.** The corrected4x4,5%-compression equilibrium has a predominantly out-of-plane tangent mode at514.18iHz, with real omega^2 approximately−1.044e7s^-2. Under the current conservative tangent interpretation, this supports local instability of that equilibrium. A small static out-of-plane displacement does not establish stability.

Selected2x2 tensile spectra contain no negative omega^2 among returned modes. This does not contradict the4x4 compressed result: geometry, size and loading differ. Neither observation locates the critical compression or predicts a stable imperfection-sensitive postbuckling shape.

## Literature discrepancies

**Current comparison.** The original2015 S18 stress mismatch remains unresolved. Independent2016 beam comparisons support parts of the ideal in-plane response, but depend on the reference figure; Fig6 differs from Fig5b/Fig8. All data and explanations remain available. A closer figure is not selected to overwrite an unfavourable comparison.

## Mechanically reconfigurable electromagnetic structures

**Hypothesis.** Controlled joint orientation, lattice-vector lengths and cell-normal tilt could alter the geometry supplied to an electromagnetic solver, enabling mechanically tunable metasurfaces or photonic structures. No electromagnetic response, optical spectrum, coupled simulation, topology optimization or device performance is established here.

The next structural design should follow a concrete scientific requirement, with a clearly defined moving object, useful displacement range and stability constraint. Exact reproduction of all historical paper figures is not the project's final objective.
