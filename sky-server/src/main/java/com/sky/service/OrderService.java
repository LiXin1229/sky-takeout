package com.sky.service;

import com.sky.dto.OrderDTO;
import com.sky.dto.OrderPageDTO;
import com.sky.dto.OrderPaymentDTO;
import com.sky.dto.OrderSubmitDTO;
import com.sky.entity.Order;
import com.sky.vo.*;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderService {
	OrderSubmitVO submit(OrderSubmitDTO orderSubmitDTO);

	void updateOrder(Order order);

	OrderPaymentVO payment(OrderPaymentDTO orderPaymentDTO);

	OrderVO getOrderDetail(Long id);

	void cancelOrder(OrderDTO orderDTO);

	void repetition(Long id);

	PageQueryVO<OrderVO> getOrders(OrderPageDTO orderPageDTO);

	OrderStatisticsVO getStatistics();

	void confirmOrder(Long id);

	void deliveryOrder(Long id);

	void rejectionOrder(OrderDTO orderDTO);

	void completeOrder(Long id);

	List<Order> findTimeoutOrders(LocalDateTime timeoutTime);

	void remindOrder(Long id);
}
