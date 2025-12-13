package com.sky.handler;

import com.sky.constant.MessageConstant;
import com.sky.exception.BaseException;
import com.sky.exception.DuplicateException;
import com.sky.exception.MissingParameterException;
import com.sky.result.Result;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.MyBatisSystemException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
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
	public Result<Void> myBatisSystemExceptionHandler(MyBatisSystemException exception) {
		log.error("数据库未启动: {}", exception.getMessage());
		return Result.error(MessageConstant.DATABASE_NOT_STARTED);
	}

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
	public Result<Void> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
		// 获取所有字段错误
		List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();

		// 拼接错误信息（取第一个或全部）
		String errorMsg = fieldErrors.stream()
				.map(FieldError::getDefaultMessage)
				.filter(java.util.Objects::nonNull) // 过滤掉原始就是 null 的消息
				.findFirst()
				.orElse(MessageConstant.ARGUMENT_NOT_VALID_ERROR); // 如果没有非 null 消息，使用我们定义的默认值

		log.error("参数校验失败: {}", errorMsg);
		return Result.error(errorMsg);
	}

	// 处理参数类型错误 (Spring 框架级运行时异常)
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public Result<Void> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
		log.error("请求参数类型错误: {}", e.getMessage());

		return Result.error(MessageConstant.ARGUMENT_NOT_VALID_ERROR);
	}

	// 处理缺少参数异常
	@ExceptionHandler(MissingParameterException.class)
	public Result<Void> handleMissingParameterException(MissingParameterException e) {
		log.error("缺少参数: {}", e.getMessage());
		return Result.error(e.getMessage());
	}

	// 处理数据库操作异常 (违反数据库约束等)
	@ExceptionHandler(DataIntegrityViolationException.class)
	public Result<Void> handleDataIntegrityViolationException(DataIntegrityViolationException e) {
		log.error("数据库操作异常: {}", e.getMessage());
		return Result.error(MessageConstant.VIOLATION_OF_DATABASE_CONSTRAINTS);
	}
}
