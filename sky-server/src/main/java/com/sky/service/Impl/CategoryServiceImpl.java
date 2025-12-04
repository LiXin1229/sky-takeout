package com.sky.service.Impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageDTO;
import com.sky.entity.Category;
import com.sky.exception.DuplicateException;
import com.sky.exception.MissingParameterException;
import com.sky.mapper.CategoryMapper;
import com.sky.service.CategoryService;
import com.sky.utils.UserContext;
import com.sky.vo.PageQueryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class CategoryServiceImpl implements CategoryService {
	private final CategoryMapper categoryMapper;

	public CategoryServiceImpl(CategoryMapper categoryMapper) {
		this.categoryMapper = categoryMapper;
	}

	@Override
	public PageQueryVO<Category> getCategories(CategoryPageDTO categoryPageDTO) {
		PageHelper.startPage(categoryPageDTO.getPage(), categoryPageDTO.getPageSize());
		List<Category> categories = categoryMapper.getCategories(categoryPageDTO); // 普通查询方法

		PageInfo<Category> pageInfo = new PageInfo<>(categories);
		PageQueryVO<Category> pageQueryVO = new PageQueryVO<>(pageInfo.getTotal(), pageInfo.getList());

		log.info("pageQueryVO: {}", pageQueryVO);
		return pageQueryVO;
	}

	@Override
	public void addCategory(CategoryDTO categoryDTO) {
		Category category = Category.builder()
				.name(categoryDTO.getName())
				.sort(categoryDTO.getSort())
				.type(categoryDTO.getType())
				.status(StatusConstant.DISABLE)
				.createTime(LocalDateTime.now())
				.updateTime(LocalDateTime.now())
				.createUser(UserContext.getUserId())
				.updateUser(UserContext.getUserId())
				.build();

		try {
			categoryMapper.addCategory(category);
		} catch (DuplicateKeyException e) {
			throw new DuplicateException(MessageConstant.CATEGORY_DUPLICATE); // 分类名重复
		}
	}

	@Override
	public void updateCategory(CategoryDTO categoryDTO) {
		Category category = Category.builder()
				.id(categoryDTO.getId())
				.name(categoryDTO.getName())
				.sort(categoryDTO.getSort())
				.type(categoryDTO.getType())
				.updateTime(LocalDateTime.now())
				.updateUser(UserContext.getUserId())
				.build();

		if (category.getId() == null) {
			throw new MissingParameterException(MessageConstant.MISSING_REQUIRED_PARAMETER_ERROR + " {id}");
		}

		try {
			categoryMapper.updateCategory(category);
		} catch (DuplicateException e) {
			throw new DuplicateException(MessageConstant.CATEGORY_DUPLICATE); // 分类名重复
		}
	}

	@Override
	public void setEmployeeStatus(Integer status, Long id) {
		Category category = Category.builder()
				.id(id)
				.status(status)
				.updateTime(LocalDateTime.now())
				.updateUser(UserContext.getUserId())
				.build();
		categoryMapper.updateCategory(category);
	}

	@Override
	public List<Category> getCategoriesByType(Integer type) {
		return categoryMapper.getCategoriesByType(type);
	}

	@Override
	public void deleteCategory(long id) {
		// TODO 删之前需要验证该分类下是否有菜品或套餐

		categoryMapper.deleteCategory(id);
	}
}
