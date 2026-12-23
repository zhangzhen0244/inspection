# 电力设备巡检与工单管理系统（inspection）

16 周 Java 中高级学习计划的主线项目，基于 Spring Boot 4.2.1 + Java 21，从骨架逐步演进到完整系统。

## 技术栈版本

| 项 | 版本 |
|---|---|
| JDK | 21（Temurin LTS） |
| Spring Boot | 4.2.1 |
| Maven | 3.9.16 |
| 模块化 Starter | `spring-boot-starter-webmvc`、`-validation`、`-actuator`、`-webmvc-test` |

## 启动方式

```bash
mvn spring-boot:run
```

## 验证接口

| 接口 | 期望返回 |
|---|---|
| `GET http://127.0.0.1:8080/actuator/health` | `{"groups":["liveness","readiness"],"status":"UP"}` |
| `GET http://127.0.0.1:8080/api/v1/ping` | `{"stack":"Boot 4.2.1 + Java 21","status":"ok"}` |

PowerShell 验证命令（注意用 `curl.exe` 绕开别名）：

```powershell
curl.exe -s http://127.0.0.1:8080/actuator/health
curl.exe -s http://127.0.0.1:8080/api/v1/ping
```

## 目录结构

```
src/main/java/com/power/inspection/
├── InspectionApplication.java       # 启动类
└── controller/HealthController.java # /api/v1/ping 健康验证接口
src/main/resources/application.properties
src/test/java/com/power/inspection/InspectionApplicationTests.java
```

## 当前进度

- [x] D1：Boot 4.2.1 骨架、actuator 健康端点、ping 接口、Git 首次提交
- [ ] D2～D7：Java 21 新特性、并发、JVM 排障、批量导入工具 v0.1
