package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "新增分类传递的数据模型")
public class CategoryDTO implements Serializable {
	@Schema(description = "分类ID")
	@NotNull(message = "分类ID不能为空")
	private Long id;

	@Schema(description = "分类名称", example = "川菜", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "分类名称不能为空")
	private String name;

	@Schema(description = "排序，按照升序排序", example = "0")
	private Integer sort = 0;

	@Schema(description = "分类类型（1：菜品分类，2：套餐分类）", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "分类类型不能为空")
	private Integer type;
}
