package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "新增分类传递的数据模型")
public class CategoryDTO {
	@Schema(description = "分类ID")
	private Long id;

	@Schema(description = "分类名称", example = "川菜", requiredMode = Schema.RequiredMode.REQUIRED)
	private String name;

	@Schema(description = "排序，按照升序排序", example = "0", requiredMode = Schema.RequiredMode.REQUIRED)
	private Integer sort;

	@Schema(description = "分类类型（1：菜品分类，2：套餐分类）", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
	private Integer type;
}
