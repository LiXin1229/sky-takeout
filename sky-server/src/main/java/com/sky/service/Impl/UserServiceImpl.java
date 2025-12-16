package com.sky.service.Impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sky.constant.JwtClaimsConstant;
import com.sky.constant.MessageConstant;
import com.sky.entity.User;
import com.sky.exception.LoginFailedException;
import com.sky.mapper.UserMapper;
import com.sky.properties.WeChatProperties;
import com.sky.service.UserService;
import com.sky.utils.JwtUtil;
import com.sky.vo.UserLoginVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.Map;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
	private final UserMapper userMapper;
	private final WebClient webClient;
	private final WeChatProperties weChatProperties;
	private final JwtUtil jwtUtil;
	private final ObjectMapper objectMapper;

	// 注入 WebClient.Builder，由 Spring Boot 自动配置
	public UserServiceImpl(UserMapper userMapper, WeChatProperties weChatProperties, WebClient.Builder webClientBuilder, JwtUtil jwtUtil, ObjectMapper objectMapper) {
		this.userMapper = userMapper;
		this.weChatProperties = weChatProperties;
		this.webClient = webClientBuilder.build();
		this.jwtUtil = jwtUtil;
		this.objectMapper = objectMapper;
	}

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

			if (!wxResponse.containsKey("openid")) {
				throw new LoginFailedException(MessageConstant.USER_LOGIN_FAILED);
			}

			return wxResponse;
		} catch (Exception e) {
			throw new LoginFailedException(MessageConstant.USER_LOGIN_FAILED);
		}
	}
}
