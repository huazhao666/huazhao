# 华照 (huaZhao) - Spring Cloud 微服务项目

## 项目结构

```
huaZhao/
├── pom.xml                         # 父POM - 依赖管理
├── huaZhao-common/                 # 公共模块
│   └── src/main/java/com/huaZhao/common/
│       ├── enums/ResultCode.java           # 统一返回码枚举
│       ├── result/R.java                    # 统一返回结果
│       ├── result/PageResult.java           # 分页结果
│       ├── exception/BusinessException.java # 业务异常
│       ├── exception/GlobalExceptionHandler.java # 全局异常处理器
│       ├── entity/BaseEntity.java           # 实体基类（自动填充）
│       ├── config/MetaObjectHandlerConfig.java # MyBatis-Plus自动填充
│       ├── interceptor/TraceIdInterceptor.java  # TraceId拦截器
│       ├── interceptor/LogInterceptor.java      # 日志拦截器
│       ├── interceptor/AuthInterceptor.java     # 鉴权拦截器
│       └── utils/
│           ├── TraceIdUtil.java             # TraceId工具类
│           └── RedisDistributedLock.java    # 分布式锁工具类
├── huaZhao-api/                    # API接口定义模块
│   └── src/main/java/com/huaZhao/api/
│       ├── dto/UserDTO.java                 # 数据传输对象
│       ├── request/UserCreateRequest.java   # 创建请求
│       ├── request/UserUpdateRequest.java   # 更新请求
│       ├── request/UserPageRequest.java     # 分页查询请求
│       └── service/UserRpcService.java      # Dubbo RPC接口
├── huaZhao-service/                # 业务服务模块（DDD分层）
│   └── src/main/java/com/huaZhao/service/
│       ├── domain/                         # 领域层
│       │   ├── entity/User.java            # 用户实体
│       │   ├── repository/UserRepository.java  # 仓储接口
│       │   └── service/UserDomainService.java  # 领域服务
│       ├── infrastructure/                 # 基础设施层
│       │   ├── mapper/UserMapper.java      # MyBatis Mapper
│       │   ├── repository/UserRepositoryImpl.java # 仓储实现
│       │   └── config/
│       │       ├── MybatisPlusConfig.java  # MyBatis-Plus配置
│       │       ├── RedisConfig.java        # Redis配置
│       │       ├── RedissonConfig.java     # Redisson分布式锁配置
│       │       ├── KafkaConfig.java        # Kafka配置
│       │       └── DubboConfig.java        # Dubbo配置
│       ├── application/                    # 应用层
│       │   ├── service/UserApplicationService.java  # 用户应用服务
│       │   ├── service/OrderService.java   # 订单服务（分布式锁示例）
│       │   └── event/UserEventPublisher.java         # 事件发布器
│       ├── interfaces/                     # 接口层
│       │   ├── rest/UserController.java    # REST控制器
│       │   └── rpc/UserRpcServiceImpl.java # Dubbo服务实现
│       └── mq/                             # 消息队列
│           ├── consumer/UserConsumer.java  # Kafka消费者
│           └── producer/UserProducer.java  # Kafka生产者
├── huaZhao-provider/                # 启动引导模块
│   └── src/main/java/com/huaZhao/provider/
│       ├── HuaZhaoApplication.java         # 启动类
│       └── config/WebMvcConfig.java        # WebMvc配置
│   └── src/main/resources/
│       ├── application.yml                 # 主配置
│       ├── application-dev.yml             # 开发环境
│       ├── application-pro.yml             # 生产环境
│       ├── bootstrap.yml                   # 引导配置
│       └── logback-spring.xml              # 日志配置（含traceId）
└── sql/
    └── init.sql                            # 数据库初始化脚本
```

## 技术栈

