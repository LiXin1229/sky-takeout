# 苍穹外卖后端开发流程

## 从零开始搭建项目

### 创建空项目

![](./resources/img1.png)

### 同样方法创建三个子模块

![](./resources/img2.png)

### 配置 pom 文件

#### 父工程（sky-takeout）

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <!-- 指定该工程的父工程 (使用 springboot 3) -->
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.5.7</version>
        <!-- relativePath: 指定父 POM 文件的相对路径 (这里自闭合: 直接去本地 / 远程仓库找父 POM) -->
        <relativePath />
    </parent>

    <groupId>com.sky</groupId>
    <artifactId>sky-takeout</artifactId>
    <version>1.0-SNAPSHOT</version>
    <packaging>pom</packaging>

    <!-- modules: 实现多模块项目的统一构建、依赖管理和生命周期管控 -->
    <modules>
        <module>sky-server</module>
        <module>sky-pojo</module>
        <module>sky-common</module>
    </modules>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>

        <!-- 依赖版本 -->
        <mybatis.spring>3.0.5</mybatis.spring>
        <lombok>1.18.28</lombok>
        <druid>1.2.22</druid>
    </properties>

    <!-- 统一管控依赖版本 -->
    <dependencyManagement>
        <dependencies>
            <dependency>
                <groupId>org.mybatis.spring.boot</groupId>
                <artifactId>mybatis-spring-boot-starter</artifactId>
                <version>${mybatis.spring}</version>
            </dependency>

            <dependency>
                <groupId>org.projectlombok</groupId>
                <artifactId>lombok</artifactId>
                <version>${lombok}</version>
            </dependency>

            <dependency>
                <groupId>com.alibaba</groupId>
                <artifactId>druid-spring-boot-starter</artifactId>
                <version>${druid}</version>
            </dependency>
        </dependencies>
    </dependencyManagement>
</project>
```

#### 子模块（sky-server）

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>com.sky</groupId>
        <artifactId>sky-takeout</artifactId>
        <version>1.0-SNAPSHOT</version>
        <relativePath>../pom.xml</relativePath>
    </parent>

    <artifactId>sky-server</artifactId>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>com.sky</groupId>
            <artifactId>sky-common</artifactId>
            <version>1.0-SNAPSHOT</version>
        </dependency>

        <dependency>
            <groupId>com.sky</groupId>
            <artifactId>sky-pojo</artifactId>
            <version>1.0-SNAPSHOT</version>
        </dependency>

        <!-- springboot -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter</artifactId>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>

        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
            <scope>compile</scope>
        </dependency>

        <!-- mybatis -->
        <dependency>
            <groupId>org.mybatis.spring.boot</groupId>
            <artifactId>mybatis-spring-boot-starter</artifactId>
        </dependency>

        <!-- mysql -->
        <dependency>
            <groupId>com.mysql</groupId>
            <artifactId>mysql-connector-j</artifactId>
            <scope>runtime</scope>
        </dependency>

        <!-- lombok -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>

        <!-- druid -->
        <dependency>
            <groupId>com.alibaba</groupId>
            <artifactId>druid-spring-boot-starter</artifactId>
        </dependency>
    </dependencies>
</project>
```

#### 子模块（sky-pojo）

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>com.sky</groupId>
        <artifactId>sky-takeout</artifactId>
        <version>1.0-SNAPSHOT</version>
        <relativePath>../pom.xml</relativePath>
    </parent>

    <artifactId>sky-pojo</artifactId>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>
    <dependencies>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <scope>provided</scope>
        </dependency>
    </dependencies>

</project>
```



### 各模块作用说明

| **序号** | **名称**    | **说明**                                                     |
| -------- | ----------- | ------------------------------------------------------------ |
| 1        | sky-takeout | maven父工程，统一管理依赖版本，聚合其他子模块                |
| 2        | sky-common  | 子模块，存放公共类，例如：工具类、常量类、异常类等           |
| 3        | sky-pojo    | 子模块，存放实体类、VO、DTO等                                |
| 4        | sky-server  | 子模块，后端服务，存放配置文件、Controller、Service、Mapper等 |

对项目整体结构了解后，接下来我们详细分析上述的每个子模块：



#### sky-common

模块中存放的是一些公共类，可以供其他模块使用

<img src="D:\Projects\sky-takeout-project\资料\讲义\day01\assets\image-20221107093606590.png" alt="image-20221107093606590" style="zoom: 50%;" />

  分析sky-common模块的每个包的作用：

| 名称        | 说明                           |
| ----------- | ------------------------------ |
| constant    | 存放相关常量类                 |
| context     | 存放上下文类                   |
| enumeration | 项目的枚举类存储               |
| exception   | 存放自定义异常类               |
| json        | 处理json转换的类               |
| properties  | 存放SpringBoot相关的配置属性类 |
| result      | 返回结果类的封装               |
| utils       | 常用工具类                     |



#### sky-pojo  

模块中存放的是一些 entity、DTO、VO

<img src="D:\Projects\sky-takeout-project\资料\讲义\day01\assets\image-20221107094611987.png" alt="image-20221107094611987" style="zoom: 50%;" />

分析sky-pojo模块的每个包的作用：

| **名称** | **说明**                                     |
| -------- | -------------------------------------------- |
| Entity   | 实体，通常和数据库中的表对应                 |
| DTO      | 数据传输对象，通常用于程序中各层之间传递数据 |
| VO       | 视图对象，为前端展示数据提供的对象           |
| POJO     | 普通Java对象，只有属性和对应的getter和setter |



#### sky-server

 模块中存放的是 配置文件、配置类、拦截器、controller、service、mapper、启动类等

<img src="D:\Projects\sky-takeout-project\资料\讲义\day01\assets\image-20221107094852361.png" alt="image-20221107094852361" style="zoom:50%;" />

分析sky-server模块的每个包的作用：

| 名称           | 说明             |
| -------------- | ---------------- |
| config         | 存放配置类       |
| controller     | 存放controller类 |
| interceptor    | 存放拦截器类     |
| mapper         | 存放mapper接口   |
| service        | 存放service类    |
| SkyApplication | 启动类           |



### springboot 配置

#### SkyApplication 启动类

```java
@Slf4j
@SpringBootApplication
public class SkyApplication {
	public static void main(String[] args) {
		SpringApplication.run(SkyApplication.class, args);
		log.info("server started");
	}
}
```

#### application.yml 配置

```java
server:
  port: 8080

