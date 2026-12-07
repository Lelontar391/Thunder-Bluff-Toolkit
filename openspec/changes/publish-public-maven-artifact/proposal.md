# 公开发布工具库

将 Thunder-Bluff-Toolkit 作为公开 GitHub 仓库中的可复用 Maven JAR 发布，使其他服务能按固定版本引用。保留当前 Java 8 编译目标与已有工具类接口；本次不调整业务行为。

- AC-1：公开仓库包含当前 1.2 版本源码与对应版本标签。
- AC-2：JitPack 可根据版本标签构建并提供 JAR/POM，Maven 服务能按固定坐标解析。
- AC-3：仓库提供不含凭据的 Maven 引用说明。
