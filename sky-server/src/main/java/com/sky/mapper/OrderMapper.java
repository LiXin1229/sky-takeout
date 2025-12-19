package com.sky.mapper;

import com.sky.dto.OrderPageDTO;
import com.sky.entity.Order;
import com.sky.entity.OrderItem;
import com.sky.vo.OrderStatisticsVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface OrderMapper {
	void addOrder(Order order);

	void addOrderItems(List<OrderItem> orderItemList);

	List<Order> getOrders(OrderPageDTO orderPageDTO);

	List<OrderItem> getOrderItemListsByOrderIds(List<Long> orderIds);

	@Select("select * from user_order where id = #{id}")
	Order getOrderById(Long id);

	@Select("select * from user_order where number = #{number}")
	Order getOrderByNumber(String number);

	void updateOrder(Order order);

	OrderStatisticsVO getOrderStatusStatistics(Integer toBeConfirmed, Integer confirmed, Integer deliveryInProgress);
}
