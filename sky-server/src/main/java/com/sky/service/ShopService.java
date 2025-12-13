package com.sky.service;

public interface ShopService {
	Integer getStatus(Long id);

	void setStatus(Integer status, Long id);
}
