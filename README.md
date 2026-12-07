# Thunder-Bluff-Toolkit

Java 21 工具库，以 Maven JAR 提供给 Spring Boot 3.5.x 服务使用。当前版本按 Spring Boot 3.5.16 的依赖清单构建。

## Maven 引用

在服务的 `pom.xml` 中添加 JitPack 仓库：

```xml
<repositories>
  <repository>
    <id>jitpack.io</id>
    <url>https://jitpack.io</url>
  </repository>
</repositories>
```

然后添加固定版本依赖：

```xml
<dependency>
  <groupId>com.github.Lelontar391</groupId>
  <artifactId>Thunder-Bluff-Toolkit</artifactId>
  <version>2.0.0</version>
</dependency>
```

首次引用时，JitPack 会从 GitHub 的 `2.0.0` 标签使用 JDK 21 构建 JAR。公开版本无需 GitHub 凭据。若服务使用公司 Maven 镜像，需确保镜像允许访问 JitPack。

## 从 1.2 升级

`2.0.0` 要求服务运行在 JDK 21。`ObjUtils.getMapper()` 的返回类型从 `org.dozer.Mapper` 变为 `com.github.dozermapper.core.Mapper`，直接使用该方法的代码需要修改 import 并重新编译。工具库的 Servlet API 已迁移至 Jakarta，旧 `servlet-cors` 依赖不再传递给服务。

旧版服务仍可使用 `1.2`，其标签不会被移动。
