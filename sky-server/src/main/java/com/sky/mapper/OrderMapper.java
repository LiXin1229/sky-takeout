package com.sky.mapper;

import com.sky.entity.Order;
import com.sky.entity.OrderItem;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OrderMapper {
	void addOrder(Order order);

	void addOrderItems(List<OrderItem> orderItemList);
}
