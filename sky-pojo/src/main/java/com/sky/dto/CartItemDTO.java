package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "新增购物车商品传递的数据模型")
public class CartItemDTO {
	@Schema(description = "菜品ID", example = "1")
	@NotNull
	private Long dishId;

	@Schema(description = "口味")
	private String dishFlavor;
}
