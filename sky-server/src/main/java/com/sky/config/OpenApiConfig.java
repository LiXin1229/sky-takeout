package com.sky.config;

import com.sky.properties.JwtProperties;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.customizers.GlobalOpenApiCustomizer;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Slf4j
@Configuration
public class OpenApiConfig implements WebMvcConfigurer {
	// 配置 OpenAPI 文档基本信息
	// @Bean
	// public OpenAPI customOpenAPI() {
	// 	SecurityScheme tokenScheme = new SecurityScheme()
	// 			.name("token")                  // Header 名称，必须与你代码中一致
	// 			.type(SecurityScheme.Type.APIKEY)
	// 			.in(SecurityScheme.In.HEADER)
	// 			.description("管理员登录后返回的 token");
	//
	// 	return new OpenAPI()
	// 			// 文档标题、版本、描述
	// 			.info(new Info()
	// 					.title("sky-takeout 接口文档")
	// 					.version("1.0.0")
	// 					.description("Spring Boot 3 + Knife4j 接口文档")
	// 					// 联系人信息
	// 					.contact(new Contact().name("开发者").email("dev@example.com").url("https://example.com"))
	// 					// 许可证（可选）
	// 					.license(new License().name("MIT 许可证").url("https://opensource.org/licenses/MIT")))
	// 			// 全局启用 token 认证（所有接口默认需要）
	// 			.addSecurityItem(new SecurityRequirement().addList("token"))
	// 			// 注册安全方案
	// 			.components(new Components().addSecuritySchemes("token", tokenScheme));
	// }
	//
	private final JwtProperties jwtProperties;
	public OpenApiConfig(JwtProperties jwtProperties) {
		this.jwtProperties = jwtProperties;
	}

	private SecurityScheme createAdminTokenSecurityScheme() {
		return new SecurityScheme()
				.name(jwtProperties.getAdminTokenName())
				.type(SecurityScheme.Type.APIKEY)
				.in(SecurityScheme.In.HEADER)
				.description("登录后返回的 token");
	}

	private SecurityScheme createUserTokenSecurityScheme() {
		return new SecurityScheme()
				.name(jwtProperties.getUserTokenName())
				.type(SecurityScheme.Type.APIKEY)
				.in(SecurityScheme.In.HEADER)
				.description("登录后返回的 token");
	}

	private Info createInfo(String title) {
		return new Info()
				.title(title)
				.version("1.0.0")
				.description("Spring Boot 3 + Knife4j 接口文档");
	}

	// === 管理端：只扫描 admin 包下的 Controller ===
	@Bean
	public GroupedOpenApi adminApi() {
		return GroupedOpenApi.builder()
				.group("admin") // 文档分组名（URL 中体现）
				.packagesToScan("com.sky.controller.admin")
				.addOpenApiCustomizer(openApi -> {
					openApi
							.info(createInfo("【管理端】sky-takeout 接口文档"))
							.addSecurityItem(new SecurityRequirement().addList(jwtProperties.getAdminTokenName()))
							.components(new Components().addSecuritySchemes(jwtProperties.getAdminTokenName(), createAdminTokenSecurityScheme()));
				})
				.build();
	}

	// === 用户端：只扫描 user 包下的 Controller ===
	@Bean
	public GroupedOpenApi userApi() {
		return GroupedOpenApi.builder()
				.group("user")
				.packagesToScan("com.sky.controller.user")
				.addOpenApiCustomizer(openApi -> {
					openApi
							.info(createInfo("【用户端】sky-takeout 接口文档"))
							.addSecurityItem(new SecurityRequirement().addList(jwtProperties.getUserTokenName()))
							.components(new Components().addSecuritySchemes(jwtProperties.getUserTokenName(), createUserTokenSecurityScheme()));
				})
				.build();
	}

	// 实现全局、集中式地修改 Swagger/OpenAPI 文档结构
	@Bean
	public GlobalOpenApiCustomizer globalOpenApiCustomizer() {
		return openApi -> {
			// 遍历所有接口路径
			if (openApi.getPaths() != null) {
				openApi.getPaths().forEach((path, pathItem) -> {
					// 为 login 接口之外的所有测试请求添加自定义字段
					pathItem.readOperations().forEach(operation -> {
						if (path.startsWith("/admin") && !path.contains("/login")) {
							operation.addSecurityItem(new SecurityRequirement().addList(jwtProperties.getAdminTokenName()));
						}
						if (path.startsWith("/user") && !path.contains("/login")) {
							operation.addSecurityItem(new SecurityRequirement().addList(jwtProperties.getUserTokenName()));
						}
					});
				});
			}
		};
	}

	// 设置静态资源映射，否则无法访问 localhost:8080/doc.html
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		log.info("设置静态资源映射");
		registry.addResourceHandler("/doc.html").addResourceLocations("classpath:/META-INF/resources/");
		registry.addResourceHandler("/webjars/**").addResourceLocations("classpath:/META-INF/resources/webjars/");
	}
}
