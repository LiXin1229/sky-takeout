package com.sky.service.Impl;

import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.exception.IllegalArgumentException;
import com.sky.service.ShopService;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Objects;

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
