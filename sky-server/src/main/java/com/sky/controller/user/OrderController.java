package com.sky.controller.user;

import com.sky.dto.OrderDTO;
import com.sky.dto.OrderPageDTO;
import com.sky.dto.OrderPaymentDTO;
import com.sky.dto.OrderSubmitDTO;
import com.sky.result.Result;
import com.sky.service.Impl.OrderServiceImpl;
import com.sky.vo.OrderPaymentVO;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;
import com.sky.vo.PageQueryVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.*;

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

	@PutMapping("/payment")
	@Operation(summary = "支付订单")
	public Result<OrderPaymentVO> payment(@Valid @RequestBody OrderPaymentDTO orderPaymentDTO) {
		log.info("订单支付：{}", orderPaymentDTO);
		return Result.success(orderService.payment(orderPaymentDTO));
	}

	@GetMapping("/historyOrders")
	@Operation(summary = "查询历史订单")
	public Result<PageQueryVO<OrderVO>> getHistoryOrders(@ParameterObject OrderPageDTO orderPageDTO) {
		log.info("查询历史订单：{}", orderPageDTO);
		return Result.success(orderService.getOrders(orderPageDTO));
	}

	@GetMapping("/orderDetail/{id}")
	@Operation(summary = "查询订单详情")
	public Result<OrderVO> getOrderDetail(@PathVariable Long id) {
		log.info("查询订单详情：{}", id);
		return Result.success(orderService.getOrderDetail(id));
	}

	@PutMapping("/cancel/{id}")
	@Operation(summary = "取消订单")
	public Result<Void> cancelOrder(@PathVariable Long id) {
		log.info("取消订单：{}", id);
		orderService.cancelOrder(OrderDTO.builder().id(id).build());
		return Result.success();
	}

	@PostMapping("/repetition/{id}")
	@Operation(summary = "再来一单")
	public Result<Void> repetition(@PathVariable Long id) {
		log.info("再来一单：{}", id);
		orderService.repetition(id);
		return Result.success();
	}

	@GetMapping("/reminder/{id}")
	@Operation(summary = "催单")
	public Result<Void> remindOrder(@PathVariable Long id) {
		log.info("催单：{}", id);
		orderService.remindOrder(id);
		return Result.success();
	}
}
