# 设计

## 现状与基线

基线为本地及 GitHub `master` 的 `9195a4a`，已发布的 `1.2` 标签为 `f68906b`。当前 POM 指定 Java 8，Lombok 1.18.20 在本机 JDK 21 编译失败；旧 `servlet-cors` 传递引入 Spring Boot 旧版本。`R`、`ResultCode` 只使用 `javax.servlet.http.HttpServletResponse` 状态码；公开 `StringUtils` 继承 Spring Core 的类；公开 `ObjUtils.getMapper()` 返回旧 Dozer 类型。项目无自动测试。CodeGraph 未建立索引，调用范围以源码和依赖树核对。

## 方案

使用 Spring Boot 3.5.16 BOM 管理 Spring Framework、Jackson、Lombok、SLF4J、BSON、Jakarta Servlet 及其支持的 Commons 版本；工具库保持普通 JAR，不添加 Boot starter 或可执行 JAR 插件。`spring-core`、`jakarta.servlet-api`（provided）、`slf4j-api` 与实际使用的库改为直接声明。移除 `servlet-cors`、未使用的 `commons-fileupload`、`jbcrypt`。升级 Dozer 至 `com.github.dozermapper:dozer-core:7.0.0` 并迁移 `ObjUtils` 公开返回类型。Dozer 7 传递的 BeanUtils 1.9.4 受 CVE-2025-48734 影响；本库的 `dependencyManagement` 单独覆盖不足以约束消费项目，故在发布 POM 中直接依赖修复版 1.11.0，并以隔离消费者依赖树复验。替换从旧传递树获得的 Log4j `Strings` 用法，删除无用 CheckerFramework import。未被 BOM 管理的 Guava、Commons IO/Collections4 与 Dozer 固定经验证的兼容版本。

未被 BOM 管理的版本暂定 Guava `33.8.0-jre`、Commons IO `2.22.0`、Collections4 `4.6.0`、Dozer Core `7.0.0`，以实际编译和回归结果为准。Maven 编译器使用 `release=21`；JitPack 配置 JDK 21。新增能区分旧版与新版行为的回归测试，并用隔离的 Boot 3.5.16 消费者校验依赖树和编译。发布版本定为 `2.0.0`，README 说明 JDK 21 门槛、服务端 Maven 坐标及 Dozer 类型迁移。

## 风险、验证与回退

Java 21 字节码不能由旧 JDK 运行；Dozer 公开类型迁移使旧二进制调用方需要适配。旧版 `1.2` 保持可用，不移动标签；新版本失败时停止推送标签或另发修复版本。重点核对 Dozer 映射结果、BeanUtils 解析版本、Jakarta/Spring 依赖树、Jackson 类型处理、Maven 消费者编译。目标服务目录未指定，本次只验证隔离消费者，不宣称所有实际服务兼容，更不将所有 Boot 3.x 小版本视为已验证。
