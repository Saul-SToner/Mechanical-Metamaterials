# COMSOL 模型索引

[Release v0.1.0](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/tag/v0.1.0) · [打开与复现说明](../docs/REPRODUCIBILITY.md)

下列十个模型均为自行建立的研究用 MPH 文件，包含真实的 COMSOL 已保存解。打开文件需要 COMSOL 6.4 及相应的已授权模块：非线性材料算例另需非线性结构材料模块，部分三维几何涉及 CAD 内核相关产品；未测试精简许可组合。模型通过私有 Release 分发，官方商业算例有意排除在外。已有图件与结论均保留其物理适用范围。

所有模型均使用当前已授权的 COMSOL 安装原生重开验证；记录的产品字符串可能包含其他可用授权项。各模型的保存状态、自由度与校验值见 [manifest.json](manifest.json)。

| 模型 | 用途 | 体积 | 下载 |
|---|---|---:|---|
| Horse20Fine | 单马蹄形拉伸构件 | 8.3 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/Horse20Fine.mph) |
| MaTimoshenko256 | 三角周期梁拉伸基准 | 1.7 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/MaTimoshenko256.mph) |
| CompressionFine | 三角周期梁小幅压缩 | 0.6 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/CompressionFine.mph) |
| T_EndTabs | 10×6 完整边缘三角拉伸阵列（含端块） | 57.6 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/T_EndTabs.mph) |
| C_S7 | 4×4 完整边缘三角压缩阵列（含端块） | 10.1 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/C_S7.mph) |
| C_S7_3D | 三维 4×4 压缩完整边缘阵列 | 43.6 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/C_S7_3D.mph) |
| C_S7_Tangent | 预应力三维 4×4 压缩稳定性 | 113.0 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/C_S7_Tangent.mph) |
| T_S7Full_partial | 10×6 非线性拉伸扩展（部分） | 85.7 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/T_S7Full_partial.mph) |
| ModesClamped10 | 2×2 裁切三维阵列，10% 拉伸稳定性筛查 | 23.7 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/ModesClamped10.mph) |
| S7ConstantBulk3D_energy_checked | 均匀三维本构试样 | 0.6 MB | [MPH](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/download/v0.1.0/S7ConstantBulk3D_energy_checked.mph) |

## Horse20Fine

**结构与应用：** 单马蹄形拉伸构件，用于曲梁几何非线性基准。

**材料/几何：** 两段半圆弧；R = 400 μm，w = 80 μm，t = 55 μm，θ = 180°；E = 3.23 GPa，ν = 0.3。

**加载与约束：** 端到端拉伸至 70%；面内端点平移简支，转动自由。

**COMSOL 与物理场：** 6.4.0.293；平面应力实体。

**模块：** COMSOL Multiphysics；结构力学模块。

**已保存结果：** 包含；已核对原生重开与解的一致性。

**局限：** 几何基准，未标定 PI 材料的破坏行为；不含面外运动或断裂。

**重建：** [Horse20Fine.java](../studies/v03_horseshoe/scripts/Horse20Fine.java)；相关的稳定性/能量后处理算例见复现说明。

## MaTimoshenko256

**结构与应用：** 三角周期梁拉伸基准。

**材料/几何：** R = 400 μm，w = 60 μm，t = 55 μm，θ = 180°；E = 3.23 GPa，ν = 0.3；每弧 256 段。

**加载与约束：** 水平工程应变 0–40%；仿射周期端点平移；横向应变/剪切自由；节点截面转角共用。

**COMSOL 与物理场：** 6.4.0.293；Timoshenko 梁 + 全局方程。

**模块：** COMSOL Multiphysics；结构力学模块。

**已保存结果：** 包含；已核对原生重开与解的一致性。

**局限：** 理想面内周期模型；文献图线差异保留；不是 2015 年 S18 或有限阵列验证。

**重建：** [MaTimoshenko256.java](../studies/v03_external_recheck/scripts/MaTimoshenko256.java)；相关后处理算例见复现说明。

## CompressionFine

**结构与应用：** 三角周期梁小幅压缩。

**材料/几何：** R = 400 μm，w = 60 μm，t = 55 μm，θ = 180°；E = 5.528601845 GPa，ν = 0.3；每弧 128 段。

**加载与约束：** 工程应变 0 至 −1%；仿射周期端点；横向应变/剪切自由，截面转角共用。

**COMSOL 与物理场：** 6.4.0.293；Euler–Bernoulli 梁 + 全局方程。

**模块：** COMSOL Multiphysics；结构力学模块。

**已保存结果：** 包含；已核对原生重开与解的一致性。

**局限：** 仅小压缩分支；不含有限阵列一致性、接触或三维稳定性证据。

**重建：** [CompressionFine.java](../studies/v03_periodic_compression/scripts/CompressionFine.java)；相关后处理算例见复现说明。

## T_EndTabs

**结构与应用：** 10×6 完整边缘三角拉伸阵列，含同材料端块。

**材料/几何：** R = 400 μm，w = 60 μm，t = 55 μm，θ = 180°；线弹性 E = 5.528601845 GPa，ν = 0.34；端块与网络同材料。

**加载与约束：** 工程应变 0–10%；左端块固定；右端 ux = εW，uy = 0；上下边缘自由。

**COMSOL 与物理场：** 6.4.0.293；二维平面应力实体。

**模块：** COMSOL Multiphysics；结构力学模块。

**已保存结果：** 包含；已核对原生重开与解的一致性。

**局限：** 几何/边缘重建，不是原始 CAD；10% 应力相对 S18 偏差约 +50%；不含面外变形。

**重建：** [T_EndTabs.java](../studies/v03_revision/scripts/T_EndTabs.java)；相关后处理算例见复现说明。

## C_S7

