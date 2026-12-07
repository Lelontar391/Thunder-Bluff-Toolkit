# 发布任务

## 1. 准备

- [x] 1.1 在 POM 声明公共仓库，确保既有 JitPack 依赖可解析（AC-2）
- [x] 1.2 写入 Maven 服务引用说明（AC-3）

## 2. 验证与发布

- [x] 2.1 运行 Maven 构建与必要检查，确认 1.2 版本产物（AC-1、AC-2）：JDK 8、独立公共仓库 settings 执行 `mvn -B -q clean test install` 成功，生成 1.2 JAR 与源码包；仓库无测试目录。
- [x] 2.2 审核发布内容并推送提交与固定标签，核对公开仓库（AC-1）：`master` 与 `1.2` 标签发布时均指向 `f68906b0e8d7fa04a6d098d528a3694f010be4cc`；仓库和标签页公开可访问。
- [x] 2.3 从 JitPack 检查产物并用独立消费者解析（AC-2）：JitPack 状态 `ok`，远端 POM/JAR HTTP 200，JAR 压缩包校验通过；使用全新 Maven 本地仓库执行消费者 `dependency:resolve` 成功。
- [x] 2.4 核对最终改动、说明与规格，记录未验证事项和归档状态（AC-1、AC-2、AC-3）：README 与发布坐标一致，独立复审无阻断项；当前规格已同步至 `openspec/specs/publishing.md`。目标服务目录未提供，其实际传递依赖兼容性未验证；变更待归档。
