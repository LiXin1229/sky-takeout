package com.sky.handler;

import com.sky.exception.BaseException;
import com.sky.result.Result;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// 全局异常处理器，处理项目中抛出的业务异常
@Slf4j
@Hidden // OpenAPI 3（Swagger 3）规范中提供的一个注解: 告诉 Knife4j 完全忽略这个类、方法或字段，不将其包含在 API 文档中
@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler
	public Result<String> exceptionHandler(BaseException exception) {
		log.error("异常信息: {}", exception.getMessage());
		return Result.error(exception.getMessage());
	}
}
