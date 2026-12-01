# parttime-platform

校园兼职平台后端，Spring Boot 3.3.5 + Java 17 + MyBatis-Plus 3.5.9 + MySQL 8。

## 技术栈

- Spring Boot 3.3.5 / Java 17
- MyBatis-Plus 3.5.9
- MySQL 8
- Spring Security + JWT（jjwt 0.11.5）

## 本地运行

1. 执行 `sql/parttime.sql` 建库
2. 修改 `application.yml` 中的数据库连接信息
3. `mvn spring-boot:run`

## 主要接口

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| GET | `/api/jobs/{jobId}/views` | 记录并返回岗位浏览量，响应 `{jobId, views}` |

岗位浏览量统计采用 `ConcurrentHashMap + LongAdder` 在内存中计数，避免为一个计数场景引入额外中间件；
对应逻辑由 `ViewCountServiceTest` 的 5 个 JUnit 5 用例覆盖（首次浏览、重复累加、岗位隔离、未访问、空参异常）。

## 目录结构

```
src/main/java       业务代码（controller / service / mapper / entity / dto / vo / utils）
src/main/resources  配置与映射文件
src/test/java       单元测试
```

## 协作规范

- `main` 为受保护分支，仅允许通过 Pull Request 合入
- 日常集成分支为 `dev`，功能开发在 `feature/*` 分支
- 提交信息遵循 Conventional Commits（`feat:` / `fix:` / `test:` / `chore:` / `docs:`）

分支流转：

```
feature/xxx  ──PR──▶  dev  ──PR──▶  main
```
