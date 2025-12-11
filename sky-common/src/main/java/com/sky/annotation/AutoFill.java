package com.sky.annotation;

import com.sky.enums.OperationType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自动填充公共字段注解
 * <p>
 * 用于标记 Mapper 接口中的方法，表示该方法需要自动填充公共字段（如 update_time、create_user 等）
 * </p>
 */
@Target(ElementType.METHOD) // 只能用在方法上
@Retention(RetentionPolicy.RUNTIME) // 运行时可通过反射获取，AOP 切面才能识别
public @interface AutoFill {
	// 指定操作类型：INSERT 或 UPDATE
	OperationType value();
}