# springboot配置
spring:
  profiles:
    # 指定 application-dev 文件中的属性作为配置来源
    active: dev
  datasource:
    driver-class-name: ${sky.datasource.driver-class-name}
    url: jdbc:mysql://${sky.datasource.host}:${sky.datasource.port}/${sky.datasource.database}?serverTimezone=Asia/Shanghai&useUnicode=true&characterEncoding=utf-8&zeroDateTimeBehavior=convertToNull&useSSL=false&allowPublicKeyRetrieval=true
    username: ${sky.datasource.username}
    password: ${sky.datasource.password}

# mybatis配置
mybatis:
  configuration:
    #开启驼峰命名
    map-underscore-to-camel-case: true

logging:
  level:
    com:
      sky:
        mapper: debug
        service: info
        controller: info
```

#### application-dev.yml

```java
sky:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    host: localhost
    port: 3306
    database: sky_takeout
    username: ****
    password: ******
```



## JWT 鉴权

### 引入依赖

```xml
<!-- JWT -->
<jjwt>0.11.5</jjwt>

<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>${jjwt}</version>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>${jjwt}</version>
    <scope>runtime</scope>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-jackson</artifactId>
    <version>${jjwt}</version>
    <scope>runtime</scope>
</dependency>
```

### JwtProperties

专门用于**绑定 JWT 相关配置项**的配置属性类，核心作用是将 `application.yml/application.properties` 中以 `sky.jwt` 为前缀的配置参数，映射为 Java 类的属性，实现「配置集中管理 + 代码解耦 + 类型安全」

```java
// JwtProperties
@Data
@Component
@ConfigurationProperties(prefix = "sky.jwt")
public class JwtProperties {
	// 管理端员工生成jwt令牌相关配置
	private String adminSecretKey;
	private long adminTtl;
	private String adminTokenName;

	// 用户端微信用户生成jwt令牌相关配置
	private String userSecretKey;
	private long userTtl;
	private String userTokenName;
}

// application.yml
sky:
  jwt:
    # 设置jwt签名加密时使用的秘钥
    admin-secret-key: isomer
    # 设置jwt过期时间
    admin-ttl: 7200000
    # 设置前端传递过来的令牌名称
    admin-token-name: token
```

### JwtUtil

```java
@Component
public class JwtUtil {
    @Autowired
	private final JwtProperties jwtProperties;

	// 创建 token
	public String createToken(Map<String, Object> claims) {
		return Jwts.builder()
				.addClaims(claims)
				.setExpiration(new Date(System.currentTimeMillis() + jwtProperties.getAdminTtl()))
				.signWith(getSignInKey(), SignatureAlgorithm.HS256) // ✅ 使用 SecretKey
				.compact();
	}

	// 解析 token 并获取 claims
	public Claims parseTokenBody(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(getSignInKey()) // ✅ 新版用 parserBuilder + setSigningKey(SecretKey)
				.build()
				.parseClaimsJws(token)
				.getBody();
	}

	// 将字符串密钥转换为 SecretKey（HS256 要求至少 256 位 = 32 字节）
	private SecretKey getSignInKey() {
		String secret = jwtProperties.getAdminSecretKey();

		// ...
		byte[] keyBytes = secret.getBytes(); // 或指定编码：secret.getBytes(StandardCharsets.UTF_8)
		return Keys.hmacShaKeyFor(keyBytes);
	}
}
```



### 配置拦截器

#### AdminTokenInterceptor

```java
@Component
public class AdminTokenInterceptor implements HandlerInterceptor {
	private final ObjectMapper objectMapper; // Jackson 库中的一个核心类，用于在 Java 对象 和 JSON 字符串 之间进行相互转换
	private final JwtProperties jwtProperties;
	private final JwtUtil jwtUtil;

	public AdminTokenInterceptor(JwtProperties jwtProperties, JwtUtil jwtUtil, ObjectMapper objectMapper) {...}

	// 校验 token
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		// 判断当前拦截到的是Controller的方法还是其他资源
		if (!(handler instanceof HandlerMethod)) {
			// 当前拦截到的不是动态方法，直接放行
			return true;
		}

		// 从请求头中获取令牌
		String token = request.getHeader(jwtProperties.getAdminTokenName());

		if (token == null || token.isEmpty()) {
			log.info("无token");
			writeUnauthorizedResponse(response, "token 不存在");
			return false;
		}

		// 解析 token
		try {
			Claims tokenBody = jwtUtil.parseTokenBody(token);
			// 获取 empId
			Long empId = Long.valueOf(tokenBody.get(JwtClaimsConstant.EMP_ID).toString());

			log.info("当前员工id: {}", empId);
		} catch (Exception e) {
			log.info("token不合法");
			writeUnauthorizedResponse(response, "token 不合法");
			return false;
		}

		return true;
	}

	// 手动设置响应体
	private void writeUnauthorizedResponse(HttpServletResponse response, String message) throws IOException {
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401
		response.setContentType("application/json;charset=UTF-8");

		Result<Object> result = Result.error(message);

		// 使用 Jackson 序列化为 JSON
		String json = objectMapper.writeValueAsString(result);
		response.getWriter().write(json);
		response.getWriter().flush();
	}
}
```

#### 注册拦截器

```java
// config/WebConfig
@Configuration
public class WebConfig implements WebMvcConfigurer {
	private final AdminTokenInterceptor adminTokenInterceptor;

