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

## 运行测试

```powershell
mvn test -Dtest=OrderPolicyTest   # 只跑 D2 单测
mvn test                          # 跑全部测试
```

查看 record 编译产物（D2 验收）：

```powershell
javap -p target/classes/com/power/inspection/model/Device.class
```

## 目录结构

```
src/main/java/com/power/inspection/
├── InspectionApplication.java          # 启动类
├── controller/HealthController.java    # /api/v1/ping 健康验证接口
├── model/
│   ├── Device.java                     # record：设备不可变数据载体 + 紧凑构造器校验
│   ├── WorkOrder.java                  # record：工单数据载体
│   ├── OrderEvent.java                 # sealed 接口：工单事件类型白名单
│   ├── OrderCreated.java               # record：创建事件
│   ├── OrderAssigned.java              # record：指派事件
│   └── OrderClosed.java                # record：关闭事件
└── service/OrderPolicy.java            # switch 模式匹配：事件分派（穷尽检查，无 default）
src/main/resources/application.properties
src/test/java/com/power/inspection/
├── InspectionApplicationTests.java
└── service/OrderPolicyTest.java        # D2 单测：断言分派结果与构造器校验
```

## 当前进度

- [x] D1：Boot 4.2.1 骨架、actuator 健康端点、ping 接口、Git 首次提交
- [x] D2：Java 21 record / sealed / switch 模式匹配建模与事件分派、单测通过、javap 验证
- [ ] D3～D7：虚拟线程、并发容器、JVM 排障、批量导入工具 v0.1
