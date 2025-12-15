package com.sky.service;

import com.sky.dto.CartItemDTO;
import com.sky.entity.CartItem;

import java.util.List;

public interface ShoppingCartService {
	List<CartItem> getCartItemList();

	void addCartItem(CartItemDTO cartItemDTO);

	void subCartItem(CartItemDTO cartItemDTO);

	void cleanCart();
}
