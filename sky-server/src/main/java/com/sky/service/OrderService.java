package com.sky.service;

import com.sky.dto.OrderPageDTO;
import com.sky.dto.OrderPaymentDTO;
import com.sky.dto.OrderSubmitDTO;
import com.sky.vo.OrderPaymentVO;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;
import com.sky.vo.PageQueryVO;

public interface OrderService {
	OrderSubmitVO submit(OrderSubmitDTO orderSubmitDTO);

	OrderPaymentVO payment(OrderPaymentDTO orderPaymentDTO);

	PageQueryVO<OrderVO> getHistoryOrders(OrderPageDTO orderPageDTO);

	OrderVO getOrderDetail(Long id);

	void cancelOrder(Long id);

	void repetition(Long id);
}
