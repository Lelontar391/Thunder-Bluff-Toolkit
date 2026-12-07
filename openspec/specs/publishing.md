# Maven 发布与引用

代码基线：GitHub `master`，来源变更 `publish-public-maven-artifact`；首次生效版本为标签 `1.2`（提交 `f68906b0e8d7fa04a6d098d528a3694f010be4cc`）。

工具库以公开 GitHub 仓库的固定版本标签发布，JitPack 按标签构建并提供 Maven JAR/POM。Maven 服务配置 `https://jitpack.io` 仓库后，可引用 `com.github.Lelontar391:Thunder-Bluff-Toolkit:1.2`。该公开版本无需 GitHub 凭据。构建目标为 Java 8；具体服务仍需核对传递依赖兼容性。
