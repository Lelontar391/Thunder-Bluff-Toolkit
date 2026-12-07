# 升级任务

## 1. 回归基线

- [x] 1.1 为状态码、JSON 与 Bean 映射添加行为测试，确认旧版基线与迁移后的预期（AC-3）：旧版 JDK 8 基线 3/3，新版 JDK 21 为 3/3。

## 2. 依赖与源码迁移

- [x] 2.1 更新 POM：Java 21、Boot 3.5.16 BOM、实际使用的兼容依赖与测试插件（AC-1、AC-2）；Dozer 的 BeanUtils 直接固定为 1.11.0。
- [x] 2.2 迁移 `javax.servlet`、Dozer API 与受旧传递依赖影响的源码（AC-2、AC-3）
- [x] 2.3 更新 JitPack JDK 21 配置与 README 的 2.0.0 使用、迁移说明（AC-1、AC-4）

## 3. 验证与发布

- [x] 3.1 在 JDK 21 下运行测试、打包并检查类文件版本，记录失败与修复（AC-1、AC-3）：`mvn -B clean test package` 成功，JUnit 3/3，`R` 类 major version 65。
- [x] 3.2 用隔离 Spring Boot 3.5.16 消费者验证依赖树与编译（AC-2、AC-4）：`/tmp/thunder-boot3-consumer` 的 `clean compile dependency:tree` 成功，Spring Core 6.2.19、Dozer 7、BeanUtils 1.11.0，无旧 Spring Boot 2、`javax.servlet` 或 `servlet-cors`。
- [x] 3.3 完成独立审查、死代码扫描、规格对齐与最终差异核对（AC-1 至 AC-4）：复审 Critical/High/Medium 均为 0；受影响源码已删除旧 import，`git diff --check` 通过。
- [ ] 3.4 提交并发布 `2.0.0`，核对 JitPack 产物和原 `1.2` 标签（AC-4）
- [ ] 3.5 同步当前规格，记录发布证据与归档状态（AC-1 至 AC-4）
