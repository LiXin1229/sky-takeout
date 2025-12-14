package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageDTO;
import com.sky.vo.DishVO;
import com.sky.vo.PageQueryVO;

import java.util.List;

public interface DishService {
	PageQueryVO<DishVO> getDishes(DishPageDTO dishPageDTO);

	List<DishVO> getDishesByCategoryId(Long categoryId);

	DishVO getDishById(Long id);

	void addDish(DishDTO dishDTO);

	void updateDish(DishDTO dishDTO);

	void updateDishStatus(Integer status, Long id);

	void deleteDishes(List<Long> ids);
}