	public WebConfig(AdminTokenInterceptor adminTokenInterceptor) {
		this.adminTokenInterceptor = adminTokenInterceptor;
	}

	// 注册拦截器
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry
				.addInterceptor(adminTokenInterceptor)
				.addPathPatterns("/**") // 拦截所有请求
				.excludePathPatterns(
						"/doc.html",                 // Knife4j 主页
						"/webjars/**",               // Swagger UI 静态资源
						"/v3/api-docs/**",           // OpenAPI JSON 文档
						"/admin/employee/login"      // 员工登录接口
				);
	}
}
```



## 配置 LogBack

仅需在 resources 目录下创建 logback.xml

### logback.xml

```xml
<?xml version="1.0" encoding="UTF-8"?>
<configuration>
    <!-- 控制台输出 -->
    <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <encoder>
            <!-- %-5level: 输出日志级别的5个字符  %logger{36}: 日志所在的全限定类名（长度超 36会缩写）  %msg%n: 输出msg并换行 -->
            <pattern>%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n</pattern>
        </encoder>
    </appender>

    <!-- 系统文件输出 -->
    <appender name="FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <rollingPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy">
            <fileNamePattern>D:/Projects/sky-takeout-project/backend/sky-takeout/logs/sky-takeout-%d{yyyy-MM-dd}-%i.log</fileNamePattern>
            <maxHistory>30</maxHistory>
            <maxFileSize>10MB</maxFileSize>
        </rollingPolicy>
        <encoder class="ch.qos.logback.classic.encoder.PatternLayoutEncoder">
            <pattern>%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n</pattern>
        </encoder>
    </appender>

    <!-- 异步日志输出器 -->
    <appender name="ASYNC" class="ch.qos.logback.classic.AsyncAppender">
        <appender-ref ref="FILE" />
        <queueSize>1024</queueSize>
        <discardingThreshold>0</discardingThreshold>
        <includeCallerData>false</includeCallerData>
    </appender>

    <!-- 日志输出级别 -->
    <root level="INFO">
        <appender-ref ref="CONSOLE" />
        <appender-ref ref="ASYNC" />
    </root>
</configuration>
```



## knife4j

### 引入依赖

**springboot3.5** 应该使用 **knife4f@4.5.0** 以上版本

```xml
<knife>4.5.0</knife>

<!-- knife -->
<dependency>
    <groupId>com.github.xiaoymin</groupId>
    <artifactId>knife4j-openapi3-jakarta-spring-boot-starter</artifactId>
    <version>${knife}</version>
</dependency>
```

#### application.yml 配置

```xml
# springdoc-openapi基础配置
springdoc:
  swagger-ui:
    path: /swagger-ui.html
    # 控制 Swagger UI 中 标签（Controller 分组）和接口（API 方法）的排序方式
    tags-sorter: alpha
    operations-sorter: alpha
  api-docs:
    path: /v3/api-docs
  group-configs:
    - group: 'default'
      paths-to-match: '/**'
      packages-to-scan: com.sky.controller  # 替换为你的 Controller 包路径

# Knife配置
knife4j:
  enable: ${knife4j.enable:false}  # 开发模式启用knife4j
  production: ${knife4j.production:true}  # 生产模式：隐藏调试功能
  setting:
    language: zh_cn

# application-dev.yml
knife4j:
  enable: true
  production: false  # 关闭生产模式，显示完整功能
```

### 定义 API 文档的全局信息

```java
// config/OpenApiConfig
@Slf4j
@Configuration
public class OpenApiConfig implements WebMvcConfigurer {
	// 配置 OpenAPI 文档基本信息
	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI()
				// 文档标题、版本、描述
				.info(new Info()
						.title("sky-takeout 接口文档")
						.version("1.0.0")
						.description("Spring Boot 3 + Knife4j 接口文档")
						// 联系人信息
						.contact(new Contact().name("开发者").email("dev@example.com").url("https://example.com"))
						// 许可证（可选）
						.license(new License().name("MIT 许可证").url("https://opensource.org/licenses/MIT")));
	}

	// 设置静态资源映射，否则无法访问 localhost:8080/doc.html
    @Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		log.info("设置静态资源映射");
		registry.addResourceHandler("/doc.html").addResourceLocations("classpath:/META-INF/resources/");
		registry.addResourceHandler("/webjars/**").addResourceLocations("classpath:/META-INF/resources/webjars/");
	}
}
```

### 忽略全局异常处理器

一定要在 **GlobalExceptionHandler类** 上添加 **@Hidden**

```java
@Hidden // OpenAPI 3（Swagger 3）规范中提供的一个注解: 告诉 Knife4j 完全忽略这个类、方法或字段，不将其包含在 API 文档中
@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler
	public Result<String> exceptionHandler(BaseException exception) {
		// ...
	}
}
```



### 解决 token 拦截器问题的额外配置

**SecurityScheme**

`SecurityScheme` 是 **OpenAPI 规范（Swagger）** 中用于定义 API 安全认证方式的核心对象。在 Spring Boot 项目中（尤其是使用 **Springdoc OpenAPI** 或 **Knife4j** 时），我们通过 `SecurityScheme` 告诉 Swagger UI / Knife4j：

> “用户调用接口前，需要提供什么类型的凭证？放在 Header、Query 还是 Cookie 里？”

```java
// OpenApiConfig
@Bean
public OpenAPI customOpenAPI() {
    SecurityScheme tokenScheme = new SecurityScheme()
            .name("token")                  // Header 名称，必须与你代码中一致
            .type(SecurityScheme.Type.APIKEY)
            .in(SecurityScheme.In.HEADER)
            .description("管理员登录后返回的 token");

    return new OpenAPI()
            // ...
            .components(new Components().addSecuritySchemes("token", tokenScheme));
}

