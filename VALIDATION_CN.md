# 中文版构建与验收记录

验证日期：2026-11-30（北京时间）。官方最新正式版本页面：https://github.com/RSR-Projects/CastDrive/releases/tag/v2.0.0 。源码基线 commit：84bd991ba296f1c26c63e04b2988df34d532463e。

## 实际通过的检查

| 项目 | 结果 |
| --- | --- |
| Release 实际编译 | assembleRelease 成功 |
| 签名 | RSA 3072 专用密钥，APK v2；apksigner 按 API 24 验证通过 |
| APK 版本 | 2.0.0-CN.1，versionCode 3 |
| 包名 | com.aistudio.automirror.cxkmv，未改动 |
| 最低／目标版本 | API 24／36，与官方一致 |
| CPU 架构 | arm64-v8a、armeabi-v7a、x86、x86_64，全部保留 |
| 原生库 | 四种 ABI 的 libandroidx.graphics.path.so 均与官方发布 APK 逐字节相同 |
| 权限 | APK 权限集合与官方发布 APK 完全一致 |
| 语言资源 | 254 对资源键一致，其中 252 项新增提取；格式占位符一致 |
| 浏览器 | 中英文按钮、比例切换、返回与触控请求测试通过；移除文案包装后页面代码与官方一致 |
| 源码差异 | 网络发现、无障碍、反向触控等核心文件保持上游内容；业务文件只替换显示文案；枚举只改显示资源引用 |
| 构建配置 | Gradle、AGP、SDK 级别及依赖版本未升级；仅增加版本名、精确 lint 基线及外部构建参数 |
| 本地 Android 测试 | JUnit／Robolectric 共 13 项全部通过，含 SDK 24／34 中英文资源、原有基础测试和 SDK 34 中文横竖屏截图 |
| 截图复核 | 360×800 竖屏、800×480 横屏发送端可见区域，未发现文字溢出；截图见 audits/screenshots |
| PowerShell 脚本 | 语法检查通过；实际执行过密钥创建与 Release 构建签名脚本 |

APK SHA-256：`aa1133f9e7aba0519444d54d373ee08af29bb7543de1b8b71d30e124f4c38060`。

签名证书 SHA-256：`d798c3f337a396a51926c880b9fe21687b6f8e848bef97b64de45916b4c0718e`。

## lint 结果及原有问题

最终 lint 通过，保留 52 条警告，并由 app/lint-baseline.xml 精确过滤三项上游既有错误：

- automotive_app_desc.xml 中的 uses name="navigation" 不符合 lint 允许值。
- 上游缺少 MEDIA_PLAY_FROM_SEARCH intent-filter。
- 上游 MediaSession.Callback 未实现 onPlayFromSearch。

没有修改上述 Android Auto 配置与实现，也没有全局禁用 lint。三项错误来源可直接与官方标签源码比对。首次发现的新增英文百分号格式错误已通过 formatted="false" 修正。完整最终报告见 audits/lint-results-release.*。

## 本地环境限制

本机 adb 未发现连接的 Android 设备。没有完成真实 APK 安装、Wi-Fi／USB 传输、YouTube 播放、音频采集与播放、反向触控、Android Auto 宿主投屏或 MagicOS 后台行为验证。Robolectric 是本地 Android 框架测试环境，不等同于真实设备或完整系统模拟器。

Windows 中文目录下 Gradle 的 Java @argfile 导致测试类加载失败；使用 scripts/Run-JUnit.py 直接传递相同测试 classpath 后全部通过。没有升级测试依赖或更改应用运行逻辑。为兼容原目录，构建命令使用 android.overridePathCheck=true，工具与私钥保存在 C:\CastDriveBuild。

截图仅覆盖发送端当前可见区域，未对全部滚动内容、各设备字体缩放及所有接收状态做视觉验收。请按 README_CN.md 的实机列表检查荣耀 400 Pro 与比亚迪车机。

特别说明：官方 v2.0.0 源码未找到独立的“手机端音频静音”开关。现有音频采集、传输与浏览器接收音频控制均保留；无法仅凭源码证明你现用 APK 的手机静音行为。请实机对照，汉化构建不宣称补充了此功能。

## 交付及签名维护

最终 APK、SHA256SUMS.txt、汉化源码 ZIP、原始源码 ZIP 和 Git bundle 位于 dist。脚本和本说明包含在汉化源码中。Git bundle 保留上游及汉化分支历史，可使用 git clone <bundle路径> <新目录> 恢复。

专用签名密钥：C:\CastDriveBuild\signing\castdrive-cn.jks，密码单独存于该目录 password.txt。源码归档与 Git 不包含私钥及密码。后续更新需要继续使用同一密钥，请单独备份 signing 目录。

官方与中文版签名不同且包名相同，因此不能共存或直接覆盖安装。独立包名会影响无障碍身份与 Android Auto 识别，本次没有擅自修改。


