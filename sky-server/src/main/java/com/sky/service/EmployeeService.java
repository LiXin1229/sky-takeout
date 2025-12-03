package com.sky.service;

import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageDTO;
import com.sky.entity.Employee;
import com.sky.vo.PageQueryVO;

public interface EmployeeService {
	// 员工登录
	Employee login(EmployeeLoginDTO employeeLoginDTO);

	// 新增员工
	void addEmployee(EmployeeDTO employeeDTO);

	// 分页查询员工
	PageQueryVO<Employee> getEmployees(EmployeePageDTO employeePageDTO);

	// 启用/禁用员工状态
	void setEmployeeStatus(Integer status, Long id);

	// 根据ID查询员工
	Employee getEmployeeDetail(long id);

	// 修改员工信息
	void updateEmployee(EmployeeDTO employeeDTO);
}
