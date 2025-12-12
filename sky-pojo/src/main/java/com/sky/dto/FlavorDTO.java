package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "菜品口味实体类")
public class FlavorDTO implements Serializable {
	@Schema(description = "主键")
	private Long id;

	@Schema(description = "菜品ID", example = "1")
	private Long dishId;

	@Schema(description = "口味名称", example = "辣度")
	@NotBlank(message = "菜品口味名称不能为空")
	@Size(max = 32, message = "菜品口味名称不能超过32个字符")
	private String name;

	@Schema(description = "口味值", example = "微辣")
	@Size(max = 255, message = "菜品口味值不能超过255个字符")
	private String value;
}
