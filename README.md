# CastDrive 中文维护副本

## 致谢原作者

首先感谢 **RSR-Projects** 创建并开源 [CastDrive](https://github.com/RSR-Projects/CastDrive)，提供安卓投屏、接收端、浏览器接收及 Windows 客户端等功能。原项目的代码、设计与核心投屏实现归功于原作者和上游贡献者。

本仓库是 **pig8jchai 维护的非官方副本**，用于整理简体中文支持和 Windows 启动兼容处理，不代表原作者或官方发行版。保留上游作者信息和 [MIT 许可证](LICENSE)；[原作者项目说明](README_UPSTREAM.md)保留供参考。

## 开源许可证 / License

- [MIT License — original English text / 英文许可原文](LICENSE)
- [MIT License — 中文参考译文](docs/MIT_LICENSE_ZH_CN.md)

The Chinese translation is provided for reading convenience only; it is not an official legal text. The original English license prevails.

中文译文仅为便于阅读和理解，不是官方法律文件，也不替代英文许可原文；如有差异，以英文原文为准。

## 版本与下载 / Releases & Downloads

- **Recommended official release / 推荐官方正式版** — [CastDrive v2.1.0](https://github.com/pig8jchai/CastDrive/releases/tag/v2.1.0). Android and Windows, English and Simplified Chinese / 安卓与 Windows，英文及简体中文。与上游正式版原包一致。
- **Traditional Chinese / 繁體中文版（EC Beta）** — [CastDrive EC v2.0.0EC-Beta20261214.03](https://github.com/pig8jchai/CastDrive/releases/tag/v2.0.0EC-Beta20261214.03). Android and Windows, English, Simplified Chinese and Traditional Chinese / 安卓與 Windows 均支援英文、簡體中文及繁體中文。**非官方独立测试版（Pre-release），不是 v2.1.0 正式版；安卓簽名可能不同，不保證可以互相覆蓋升級。**

[所有发行 / All releases](https://github.com/pig8jchai/CastDrive/releases) · [原作者的官方发行 / Upstream releases](https://github.com/RSR-Projects/CastDrive/releases)

- **下载**：在对应版本的 **Assets** 中找安卓 APK 或 Windows 完整便携 ZIP。Windows 版请完整解压后再运行 EXE。
- **源码**：点击该版本标题下方的标签查看对应源码，也可以从 **Assets → Source code (zip)** 下载。
- **更新内容与兼容性**：以各版本的发行说明为准，下载前请查看测试范围和安装说明。

## 已知问题 / Known Issues

### Android: Reverse control conflict between EC Beta and v2.1.0 / 安卓双版本共存时反向操控冲突

**English (confirmed on an HONOR phone):**

1. Install CastDrive EC Beta first, then install official CastDrive v2.1.0 without removing EC Beta.
2. In v2.1.0, attempt to enable reverse control through Android Accessibility settings. The feature cannot be enabled while both versions are installed.
3. Uninstall EC Beta, then enable reverse control for v2.1.0 again. Reverse control works normally.

**Workaround:** If you need reverse control in v2.1.0, uninstall EC Beta first (back up any settings you need before uninstalling). The two APKs can coexist, but reverse control in v2.1.0 is affected in this tested configuration. The underlying cause and applicability to other devices or installation orders have not yet been confirmed.

**中文（荣耀手机实测）：**

1. 先安装 CastDrive EC Beta 版，保留该版本，再安装官方 v2.1.0。
2. 在 v2.1.0 中尝试通过安卓系统的无障碍设置开启反向操控，此时无法启用该功能。
3. 卸载 EC Beta 版后，再为 v2.1.0 开启反向操控，功能恢复正常。

**解决办法：** 如需使用 v2.1.0 的反向操控功能，请先卸载 EC Beta 版（卸载前请留存需要的设置）。这两个 APK 可以同时安装，但在上述实测环境中，反向操控功能存在共存冲突，建议只保留一个版本。具体原因以及其他机型、不同安装顺序是否受影响，仍待进一步验证。

## 维护者的使用范围

以下为维护者提供的设备与系统信息，用于说明个人使用范围，**不表示全部功能已经通过兼容性测试**。

| 用途 | 设备 | 系统 |
| --- | --- | --- |
| 安卓手机 | 荣耀 400 Pro | MagicOS 11.0、Android 17 |
| 安卓车机 | 比亚迪元 EV535 原厂车机 | Android 7 |
| Windows 电脑 | 维护者的电脑 | Windows 11 中文专业版 |

本副本主要围绕上述环境维护。其他手机、车机和系统的表现需各自验证；USB 网络共享和 Android Auto 延续上游实验性质。

### 验证范围

**维护者新增实测结果（2026-11-30）**：Windows 11 中文专业版与荣耀 400 Pro（MagicOS 11.0、Android 17）互联互通通过；通过电脑屏幕反向操作手机屏幕通过。结果由维护者实测反馈，仅适用于上述环境，不等同于全部投屏方向和功能已验收。

- Windows：本地重新构建的英文版、中文版便携包已验证能显示主窗口，中文版四个主要页面已检查。
- 安卓：中文资源与格式占位符静态检查通过；已核验发布 APK 签名。此前本地 JUnit 记录为 13 项通过，历史测试结果不代表后续版本的验收结果，当前测试范围见对应发行说明。
- 手机与车机之间的实际视频、音频、反向触控、旋转、USB 共享和 Android Auto 等场景，当前文档不宣称已完成实机验收。

## Windows 启动问题与使用说明

**完整中英文说明（中文在前，英文为已提交原作者的 Issue 正文）**：[Windows EXE 启动问题报告](docs/WINDOWS_STARTUP_ZH_EN.md)。

- [向原作者汇报的 Issue #1](https://github.com/RSR-Projects/CastDrive/issues/1)
- [向原作者提交的源码 PR #2](https://github.com/RSR-Projects/CastDrive/pull/2)
- [前往发行页面下载 Windows 完整便携包](https://github.com/pig8jchai/CastDrive/releases)

**中文摘要**：官方 EXE 在本机出现 WPF DLL 加载异常；本机已有 .NET 桌面运行时，根因尚未完全隔离。重建的自包含目录版已可启动。便携包需完整解压，不能只复制 EXE。

**English summary**: The official EXE failed on the maintainer’s Windows 11 PC with a WPF DLL-loading exception despite an installed .NET desktop runtime. A rebuilt self-contained directory deployment starts successfully. Keep the complete portable directory; copying its EXE alone omits required dependencies. The linked bilingual report reproduces the exact English issue submitted upstream.

官方 v2.0.0 EXE 曾在维护者电脑上无界面退出，Windows 日志显示 WPF 创建窗口时发生 `DllNotFoundException`。本地通过更新构建工具并采用自包含目录发布，已成功打开窗口。

该方案同时改变了运行时版本和打包形式，因此目前不能断言具体缺失哪个 DLL，也不能断言所有 Windows 11 电脑都会遇到同一故障。

目录版可使用以下命令构建（需要 Windows 和 .NET 8 SDK）：

```powershell
dotnet publish desktop-client/CastDrivePC.csproj -c Release -r win-x64 --self-contained true -p:PublishSingleFile=false -p:PublishTrimmed=false -o CastDrive-Windows-x64-Portable
```

运行或移动目录版时，必须保留整个输出文件夹，包括 EXE、DLL、运行时文件和子目录。只复制 EXE 会遗漏依赖。请先检出所需发行版对应的标签，再运行上述命令。

## 后续维护安排

1. 分开整理安卓汉化与 Windows 汉化源码，使用中文提交说明。
2. 记录汉化基线、构建步骤、签名差异与实际验证结果。
3. 保留上游投屏协议和原有功能，按具体问题修复。
4. 与上游同步时保留原作者历史；向上游贡献的语言支持与个人独立包名配置分开处理。

## 维护方式说明

本仓库由 **pig8jchai** 借助 **OpenAI Codex** 辅助维护，Codex 用于代码整理、翻译、构建排查和文档编写。维护方向与发布决定由维护者掌握；AI 辅助不等于所有设备和功能均已验证，实际测试范围以上述记录为准。本项目不隶属于 OpenAI，也不代表 OpenAI 对软件的认证或背书。
