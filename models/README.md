# COMSOL 模型索引 / Model Index

[项目首页](../README.md) · [English overview](../README_EN.md) · [打开与复现说明](../docs/REPRODUCIBILITY.md) · [文件校验值](SHA256SUMS.txt)

## 当前共享状态 / Availability

仓库当前为 **Public**，尚无正式发布的 Release，**可公开下载的 MPH：0 个**。下列十个自建模型已在本地整理，文件包含已保存解；文件名、大小和 SHA-256 可以核对，但公开共享范围尚待确认，现阶段不提供下载链接。现有 Release 草稿不代表已发布，也不能作为公共下载入口。

The repository is public; no Release is formally published. **Public MPH downloads: 0.** Ten local model copies have been prepared with saved solutions. Public distribution awaits approval of the sharing scope. Filenames, sizes and checksums below describe those local copies, not currently downloadable assets.

模型分为单曲梁、周期梁、二维有限阵列、三维有限阵列/切线稳定性和均匀材料试样。建议先选择所需的研究尺度，再阅读对应的加载、材料与稳定性说明。官方商业案例不在共享清单中。

## 文件清单 / Prepared Files

| 文件名 | 研究用途 | 大小（MB） | 共享状态 |
|---|---|---:|---|
| `Horse20Fine.mph` | 单曲梁拉伸 | 8.3 | 待确认公开共享范围 |
| `MaTimoshenko256.mph` | 三角周期梁拉伸 | 1.7 | 待确认公开共享范围 |
| `CompressionFine.mph` | 三角周期梁小压缩 | 0.6 | 待确认公开共享范围 |
| `T_EndTabs.mph` | 10×6 有限阵列拉伸 | 57.6 | 待确认公开共享范围 |
| `C_S7.mph` | 4×4 二维有限阵列压缩 | 10.1 | 待确认公开共享范围 |
| `C_S7_3D.mph` | 4×4 三维有限阵列压缩 | 43.6 | 待确认公开共享范围 |
| `C_S7_Tangent.mph` | 4×4 三维压缩切线稳定性 | 113.0 | 待确认公开共享范围 |
| `T_S7Full_partial.mph` | 非线性拉伸部分解（材料外推受限） | 85.7 | 待确认公开共享范围 |
| `ModesClamped10.mph` | 2×2 三维拉伸稳定性 | 23.7 | 待确认公开共享范围 |
| `S7ConstantBulk3D_energy_checked.mph` | 均匀三维本构试样 | 0.6 | 待确认公开共享范围 |

完整 SHA-256 见 [SHA256SUMS.txt](SHA256SUMS.txt)，保存状态与文件来源见 [manifest.json](manifest.json)。文件名、大小及校验值均对应同一套本地共享副本，不是原始大文件的混合统计。

## 打开与使用 / Opening and Use

在获准分发后，使用 COMSOL **6.4.0.293** 及相应模块打开 MPH，先查看保存的研究、材料、边界条件和结果图，无需立即重新求解。梁算例使用结构力学模块；非线性材料算例记录了 Nonlinear Structural Materials 需求；部分三维几何包含 CAD 内核相关要求。精简模块组合未单独测试。

前期共享副本已通过原生重新加载、保存状态和解向量比较；本次文档重构未修改这些文件，也未新增有限元计算。模型能被打开不等于其全部物理假设已验证。尤其应区分周期与有限阵列、拉伸与压缩、稳定与不稳定平衡态，以及完整与部分求解区间。

共享获准后的推荐步骤是：从正式 Release 获取文件及校验清单，核对 SHA-256，再打开保存结果；如需复算，按[复现说明](../docs/REPRODUCIBILITY.md)准备模块和前置状态。当前无法完成公共下载端到端检查，因为模型尚未正式发布。

## 逐项模型说明 / Individual Models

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
