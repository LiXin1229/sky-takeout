package com.sky.aspect;

import com.sky.constant.CacheConstant;
import com.sky.dto.DishDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class DishCacheAspect {
	private final RedisTemplate<String, Object> redisTemplate;

	@Pointcut("@annotation(com.sky.annotation.CleanDishCache)")
	public void cleanDishCachePointcut() {}

	@AfterReturning("cleanDishCachePointcut()")
	public void cleanDishCache(JoinPoint joinPoint) {
		// 获取方法参数
		Object[] args = joinPoint.getArgs();
		if (args == null) {
			return;
		}

		for (Object arg : args) {
			log.info("arg：{}", arg);

			if (arg instanceof DishDTO dish) {
				redisTemplate.delete(CacheConstant.DISH_CATEGORY_KEY_PREFIX + dish.getCategoryId());
			} else if (arg instanceof List<?> list) {
				// 如果是 delete(Long id)，需查数据库获取原 categoryId 再删除缓存，这里偷懒，删除所有 category 缓存
				cleanAllDishCategoryCache();
			}
		}
	}

	// 删除所有 category 缓存
	private void cleanAllDishCategoryCache() {
		String indexKey = CacheConstant.DISH_CATEGORY_INDEX_KEY;

		// 从索引中获取所有缓存 key
		Set<Object> rawKeys = redisTemplate.opsForSet().members(indexKey);

		if (CollectionUtils.isEmpty(rawKeys)) {
			return;
		}

		// 安全转换：将 Set<Object> 转为 Collection<String>
		Collection<String> stringKeys = rawKeys.stream()
				.map(String::valueOf) // 或 obj -> (String) obj（如果你确定类型）
				.collect(Collectors.toSet());

		redisTemplate.delete(stringKeys);

		// 清空索引
		redisTemplate.delete(indexKey);
	}
}
