package com.sky.vo;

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
@Schema(description = "查询各个状态的订单数量返回的数据模型")
public class OrderStatisticsVO implements Serializable {
	@Schema(description = "待接单数量")
	private Integer toBeConfirmed;

	@Schema(description = "待派单数量")
	private Integer confirmed;

	@Schema(description = "派送中数量")
	private Integer deliveryInProgress;
}
