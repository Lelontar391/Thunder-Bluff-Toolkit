# 设计

当前基线为本地 `master` 的 `7d19987` 与工作区中待发布的 1.2 版本修改；新建的同名 GitHub 仓库为空。项目是单模块 Maven JAR，POM 已依赖 JitPack 上的 `servlet-cors`，但未声明 JitPack 仓库；旧 `site-maven-plugin` 在 `site-deploy` 阶段写入 `master`。本机 Maven 默认 Nexus 返回 502，因此验证使用独立的公共仓库配置。

采用公开 GitHub 仓库加固定标签，由 JitPack 按标签构建。POM 显式配置 Maven Central 与 JitPack 以解析既有依赖，移除会写入源码分支的旧发布插件及重复依赖声明；README 给出服务端仓库与依赖坐标。Git 推送通过本机已有 SSH 身份，不使用聊天中提供的密码。对外工具类及 Java 8 目标不变。JitPack 默认使用 JDK 8，本地也以 JDK 8 构建；现有 Lombok 在 JDK 21 下编译失败，不扩大范围升级依赖。`servlet-cors` 的传递依赖仍可能影响具体服务，须以服务项目实际依赖树验证。

验证依次为本地 Maven 构建、公开标签核对、JitPack 构建/产物检查，以及独立 Maven 消费者解析。若 JitPack 构建失败，修复原因后发布新标签，不移动已被引用的标签。
