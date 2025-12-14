package com.sky.controller.user;

import com.sky.entity.Category;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController("CategoryController")
@RequestMapping("/user/category")
@Tag(name = "CategoryController(user)", description = "分类相关接口")
public class CategoryController {
	private final CategoryService categoryService;
	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	@GetMapping("/list")
	@Operation(summary = "查询分类列表")
	public Result<List<Category>> getCategories(@ParameterObject Integer type) {
		return Result.success(categoryService.getCategoriesByType(type));
	}
}
