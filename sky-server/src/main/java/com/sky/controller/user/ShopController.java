package com.sky.controller.user;

import com.sky.result.Result;
import com.sky.service.ShopService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController("userShopController")
@RequestMapping("/user/shop")
@Tag(name = "ShopController(user)", description = "(用户)店铺相关接口")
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
		log.info("(用户)查询营业状态: id {}", id);
		return Result.success(shopService.getStatus(id));
	}
}
