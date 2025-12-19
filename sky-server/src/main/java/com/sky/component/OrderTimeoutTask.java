package com.sky.component;

import com.sky.entity.Order;
import com.sky.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderTimeoutTask {
	private final OrderService orderService;

	private final static Long ORDER_TIMEOUT_MINUTES = 15L;

	@Scheduled(cron = "0 */1 * * * ?")
	@Transactional
	public void handleTimeoutOrders() {
		// 计算超时时间点：当前时间 - 15分钟
		LocalDateTime timeoutTime = LocalDateTime.now().minusMinutes(ORDER_TIMEOUT_MINUTES);

		// 查询所有【待付款】且【下单时间早于超时时间点】的订单
		List<Order> timeoutOrders = orderService.findTimeoutOrders(timeoutTime);

		for (Order order : timeoutOrders) {
			// 更新订单状态为“已取消”
			order.setStatus(Order.CANCELLED);
			order.setCancelTime(LocalDateTime.now());
			order.setCancelReason("订单超时未支付");

			orderService.updateOrder(order);
		}

		if (!timeoutOrders.isEmpty()) {
			log.info("自动取消 {} 个超时订单", timeoutOrders.size());
		}
	}
}
