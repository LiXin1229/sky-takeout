package com.sky.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "订单明细的数据模型")
public class OrderItemVO implements Serializable {
	@Schema(description = "主键")
	private Long id;

	@Schema(description = "商品名称")
	private String name;

	@Schema(description = "商品图片路径")
	private String image;

	@Schema(description = "订单id（逻辑外键）")
	private Long orderId;

	@Schema(description = "菜品id（逻辑外键）")
	private Long dishId;

	@Schema(description = "套餐id（逻辑外键）")
	private Long setmealId;

	@Schema(description = "菜品口味")
	private String dishFlavor;

	@Schema(description = "商品数量")
	private Integer number;

	@Schema(description = "商品单价")
	private BigDecimal amount;
}
