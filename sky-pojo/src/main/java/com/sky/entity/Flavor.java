package com.sky.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "菜品口味实体类")
public class Flavor {
	@Schema(description = "主键")
	private Long id;

	@Schema(description = "菜品ID")
	private Long dishId;

	@Schema(description = "口味名称")
	private String name;

	@Schema(description = "口味值")
	private String value;
}
