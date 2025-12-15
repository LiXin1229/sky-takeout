package com.sky.controller.user;

import com.sky.dto.CartItemDTO;
import com.sky.entity.CartItem;
import com.sky.result.Result;
import com.sky.service.ShoppingCartService;
import com.sky.vo.CartItemVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController("ShoppingCartController")
@RequestMapping("/user/shoppingCart")
@RequiredArgsConstructor
@Tag(name = "ShoppingCartController(user)", description = "购物车相关接口")
public class ShoppingCartController {
	private final ShoppingCartService shoppingCartService;

	@PostMapping("/add")
	@Operation(summary = "添加购物车商品")
	public Result<Void> addCartItem(@Valid @RequestBody CartItemDTO cartItemDTO) {
		log.info("添加购物车商品，参数：{}", cartItemDTO);
		shoppingCartService.addCartItem(cartItemDTO);
		return Result.success();
	}

	@GetMapping("/list")
	@Operation(summary = "查询购物车商品")
	public Result<List<CartItemVO>> getCartItemList() {
		List<CartItem> cartItemList = shoppingCartService.getCartItemList();
		List<CartItemVO> cartItemVOList = cartItemList.stream().map(cartItem -> {
			CartItemVO cartItemVO = new CartItemVO();
			BeanUtils.copyProperties(cartItem, cartItemVO);
			return cartItemVO;
		}).toList();
		return Result.success(cartItemVOList);
	}

	@PostMapping("/sub")
	@Operation(summary = "删除购物车商品")
	public Result<Void> subCartItem(@Valid @RequestBody CartItemDTO cartItemDTO) {
		log.info("删除购物车商品，参数：{}", cartItemDTO);
		shoppingCartService.subCartItem(cartItemDTO);
		return Result.success();
	}

	@DeleteMapping("/clean")
	@Operation(summary = "清空购物车")
	public Result<Void> cleanCart() {
		shoppingCartService.cleanCart();
		return Result.success();
	}
}
