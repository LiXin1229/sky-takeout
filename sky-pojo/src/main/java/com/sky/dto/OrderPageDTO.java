package com.sky.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "分页查询订单传递的数据模型")
public class OrderPageDTO implements Serializable {
	@Schema(description = "页码", example = "1")
	private Integer page = 1;

	@Schema(description = "每页记录数", example = "10")
	private Integer pageSize = 10;

	@Schema(description = "订单号", example = "649145eb2025-12-15T21:01:54.444843700")
	private String number;

	@Schema(description = "手机号", example = "13800138001")
	private String phone;

	@Schema(description = "订单状态: 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消", example = "1")
	private Integer status;

	@Schema(description = "开始时间", example = "2024-12-15T21:01:54.444843700")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime beginTime;

	@Schema(description = "结束时间", example = "2024-12-15T21:01:54.444843700")
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime endTime;
}
