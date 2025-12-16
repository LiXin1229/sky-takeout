package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "分页查询历史订单传递的数据模型")
public class OrderPageDTO implements Serializable {
	@Schema(description = "页码", example = "1")
	private Integer page = 1;

	@Schema(description = "每页记录数", example = "10")
	private Integer pageSize = 10;

	@Schema(description = "订单状态：1待付款 2待接单 3已接单 4派送中 5已完成 6已取消", example = "1")
	private Integer status;
}
