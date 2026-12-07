# Opening and reproducing the models

## Open existing results

1. Sign in to GitHub with access to this private repository and open the v0.1.0 Release.
2. Download a representative MPH and SHA256SUMS.txt; compare its SHA-256 checksum.
3. Open the MPH in COMSOL6.4 with the licensed modules listed in models/README.md. In addition to Structural Mechanics, nonlinear-material cases record Nonlinear Structural Materials features; some3D geometries record CAD-kernel requirements. Reduced license bundles were not tested. Saved solution vectors are included; no new solve is needed to inspect them.
4. Inspect Studies, Materials, boundary selections, datasets and saved parameter values. Start with the stored result plots. GUI plots can be regenerated from the saved solutions if a cache is absent.

The files are full research MPH models, not compiled COMSOL applications. Private GitHub release links require repository access. No license key or COMSOL installation is supplied.

## Rebuild a self-contained case

Java recipes are in studies/<study>/scripts. Their only systematic portability edit is replacing the original machine-specific ROOT with the current working directory plus studies/<study>. The numerical geometry, material expressions, solver settings and loading remain from the corresponding research case. They were not all re-solved while preparing this repository.

Set the COMSOL_BIN environment variable to your own COMSOL6.4 bin/win64 folder. From the repository root:

```powershell
# Compile only: does not dispatch a mechanical calculation.
python tools/run_case.py --study v03_external_recheck --case MaTimoshenko256 --output ./scratch/example

# Explicitly run one existing case, using two cores and a time limit.
python tools/run_case.py --study v03_external_recheck --case MaTimoshenko256 --output ./scratch/example --solve --timeout 300
```

The output tree contains studies/<study>/models, results and logs. Original repository data are not overwritten. Numerical tables can be compared with data/<study>. COMSOL must be installed locally; MPh and LiveLink for MATLAB are not required by these Java/batch recipes. Some historical recipes expose a coarse or incomplete requested range; read the case notes before recomputing.

## Dependent stability cases

C_S7_Tangent loads C_S7_3D.mph from the same study's models directory. Place the release asset there or first run C_S7_3D. The2x2 ModesClamped* cases similarly require the corresponding Tension3DClamped base state; the free-transverse case uses Tension3DFreeTransverse. S7ConstantBulk3D produces an intermediate model; the release's energy_checked variant additionally contains postprocessed energy quantities. It is not a different mechanical solve.

T_S7Full intentionally preserves the requested60%-tension setup and its unsuccessful historical range. Do not treat a fresh run's exit code or partial file as proof of reaching60%. Saved30% and higher historical states already exceed the material table. Runtime and convergence depend on hardware and licenses; the sample300s limit is a process budget, not a guarantee.

## Release-copy preparation

Release copies were opened and saved through the native COMSOL API without calling a solver. Author/history/path metadata and large redundant exported field tables were removed from the sharing copies; solution vectors and meshes were retained. Embedded save-point model-path metadata was also neutralized. Files were then reopened with COMSOL to verify saved state arrays, physical DOF counts and selected numerical tables or mode frequencies. No original local model was overwritten.

This preparation does not revalidate the scientific assumptions. Stability conclusions, reference differences and material extrapolation limitations remain attached to the models. See models/manifest.json for each asset's checksum and checks.

## Data conventions

Unless a column explicitly says otherwise, dimensional numerical exports use SI units: m,Pa,N,J,Hz. Figure axes may convert to mm,MPa,% or degrees. CSV headers distinguish these. Spatial SD uses ddof=0 and does not represent independent experimental replicates. Literature CSVs are digitized references, not author-supplied numerical datasets.

Python postprocessing depends on NumPy and matplotlib; it is not a replacement finite-element solver. Source hashes and portability changes are described in data/provenance.json. Large raw fields and personal-machine logs remain in the preserved local archive.