// 实现全局、集中式地修改 Swagger/OpenAPI 文档结构
@Bean
public GlobalOpenApiCustomizer globalOpenApiCustomizer() {
    return openApi -> {
        // 遍历所有接口路径
        if (openApi.getPaths() != null) {
            openApi.getPaths().forEach((path, pathItem) -> {
                // 为所有测试请求添加自定义字段 (login 接口添加也无所谓, 因为拦截器已排除 login)
                pathItem.readOperations().forEach(operation -> {
                    operation.addSecurityItem(new SecurityRequirement().addList("token"));
                });
            });
        }
    };
}
```

如果不使用 **GlobalOpenApiCustomizer**，也可以在需要添加 token 的类或者方法上添加 **@SecurityRequirement(name = "token")**

```java
@SecurityRequirement(name = "token")
@Tag(name = "EmployeeController", description = "员工相关接口") // 指定 knife4j 的接口类名称
public class EmployeeController {
	// ...
}
```



### OpenAPI 3.0 核心注解说明

| 注解名称     | 全类路径                                     | 作用层级                      | 核心作用                                                     |
| ------------ | -------------------------------------------- | ----------------------------- | ------------------------------------------------------------ |
| `@Tag`       | `io.swagger.v3.oas.annotations.tags.Tag`     | 类级别（Controller）          | 对接口进行**分组归类**，替代 Swagger 2.x 的 `@Api`，用于描述 Controller 模块的功能 |
| `@Operation` | `io.swagger.v3.oas.annotations.Operation`    | 方法级别（接口）              | 描述单个接口的**功能、说明**，替代 Swagger 2.x 的 `@ApiOperation` |
| `@Schema`    | `io.swagger.v3.oas.annotations.media.Schema` | 字段 / 类级别（DTO/VO/ 参数） | 描述**数据模型字段 / 类**的含义、约束，替代 Swagger 2.x 的 `@ApiModel`/`@ApiModelProperty` |

```java
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
@Tag(name = "EmployeeController", description = "员工相关接口") // 指定 knife4j 的接口类名称
public class EmployeeController {
	// ...

	@PostMapping("/login")
	@Operation(summary = "登录", description = "员工登录") // 指定 knife4j 的接口方法名称
	public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
		Employee employee = employeeService.login(employeeLoginDTO);
		// ...
		return Result.success(employeeLoginVO);
	}
}

import io.swagger.v3.oas.annotations.media.Schema;
@Data
@Schema(description = "员工登录时传递的数据模型")
public class EmployeeLoginDTO implements Serializable {
    @Schema(description = "用户名", example = "admin")
    private String username;

    @Schema(description = "密码", example = "123456")
    private String password;
}
```



## 新增员工

### 准备工作

```java
@Data
@Schema(description = "新增员工传递的数据模型")
public class EmployeeDTO implements Serializable {
	@Schema(description = "员工ID") // 非必须
	private Long id;

	@Schema(description = "用户名", example = "zhangsan", requiredMode = Schema.RequiredMode.REQUIRED) // 必须
	private String username;

	@Schema(description = "姓名", example = "张三", requiredMode = Schema.RequiredMode.REQUIRED)
	private String name;

	@Schema(description = "手机号", example = "13288888888", requiredMode = Schema.RequiredMode.REQUIRED)
	private String phone;

	@Schema(description = "性别", example = "男", requiredMode = Schema.RequiredMode.REQUIRED)
	private String sex;

	@Schema(description = "身份证", example = "360728200512290000", requiredMode = Schema.RequiredMode.REQUIRED)
	private String idNumber;
}
```

```java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "员工实体类")
public class Employee implements Serializable {
    @Schema(description = "员工ID", example = "1")
    private Long id;

    @Schema(description = "用户名", example = "zhangsan")
    private String username;

    @Schema(description = "姓名", example = "张三")
    private String name;

    @Schema(description = "密码", example = "123456")
    private String password;

    @Schema(description = "手机号", example = "13288888888")
    private String phone;

    @Schema(description = "性别", example = "男")
    private String sex;

    @Schema(description = "身份证号", example = "360728200512290000")
    private String idNumber;

    @Schema(description = "状态（0：禁用，1：启用）", example = "1")
    private Integer status;

    @Schema(description = "创建时间", example = "2025-12-03 10:00:00")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", example = "2025-12-03 11:00:00")
    private LocalDateTime updateTime;

    @Schema(description = "创建人ID", example = "1001")
    private Long createUser;

    @Schema(description = "更新人ID", example = "1001")
    private Long updateUser;
}
```



### EmployeeServiceImpl

```java
public void addEmployee(EmployeeDTO employeeDTO) {
    Employee employee = new Employee();

    BeanUtils.copyProperties(employeeDTO, employee);

    // 设置 employee 的其他属性
    employee.setPassword(PwdUtils.encode(PasswordConstant.DEFAULT_PASSWORD));
    employee.setStatus(StatusConstant.ENABLE);
    employee.setCreateTime(LocalDateTime.now());
    employee.setUpdateTime(LocalDateTime.now());
    Long userId = UserContext.getUserId();
    employee.setCreateUser(userId);
    employee.setUpdateUser(userId);

    // 处理用户名重复 （先捕获数据库抛的 DuplicateKeyException 异常）
    try {
        employeeMapper.addEmployee(employee);
    } catch (DuplicateKeyException e) {
        throw new DuplicateException(MessageConstant.USERNAME_DUPLICATE);
    }
}
```

### 自定义 DuplicateException

```java
public class DuplicateException extends BaseException {
	public DuplicateException(String message) {
		super(message);
	}
}
```

### 全局异常处理器中捕获 DuplicateException

```java
@Slf4j
@Hidden
@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler
	public Result<Void> exceptionHandler(BaseException exception) {
		// ...
	}

	// 处理 DuplicateException (继承 BaseException)
	@ExceptionHandler(DuplicateException.class)
	public Result<Void> duplicateExceptionHandler(DuplicateException exception) {
		log.error("捕获 DuplicateException: {}", exception.getMessage());
		return Result.error(exception.getMessage());
	}
}
```



## 分页查询员工

### 引入依赖

```xml
<pagehelper>2.1.1</pagehelper>

