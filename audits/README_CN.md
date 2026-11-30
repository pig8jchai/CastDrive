# 静态检查说明

static-verification.json 检查中英文资源键与格式占位符，逐文件还原资源调用并与官方 v2.0.0 比较，确认显示文案以外的代码未变。枚举的改动单独审阅：仅将标签替换为资源 ID；数值、常量名称和协议值不变。

remaining-literals.json / .txt 是剩余源码字面量清单，并非遗漏翻译清单。其中保留的内容包括协议端点和字段、触控动作、日志标识、测试标签、IP 与 URL、单位（fps／kbps／ms）、USB／HTTP／TCP 及 Waze／Spotify／Android Auto 等名称。浏览器英文原文和中文词典同时保留。系统抛出的底层异常详情仍保留原始技术诊断，界面的错误标题和提示已汉化。

Verify-Browser-Diff.py 去掉本次新增的文案词典和 t() 包装后，将整段浏览器页面与上游比较，确认媒体、网络、触控和旋转逻辑保持一致。

Verify-Browser.cjs 在中英文环境下检查初始文案、比例按钮切换及触控／按键请求。该测试不是实际浏览器媒体播放测试。

Verify-Apk.py 需要先将官方发布 APK 保存为 C:\CastDriveBuild\CastDrive-official-v2.0.0.apk；它核对 APK 元信息、权限及每个 ABI 的原生库。
