# 升级至 JDK 21 与 Spring Boot 3 生态

将公开工具库升级为 JDK 21 构建、与 Spring Boot 3.5.x 兼容的依赖组合，并作为新的主版本发布。保留工具方法的既有业务语义；不改服务仓库，不覆盖 `1.2` 标签。`ObjUtils.getMapper()` 因 Dozer 包名迁移将改变返回类型，按主版本破坏性变更处理。

- AC-1：工具库在 JDK 21 下编译、测试、打包，产物为 Java 21 字节码。
- AC-2：直接依赖与 Spring Boot 3.5.16 兼容；移除旧 `servlet-cors` 及未使用依赖，`javax.servlet` 改为 Jakarta API，消费者不被带入 Spring Boot 2 依赖。
- AC-3：`R`/`ResultCode` 状态码与 JSON、Bean 映射的既有行为经回归验证；Dozer 公开类型变更在使用说明中标明。
- AC-4：以新固定标签 `2.0.0` 发布到 GitHub/JitPack，独立 Spring Boot 3.5.16 消费者能解析和编译。
