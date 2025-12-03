package com.sky.handler;

import com.sky.constant.MessageConstant;
import com.sky.exception.BaseException;
import com.sky.exception.DuplicateException;
import com.sky.result.Result;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

// 全局异常处理器，处理项目中抛出的业务异常
@Slf4j
@Hidden // OpenAPI 3（Swagger 3）规范中提供的一个注解: 告诉 Knife4j 完全忽略这个类、方法或字段，不将其包含在 API 文档中
@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler
	public Result<Void> exceptionHandler(BaseException exception) {
		log.error("业务异常信息: {}", exception.getMessage());
		return Result.error(exception.getMessage());
	}

	// 处理 DuplicateException (继承 BaseException)
	@ExceptionHandler(DuplicateException.class)
	public Result<Void> duplicateExceptionHandler(DuplicateException exception) {
		log.error("捕获 DuplicateException: {}", exception.getMessage());
		return Result.error(exception.getMessage());
	}

	// 处理参数校验失败（包括类型转换错误）
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public Result<Void> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
		// 获取所有字段错误
		List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();

		// 拼接错误信息（取第一个或全部）
		String errorMsg = fieldErrors.stream()
				.map(FieldError::getDefaultMessage)
				.findFirst()
				.orElse("请求参数类型错误");

		log.error("参数校验失败: {}", errorMsg);
		return Result.error(MessageConstant.ARGUMENT_NOT_VALID_ERROR);
	}
}
