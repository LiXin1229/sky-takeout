package com.sky.entity;

import com.sky.dto.FlavorDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Schema(description = "菜品实体类")
public class Dish extends BaseEntity{
	@Schema(description = "菜品ID")
	private Long id;

	@Schema(description = "菜品名称", example = "牛排", requiredMode = Schema.RequiredMode.REQUIRED)
	private String name;

	@Schema(description = "分类ID", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
	private Long categoryId;

	@Schema(description = "菜品描述", example = "")
	private String description;

	@Schema(description = "菜品口味", example = "")
	private List<Flavor> flavors;

	@Schema(description = "图片", example = "2025/12/5abac42f-0fdb-4291-93c3-1c17cc7933b1.png")
	private String image;

	@Schema(description = "价格", example = "9.15", requiredMode = Schema.RequiredMode.REQUIRED)
	private BigDecimal price;

	@Schema(description = "菜品状态：1为起售，0为停售", example = "1")
	private Integer status;
}
