package com.sky.controller.user;

import com.sky.result.Result;
import com.sky.service.Impl.DishServiceImpl;
import com.sky.vo.DishVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController("DishController")
@RequestMapping("/user/dish")
@Tag(name = "DishController(user)", description = "菜品相关接口")
public class DishController {
	private final DishServiceImpl dishService;
	public DishController(DishServiceImpl dishService) {
		this.dishService = dishService;
	}

	@GetMapping("/list")
	@Operation(summary = "根据分类id查询菜品")
	public Result<List<DishVO>> getDishesByCategoryId(@Valid @NotNull(message = "分类ID不能为空") Long categoryId) {
		log.info("根据分类id查询菜品，参数：{}", categoryId);
		return Result.success(dishService.getDishesByCategoryId(categoryId));
	}
}
