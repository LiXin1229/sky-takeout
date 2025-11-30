package com.sky.exception;

// 业务基本异常
public class BaseException extends RuntimeException {
	public BaseException(String message) {
		super(message);
	}
}
