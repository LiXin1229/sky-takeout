package com.sky.service.Impl;

import com.sky.constant.MessageConstant;
import com.sky.dto.OrderSubmitDTO;
import com.sky.entity.CartItem;
import com.sky.entity.Dish;
import com.sky.entity.Order;
import com.sky.entity.OrderItem;
import com.sky.mapper.DishMapper;
import com.sky.mapper.OrderMapper;
import com.sky.service.OrderService;
import com.sky.service.ShoppingCartService;
import com.sky.utils.BaseInfoContext;
import com.sky.vo.OrderSubmitVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
	private final OrderMapper orderMapper;
	private final DishMapper dishMapper;
	private final ShoppingCartService shoppingCartService;

	@Transactional
	@Override
	public OrderSubmitVO submit(OrderSubmitDTO orderSubmitDTO) {
		// 判断地址是否存在  (这里假设 address_book 只有 id = 1 的数据)
		if (orderSubmitDTO.getAddressBookId() != 1L) {
			throw new IllegalArgumentException(MessageConstant.ADDRESS_NOT_FOUND);
		}

		// 判断购物车数据是否为空
		List<CartItem> cartItemList = shoppingCartService.getCartItemList();
		// log.info("购物车数据：{}", cartItemList);

		if (cartItemList == null || cartItemList.isEmpty()) {
			throw new IllegalArgumentException(MessageConstant.SHOPPING_CART_EMPTY);
		}

		Long userId = BaseInfoContext.getUserId();
		BigDecimal totalAmount = BigDecimal.ZERO;

		// 生成订单明细列表并统计总金额
		// (1) 批量查询菜品详情
		List<Long> dishIds = cartItemList.stream()
				.map(CartItem::getDishId)
				.distinct() // 去重
				.toList();
		List<Dish> dishes = dishMapper.getDishesByIds(dishIds);
		Map<Long, Dish> dishMap = dishes.stream().collect(Collectors.toMap(Dish::getId, Function.identity()));

		// (2) 组装完整的 cartItemList 信息
		for (CartItem cartItem : cartItemList) {
			Dish dish = dishMap.get(cartItem.getDishId());
			cartItem.setImage(dish.getImage());
			cartItem.setName(dish.getName());
			cartItem.setAmount(dish.getPrice().multiply(BigDecimal.valueOf(cartItem.getNumber())));

			totalAmount = totalAmount.add(cartItem.getAmount()); // 累加总金额
		}
		// log.info("cartItemList: {}", cartItemList);

		// 创建订单实体
		Order order = new Order();
		BeanUtils.copyProperties(orderSubmitDTO, order);
		order.setNumber(UUID.randomUUID().toString().substring(0, 8) + LocalDateTime.now());
		order.setStatus(Order.PENDING_PAYMENT);
		order.setUserId(userId);
		order.setOrderTime(LocalDateTime.now());
		order.setPayStatus(Order.UN_PAID);
		order.setAmount(totalAmount.add(orderSubmitDTO.getPackAmount()));
		order.setPhone("13281179760");
		order.setAddress("北京市东城区东直门");
		order.setConsignee("张三");

		// 插入订单表
		orderMapper.addOrder(order);

		// 创建订单明细实体列表
		List<OrderItem> orderItemList = cartItemList.stream().map(cartItem -> OrderItem.builder()
				.dishId(cartItem.getDishId())
				.number(cartItem.getNumber())
				.dishFlavor(cartItem.getDishFlavor())
				.image(cartItem.getImage())
				.name(cartItem.getName())
				.amount(cartItem.getAmount())
				.orderId(order.getId())
				.build()
		).toList();

		// 插入订单明细表
		orderMapper.addOrderItems(orderItemList);

		// 清空购物车
		shoppingCartService.cleanCart();

		// 返回响应
		return OrderSubmitVO.builder()
				.id(order.getId())
				.orderNumber(order.getNumber())
				.orderAmount(order.getAmount())
				.orderTime(order.getOrderTime())
				.build();
	}
}
