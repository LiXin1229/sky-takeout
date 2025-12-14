package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.CategoryPageDTO;
import com.sky.entity.Category;
import com.sky.enums.OperationType;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {
	// 分页查询
	List<Category> getCategories(CategoryPageDTO categoryPageDTO);

	// 新增分类
	@AutoFill(OperationType.INSERT)
	void addCategory(Category category);

	// 修改分类
	@AutoFill(OperationType.UPDATE)
	void updateCategory(Category category);

	// 根据id删除分类
	@Delete("delete from category where id = #{id}")
	void deleteCategory(Long id);
}