**结构与应用：** 4×4 完整边缘三角压缩阵列，含端块。

**材料/几何：** R = 400 μm，w = 60 μm，t = 55 μm；由 S7 实测曲线导出的单轴非线性弹性，假设 ν = 0.34。

**加载与约束：** 工程应变 0 至 −5%；左端块固定；右端施加轴向位移并约束横向；起伏边缘自由。

**COMSOL 与物理场：** 6.4.0.293；二维平面应力实体。

**模块：** COMSOL Multiphysics；结构力学模块；非线性结构材料模块。

**已保存结果：** 包含；已核对原生重开与解的一致性。

**局限：** 假定多轴推广形式；对应的三维 5% 平衡态不稳定。

**重建：** [C_S7.java](../studies/v03_revision/scripts/C_S7.java)；相关后处理算例见复现说明。

## C_S7_3D

**结构与应用：** 三维 4×4 压缩完整边缘阵列。

**材料/几何：** 几何与 S7 本构同 C_S7；厚度 55 μm；假设密度 1400 kg/m³。

**加载与约束：** 工程应变 0 至 −5%；左端块固定；右端 ux 给定，uy = uz = 0；未施加初始缺陷。

**COMSOL 与物理场：** 6.4.0.293；三维实体。

**模块：** COMSOL Multiphysics；结构力学模块；非线性结构材料模块；几何重建可能涉及 CAD 内核授权（CAD Import/Design 或兼容组合）。

**已保存结果：** 包含；已核对原生重开与解的一致性。

**局限：** 近似平面平衡分支；5% 状态存在不稳定切线模态；不是稳定的后屈曲路径。

**重建：** [C_S7_3D.java](../studies/v03_revision/scripts/C_S7_3D.java)；相关后处理算例见复现说明。

## C_S7_Tangent

**结构与应用：** 预应力三维 4×4 压缩稳定性分析。

**材料/几何：** 几何与材料同 C_S7_3D；基于已保存的 5% 压缩平衡态；密度 1400 kg/m³。

**加载与约束：** 围绕 sol1 最后一个状态做特征频率线性化；返回六个近零模态。

**COMSOL 与物理场：** 6.4.0.293；三维实体，预应力特征频率。

**模块：** COMSOL Multiphysics；结构力学模块；非线性结构材料模块；CAD 内核授权已记录（CAD Import/Design 或兼容组合可能为重建几何所需）。

**已保存结果：** 包含；已核对原生重开与解的一致性。

**局限：** 第一阶约 514.18i Hz；尚未定位临界应变，也未做模态网格收敛或缺陷敏感性分析。

**重建：** [C_S7_Tangent.java](../studies/v03_revision/scripts/C_S7_Tangent.java)；相关后处理算例见复现说明。

## T_S7Full_partial

**结构与应用：** 10×6 非线性拉伸扩展（部分结果）。

**材料/几何：** 完整边缘与端块；R = 400 μm，w = 60 μm，t = 55 μm；S7 导出的单轴本构，ν = 0.34。

**加载与约束：** 目标 0–60%；已保存部分状态至 37.8125%；左端固定，右端 ux 给定，uy = 0。

**COMSOL 与物理场：** 6.4.0.293；二维平面应力实体。

**模块：** COMSOL Multiphysics；结构力学模块；非线性结构材料模块。

**已保存结果：** 包含；已核对原生重开与解的一致性。

**局限：** 部分结果：30% 及之后状态超出材料表，25% 为最后一个表内保存状态，不构成完整本构验证；最后状态不能解释为可靠拉伸强度。

**重建：** [T_S7Full.java](../studies/v03_revision/scripts/T_S7Full.java)；相关后处理算例见复现说明。

## ModesClamped10

**结构与应用：** 2×2 裁切三维阵列，10% 拉伸稳定性筛查。

**材料/几何：** R = 400 μm，w = 60 μm，t = 55 μm；线弹性 E = 5.528601845 GPa，ν = 0.34；密度 1400 kg/m³；网格 40 μm。

**加载与约束：** 已保存的 0%、2%、5%、10% 拉伸基础状态；在 10% 预载附近计算八个近零特征模态；两端约束横向与面外位移。

**COMSOL 与物理场：** 6.4.0.293；三维实体，预应力特征频率。

**模块：** COMSOL Multiphysics；结构力学模块；CAD 内核授权已记录（CAD Import/Design 或兼容组合可能为重建几何所需）。

**已保存结果：** 包含；已核对原生重开与解的一致性。

**局限：** 返回模态中没有负 ω²；这不构成全局稳定性或压缩工况的验证。

**重建：** [ModesClamped10.java](../studies/v03_tension_stability/scripts/ModesClamped10.java)；相关后处理算例见复现说明。

## S7ConstantBulk3D_energy_checked

**结构与应用：** 均匀三维本构试样。

**材料/几何：** 1 mm × 0.2 mm × 55 μm；体积模量恒为 5.981102256 GPa；由 S7 导出的剪切本构；初始 ν = 0.34。

**加载与约束：** 单轴拉伸 0–5%，横向自由收缩并施加刚体约束；保存 51 个状态。

**COMSOL 与物理场：** 6.4.0.293；三维实体，用户自定义非线性弹性。

**模块：** COMSOL Multiphysics；结构力学模块；非线性结构材料模块；CAD 内核授权已记录（CAD Import/Design 或兼容组合可能为重建几何所需）。

**已保存结果：** 包含；已核对原生重开与解的一致性。

**局限：** 属于另一种明确表述的多轴推广，并非识别出的真实 PI 本构；energy_checked 仅增加严格能量后处理，不是新的力学求解。

**重建：** [S7ConstantBulk3D.java](../studies/v03_material_energy/scripts/S7ConstantBulk3D.java)；相关后处理算例见复现说明。
