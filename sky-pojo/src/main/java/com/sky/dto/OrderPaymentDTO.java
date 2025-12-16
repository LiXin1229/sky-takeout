package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "支付订单传递的数据模型")
public class OrderPaymentDTO {
	@Schema(description = "订单号", example = "649145eb2025-12-15T21:01:54.444843700")
	@NotBlank(message = "订单号不能为空")
	private String orderNumber;

	@Schema(description = "支付方式: 1微信支付 2支付宝支付", example = "1")
	@NotNull(message = "支付方式不能为空")
	private Integer payMethod;
}
