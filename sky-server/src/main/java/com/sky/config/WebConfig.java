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
				.excludePathPatterns("/login"); // 不拦截该路径
	}
}
