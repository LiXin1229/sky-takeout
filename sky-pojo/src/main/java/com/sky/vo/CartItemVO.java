package com.sky.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "购物车商品VO")
public class CartItemVO {
	@Schema(description = "菜品ID", example = "1")
	private Long dishId;

	@Schema(description = "口味")
	private String dishFlavor;

	@Schema(description = "数量", example = "2")
	private Integer number;
}
