package com.sky.utils;

public class UserContext {
	private static final ThreadLocal<Long> USER_ID = new ThreadLocal<>();

	public static void setUserId(Long id) {
		USER_ID.set(id);
	}

	public static Long getUserId() {
		return USER_ID.get();
	}

	public static void removeUserId() {
		USER_ID.remove();
	}
}
