package com.sky.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;

@Slf4j
@Configuration
public class OpenApiConfig extends WebMvcConfigurationSupport {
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
	protected void addResourceHandlers(ResourceHandlerRegistry registry) {
		log.info("设置静态资源映射");
		registry.addResourceHandler("/doc.html").addResourceLocations("classpath:/META-INF/resources/");
		registry.addResourceHandler("/webjars/**").addResourceLocations("classpath:/META-INF/resources/webjars/");
	}
}
