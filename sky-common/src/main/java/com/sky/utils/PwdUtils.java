package com.sky.utils;

import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;

public class PwdUtils {
	// 使用 DigestUtils 对密码进行简易"加密"
	public static String encode(String pwd) {
		return DigestUtils.md5DigestAsHex(pwd.getBytes(StandardCharsets.UTF_8));
	}
}
