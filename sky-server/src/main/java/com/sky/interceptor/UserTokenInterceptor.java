package com.sky.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sky.constant.JwtClaimsConstant;
import com.sky.constant.TokenConstant;
import com.sky.properties.JwtProperties;
import com.sky.result.Result;
import com.sky.utils.JwtUtil;
import com.sky.utils.BaseInfoContext;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

@Slf4j
@Component
public class UserTokenInterceptor implements HandlerInterceptor {
	private final ObjectMapper objectMapper; // Jackson 库中的一个核心类，用于在 Java 对象 和 JSON 字符串 之间进行相互转换
	private final JwtProperties jwtProperties;
	private final JwtUtil jwtUtil;

	public UserTokenInterceptor(JwtProperties jwtProperties, JwtUtil jwtUtil, ObjectMapper objectMapper) {
		this.jwtProperties = jwtProperties;
		this.objectMapper = objectMapper;
		this.jwtUtil = jwtUtil;
	}

	// 校验 token
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
		// 判断当前拦截到的是Controller的方法还是其他资源
		if (!(handler instanceof HandlerMethod)) {
			// 当前拦截到的不是动态方法，直接放行
			return true;
		}

		// 从请求头中获取令牌
		String token = request.getHeader(jwtProperties.getUserTokenName());

		if (token == null || token.isEmpty()) {
			log.info("无token");
			writeUnauthorizedResponse(response, TokenConstant.TOKEN_NOT_FOUND);
			return false;
		}

		// 解析 token
		try {
			Claims tokenBody = jwtUtil.parseTokenBody(token);
			// 获取 userId
			Long userId = Long.valueOf(tokenBody.get(JwtClaimsConstant.USER_ID).toString());
			log.info("当前用户id: {}", userId);

			// 存储 userId
			BaseInfoContext.setUserId(userId);
		} catch (Exception e) {
			log.info("token不合法");
			writeUnauthorizedResponse(response, TokenConstant.TOKEN_EXPIRED);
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

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
		BaseInfoContext.removeUserId();
	}
}
