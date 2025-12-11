package com.sky.controller.admin;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageDTO;
import com.sky.entity.Category;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import com.sky.vo.PageQueryVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/admin/category")
@SecurityRequirement(name = "token")
@Tag(name = "CategoryController", description = "分类相关接口") // 指定 knife4j 的接口类名称
public class CategoryController {
	private final CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	// 分页查询
	@GetMapping("/page")
	@Operation(summary = "分页查询")
	public Result<PageQueryVO<Category>> getCategories(@ParameterObject CategoryPageDTO categoryPageDTO) {
		log.info("分页查询，参数：{}", categoryPageDTO);
		PageQueryVO<Category> pageQueryVO = categoryService.getCategories(categoryPageDTO);
		return Result.success(pageQueryVO);
	}

	// 新增分类
	@PostMapping
	@Operation(summary = "新增分类")
	public Result<Void> addCategory(@Valid @RequestBody CategoryDTO categoryDTO) {
		log.info("新增分类，参数：{}", categoryDTO);
		categoryService.addCategory(categoryDTO);
		return Result.success();
	}

	// 修改分类
	@PutMapping
	@Operation(summary = "修改分类")
	public Result<Void> updateCategory(@Valid @RequestBody CategoryDTO categoryDTO) {
		log.info("修改分类，参数：{}", categoryDTO);
		categoryService.updateCategory(categoryDTO);
		return Result.success();
	}

	// 启用、禁用分类
	@PostMapping("/status/{status}")
	@Operation(summary = "启用/禁用分类")
	public Result<Void> setStatus(@PathVariable Integer status, Long id) {
		log.info("启用/禁用分类，参数：{}", status);
		categoryService.setEmployeeStatus(status, id);
		return Result.success();
	}

	// 根据类型查询分类
	@GetMapping("/list")
	@Operation(summary = "根据类型查询分类")
	public Result<List<Category>> getCategoriesByType(Integer type) {
		log.info("根据类型查询分类，参数：{}", type);
		List<Category> categories = categoryService.getCategoriesByType(type);
		return Result.success(categories);
	}

	// 根据id删除分类
	@DeleteMapping
	@Operation(summary = "根据id删除分类")
	public Result<Void> deleteCategory(Long id) {
		log.info("根据id删除分类，参数：{}", id);
		categoryService.deleteCategory(id);
		return Result.success();
	}
}
