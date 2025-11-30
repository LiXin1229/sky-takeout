package com.sky.handler;

import com.sky.exception.BaseException;
import com.sky.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// 全局异常处理器，处理项目中抛出的业务异常
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler
	public Result<String> exceptionHandler(BaseException exception) {
		log.error("异常信息: {}", exception.getMessage());
		return Result.error(exception.getMessage());
	}
}
