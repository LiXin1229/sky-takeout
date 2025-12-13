package com.sky.controller.admin;

import com.sky.result.Result;
import com.sky.service.ShopService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/admin/shop")
@Tag(name = "ShopController", description = "店铺相关接口")
public class ShopController {
	private final ShopService shopService;
	public ShopController(ShopService shopService) {
		this.shopService = shopService;
	}

	@GetMapping("/status")
	@Operation(summary = "查询营业状态")
	public Result<Integer> getStatus(Long id) {
		if (id == null) {
			id = 1L;
		}
		log.info("查询营业状态: id {}", id);
		return Result.success(shopService.getStatus(id));
	}

	@PutMapping("/{status}")
	@Operation(summary = "设置营业状态")
	public Result<Void> setStatus(@PathVariable Integer status, Long id) {
		if (id == null) {
			id = 1L;
		}
		log.info("设置营业状态：status {}, id {}", status, id);
		shopService.setStatus(status, id);
		return Result.success();
	}
}