<!-- PageHelper -->
<dependency>
    <groupId>com.github.pagehelper</groupId>
    <artifactId>pagehelper-spring-boot-starter</artifactId>
    <version>${pagehelper}</version>
</dependency>
```

### EmployeeController

```java
@GetMapping("/page")
@Operation(summary = "分页查询员工列表")  // @ParameterObject: Springdoc 提供的注解，专门用于告诉 Swagger 这个 POJO 的字段应展开为 query parameters
public Result<PageQueryVO<Employee>> getEmployees(@ParameterObject EmployeePageDTO employeePageDTO) {
    log.info("分页查询员工列表，参数：{}", employeePageDTO);
    PageQueryVO<Employee> pageQueryVO = employeeService.getEmployees(employeePageDTO);

    return Result.success(pageQueryVO);
}
```

### EmployeeServiceImpl

```java
@Override
public PageQueryVO<Employee> getEmployees(EmployeePageDTO employeePageDTO) {
    PageHelper.startPage(employeePageDTO.getPage(), employeePageDTO.getPageSize());
    List<Employee> employees = employeeMapper.getEmployees(employeePageDTO); // 普通查询方法

    PageInfo<Employee> pageInfo = new PageInfo<>(employees);
    PageQueryVO<Employee> pageQueryVO = new PageQueryVO<>(pageInfo.getTotal(), pageInfo.getList());

    log.info("pageQueryVO: {}", pageQueryVO);
    return pageQueryVO;
}
```



### 全局处理类型转换异常

```java
// 处理参数校验失败（包括类型转换错误）
@ExceptionHandler(MethodArgumentNotValidException.class)
public Result<Void> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
    // 获取所有字段错误
    List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();

    // 拼接错误信息（取第一个或全部）
    String errorMsg = fieldErrors.stream()
            .map(FieldError::getDefaultMessage)
            .findFirst()
            .orElse("请求参数类型错误");

    log.error("参数校验失败: {}", errorMsg);
    return Result.error(MessageConstant.ARGUMENT_NOT_VALID_ERROR);
}
```



## 使用 AOP 自动填充公共字段

### BaseEntity

将公共字段提取为 **BaseEntity**

```java
// BaseEntity
@Data
public abstract class BaseEntity {
	// 创建时间
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private LocalDateTime createTime;

	// 更新时间
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private LocalDateTime updateTime;

	// 创建人ID
	private Long createUser;

	// 更新人ID
	private Long updateUser;
}

// Employee
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false) // 明确不调用父类 equals/hashCode
@Schema(description = "员工实体类")
public class Employee extends BaseEntity implements Serializable {
    @Schema(description = "员工ID", example = "1")
    private Long id;

    @Schema(description = "用户名", example = "zhangsan")
    private String username;

    @Schema(description = "姓名", example = "张三")
    private String name;

    @Schema(description = "密码", example = "123456")
    private String password;

    @Schema(description = "手机号", example = "13288888888")
    private String phone;

    @Schema(description = "性别", example = "男")
    private String sex;

    @Schema(description = "身份证号", example = "360728200512290000")
    private String idNumber;

    @Schema(description = "状态（0：禁用，1：启用）", example = "1")
    private Integer status;
}
```

### @AutoFill

定义自动填充注解

```java
/**
 * 自动填充公共字段注解
 * <p>
 * 用于标记 Mapper 接口中的方法，表示该方法需要自动填充公共字段（如 update_time、create_user 等）
 * </p>
 */
@Target(ElementType.METHOD) // 只能用在方法上
@Retention(RetentionPolicy.RUNTIME) // 运行时可通过反射获取，AOP 切面才能识别
public @interface AutoFill {
	// 指定操作类型：INSERT 或 UPDATE
	OperationType value();
}
```

在 **Mapper** 中使用 **@AutoFill**

```java
@Mapper
public interface EmployeeMapper {
    // 新增员工
    @AutoFill(OperationType.INSERT)
    void addEmployee(Employee employee);

    // 修改员工状态
    @AutoFill(OperationType.UPDATE)
    void updateEmployee(Employee employee);
}
```

### AutoFillAspect

AOP 切面实现

```java
@Slf4j
@Aspect
@Component
public class AutoFillAspect {
	// 切入点
	@Pointcut("execution(* com.sky.mapper.*.*(..)) && @annotation(autoFill)")
	public void autoFillPointCut(AutoFill autoFill) {
	};

	// 前置通知
	@Before(
			value = "autoFillPointCut(autoFill)",   // 指定要应用的切点（带参数）
			argNames = "joinPoint, autoFill"        // 显式声明通知方法参数名
	)
	public void autoFill(JoinPoint joinPoint, AutoFill autoFill) {
		// 获取方法参数
		Object[] args = joinPoint.getArgs();
		if (args == null) {
			return;
		}

		// 遍历参数，找到 BaseEntity 子类对象
		for (Object arg : args) {
			if (arg instanceof BaseEntity entity) {

				LocalDateTime localDateTime = LocalDateTime.now();
				Long userId = UserContext.getUserId();

				if (userId == null) {
					throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
				}

				// 赋值
				if (autoFill.value() == OperationType.INSERT) {
					entity.setCreateTime(localDateTime);
					entity.setUpdateTime(localDateTime);
					entity.setCreateUser(userId);
					entity.setUpdateUser(userId);
				} else if (autoFill.value() == OperationType.UPDATE) {
					entity.setUpdateTime(localDateTime);
					entity.setUpdateUser(userId);
				}
			}
		}
	}
}
```



## Redis

### 引入依赖

```xml
<!-- redis -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-redis</artifactId>
</dependency>
```

### 配置 Redis 连接（application.yml）

```xml
spring:
  data:
    redis:
      host: ${sky.redis.host}
      port: ${sky.redis.port}
      database: ${sky.redis.database}
      timeout: 2000ms
      lettuce:
        pool:
          max-active: 8
          max-idle: 8
          min-idle: 0
          max-wait: -1ms
