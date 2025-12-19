package com.sky.controller.admin;

import com.sky.dto.OrderDTO;
import com.sky.dto.OrderPageDTO;
import com.sky.dto.OrderSubmitDTO;
import com.sky.result.Result;
import com.sky.service.Impl.OrderServiceImpl;
import com.sky.vo.OrderStatisticsVO;
import com.sky.vo.OrderVO;
import com.sky.vo.PageQueryVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/admin/order")
@RequiredArgsConstructor
@Tag(name = "OrderController", description = "订单相关接口")
public class OrderController {
	public final OrderServiceImpl orderService;

	@GetMapping("/conditionSearch")
	@Operation(summary = "分页查询订单")
	public Result<PageQueryVO<OrderVO>> getOrders(@ParameterObject OrderPageDTO orderPageDTO) {
		log.info("查询订单：{}", orderPageDTO);
		return Result.success(orderService.getOrders(orderPageDTO));
	}

	@GetMapping("/details/{id}")
	@Operation(summary = "查询订单详情")
	public Result<OrderVO> getOrderDetail(@PathVariable Long id) {
		log.info("查询订单详情：{}", id);
		return Result.success(orderService.getOrderDetail(id));
	}

	@GetMapping("/statistics")
	@Operation(summary = "查询各个状态的订单数量")
	public Result<OrderStatisticsVO> getStatistics() {
		return Result.success(orderService.getStatistics());
	}

	@PutMapping("/confirm")
	@Operation(summary = "接单")
	public Result<Void> confirmOrder(@RequestBody OrderDTO orderDTO) {
		log.info("接单：{}", orderDTO.getId());
		orderService.confirmOrder(orderDTO.getId());
		return Result.success();
	}

	@PutMapping("/delivery/{id}")
	@Operation(summary = "派送订单")
	public Result<Void> deliveryOrder(@PathVariable Long id) {
		log.info("派送订单：{}", id);
		orderService.deliveryOrder(id);
		return Result.success();
	}

	@PutMapping("/rejection")
	@Operation(summary = "拒单")
	public Result<Void> rejectionOrder(@RequestBody OrderDTO orderDTO) {
		log.info("拒单：{}", orderDTO.getId());
		orderService.rejectionOrder(orderDTO);
		return Result.success();
	}

	@PutMapping("/cancel")
	@Operation(summary = "取消订单")
	public Result<Void> cancelOrder(@RequestBody OrderDTO orderDTO) {
		log.info("取消订单：{}", orderDTO.getId());
		orderService.cancelOrder(orderDTO);
		return Result.success();
	}

	@PutMapping("/complete/{id}")
	@Operation(summary = "完成订单")
	public Result<Void> completeOrder(@PathVariable Long id) {
		log.info("完成订单：{}", id);
		orderService.completeOrder(id);
		return Result.success();
	}
}
