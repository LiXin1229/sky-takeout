package com.sky.controller.admin;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageDTO;
import com.sky.entity.Dish;
import com.sky.result.Result;
import com.sky.service.Impl.DishServiceImpl;
import com.sky.vo.DishVO;
import com.sky.vo.PageQueryVO;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/admin/dish")
@Tag(name = "DishController", description = "菜品相关接口")
public class DishController {
	private final DishServiceImpl dishService;
	public DishController(DishServiceImpl dishService) {
		this.dishService = dishService;
	}

	@GetMapping("/page")
	@Schema(description = "分页查询菜品")
	public Result<PageQueryVO<DishVO>> getDishes(@ParameterObject DishPageDTO dishPageDTO) {
		log.info("分页查询菜品，参数：{}", dishPageDTO);
		PageQueryVO<DishVO> pageQueryVO = dishService.getDishes(dishPageDTO);
		return Result.success(pageQueryVO);
	}

	@GetMapping("/{id}")
	@Schema(description = "根据ID查询菜品")
	public Result<DishVO> getDishById(@PathVariable Long id) {
		log.info("根据ID查询菜品，参数：{}", id);
		DishVO dishVO = dishService.getDishById(id);
		return Result.success(dishVO);
	}

	@PostMapping
	@Schema(description = "新增菜品")
	public Result<Void> addDish(@Valid @RequestBody DishDTO dishDTO) {
		log.info("新增菜品，参数：{}", dishDTO);
		dishService.addDish(dishDTO);
		return Result.success();
	}

	@PutMapping
	@Schema(description = "修改菜品")
	public Result<Void> updateDish(@Valid @RequestBody DishDTO dishDTO) {
		log.info("修改菜品，参数：{}", dishDTO);
		dishService.updateDish(dishDTO);
		return Result.success();
	}

	@DeleteMapping
	@Schema(description = "删除菜品")
	public Result<Void> deleteDishes(@RequestParam @NotEmpty(message = "菜品ID列表不能为空") List<Long> ids) {
		log.info("删除菜品，参数：{}", ids);
		dishService.deleteDishes(ids);
		return Result.success();
	}

	@PostMapping("/status/{status}")
	@Schema(description = "起售、停售菜品")
	public Result<Void> updateDishStatus(@PathVariable Integer status, @RequestParam @NotNull(message = "菜品ID不能为空") Long id) {
		log.info("起售、停售菜品，参数：{}", status);
		dishService.updateDishStatus(status, id);
		return Result.success();
	}
}