| 组件 | 版本 | 说明 |
|------|------|------|
| Spring Boot | 2.7.18 | 核心框架 |
| Spring Cloud | 2021.0.9 | 微服务治理 |
| Spring Cloud Alibaba | 2021.0.6.1 | 阿里云服务集成 |
| MyBatis-Plus | 3.5.5 | ORM（含分页、自动填充） |
| Druid | 1.2.21 | 数据库连接池 |
| Redis + Redisson | 3.24.3 | 分布式缓存 + 分布式锁 |
| Kafka | 2.9.13 | 消息队列 |
| Apache Dubbo | 3.2.12 | RPC框架 |
| Apollo | 2.2.0 | 配置中心 |
| Knife4j | 4.3.0 | API文档 |
| Fastjson2 | 2.0.43 | JSON序列化 |
| Hutool | 5.8.25 | 工具库 |

## 快速开始

### 1. 环境要求

- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- Redis 6.0+
- Nacos 2.x
- Apollo 2.x
- Kafka 3.x

### 2. 环境变量配置

所有敏感信息通过环境变量注入，开发环境可使用默认值：

```bash
# 数据库
export MYSQL_URL=jdbc:mysql://127.0.0.1:3306/huazhao?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
export MYSQL_USERNAME=root
export MYSQL_PASSWORD=your_password

# Redis
export REDIS_HOST=127.0.0.1
export REDIS_PORT=6379
export REDIS_PASSWORD=

# Kafka
export KAFKA_SERVERS=127.0.0.1:9092

# Nacos
export DUBBO_REGISTRY_ADDRESS=nacos://127.0.0.1:8848

# Apollo
export APOLLO_META=http://127.0.0.1:8080

# 服务端口
export SERVER_PORT=8080

# 激活环境
export SPRING_PROFILES_ACTIVE=dev
```

### 3. 初始化数据库

```bash
mysql -u root -p < sql/init.sql
```

### 4. 启动服务

```bash
# 编译项目
mvn clean package -DskipTests

# 启动
java -jar huaZhao-provider/target/huaZhao-provider-1.0.0-SNAPSHOT.jar
```

或者直接使用 Maven：
```bash
mvn spring-boot:run -pl huaZhao-provider
```

### 5. 访问 API 文档

启动后访问 Knife4j 文档：
```
http://localhost:8080/doc.html
```

### 6. CRUD 接口测试

```bash
# 创建用户
curl -X POST http://localhost:8080/api/user \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer test-token" \
  -d '{"username":"testuser","password":"123456","email":"test@example.com","phone":"13800138000"}'

# 分页查询
curl "http://localhost:8080/api/user/page?current=1&size=10" \
  -H "Authorization: Bearer test-token"

# 根据ID查询
curl http://localhost:8080/api/user/1 \
  -H "Authorization: Bearer test-token"

# 更新用户
curl -X PUT http://localhost:8080/api/user \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer test-token" \
  -d '{"id":1,"email":"updated@example.com","status":1}'

# 删除用户
curl -X DELETE http://localhost:8080/api/user/1 \
  -H "Authorization: Bearer test-token"
```

## 核心特性

### 1. 统一返回格式
所有接口返回统一格式 `R<T>`，包含 code、message、data、traceId、timestamp。

### 2. 全局异常处理
`GlobalExceptionHandler` 统一处理业务异常、参数校验异常、未知异常。

### 3. DDD 分层架构
- **domain** - 领域层：实体、仓储接口、领域服务
- **infrastructure** - 基础设施层：持久化实现、配置
- **application** - 应用层：用例编排、事务管理、事件发布
- **interfaces** - 接口层：REST API、RPC 实现

### 4. 分布式锁
`RedisDistributedLock` 封装了 Redisson 分布式锁，使用示例见 `OrderService`。

### 5. 日志链路追踪
每个请求自动生成 `traceId`，通过 Logback 的 `%X{traceId}` 输出到日志中。

### 6. 环境隔离
`application-{profile}.yml` 支持 dev/pro 多环境配置。