```

### 注入 RedisTemplate 或 StringRedisTemplate

#### 使用 `StringRedisTemplate`

推荐用于字符串操作

```java
@RestController
public class RedisController {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @GetMapping("/set")
    public String set(@RequestParam String key, @RequestParam String value) {
        stringRedisTemplate.opsForValue().set(key, value);
        return "OK";
    }

    @GetMapping("/get")
    public String get(@RequestParam String key) {
        return stringRedisTemplate.opsForValue().get(key);
    }
}
```

#### 使用通用 `RedisTemplate<K, V>`

支持对象

**配置**

```java
Configuration
@EnableRedisRepositories
public class RedisConfig {
	private final RedisConnectionFactory redisConnectionFactory;

	public RedisConfig(RedisConnectionFactory redisConnectionFactory) {
		this.redisConnectionFactory = redisConnectionFactory;
	}

	// 仅为 Redis 创建专用的 ObjectMapper
	private ObjectMapper redisObjectMapper() {
		ObjectMapper mapper = new ObjectMapper();
		mapper.registerModule(new JavaTimeModule());
		mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
		mapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
		mapper.setTimeZone(TimeZone.getTimeZone("GMT+8"));
		mapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY);
		mapper.activateDefaultTyping(
				LaissezFaireSubTypeValidator.instance,
				ObjectMapper.DefaultTyping.NON_FINAL,
				JsonTypeInfo.As.PROPERTY
		);
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		return mapper;
	}

	@Bean
	public RedisTemplate<String, Object> redisTemplate() {
		RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();

		Jackson2JsonRedisSerializer<Object> serializer = new Jackson2JsonRedisSerializer<>(redisObjectMapper(), Object.class);

		redisTemplate.setKeySerializer(new StringRedisSerializer());
		redisTemplate.setValueSerializer(serializer);
		redisTemplate.setHashKeySerializer(new StringRedisSerializer());
		redisTemplate.setHashValueSerializer(serializer);
		redisTemplate.setConnectionFactory(redisConnectionFactory);
		redisTemplate.afterPropertiesSet();

		return redisTemplate;
	}
}
```

**使用**

```java
@Test
public void testString() {
    stringRedisTemplate.opsForValue().set("name", "王五", Duration.ofSeconds(2));
    String string = stringRedisTemplate.opsForValue().get("name");
    System.out.println(string);
}

@Test
public void testHash() {
    redisTemplate.opsForHash().put("user:1", "id", 1);
    redisTemplate.opsForHash().put("user:1", "name", "张三");
    redisTemplate.opsForHash().put("user:1", "age", 18);
    redisTemplate.expire("user:1", Duration.ofSeconds(5));

    redisTemplate.opsForHash().put("user:2", "id", 2);
    redisTemplate.opsForHash().put("user:2", "name", "王五");
    redisTemplate.opsForHash().put("user:2", "age", 20);
    redisTemplate.expire("user:2", Duration.ofSeconds(5));
}

@Test
public void testList() {
    redisTemplate.opsForList().leftPush("list", "1");
    redisTemplate.opsForList().leftPush("list", "2");
    redisTemplate.opsForList().leftPush("list", "3");
    redisTemplate.expire("list", Duration.ofSeconds(5));

    Object last = redisTemplate.opsForList().getLast("list");
    System.out.println(last);
}
```



## 缓存店铺状态

### ShopServiceImpl

```java
@Service
public class ShopServiceImpl implements ShopService {
	private final StringRedisTemplate redisTemplate;

	public ShopServiceImpl(StringRedisTemplate redisTemplate) {
		this.redisTemplate = redisTemplate;
	}

	@Override
	public Integer getStatus(Long id) {
		String s = redisTemplate.opsForValue().get("shop:status:" + id);
		if (s != null && s.equals(StatusConstant.ENABLE.toString())) {
			return StatusConstant.ENABLE;
		} else {
			return StatusConstant.DISABLE;
		}
	}

	@Override
	public void setStatus(Integer status, Long id) {
		if (!Objects.equals(status, StatusConstant.ENABLE) && !Objects.equals(status, StatusConstant.DISABLE)) {
			throw new IllegalArgumentException(MessageConstant.ILLEGAL_STATUS);
		}

		redisTemplate.opsForValue().set("shop:status:" + id, String.valueOf(status));
	}
}
```



## WebClient

### 引入依赖

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-webflux</artifactId>
</dependency>
```

### 使用

向 https://api.weixin.qq.com/sns/jscode2session 发送 GET 请求

```java
String jsonResponse = webClient
        .get()
        .uri(uriBuilder ->
                uriBuilder
                        .scheme("https")
                        .host("api.weixin.qq.com")
                        .path("/sns/jscode2session")
                        .queryParam("appid", weChatProperties.getAppId())
                        .queryParam("secret", weChatProperties.getAppSecret())
                        .queryParam("js_code", code)
                        .queryParam("grant_type", "authorization_code")
                        .build()
        )
        .retrieve()
        .bodyToMono(String.class)
        .block();

if (jsonResponse == null || jsonResponse.trim().isEmpty()) {
    throw new LoginFailedException(MessageConstant.USER_LOGIN_FAILED);
}

// 将 JSON 字符串转为 Map
Map<String, Object> wxResponse;
try {
    wxResponse = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {});
    log.info("微信接口返回: {}", wxResponse);
} catch (Exception e) {
    throw new LoginFailedException(MessageConstant.USER_LOGIN_FAILED);
}
```



