# JDK 21 与 Spring Boot 3 兼容规格

## AC-1 构建

GIVEN JDK 21 与公共 Maven 仓库，WHEN 执行测试和打包，THEN 构建成功、JAR 的类文件版本为 65；JitPack 也使用 JDK 21。

## AC-2 依赖

GIVEN 仅引入本工具库的 Spring Boot 3.5.16 Maven 消费者，WHEN 解析依赖树，THEN 使用 Spring Framework 6/Jakarta Servlet 6，不引入 `servlet-cors`、`javax.servlet` 或 Spring Boot 2 依赖，Dozer 所需 BeanUtils 解析到 1.11.0；源码实际使用的库有直接依赖，未使用依赖已清除。

## AC-3 行为与契约

GIVEN 旧版工具方法的典型与边界输入，WHEN 在新版本运行，THEN `R`/`ResultCode` 的状态码及成功判断、`JsonUtils` 的序列化与反序列化、`ObjUtils.map` 的常见 Bean 映射结果维持既有语义。`ObjUtils.getMapper()` 的返回类型由 `org.dozer.Mapper` 改为 `com.github.dozermapper.core.Mapper`，调用方需重新编译和适配。

## AC-4 发布

GIVEN AC-1 至 AC-3 验证通过，WHEN 推送新发布提交与 `2.0.0` 标签，THEN JitPack 提供该标签的 POM/JAR；隔离的 Spring Boot 3.5.16 消费者可解析并编译。原 `1.2` 标签不变。
