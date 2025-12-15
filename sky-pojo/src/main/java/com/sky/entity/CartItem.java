package com.sky.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "购物车商品实体类")
public class CartItem implements Serializable {
	@Schema(description = "菜品ID", example = "1")
	private Long dishId;

	@Schema(description = "数量", example = "2")
	private Integer number;

	@Schema(description = "菜品口味", example = "辣味")
	private String dishFlavor;

	@Schema(description = "商品唯一标识", example = "1")
	private String id;

	@Schema(description = "图片")
	private String image;

	@Schema(description = "名称", example = "菜品名称")
	private String name;

	@Schema(description = "价格", example = "10.80")
	private BigDecimal amount;
}
