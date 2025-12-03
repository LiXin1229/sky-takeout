package com.sky.service.Impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sky.constant.MessageConstant;
import com.sky.constant.PasswordConstant;
import com.sky.constant.StatusConstant;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageDTO;
import com.sky.entity.Employee;
import com.sky.exception.AccountLockedException;
import com.sky.exception.AccountNotFoundException;
import com.sky.exception.DuplicateException;
import com.sky.exception.PasswordErrorException;
import com.sky.mapper.EmployeeMapper;
import com.sky.service.EmployeeService;
import com.sky.utils.PwdUtils;
import com.sky.utils.UserContext;
import com.sky.vo.PageQueryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Slf4j
@Service
public class EmployeeServiceImpl implements EmployeeService {
	private final EmployeeMapper employeeMapper;

	public EmployeeServiceImpl(EmployeeMapper employeeMapper) {
		this.employeeMapper = employeeMapper;
	}

	@Override
	public Employee login(EmployeeLoginDTO employeeLoginDTO) {
		String username = employeeLoginDTO.getUsername();
		String password = employeeLoginDTO.getPassword();

		// "加密" 密码
		String md5Password = PwdUtils.encode(password);

		Employee employee = employeeMapper.getByUsername(username);

		log.info("login: {}", employee);

		if (employee == null) {
			// 抛账号不存在异常
			throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
		}

		if (!employee.getPassword().equals(md5Password)) {
			// 抛密码错误异常
			throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
		}

		if (Objects.equals(employee.getStatus(), StatusConstant.DISABLE)) {
			// 抛状态锁定异常
			throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
		}

		return employee;
	}

	@Override
	public void addEmployee(EmployeeDTO employeeDTO) {
		// log.info("employeeDTO: {}", employeeDTO);
		Employee employee = new Employee();

		BeanUtils.copyProperties(employeeDTO, employee);

		// 设置 employee 的其他属性
		employee.setPassword(PwdUtils.encode(PasswordConstant.DEFAULT_PASSWORD));
		employee.setStatus(StatusConstant.ENABLE);
		employee.setCreateTime(LocalDateTime.now());
		employee.setUpdateTime(LocalDateTime.now());
		Long userId = UserContext.getUserId();
		employee.setCreateUser(userId);
		employee.setUpdateUser(userId);
		// log.info("employee: {}", employee);

		try {
			employeeMapper.addEmployee(employee);
		} catch (DuplicateKeyException e) {
			throw new DuplicateException(MessageConstant.USERNAME_DUPLICATE); // 用户名重复
		}
	}

	@Override
	public PageQueryVO<Employee> getEmployees(EmployeePageDTO employeePageDTO) {
		PageHelper.startPage(employeePageDTO.getPage(), employeePageDTO.getPageSize());
		List<Employee> employees = employeeMapper.getEmployees(employeePageDTO); // 普通查询方法

		PageInfo<Employee> pageInfo = new PageInfo<>(employees);
		PageQueryVO<Employee> pageQueryVO = new PageQueryVO<>(pageInfo.getTotal(), pageInfo.getList());

		log.info("pageQueryVO: {}", pageQueryVO);
		return pageQueryVO;
	}

	@Override
	public void setEmployeeStatus(Integer status, Long id) {
		Employee employee = Employee.builder()
				.id(id)
				.status(status)
				.updateTime(LocalDateTime.now())
				.updateUser(UserContext.getUserId())
				.build();
		employeeMapper.updateEmployee(employee);
	}

	@Override
	public Employee getEmployeeDetail(long id) {
		return employeeMapper.getEmployeeDetail(id);
	}

	@Override
	public void updateEmployee(EmployeeDTO employeeDTO) {
		Employee employee = new Employee();
		BeanUtils.copyProperties(employeeDTO, employee);

		employee.setUpdateTime(LocalDateTime.now());
		Long userId = UserContext.getUserId();
		employee.setUpdateUser(userId);

		try {
			employeeMapper.updateEmployee(employee);
		} catch (DuplicateKeyException e) {
			throw new DuplicateException(MessageConstant.USERNAME_DUPLICATE); // 用户名重复
		}
	}
}
