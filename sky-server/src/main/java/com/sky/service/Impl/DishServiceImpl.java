package com.sky.service.Impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.exception.IllegalArgumentException;
import com.sky.dto.DishDTO;
import com.sky.dto.DishPageDTO;
import com.sky.entity.Dish;
import com.sky.entity.Flavor;
import com.sky.exception.MissingParameterException;
import com.sky.mapper.DishMapper;
import com.sky.service.DishService;
import com.sky.vo.DishVO;
import com.sky.vo.PageQueryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Slf4j
@Service
public class DishServiceImpl implements DishService {
	private final DishMapper dishMapper;

	public DishServiceImpl(DishMapper dishMapper) {
		this.dishMapper = dishMapper;
	}

	@Override
	public PageQueryVO<DishVO> getDishes(DishPageDTO dishPageDTO) {
		PageHelper.startPage(dishPageDTO.getPage(), dishPageDTO.getPageSize());
		List<DishVO> categories = dishMapper.getDishes(dishPageDTO); // 普通查询方法
		PageInfo<DishVO> pageInfo = new PageInfo<>(categories);
		return new PageQueryVO<>(pageInfo.getTotal(), pageInfo.getList());
	}

	@Transactional
	@Override
	public DishVO getDishById(Long id) {
		DishVO dishVO = dishMapper.getDishById(id);
		List<Flavor> flavors = dishMapper.getFlavorsByDishId(id);
		dishVO.setFlavors(flavors);
		return dishMapper.getDishById(id);
	}

	@Transactional
	@Override
	public void addDish(DishDTO dishDTO) {
		Dish dish = new Dish();
		BeanUtils.copyProperties(dishDTO, dish);
		dish.setStatus(StatusConstant.DISABLE);

		// 添加菜品获取菜品ID
		dishMapper.addDish(dish);
		// log.info("添加菜品成功，菜品ID：{}", dish.getId());

		// 添加菜品口味
		if (dishDTO.getFlavors() != null && !dishDTO.getFlavors().isEmpty()) {
			dishMapper.addDishFlavors(
					dishDTO.getFlavors().stream()
					.map(dto -> {
						Flavor flavor = new Flavor();
						flavor.setDishId(dish.getId()); // 关键：关联到刚插入的菜品
						flavor.setName(dto.getName());
						flavor.setValue(dto.getValue());
						return flavor;
					}).toList());
		}
	}

	@Transactional
	@Override
	public void updateDish(DishDTO dishDTO) {
		if (dishDTO.getId() == null) {
			throw new MissingParameterException(MessageConstant.DISH_ID_NOT_NULL);
		}

		Dish dish = new Dish();
		BeanUtils.copyProperties(dishDTO, dish);

		// 修改菜品
		dishMapper.updateDish(dish);

		// 删除原有菜品口味
		dishMapper.deleteDishFlavors(List.of(dish.getId()));

		// 添加新的菜品口味
		if (dishDTO.getFlavors() != null && !dishDTO.getFlavors().isEmpty()) {
			List<Flavor> flavors = dishDTO.getFlavors().stream().map(dto -> {
				Flavor flavor = new Flavor();
				flavor.setDishId(dish.getId());
				flavor.setName(dto.getName());
				flavor.setValue(dto.getValue());
				return flavor;
			}).toList();
			log.info("添加新的菜品口味：{}", flavors);
			dishMapper.addDishFlavors(flavors);
		}
	}

	@Override
	public void updateDishStatus(Integer status, Long id) {
		if (!Objects.equals(status, StatusConstant.ENABLE) && !Objects.equals(status, StatusConstant.DISABLE)) {
			throw new IllegalArgumentException(MessageConstant.ILLEGAL_STATUS);
		}

		dishMapper.updateDishStatus(status, id);
	}

	@Transactional
	@Override
	public void deleteDishes(List<Long> ids) {
		// 删除菜品
		dishMapper.deleteDishes(ids);

		// 删除菜品口味
		dishMapper.deleteDishFlavors(ids);
	}
}
