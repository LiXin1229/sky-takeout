package com.sky.mapper;

import com.sky.entity.CartItem;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CartMapper {
	List<CartItem> getCartItemListByIds(List<Long> ids);
}
