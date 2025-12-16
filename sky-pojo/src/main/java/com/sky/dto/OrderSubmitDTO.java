package com.sky.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Schema(description = "新增订单传递的数据模型")
public class OrderSubmitDTO implements Serializable {
	@Schema(description = "地址簿ID", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "地址簿ID不能为空")
	private Long addressBookId;

	@Schema(description = "订单金额", example = "19.9")
	private Double amount;

	@Schema(description = "配送状态: 1立即送出 0选择具体时间", example = "1")
	private Integer deliveryStatus;

	@Schema(description = "预计送达时间", example = "2023-05-01 12:00:00", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "预计送达时间不能为空")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime estimatedDeliveryTime;

	@Schema(description = "打包费", example = "3.0", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "打包费不能为空")
	private BigDecimal packAmount;

	@Schema(description = "支付方式", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "支付方式不能为空")
	private Integer payMethod;

	@Schema(description = "备注", example = "无")
	private String remark;

	@Schema(description = "餐具数量状态 1按餐量提供 0选择具体数量", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "餐具数量状态不能为空")
	private Byte tablewareStatus;

	@Schema(description = "餐具数量", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "餐具数量不能为空")
	private Integer tablewareNumber;
}
