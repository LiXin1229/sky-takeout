package com.sky.utils;

import com.sky.properties.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@Component
public class JwtUtil {
	private final JwtProperties jwtProperties;

	public JwtUtil(JwtProperties jwtProperties) {
		this.jwtProperties = jwtProperties;
	}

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

		while (secret.length() < 32) {
			if (!secret.isEmpty()) {
				secret = secret + secret;
			} else {
				throw new IllegalArgumentException("JWT 密钥长度必须至少 32 字符（256 位）");
			}
		}
		byte[] keyBytes = secret.getBytes(); // 或指定编码：secret.getBytes(StandardCharsets.UTF_8)
		return Keys.hmacShaKeyFor(keyBytes);
	}
}