# parttime-platform

校园兼职平台，Spring Boot + MyBatis-Plus + MySQL 8。

## 技术栈

- Spring Boot 3.3.5 / Java 17
- MyBatis-Plus 3.5.9
- MySQL 8

## 本地运行

1. 执行 `sql/parttime.sql` 建库
2. 修改 `application.yml` 中的数据库连接信息
3. `mvn spring-boot:run`

## 目录结构

```
src/main/java   业务代码
src/main/resources  配置与映射文件
```

## 协作规范

main 为受保护分支，仅通过 Pull Request 合并；日常开发在 dev，功能开发在 feature/* 分支，提交信息遵循 Conventional Commits。
