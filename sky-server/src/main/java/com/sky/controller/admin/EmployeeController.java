package com.sky.controller.admin;

import com.sky.constant.JwtClaimsConstant;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.entity.Employee;
import com.sky.result.Result;
import com.sky.service.EmployeeService;
import com.sky.utils.JwtUtil;
import com.sky.vo.EmployeeLoginVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/admin/employee")
@SecurityRequirement(name = "token")
@Tag(name = "EmployeeController", description = "员工相关接口") // 指定 knife4j 的接口类名称
public class EmployeeController {
	private final EmployeeService employeeService;
	private final JwtUtil jwtUtil;

	public EmployeeController(EmployeeService employeeService, JwtUtil jwtUtil) {
		this.employeeService = employeeService;
		this.jwtUtil = jwtUtil;
	}

	@PostMapping("/login")
	@Operation(summary = "登录", description = "员工登录") // 指定 knife4j 的接口方法名称
	public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
		Employee employee = employeeService.login(employeeLoginDTO);

		//登录成功后，生成 token
		String token = jwtUtil.createToken(Map.of(JwtClaimsConstant.EMP_ID, employee.getId()));

		EmployeeLoginVO employeeLoginVO = EmployeeLoginVO.builder()
				.id(employee.getId())
				.userName(employee.getUsername())
				.name(employee.getName())
				.token(token)
				.build();

		return Result.success(employeeLoginVO);
	}

	@PostMapping
	@Operation(summary = "新增员工")
	public Result<Void> addEmployee(@RequestBody EmployeeDTO employeeDTO) {
		employeeService.addEmployee(employeeDTO);

		return Result.success();
	}
}
