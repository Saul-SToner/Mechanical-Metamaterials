# Mechanical-Metamaterials

[English README](README_EN.md) · [物理认识](docs/PHYSICAL_INSIGHTS_CN.md) · [模型索引](models/README.md) · [阶段发布](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases)

机械超材料的计算建模与结构设计：关注非线性变形、晶格旋转、屈曲稳定性及机械可重构光子结构。

本仓库以周期曲梁三角晶格为现有研究基础，服务长期结构设计研究。当前结果属于力学研究，光子与电磁应用属于未来方向。全部有限元结果来自**真实 COMSOL 6.4**；Python 用于建模辅助、数据提取和绘图。

## 1. 研究背景 / Research Background

曲梁通过弯曲、展开与局部转动提供柔顺响应，逐渐伸直后轴向拉伸贡献增强。本项目用文献基准理解建模方法与物理机制，不把完整逐图复现历史论文作为最终目标。

已整理官方弧长法学习、单曲梁、周期梁、有限三角阵列、材料本构核对与部分三维稳定性研究。[研究状态](docs/RESEARCH_STATUS.md)区分完成结果、部分结果和未解决问题。

## 2. 结构设计 / Structural Design

![实际几何、边界条件与连接网格](assets/figures/model_and_boundary.png)

**真实有限元模型。**左为原矩形裁切边缘，中为完整自由边缘与同材料端块，右为连接处网格。坐标单位mm。图示拉伸模型网络标距16mm，左端固定，右端施加轴向位移并限制横向运动。模型是依据文献建立的重建结构，不是作者原始CAD。

代表参数R=400μm、w=60μm、t=55μm、圆弧角180°、初始晶格常数1.6mm。已完成的网络模型采用三角连接；不同阵列规模、边缘和离散方式不是不同拓扑。**未将Kagome、蜂窝、剪纸等尚未完成的模型列为成果。**

## 3. 数值建模 / Numerical Modeling

- COMSOL 6.4.0.293、结构力学模块、Java API及原生批处理。
- 启用几何非线性；采用面内Timoshenko梁、二维平面应力实体及少量三维实体模型。
- 分别保留周期原胞和有限阵列，以及不同端部约束。
- 保留线弹性、独立材料曲线及均匀试样验证；不通过调参拟合目标晶格曲线。

名义晶格应力取反力除以初始整体截面积；部分算例另外保留中心线高度归一化结果。工程加载应变、局部Green应变、材料角与梁截面角分别定义。见[复现说明](docs/REPRODUCIBILITY.md)。

官方弧长法案例获得168个计算点，包含回跳及负载荷分支，与官方模型内置参考表的归一化距离RMS约5.28×10⁻⁵。这是软件学习对照，不是独立实验验证；不分发官方MPH及其导出源码。

## 4. 非线性力学响应 / Nonlinear Mechanical Response

![拉伸响应及保留的文献差异](assets/figures/tensile_curves.png)

**名义应力MPa—工程应变%。**左为完整参考与计算区间，中为0—10%，右为逐点偏差。点划并带叉号的材料外推区间属于诊断性部分结果，不能当作材料模型有效范围内的预测。

原2015年S18对照在10%拉伸处为95.392kPa，对应图读参考77.804kPa，偏差+22.6%。完整边缘重建改善部分横向运动趋势，但轴向应力偏差约+50%至+58%，全部对照保留。

独立2016年周期梁基准拉伸至40%，两级网格应力差约0.0103%。10%—40%整段曲线相对L2差异，对Fig.8水平拉伸约1.69%，对Fig.6约15.91%。Fig.5(b)与Fig.8在30%—40%处接近，Fig.6存在未解释差异。[核对记录](data/v03_external_recheck/reference_verification.json)保留全部参考，不选择更接近的曲线宣称复现成功；图读精度也限制这些百分数的解释。

## 5. 旋转与晶格变形 / Rotation and Lattice Deformation

![材料角、晶格基底角及矢量夹角](assets/figures/compression_rotation_maps.png)

**4×4阵列、5%压缩。**三图分别是材料极分解角、晶格基底极分解角和两条局部晶格矢量夹角，单位均为°；坐标单位mm。对应近似平面平衡态具有下述三维稳定性限制。

材料角由F=RU得到；晶格角由F_l=[a₁,a₂][A₁,A₂]⁻¹极分解得到。另存矢量长度、方向及夹角。梁截面角不能直接视为上述任一种极分解角。空间标准差反映同一试样的位置差异，不是重复实验误差。

