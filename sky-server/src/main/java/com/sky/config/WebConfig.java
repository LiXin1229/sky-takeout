package com.sky.config;

import com.sky.interceptor.AdminTokenInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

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
