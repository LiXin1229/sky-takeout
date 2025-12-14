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
@Schema(description = "分页查询分类传递的数据模型")
public class CategoryPageDTO implements Serializable {
	@Schema(description = "页码", example = "1")
	private Integer page = 1;

	@Schema(description = "每页记录数", example = "10")
	private Integer pageSize = 10;

	@Schema(description = "分类名称", example = "传统主食")
	private String name;

	@Schema(description = "分类类型：1为菜品分类，2为套餐分类", example = "1")
	private Integer type;

	@Schema(description = "状态", example = "1")
	private Integer status;
}
