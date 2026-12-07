# Thunder-Bluff-Toolkit

Java 8 工具库，以 Maven JAR 提供给其他服务使用。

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
  <version>1.2</version>
</dependency>
```

首次引用时，JitPack 会从 GitHub 的 `1.2` 标签构建 JAR。公开版本无需 GitHub 凭据。若服务使用公司 Maven 镜像，需确保镜像允许访问 JitPack。