## 微信登录

![](./imgs/微信登录流程图.jpg)



### UserServiceImpl

```java
@Transactional
@Override
public UserLoginVO login(String code) {
    // 获取微信接口返回的响应 (包括 openID)
    Map<String, Object> wxResponse = getWXResponse(code);

    User user = userMapper.getByOpenid(wxResponse.get("openid").toString());

    // openID 在用户表里不存在，注册该用户
    if (user == null) {
        user = User.builder()
                .openid(wxResponse.get("openid").toString())
                .createTime(LocalDateTime.now())
                .build();
        userMapper.addUser(user);
    }

    // 生成 token
    String token = jwtUtil.createToken(Map.of(JwtClaimsConstant.USER_ID, user.getId()));

    // openID 在用户表里存在，返回用户信息
    return new UserLoginVO(user.getId(), user.getOpenid(), token);
}

private Map<String, Object> getWXResponse(String code) {
    // 调用微信接口获取 openID
    String jsonResponse = webClient
            .get()
            .uri(uriBuilder ->
                    uriBuilder
                            .scheme("https")
                            .host("api.weixin.qq.com")
                            .path("/sns/jscode2session")
                            .queryParam("appid", weChatProperties.getAppId())
                            .queryParam("secret", weChatProperties.getAppSecret())
                            .queryParam("js_code", code)
                            .queryParam("grant_type", "authorization_code")
                            .build()
            )
            .retrieve()
            .bodyToMono(String.class)
            .block();

    if (jsonResponse == null || jsonResponse.trim().isEmpty()) {
        throw new LoginFailedException(MessageConstant.USER_LOGIN_FAILED);
    }

    // 将 JSON 字符串转为 Map
    Map<String, Object> wxResponse;
    try {
        wxResponse = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {});
        log.info("微信接口返回: {}", wxResponse);
        return wxResponse;
    } catch (Exception e) {
        throw new LoginFailedException(MessageConstant.USER_LOGIN_FAILED);
    }
}
```



## 缓存指定分类下的菜品列表

### 查询菜品列表时先走缓存

#### DishServiceImpl

```java
@Transactional
@Override
public List<DishVO> getDishesByCategoryId(Long categoryId) {
    String cacheKey = CacheConstant.DISH_CATEGORY_KEY_PREFIX + categoryId;

    // 查询 redis 缓存
    List<DishVO> cached = (List<DishVO>) redisTemplate.opsForValue().get(cacheKey);

    if (cached != null && !cached.isEmpty()) {
        log.info("从缓存中获取菜品列表：{}", cached);
        return cached ;
    }

    DishPageDTO dishPageDTO = DishPageDTO.builder().categoryId(categoryId).build();

    // 获取菜品列表
    List<DishVO> dishVOList = dishMapper.getDishes(dishPageDTO);

    // 获取菜品口味
    for (DishVO dishVO : dishVOList) {
        dishVO.setFlavors(dishMapper.getFlavorsByDishId(dishVO.getId()));
    }

    // 存入 redis 缓存
    redisTemplate.opsForValue().set(cacheKey, dishVOList, Duration.ofMinutes(30));

    // 将 cacheKey 加入索引 Set
    redisTemplate.opsForSet().add(CacheConstant.DISH_CATEGORY_INDEX_KEY, cacheKey);

    return dishVOList;
}
```

### 使用 AOP 清除缓存

在特定方法中使用 AOP 清除缓存

#### @CleanDishCache 注解

```java
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface CleanDishCache {
}

@PutMapping
@Schema(description = "修改菜品")
@CleanDishCache
public Result<Void> updateDish(@Valid @RequestBody DishDTO dishDTO) {
    log.info("修改菜品，参数：{}", dishDTO);
    dishService.updateDish(dishDTO);
    return Result.success();
}
```

#### DishCacheAspect

```java
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class DishCacheAspect {
	private final RedisTemplate<String, Object> redisTemplate;

	@Pointcut("@annotation(com.sky.annotation.CleanDishCache)")
	public void cleanDishCachePointcut() {}

	@AfterReturning("cleanDishCachePointcut()")
	public void cleanDishCache(JoinPoint joinPoint) {
		// 获取方法参数
		Object[] args = joinPoint.getArgs();
		if (args == null) {
			return;
		}

		for (Object arg : args) {
			log.info("arg：{}", arg);

			if (arg instanceof DishDTO dish) {
				redisTemplate.delete(CacheConstant.DISH_CATEGORY_KEY_PREFIX + dish.getCategoryId());
			} else if (arg instanceof List<?> list) {
				// 如果是 delete(Long id)，需查数据库获取原 categoryId 再删除缓存，这里偷懒，删除所有 category 缓存
				cleanAllDishCategoryCache();
			}
		}
	}

	// 删除所有 category 缓存
	private void cleanAllDishCategoryCache() {
		String indexKey = CacheConstant.DISH_CATEGORY_INDEX_KEY;

		// 从索引中获取所有缓存 key
		Set<Object> rawKeys = redisTemplate.opsForSet().members(indexKey);

		if (CollectionUtils.isEmpty(rawKeys)) {
			return;
		}

		// 安全转换：将 Set<Object> 转为 Collection<String>
		Collection<String> stringKeys = rawKeys.stream()
				.map(String::valueOf) // 或 obj -> (String) obj（如果你确定类型）
				.collect(Collectors.toSet());

		redisTemplate.delete(stringKeys);

		// 清空索引
		redisTemplate.delete(indexKey);
	}
}
```



## 购物车

### redis 存储购物车商品信息

```
key => cart:user:{userId}
value => Hash (商品唯一标识, 菜品信息 JSON 字符串)
				   ↓                 ↓
	String itemKey = "dish_" + dishId ↓+ "_" + String.join("_", specs), 如 dish_101_无糖,微辣
								   ↓
							{
                                  "dishId": 101,
                                  "count": 2,
                                  "specs": "无糖,微辣",
                                  "price": 38.00,
                                  "name": "宫保鸡丁",
                                  "image": "xxx.jpg"
                                }
```

