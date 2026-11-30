# 独立共存版验证记录

版本：2.0.0-CN.2；包名：com.aistudio.automirror.cxkmv.cn；versionCode：4。

此版本根据用户明确要求，与官方英文版分别安装，无需卸载原版。显示名为 CastDrive 中文版，沿用中文版专用签名密钥。官方 v2.0.0 基线 commit：84bd991ba296f1c26c63e04b2988df34d532463e。独立分支：l10n/zh-CN-standalone。

## 检查结果

- Release 实际编译及签名验证通过；最低 API 24，targetSdk 36。Gradle、SDK 配置和依赖版本均未升级。
- 四种 CPU 架构全部保留：arm64-v8a、armeabi-v7a、x86、x86_64；原生库与官方 APK 逐字节相同。
- 功能权限与官方一致；AndroidX 自动生成的 DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION 随新包名隔离，没有增加功能权限。
- Application、Activity、服务继续使用 com.example 下的原有类名。相对组件名在合并清单中均解析为正确的完整类名。
- 无障碍通过当前 Context 和服务类构造 ComponentName，媒体入口使用当前 packageName，服务 Intent 使用显式类引用。无需修改这些核心实现。
- 与 CN.1 比较，app/src/main 完全未修改；安装身份修改仅为 applicationId、versionCode、versionName。
- 254 对中英文资源及格式占位符检查通过；浏览器文案和请求格式检查通过。
- 本地 JUnit／Robolectric 13 项通过，包含 API 24／34 的新包名和无障碍服务组件解析检查，以及中英文资源、基础测试和中文横竖屏截图。
- lint 使用原有三项上游 Android Auto 错误的精确基线通过，警告及完整报告见 audits/lint-results-release.*。没有改动其功能实现。

APK SHA-256：`1a7d2958111b82b799b7b4ccb10b634281d790b62d25542d24618fa4c1ebcc0e`。
签名证书 SHA-256：`d798c3f337a396a51926c880b9fe21687b6f8e848bef97b64de45916b4c0718e`。

## 共存安装与使用

直接安装 dist/CastDrive-2.0.0-CN.2-Standalone.apk，手机与车机可使用同一个包。英文版可以保留。独立版数据和权限不继承原版，需要重新授权录屏、音频以及无障碍服务。

两版仍使用官方固定端口 8080／8088。由于上游打开应用即监听端口，在同一设备切换版本前，应在系统应用设置中“强行停止”另一版，再打开目标版本。仅点击“停止投屏”可能仍占用端口。两版同时安装与两版同时运行投屏服务是不同情况。

Android Auto 会把独立版识别为新应用，需要重新检查启动器显示与安装来源；宿主识别及投屏需实机验证。本次未更改投屏协议、音视频、反向触控、旋转、USB 或 Wi-Fi 实现。

## 未完成的实机验证

本机未连接 Android 设备，没有执行真正的双 APK 安装、Wi-Fi／USB 投屏、YouTube 音频、MagicOS 后台及 Android Auto 宿主测试。包名隔离、组件及签名已本地检查；实际安装和功能请在荣耀 400 Pro 与比亚迪 Android 7 车机上验收。

官方 v2.0.0 源码中未找到独立的手机端静音开关；原有音频实现全部保留，该行为仍需与现用 APK 实机对照。

签名密钥仍在 C:\CastDriveBuild\signing\castdrive-cn.jks，密码另存于该目录 password.txt。源码和 Git 归档不含密钥与密码。请单独备份以便后续更新。
