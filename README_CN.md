# CastDrive 中文版

基于 RSR-Projects/CastDrive 官方 v2.0.0，版本 2.0.0-CN.2。原作者 RSR-Projects，MIT 许可证，完整声明见 LICENSE。此为本地汉化构建，与官方发行签名不同。

## 手机和车机使用

同一个 APK 同时包含手机发送端、安卓接收端与浏览器投屏说明。最低 Android 7.0（API 24）。在荣耀 400 Pro 和比亚迪元 EV535 上的实际兼容性需要实机验收。

1. 手机开启 Wi-Fi 热点，让车机连接；也可将两端接入同一局域网。
2. 手机打开“手机投屏”，点击“开始投屏”，授权系统屏幕录制及所需音频权限。
3. 车机打开“安卓车机”，选择搜索到的手机；未发现时输入手机界面显示的 IP。
4. 接收画面上的控件可切换全屏、显示比例和旋转，支持横竖屏。
5. 如需反向触控，在手机系统无障碍设置中启用 CastDrive 服务。
6. 浏览器接收时，在车机浏览器访问手机显示的 http://手机IP:8080 地址；点击音频按钮开始播放声音。
7. USB 网络共享保留上游实现：用 USB 数据线连接后在手机系统设置中开启共享，按界面所示地址连接。

应用按照系统语言选择简体中文或英文；浏览器页面按照浏览器语言选择。中文支持 zh-CN，英文为默认回退。应用显示名称按要求统一为“CastDrive 中文版”。

系统音频采集由 Android 10 及以上发送端提供；Android 7 车机作为接收端不要求具备采集能力。YouTube 等具体应用、MagicOS 后台策略及音频行为需实机验证。上游 v2.0.0 源码中未找到独立的手机端静音开关，汉化没有增加或改写音频处理。浏览器原有音频开关保持原样。

## 安装与签名

本次使用独立包名 `com.aistudio.automirror.cxkmv.cn`，版本 2.0.0-CN.2（versionCode 4），可与官方英文版同时安装，无需卸载原版。应用名称为 CastDrive 中文版，使用此前中文版专用签名密钥。

独立版的数据和授权与原版隔离：需要重新授予录屏、音频权限，并在系统无障碍设置中启用“CastDrive 中文版”的服务。应用内部类名和 namespace 仍为 com.example；组件通过类引用及当前包名定位，不需要改动反向触控实现。

Android Auto 将独立版识别为新应用，可能需要重新检查启动器和安装来源，实际识别及投屏需实机测试。两版保留相同网络端口和发现协议，上游在打开应用时就监听 8080／8088 端口，因此在同一设备切换版本前，请到系统“设置 → 应用”中强行停止另一版，再打开目标版本。仅点击“停止投屏”可能仍占用端口。这不影响两版同时安装。手机和车机可均安装独立版，原版可保留。

## 编译和签名

原版本：Gradle 9.3.1、AGP 9.1.1、Kotlin 插件 2.2.10、compileSdk 36.1、targetSdk 36、minSdk 24，依赖见 gradle/libs.versions.toml。本次均未升级。使用 JDK 21，Java 源码目标仍为 11。

本机工具位于 C:\CastDriveBuild，SDK 位于其 sdk 子目录，JDK 位于 jdk\jdk-21.0.13.1+2。源代码不包含构建工具与私钥。

PowerShell：

```powershell
# 首次创建密钥前设置两个密码环境变量，勿提交密码或私钥
$env:STORE_PASSWORD = '自行设定的强密码'
$env:KEY_PASSWORD = $env:STORE_PASSWORD
.\scripts\New-SigningKey.ps1
.\scripts\Build-CN.ps1
```

脚本支持 -SdkRoot、-JavaHome、-KeyStore 参数（密钥创建脚本不需要 SDK）。如需代理，在当前 PowerShell 为 Java 配置 JAVA_TOOL_OPTIONS。密钥默认保存在 C:\CastDriveBuild\signing\castdrive-cn.jks，本次密钥密码单独保存在该目录的 password.txt；请妥善备份该目录，后续中文版更新必须使用同一密钥。不要将其放入公共仓库。

输出位于 dist\CastDrive-2.0.0-CN.2-Standalone.apk，附 SHA256SUMS-CN.2.txt。Build-CN.ps1 会实际构建 release、运行 lint 并验证签名。

## 后续同步官方版本

原始英文 README.md 和 LICENSE 保留；官方源码与标签保存在本地 Git 对象中。基线记录见 UPSTREAM_CN.json。汉化位于独立本地分支 l10n/zh-CN-standalone，没有向官方推送。

```powershell
git status  # 确保已提交或备份本地更改
git fetch origin --tags
git switch l10n/zh-CN-standalone
git switch -c l10n/zh-CN-standalone-next
git merge <新正式版本标签>
```

解决资源、界面字符串及版本号冲突后，补齐英文和 values-zh-rCN 中的对应条目；浏览器词典在 StreamServer.kt。保留协议、编码、音频、触控、权限及 SDK 配置。更新 versionName 的 CN 后缀，重新执行编译签名脚本和本地测试，再完成设备验收。不要盲目把旧汉化文件整份覆盖到新版。

## 实机验收

- 荣耀手机开始／停止投屏，系统权限提示，后台及锁屏恢复。
- Android 7 车机安装、自动搜索、手动 IP、Wi-Fi 重连。
- YouTube 视频及车机扬声器声音；与现有 APK 对比手机端静音行为。
- 横竖屏切换、旋转、适应／填满／原始比例及反向触控坐标。
- USB 网络共享、浏览器接收端音频、全屏、刷新和旋转。
- Android Auto 的入口与实际投屏；该功能在官方版中属于实验性质。
- 中英文、较大字体、短屏和横屏布局，无文字遮挡。

本机构建与检查结果见 VALIDATION_CN.md；未连接实机，不能宣称上述场景已通过。

本地验证脚本：.\scripts\Test-CN.ps1；截图输出：app\build\cn-screenshots。Windows 中文路径通过命令参数 android.overridePathCheck=true 放行，未修改项目 SDK／Gradle 配置。


构建检查补充：官方源码已有三项 Android Auto lint 错误（InvalidUsesTagAttribute、MissingIntentFilterForMediaSearch、MissingOnPlayFromSearch）。本次使用 app/lint-baseline.xml 仅记录这三项，不修改其运行逻辑；其他新增 lint 错误仍会导致构建失败。完整报告随 audits 交付。

Windows 中文路径下 Gradle 的 Java 参数文件可能导致测试类加载失败。Test-CN.ps1 会在该特定错误时改用 Run-JUnit.py 直接调用同一组 JUnit／Robolectric 测试，不改变依赖版本。