### 业务逻辑

```java
public void addCartItem(CartItemDTO cartItemDTO) {
    // 构造 String key
    String cartKey = CacheConstant.CART_KEY_PREFIX + BaseInfoContext.getUserId().toString();
    log.info("构造 String key: {}", cartKey);

    // 构造 Hash value
    // (1) 商品唯一标识: dish_101_无糖,微辣
    String itemKey = ITEM_KEY_PREFIX + cartItemDTO.getDishId().toString() + "_" + cartItemDTO.getDishFlavor();
    // log.info("构造 Hash value: {}", itemKey);

    String existingJson = (String) stringRedisTemplate.opsForHash().get(cartKey, itemKey);

    // (2) 商品信息: cartItem Json
    CartItem cartItem;
    if (existingJson != null) {
        // 已存在：解析并增加数量
        cartItem = JSON.parseObject(existingJson, CartItem.class);
        // 假设 CartItem 有 number 字段（类型为 Integer）
        cartItem.setNumber(cartItem.getNumber() + 1);
    } else {
        // 不存在：新建商品项，数量初始化为 1
        cartItem = CartItem.builder()
                .dishId(cartItemDTO.getDishId())
                .dishFlavor(cartItemDTO.getDishFlavor())
                .number(1)
                .build();
    }

    String cartItemJSON = JSON.toJSONString(cartItem);

    // 存入 redis
    stringRedisTemplate.opsForHash().put(cartKey, itemKey, cartItemJSON);
    stringRedisTemplate.expire(cartKey, Duration.ofDays(1));
}
```





## 微信支付

![](./imgs/微信支付流程图.png)





## 定时任务

### @EnableScheduling

```java
@SpringBootApplication
@EnableScheduling // 启用定时任务
public class SkyApplication {
	public static void main(String[] args) {
		SpringApplication.run(SkyApplication.class, args);
		log.info("server started");
	}
}
```

### OrderTimeoutTask 

```java
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderTimeoutTask {
	private final OrderService orderService;

	@Scheduled(cron = "0 */1 * * * ?")
	@Transactional
	public void handleTimeoutOrders() {
		// 计算超时时间点：当前时间 - 15分钟
		LocalDateTime timeoutTime = LocalDateTime.now().minusMinutes(15);

		// 查询所有【待付款】且【下单时间早于超时时间点】的订单
		List<Order> timeoutOrders = orderService.findTimeoutOrders(timeoutTime);

		for (Order order : timeoutOrders) {
			// 更新订单状态为“已取消”
			order.setStatus(Order.CANCELLED);
			order.setCancelTime(LocalDateTime.now());
			order.setCancelReason("订单超时未支付");

			orderService.updateOrder(order);
		}

		if (!timeoutOrders.isEmpty()) {
			log.info("自动取消 {} 个超时订单", timeoutOrders.size());
		}
	}
}
```



## WebSocket

### 引入依赖和配置

```xml
<!-- websocket -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-websocket</artifactId>
</dependency>
```

```java
@Configuration
@EnableWebSocket
@RequiredArgsConstructor
public class WebSocketConfig implements WebSocketConfigurer {
	private final MyWebSocketHandler myWebSocketHandler;

	@Override
	public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
		// 注册处理器，允许跨域（生产环境应限制 origin）
		registry.addHandler(myWebSocketHandler, "/ws/{sid}")
				.setAllowedOrigins("*"); // 开发时允许所有来源
	}
}
```

### MyWebSocketHandler

```java
@Slf4j
@Component
public class MyWebSocketHandler implements WebSocketHandler {
	// 保存所有连接的会话
	private final Map<String, WebSocketSession> sessions = new ConcurrentHashMap<>();

	private String extractSid(WebSocketSession session) {
		String path = Objects.requireNonNull(session.getUri()).getPath(); // /ws/123
		return path.substring(path.lastIndexOf('/') + 1);
	}

	@Override
	public void afterConnectionEstablished(WebSocketSession session) {
		String sid = extractSid(session);
		sessions.put(sid, session);
		log.info("[ws] 建立连接: [{}]", sid);
	}

	@Override
	public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) {
		String sid = extractSid(session);
		String payload = message.getPayload().toString();
		log.info("[ws] 接收 {} 的消息: {}", sid, payload);
	}

	@Override
	public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
		String sid = extractSid(session);
		sessions.remove(sid);
		log.warn("[ws] 连接异常: [{}]", sid);
	}

	@Override
	public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
		String sid = extractSid(session);
		sessions.remove(sid);
		log.info("[ws] 连接关闭: [{}]", sid);
	}

	@Override
	public boolean supportsPartialMessages() {
		return false;
	}

	// 向商家广播订单消息 (由于只有一个商家，所以向所有 ws 连接广播)
	public void notifyOrderForAdmin(OrderNotifyDTO orderNotifyDTO) {
		// 构建要发送的消息（避免重复创建）
		String jsonPayload = JSON.toJSONString(orderNotifyDTO);

		// 遍历所有会话并发送
		sessions.forEach((id, s) -> {
			try {
				if (s != null && s.isOpen()) {
					log.info("[ws] jsonPayload: {}", jsonPayload);
					s.sendMessage(new TextMessage(jsonPayload));
				} else {
					// 会话已关闭，清理无效连接
					sessions.remove(id);
					log.warn("[ws] 检测到无效会话，已移除: {}", id);
				}
			} catch (IOException e) {
				// 单个客户端发送失败，不影响其他客户端
				log.error("[ws] 向客户端 {} 广播失败: {}", id, e.getMessage());
				// 尝试移除失效会话
				sessions.remove(id);
			}
		});
	}
}
```

