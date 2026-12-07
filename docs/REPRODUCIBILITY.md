# 打开与复现模型

## 查看已有结果

当前仓库公开，但没有正式发布的 Release，尚无公共 MPH 下载。模型文件名、保存状态和校验值见[模型索引](../models/README.md)；公开共享范围确认前，不通过预设 Release 链接获取文件。

获准共享并正式发布后的使用顺序如下：

1. 从模型索引进入实际存在的正式 Release，获取选定 MPH 与校验清单。
2. 核对文件的 SHA-256，再使用 COMSOL 6.4 及索引列出的模块打开。非线性材料算例另有 Nonlinear Structural Materials 需求；部分三维几何涉及 CAD 内核相关产品，精简许可组合未测试。
3. 先检查 Study、材料、边界选择、数据集和保存参数值，再查看已有结果；查看保存解无需重新求解。显示缓存缺失时，可由保存解重新生成图形。

这些文件是研究用 MPH，不是编译后的 COMSOL 应用；仓库不提供 COMSOL 安装程序或许可证授权。当前没有可供公共下载核验的正式资产，不能把本地打开检查描述为公开下载检查。

## 重建独立算例

Java 脚本位于 studies/<study>/scripts。唯一的系统性移植修改是将原机器相关 ROOT 替换为当前工作目录下的 studies/<study>；几何、材料表达式、求解器设置与加载工况均保持对应研究算例的原样。整理仓库时并未全部重新求解。

将 COMSOL_BIN 环境变量设置为本机 COMSOL 6.4 的 bin/win64 目录，在仓库根目录执行：

```powershell
# 仅编译：不提交力学计算。
python tools/run_case.py --study v03_external_recheck --case MaTimoshenko256 --output ./scratch/example

# 显式运行一个已有算例，使用两个核心并设置时限。
python tools/run_case.py --study v03_external_recheck --case MaTimoshenko256 --output ./scratch/example --solve --timeout 300
```

输出目录包含 studies/<study>/models、results 与 logs，不会覆盖仓库原有数据。数值表可与 data/<study> 对照。COMSOL 需本地安装；这些 Java/批处理脚本不依赖 MPh 或 LiveLink for MATLAB。部分历史脚本的目标区间较粗或未完成，复算前请先阅读算例说明。

## 依赖前置状态的稳定性算例

C_S7_Tangent 从同一 study 的 models 目录加载 C_S7_3D.mph，需先放置获准获取的对应模型文件或先运行 C_S7_3D。2×2 的 ModesClamped* 系列同样需要对应的 Tension3DClamped 基础状态；自由横向算例使用 Tension3DFreeTransverse。S7ConstantBulk3D 生成中间模型；共享清单中的 energy_checked 版本另外包含后处理能量量，不是另一次力学求解。

T_S7Full 有意保留 60% 拉伸的设置及其未完成的历史区间。新运行的退出码或部分文件不能作为达到 60% 的证据。已保存的 30% 及以上历史状态已超出材料表。运行时间与收敛性取决于硬件与许可；示例中的 300 s 是进程时限，不是结果保证。

## 共享副本的准备

共享副本通过 COMSOL 原生接口打开并保存，未调用求解器。共享版本中删除了作者/历史/路径元数据与体积较大且冗余的导出场表，保留解向量与网格，并中和了内嵌的保存点模型路径元数据。随后以 COMSOL 重新打开，核对保存状态数组、物理自由度数与部分数值表或模态频率。原始本地模型未被覆盖。

上述准备不重新验证科学假设。稳定性结论、文献差异与材料外推限制仍随模型保留。各文件的校验值与检查项见 models/manifest.json。

## 数据约定

除列名另有说明外，带量纲的数值导出采用 SI 单位：m、Pa、N、J、Hz。图中坐标可能换算为 mm、MPa、% 或 °，CSV 表头会加以区分。空间标准差按 ddof=0 计算，不代表独立重复实验。文献 CSV 为图读参考，不是作者提供的数值数据集。

Python 后处理依赖 NumPy 与 matplotlib，不替代有限元求解器。源文件哈希与移植修改见 data/provenance.json。体积较大的原始场数据与个人机器日志保留在本地档案中。
