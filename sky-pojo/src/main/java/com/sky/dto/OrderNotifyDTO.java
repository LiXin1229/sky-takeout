package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "ws 订单通知的数据模型")
public class OrderNotifyDTO {
	public static final Integer ORDER_NOTIFY = 1;
	public static final Integer REMIND_NOTIFY = 2;

	@Schema(description = "通知类型 1:来单通知 2:催单")
	private Integer type;

	@Schema(description = "订单id")
	private Long orderId;

	@Schema(description = "通知内容")
	private String content;
}
