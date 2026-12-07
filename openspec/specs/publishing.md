# Maven 发布与引用

代码基线：GitHub `master`，来源变更 `publish-public-maven-artifact` 与 `jdk21-spring-boot3`。旧版 `1.2` 标签保持在提交 `f68906b0e8d7fa04a6d098d528a3694f010be4cc`；新版为 `2.0.0` 标签。

工具库以公开 GitHub 仓库的固定版本标签发布，JitPack 按标签构建并提供 Maven JAR/POM。Maven 服务配置 `https://jitpack.io` 仓库后，可引用 `com.github.Lelontar391:Thunder-Bluff-Toolkit:2.0.0`。该公开版本无需 GitHub 凭据。`2.0.0` 要求 JDK 21，按 Spring Boot 3.5.16 依赖清单构建；公开 `ObjUtils.getMapper()` 返回 Dozer 7 的 `com.github.dozermapper.core.Mapper`，调用方需适配。`1.2` 仍供旧服务使用。实际服务的兼容性需按其依赖树单独核对。
