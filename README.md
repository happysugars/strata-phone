# StrataPhone

一个极简 Android App（WebView 壳），让手机（小米 15 Pro 等）远程连接本机运行的
Strata / dsh 助手网页版。配合 Cloudflare 隧道，电脑和手机相距很远也能用。

## 原理

手机 App → Cloudflare 隧道（https）→ 本机 dsh 网页版（127.0.0.1:64598）

- App 本身只是个 WebView，所有助手功能（工具、记忆、技能）都在网页版里。
- 首次打开 App 时填写服务地址；之后自动记住。右上角菜单可更换地址。
- 登录由网页版自己处理，WebView 会保存登录会话。

## 构建（云端，不占本机资源）

推送到 GitHub 后，GitHub Actions 自动打包：

1. 仓库 → Actions 标签页 → 选 "Build APK" → Run workflow（或 push 到 main 自动触发）。
2. 完成后在 Artifacts 里下载 `StrataPhone-debug-apk`。

注意：这是 debug 签名的 APK，仅供个人使用，不能上架应用商店。

## 安装

1. 把 APK 传到手机（微信文件传输 / 数据线 / 网盘都行）。
2. 手机上打开 APK 安装。小米需要先在「设置 → 隐私保护 → 应用安装管理」或安装弹窗里
   允许「未知来源」。
3. 打开 App，填入隧道地址（形如 `https://xxx.trycloudflare.com`），点「连接」。
4. 在页面里登录 dsh，即可使用完整助手。

## 安全提醒

- 隧道地址 + 登录凭据 = 完整助手（带文件/命令工具）。不要把隧道地址公开。
- 建议用完即关隧道，或给 dsh 网页版加访问密码/令牌。