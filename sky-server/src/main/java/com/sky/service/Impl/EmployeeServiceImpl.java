package com.sky.service.Impl;

import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.entity.Employee;
import com.sky.exception.AccountLockedException;
import com.sky.exception.AccountNotFoundException;
import com.sky.exception.PasswordErrorException;
import com.sky.mapper.EmployeeMapper;
import com.sky.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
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

		// 使用 DigestUtils 对密码进行简易"加密"
		String md5Password = DigestUtils.md5DigestAsHex(password.getBytes(StandardCharsets.UTF_8));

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
}
