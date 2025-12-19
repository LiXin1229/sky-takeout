package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "接单/派单传递的数据模型")
public class OrderDTO {
	@Schema(description = "订单id")
	@NotNull(message = "订单id不能为空")
	private Long id;

	@Schema(description = "拒单原因")
	private String rejectionReason;

	@Schema(description = "取消原因")
	private String cancelReason;
}
