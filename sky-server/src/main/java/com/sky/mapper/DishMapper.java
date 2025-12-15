package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.DishPageDTO;
import com.sky.entity.Dish;
import com.sky.entity.Flavor;
import com.sky.enums.OperationType;
import com.sky.vo.DishVO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DishMapper {
	List<DishVO> getDishes(DishPageDTO dishPageDTO);

	DishVO getDishById(Long id);

	List<Dish> getDishesByIds(List<Long> ids);

	@Select("select * from dish_flavor where dish_id = #{dishId}")
	List<Flavor> getFlavorsByDishId(Long dishId);

	@Options(useGeneratedKeys = true, keyProperty = "id")
	@Insert("insert into dish (name, category_id, price, status, create_time, update_time, create_user, update_user, image, description) " +
			"values (#{name}, #{categoryId}, #{price}, #{status}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser}, #{image}, #{description})")
	@AutoFill(OperationType.INSERT)
	void addDish(Dish dish);

	@Update("update dish set name = #{name}, category_id = #{categoryId}, price = #{price}, status = #{status}, update_time = #{updateTime}," +
			"update_user = #{updateUser}, image = #{image}, description = #{description} where id = #{id}")
	@AutoFill(OperationType.UPDATE)
	void updateDish(Dish dish);

	@Update("update dish set status = #{status} where id = #{id}")
	void updateDishStatus(Integer status, Long id);

	void addDishFlavors(List<Flavor> flavors);

	void deleteDishes(List<Long> ids);

	void deleteDishFlavors(List<Long> ids);
}
