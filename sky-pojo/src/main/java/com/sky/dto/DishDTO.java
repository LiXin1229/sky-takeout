package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Data
@Schema(description = "新增菜品/修改菜品传递的数据模型")
public class DishDTO implements Serializable {
	@Schema(description = "菜品ID")
	private Long id;

	@Schema(description = "菜品名称", example = "牛排", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "菜品名称不能为空")
	private String name;

	@Schema(description = "分类ID", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "分类ID不能为空")
	private Long categoryId;

	@Schema(description = "菜品描述", example = "")
	private String description;

	@Schema(description = "菜品口味", example = "")
	@Valid
	private List<FlavorDTO> flavors;

	@Schema(description = "图片", example = "2025/12/5abac42f-0fdb-4291-93c3-1c17cc7933b1.png")
	@NotBlank(message = "图片不能为空")
	private String image;

	@Schema(description = "价格", example = "9.15", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotNull(message = "价格不能为空")
	private BigDecimal price;

	@Schema(description = "菜品状态：1为起售，0为停售", example = "1")
	private Integer status;
}
