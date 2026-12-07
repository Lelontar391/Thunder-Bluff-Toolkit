# 发布与引用规格

## AC-1 发布

GIVEN 本地 1.2 版本构建通过，WHEN 将提交及 `1.2` 标签推送到公开仓库，THEN 标签指向同一已验证提交。

## AC-2 解析

GIVEN 服务已配置 JitPack 仓库，WHEN 声明 `com.github.Lelontar391:Thunder-Bluff-Toolkit:1.2`，THEN Maven 能下载 JAR 与 POM；构建所需的 JitPack 上游依赖也能解析。

## AC-3 说明

GIVEN 服务开发者阅读 README，WHEN 按示例配置仓库和依赖，THEN 无须在项目文件中填写 GitHub 账号或密码。
