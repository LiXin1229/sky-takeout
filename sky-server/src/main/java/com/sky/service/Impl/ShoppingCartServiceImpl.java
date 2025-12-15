package com.sky.service.Impl;

import com.alibaba.fastjson2.JSON;
import com.sky.constant.CacheConstant;
import com.sky.dto.CartItemDTO;
import com.sky.entity.CartItem;
import com.sky.service.ShoppingCartService;
import com.sky.utils.BaseInfoContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ShoppingCartServiceImpl implements ShoppingCartService {
	private final StringRedisTemplate stringRedisTemplate;
	private final String ITEM_KEY_PREFIX = "dish_";

	@Override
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

	@Override
	public void subCartItem(CartItemDTO cartItemDTO) {
		// 构造 String key
		String cartKey = CacheConstant.CART_KEY_PREFIX + BaseInfoContext.getUserId().toString();

		// 商品唯一标识: dish_101_无糖,微辣
		String itemKey = ITEM_KEY_PREFIX + cartItemDTO.getDishId().toString() + "_" + cartItemDTO.getDishFlavor();

		String existingJson = (String) stringRedisTemplate.opsForHash().get(cartKey, itemKey);

		if (existingJson != null) {
			CartItem cartItem = JSON.parseObject(existingJson, CartItem.class);
			log.info("商品信息: {}", cartItem);
			if (cartItem.getNumber() > 1) {
				cartItem.setNumber(cartItem.getNumber() - 1);
				stringRedisTemplate.opsForHash().put(cartKey, itemKey, JSON.toJSONString(cartItem));
			} else {
				stringRedisTemplate.opsForHash().delete(cartKey, itemKey);
			}
		}
	}

	@Override
	public List<CartItem> getCartItemList() {
		// 构造 String key
		String cartKey = CacheConstant.CART_KEY_PREFIX + BaseInfoContext.getUserId().toString();
		log.info("获取 String key: {}", cartKey);

		return stringRedisTemplate.opsForHash().values(cartKey)
				.stream()
				.map(cartItemJSON -> JSON.parseObject(cartItemJSON.toString(), CartItem.class))
				.toList();
	}

	@Override
	public void cleanCart() {
		String cartKey = CacheConstant.CART_KEY_PREFIX + BaseInfoContext.getUserId().toString();
		stringRedisTemplate.delete(cartKey);
	}
}
