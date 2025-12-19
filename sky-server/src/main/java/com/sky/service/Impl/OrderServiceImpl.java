package com.sky.service.Impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sky.constant.MessageConstant;
import com.sky.dto.*;
import com.sky.entity.*;
import com.sky.exception.OrderMistakeException;
import com.sky.mapper.DishMapper;
import com.sky.mapper.OrderMapper;
import com.sky.service.OrderService;
import com.sky.service.ShoppingCartService;
import com.sky.utils.BaseInfoContext;
import com.sky.vo.*;
import com.sky.websocket.MyWebSocketHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
	private final OrderMapper orderMapper;
	private final DishMapper dishMapper;
	private final ShoppingCartService shoppingCartService;
	private final MyWebSocketHandler webSocketHandler;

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

	@Transactional
	@Override
	public OrderPaymentVO payment(OrderPaymentDTO orderPaymentDTO) {
		// 当前登录用户id
		// Long userId = BaseContext.getCurrentId();
		// User user = userMapper.getById(userId);

		// 调用微信支付接口，生成预支付交易单
		// JSONObject jsonObject = weChatPayUtil.pay(
		// ordersPaymentDTO.getOrderNumber(), // 商户订单号
		// new BigDecimal(0.01), // 支付金额，单位 元
		// "苍穹外卖订单", // 商品描述
		// user.getOpenid() // 微信用户的openid
		// );

		// if (jsonObject.getString("code") != null &&
		// jsonObject.getString("code").equals("ORDERPAID")) {
		// throw new OrderBusinessException("该订单已支付");
		// }

		// OrderPaymentVO vo = jsonObject.toJavaObject(OrderPaymentVO.class);
		// vo.setPackageStr(jsonObject.getString("package"));

		// 直接调用paySuccess方法，模拟支付成功 (应该由微信后台调用)
		paySuccess(orderPaymentDTO.getOrderNumber());

		return OrderPaymentVO.builder()
				.nonceStr("63373990927467812673")
				.paySign("Hue9ejhHIOUhG72sa9hhPJjqSA1JK19")
				.timeStamp(String.valueOf(System.currentTimeMillis()))
				.signType("REA")
				.packageStr("package")
				.build();
	}

	// 支付成功
	@Transactional
	public void paySuccess(String orderNumber) {
		// 根据订单id更新订单的状态、支付状态、结账时间
		Order order = orderMapper.getOrderByNumber(orderNumber);
		order.setStatus(Order.TO_BE_CONFIRMED); // 待接单
		order.setPayStatus(Order.PAID); // 已支付
		order.setCheckoutTime(LocalDateTime.now());

		// 更新订单
		orderMapper.updateOrder(order);

		webSocketHandler.notifyOrderForAdmin(OrderNotifyDTO
				.builder()
				.orderId(order.getId())
				.type(OrderNotifyDTO.ORDER_NOTIFY)
				.content("订单号: " + order.getNumber())
				.build());
	}

	@Transactional
	@Override
	public PageQueryVO<OrderVO> getOrders(OrderPageDTO orderPageDTO) {
		PageHelper.startPage(orderPageDTO.getPage(), orderPageDTO.getPageSize());
		List<Order> orderListPages = orderMapper.getOrders(orderPageDTO);
		PageInfo<Order> pageInfo = new PageInfo<>(orderListPages);

		// 获取 order 列表
		List<Order> orderList = pageInfo.getList();

		// 通过 order 的 ids 查询所有 order 的 orderDetailList
		List<Long> orderIds = orderList.stream().map(Order::getId).toList();

		List<OrderItem> OrderItemList = new ArrayList<>();
		if (!orderIds.isEmpty()) {
			OrderItemList = orderMapper.getOrderItemListsByOrderIds(orderIds);
		}
		// log.info("查询历史订单 orderDetailList：{}", OrderItemList);

		Map<Long, List<OrderItem>> orderDetailListMap = OrderItemList.stream().collect(Collectors.groupingBy(OrderItem::getOrderId));

		List<OrderVO> orderVOList = orderList.stream().map(order -> {
			OrderVO orderVO = new OrderVO();
			BeanUtils.copyProperties(order, orderVO);

			List<OrderItem> orderDetailList = orderDetailListMap.getOrDefault(order.getId(), Collections.emptyList());
			orderVO.setOrderDetailList(orderDetailList.stream().map(orderItem -> {
				OrderItemVO orderItemVO = new OrderItemVO();
				BeanUtils.copyProperties(orderItem, orderItemVO);
				return orderItemVO;
			}).toList());
			orderVO.setOrderDishes(getOrderDishesStr(orderVO));

			return orderVO;
		}).toList();
		// log.info("查询历史订单 orderVOList: {}", orderVOList);

		return new PageQueryVO<>(pageInfo.getTotal(), orderVOList);
	}

	@Transactional
	@Override
	public OrderVO getOrderDetail(Long id) {
		if (id == null) {
			throw new IllegalArgumentException(MessageConstant.MISSING_REQUIRED_PARAMETER_ERROR);
		}

		Order order = orderMapper.getOrderById(id);
		if (order == null) {
			throw new OrderMistakeException(MessageConstant.ORDER_FOUND_ERROR);
		}
		// log.info("查询订单详情 order: {}", order);

		List<OrderItem> orderItemList = orderMapper.getOrderItemListsByOrderIds(List.of(order.getId()));

		if (orderItemList == null || orderItemList.isEmpty()) {
			throw new OrderMistakeException(MessageConstant.ORDER_FOUND_ERROR);
		}

		OrderVO orderVO = new OrderVO();
		BeanUtils.copyProperties(order, orderVO);
		orderVO.setOrderDetailList(orderItemList.stream().map(orderItem -> {
			OrderItemVO orderItemVO = new OrderItemVO();
			BeanUtils.copyProperties(orderItem, orderItemVO);
			// orderVO.setOrderDishes(orderVO.getOrderDishes() != null ?  orderVO.getOrderDishes() : " " + " " + orderItemVO.getName() +
			// 		"（" + orderItemVO.getDishFlavor() + "）");
			return orderItemVO;
		}).toList());
		orderVO.setOrderDishes(getOrderDishesStr(orderVO));
		// log.info("查询订单详情 orderVO: {}", orderVO);

		return orderVO;
	}

	private String getOrderDishesStr(OrderVO orderVO) {
		if (orderVO.getOrderDetailList() == null) return null;

		// 将每一条订单菜品信息拼接为字符串（格式：宫保鸡丁*3；）
		List<String> orderDishList = orderVO.getOrderDetailList().stream()
				.map(x -> x.getName() + " * " + x.getNumber() + ";")
				.toList();

		// 将该订单对应的所有菜品信息拼接在一起
		String str = String.join(" ", orderDishList);
		return str.substring(0, str.length() - 1);
	}

	@Override
	public void updateOrder(Order order) {
		orderMapper.updateOrder(order);
	}

	@Transactional
	@Override
	public void cancelOrder(OrderDTO orderDTO) {
		if (orderDTO.getId() == null) {
			throw new IllegalArgumentException(MessageConstant.MISSING_REQUIRED_PARAMETER_ERROR);
		}

		Order order = orderMapper.getOrderById(orderDTO.getId());

		// if (order.getStatus() > 2) { // 订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消
		// 	throw new OrderMistakeException(MessageConstant.ORDER_STATUS_ERROR);
		// }

		if (Objects.equals(order.getPayStatus(), Order.PAID)) {
			// 调用微信支付退款接口
			// weChatPayUtil.refund(
			// 		ordersDB.getNumber(), // 商户订单号
			// 		ordersDB.getNumber(), // 商户退款单号
			// 		new BigDecimal(0.01), // 退款金额，单位 元
			// 		new BigDecimal(0.01));// 原订单金额

			order.setPayStatus(Order.REFUND); // 退款
		}

		// 取消订单
		order.setStatus(Order.CANCELLED);
		order.setCancelTime(LocalDateTime.now());
		order.setCancelReason(orderDTO.getCancelReason() != null ? orderDTO.getCancelReason() :MessageConstant.USER_CANCEL_ORDER);
		orderMapper.updateOrder(order);
	}

	@Override
	public void repetition(Long id) {

	}

	// @Override
	// public PageQueryVO<OrderVO> getOrders(OrderPageDTO ordersPageDTO) {
	// 	PageHelper.startPage(ordersPageDTO.getPage(), ordersPageDTO.getPageSize());
	// 	List<Order> orderListPages = orderMapper.getOrders(ordersPageDTO);
	// 	PageInfo<Order> pageInfo = new PageInfo<>(orderListPages);
	//
	// 	List<OrderVO> orderVOList = pageInfo.getList().stream().map(order -> {
	// 		OrderVO orderVO = new OrderVO();
	// 		BeanUtils.copyProperties(order, orderVO);
	// 		return orderVO;
	// 	}).toList();
	// 	return new PageQueryVO<>(pageInfo.getTotal(), orderVOList);
	// }

	@Override
	public OrderStatisticsVO getStatistics() {
		return orderMapper.getOrderStatusStatistics(Order.TO_BE_CONFIRMED, Order.CONFIRMED, Order.DELIVERY_IN_PROGRESS);
	}

	@Override
	public void confirmOrder(Long id) {
		Order order = Order.builder().id(id).status(Order.CONFIRMED).build();
		orderMapper.updateOrder(order);
	}

	@Transactional
	@Override
	public void deliveryOrder(Long id) {
		Order order = orderMapper.getOrderById(id);

		if (order == null || !Objects.equals(order.getStatus(), Order.CONFIRMED)) {
			throw new OrderMistakeException(MessageConstant.ORDER_OPERATION_ERROR);
		}

		order.setStatus(Order.DELIVERY_IN_PROGRESS);
		orderMapper.updateOrder(order);
	}

	@Transactional
	@Override
	public void rejectionOrder(OrderDTO orderDTO) {
		if (orderDTO.getId() == null || orderDTO.getRejectionReason() == null) {
			throw new IllegalArgumentException(MessageConstant.MISSING_REQUIRED_PARAMETER_ERROR);
		}

		Order order = orderMapper.getOrderById(orderDTO.getId());

		if (order == null || !Objects.equals(order.getStatus(), Order.TO_BE_CONFIRMED)) {
			throw new OrderMistakeException(MessageConstant.ORDER_OPERATION_ERROR);
		}

		// 如果为已支付的订单，则需要调用微信支付退款
		if (Objects.equals(order.getPayStatus(), Order.PAID)) {
			// 调用微信支付退款接口
			// weChatPayUtil.refund(
			// 		ordersDB.getNumber(), // 商户订单号
			// 		ordersDB.getNumber(), // 商户退款单号
			// 		new BigDecimal(String.valueOf(order.getAmount())), // 退款金额，单位 元
			// 		new BigDecimal(String.valueOf(order.getAmount())));// 原订单金额

			order.setPayStatus(Order.REFUND); // 退款
		}

		order.setStatus(Order.CANCELLED);
		order.setCancelTime(LocalDateTime.now());
		order.setCancelReason(orderDTO.getRejectionReason());
		orderMapper.updateOrder(order);
	}

	@Override
	public void completeOrder(Long id) {
		Order order = orderMapper.getOrderById(id);

		if (order == null || !Objects.equals(order.getStatus(), Order.DELIVERY_IN_PROGRESS)) {
			throw new OrderMistakeException(MessageConstant.ORDER_OPERATION_ERROR);
		}

		order.setStatus(Order.COMPLETED);
		order.setDeliveryTime(LocalDateTime.now());
		orderMapper.updateOrder(order);
	}

	@Override
	public List<Order> findTimeoutOrders(LocalDateTime timeoutTime) {
		OrderPageDTO orderPageDTO = OrderPageDTO.builder().status(Order.PENDING_PAYMENT).endTime(timeoutTime).build();
		return orderMapper.getOrders(orderPageDTO);
	}

	@Override
	public void remindOrder(Long id) {
		Order order = orderMapper.getOrderById(id);

		if (order == null) {
			throw new OrderMistakeException(MessageConstant.ORDER_OPERATION_ERROR);
		}

		// 支付后一分钟
		LocalDateTime timeOutTime = order.getOrderTime().plusMinutes(1);

		if (Objects.equals(order.getPayStatus(), Order.PAID) // 已支付
				&& Objects.equals(order.getStatus(), Order.TO_BE_CONFIRMED) // 待接单
				&& LocalDateTime.now().isAfter(timeOutTime) // 下单时间超过一分钟
		) {
			webSocketHandler.notifyOrderForAdmin(OrderNotifyDTO
					.builder()
					.orderId(order.getId())
					.type(OrderNotifyDTO.REMIND_NOTIFY)
					.content("订单号: " + order.getNumber())
					.build());
		}
	}
}