![实际压缩构形](assets/figures/compression_deformation.png)

**实际变形，位移比例1。**对照已有边缘与材料模型。结果支持有限边界影响局部旋转分布，尚不支持整个阵列均匀刚体旋转；周期边界的重复性也不能代替有限阵列一致性证据。

## 6. 屈曲与稳定性 / Buckling and Stability

![5%压缩态面外不稳定模态](assets/figures/unstable_mode_shape.png)

**4×4、5%压缩切线模态。**颜色为任意幅值归一化的面外模态分量，无量纲，坐标单位mm；不是实际屈曲幅值。频率约514.18iHz，实部ω²约−1.044×10⁷s⁻²，主要为面外运动，支持该平衡态存在局部不稳定性，尚未定位临界压缩量。

另有2×2拉伸模型在部分预载状态的返回模态中未发现负ω²；不能据此外推压缩、更大阵列或所有模态的稳定性。初始缺陷敏感性及稳定三维后屈曲路径仍待研究。

## 7. 物理认识 / Physical Insights

- 曲梁展开产生几何非线性，定量曲线仍受材料与边界假设影响。
- 材料点或梁截面旋转可明显大于晶格基底旋转。
- 完整自由边缘会改变横向运动和内部空间分布。
- 面外位移很小的平面平衡态也可能不稳定。
- 力学旋转曲线不能直接证明电磁调控性能。

[独立物理认识文档](docs/PHYSICAL_INSIGHTS_CN.md)区分文献结论、当前仿真支持的认识和待验证假设，进一步说明几何尺度、拓扑、相对密度与光子应用联系。

## 8. COMSOL 模型下载 / COMSOL Model Downloads

自建代表性MPH文件通过**私有[v0.1.0 Release](https://github.com/Saul-SToner/Mechanical-Metamaterials/releases/tag/v0.1.0)**分发，不写入Git历史。[模型索引](models/README.md)逐项列出材料、参数、加载与约束、保存状态、局限及下载入口，并附SHA-256校验。

使用COMSOL 6.4及相应合法模块打开。梁模型需要结构力学模块；非线性材料算例另外记录了Nonlinear Structural Materials需求，部分三维几何有CAD内核相关要求，尚未用精简许可证组合测试。先查看保存的研究、结果图与模型说明，再决定是否重新计算。共享副本去除本机路径、历史元数据与冗余场表，保留真实求解结果并经原生重新加载核对。

## 9. 科研汇报 / Research Reports

[2026-12-05中文阶段汇报](reports/periodic_lattice_progress_2026-12-05_CN.pdf)保持原文件不变，作为有日期的研究快照，包含实际结构、边界、文献对照、压缩变形及4×4不稳定模态。后续材料试样、周期梁及参考图核对另见当前文档和数据，不反向改写历史PDF。

另见[图片来源](docs/FIGURES.md)、[未完成与失败算例](docs/FAILURE_RECORDS.md)、[共享与引用说明](docs/ATTRIBUTION.md)。原始项目、数据及失败记录全部留在本地；仓库是整理后的共享研究快照，不等于完整原始档案。

## 10. 参考资料 / References

1. Jang等，Nature Communications6,6566(2015)，[DOI](https://doi.org/10.1038/ncomms7566)。
2. Ma等，JMPS90,179–202(2016)，[DOI](https://doi.org/10.1016/j.jmps.2016.02.012)。
3. COMSOL官方[增量弧长后屈曲案例](https://www.comsol.com/model/postbuckling-analysis-using-an-incremental-arc-length-method-119001)。
4. 已调研软件：[MPh](https://github.com/MPh-py/MPh)、[fenics_arclength](https://github.com/pprachas/fenics_arclength)、[DifFlexMM](https://github.com/bertoldi-collab/DifFlexMM)、[UnitcellEngine](https://github.com/unitcellhub/unitcellengine)、[OpenSG](https://github.com/sichenliuPU/OpenSG-2.0)。这些是方法参考，不是本项目COMSOL结果的求解器。

## 11. 后续研究 / Future Research

关注手性与旋转单元超材料、负泊松比结构、柔顺机构、剪纸结构、机械可重构超表面和可调拓扑光子晶体。这些属于未来方向，不是当前完成成果。后续根据实际结构需求明确运动对象、载荷区间与稳定性约束，再开展有针对性的自主设计。本轮没有新增大规模扫描、优化、机器学习或电磁计算。

仓库默认私有，尚未邀请合作人员。公开范围、合作访问及未来开源许可证需确认导师允许的共享范围后决定。
