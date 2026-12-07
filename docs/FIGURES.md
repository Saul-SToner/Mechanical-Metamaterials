# 图片来源与阅读说明

展示的结构与变形场均来自 COMSOL 原生几何、网格连接或求解场，不是 AI 生成的结构。已有图件保留原有中文标注，并在 README.md（中文）与 README_EN.md（英文）中配有说明。

| 图件 | 条件与物理量 | 数据来源 |
|---|---|---|
| model_and_boundary.png | 原 10×6 矩形裁切与完整边缘/端块几何；坐标 mm；施加轴向应变并约束端部 uy | studies/v03_revision 脚本与本地准备的 T_EndTabs 模型 |
| tensile_curves.png | 名义应力 MPa—工程应变 %；多种有限阵列重建与图读 S18；外推区间已明确标出 | data/v03_revision/*curve.csv；data/literature/S18* |
| tensile_deformation.png | 实际变形，位移比例 1，若干拉伸状态；最大主 Green 应变无量纲 | 本地保存的原生场导出与本地部分解模型中的解 |
| compression_deformation.png | 有限阵列压缩，位移比例 1 | 本地有限阵列模型 |
| compression_rotation_maps.png | 5% 压缩；局部材料角、晶格基底极分解角与矢量夹角，单位均为 °；坐标 mm | data/v03_revision/C_S7_nodes.csv 与 C_S7_lattice.csv |
| lattice_and_boundary.png | 晶格长度 mm 及边界/内部比较；总体空间标准差 | data/v03_revision/*lattice.csv 与 analysis.json |
| unstable_mode_shape.png | 4×4、5% 压缩切线模态；面外分量按任意最大值归一化，不是实际物理幅值 | data/v03_revision/C_S7_Tangent_modes.txt 与本地切线模型 |
| threeD_modes.png | 返回的全部六个切线模态，含虚频 | data/v03_revision/C_S7_Tangent_modes.txt |
| tension_stability_screen.png | 2×2 拉伸预载/特征模态筛查，与 4×4 压缩算例不同 | data/v03_tension_stability |

已有汇报是当时的研究快照。后续独立的 2016 年文献对照与材料试样核对另行汇总，不回溯修改该汇报内容。
