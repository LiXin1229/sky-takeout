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
@Schema(description = "分页查询菜品传递的数据模型")
public class DishPageDTO implements Serializable {
	@Schema(description = "页码", example = "1")
	private Integer page = 1;

	@Schema(description = "每页记录数", example = "10")
	private Integer pageSize = 10;

	@Schema(description = "菜品名称", example = "石锅鸡")
	private String name;

	@Schema(description = "分类ID", example = "1")
	private Long categoryId;

	@Schema(description = "状态", example = "1")
	private Integer status;
}
