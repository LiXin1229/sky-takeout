package com.sky.service;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageDTO;
import com.sky.entity.Category;
import com.sky.vo.PageQueryVO;

import java.util.List;

public interface CategoryService {
	// 分页查询
	PageQueryVO<Category> getCategories(CategoryPageDTO categoryPageDTO);

	// 新增分类
	void addCategory(CategoryDTO categoryDTO);

	// 修改分类
	void updateCategory(CategoryDTO categoryDTO);

	// 启用、禁用分类
	void setEmployeeStatus(Integer status, Long id);

	// 根据类型查询分类
	List<Category> getCategoriesByType(Integer type);

	// 根据id删除分类
	void deleteCategory(long id);
}
