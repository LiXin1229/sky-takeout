package com.sky.utils;

public class BaseInfoContext {
	private static final ThreadLocal<Long> ADMIN_ID = new ThreadLocal<>();
	private static final ThreadLocal<Long> USER_ID = new ThreadLocal<>();

	public static void setAdminId(Long id) {
		ADMIN_ID.set(id);
	}

	public static Long getAdminId() {
		return ADMIN_ID.get();
	}

	public static void removeAdminId() {
		ADMIN_ID.remove();
	}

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
