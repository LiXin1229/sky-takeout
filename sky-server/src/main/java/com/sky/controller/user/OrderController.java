package com.sky.controller.user;

import com.sky.dto.OrderSubmitDTO;
import com.sky.result.Result;
import com.sky.service.Impl.OrderServiceImpl;
import com.sky.vo.OrderSubmitVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController("UserOrderController")
@RequestMapping("/user/order")
@RequiredArgsConstructor
@Tag(name = "OrderController(user)", description = "订单相关接口")
public class OrderController {
	private final OrderServiceImpl orderService;

	@PostMapping("/submit")
	@Operation(summary = "用户下单")
	public Result<OrderSubmitVO> submit(@Valid @RequestBody OrderSubmitDTO orderDTO) {
		log.info("用户下单：{}", orderDTO);
		return Result.success(orderService.submit(orderDTO));
	}
}
