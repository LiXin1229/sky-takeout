package com.sky.controller.admin;

import com.sky.constant.JwtClaimsConstant;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageDTO;
import com.sky.entity.Employee;
import com.sky.result.Result;
import com.sky.service.EmployeeService;
import com.sky.utils.JwtUtil;
import com.sky.vo.EmployeeLoginVO;
import com.sky.vo.PageQueryVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.*;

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
	public Result<EmployeeLoginVO> login(@Valid @RequestBody EmployeeLoginDTO employeeLoginDTO) {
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
	public Result<Void> addEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {
		employeeService.addEmployee(employeeDTO);

		return Result.success();
	}

	@GetMapping("/page")
	@Operation(summary = "分页查询员工列表")  // @ParameterObject: Springdoc 提供的注解，专门用于告诉 Swagger 这个 POJO 的字段应展开为 query parameters
	public Result<PageQueryVO<Employee>> getEmployees(@ParameterObject EmployeePageDTO employeePageDTO) {
		log.info("分页查询员工列表，参数：{}", employeePageDTO);
		PageQueryVO<Employee> pageQueryVO = employeeService.getEmployees(employeePageDTO);

		return Result.success(pageQueryVO);
	}

	@PostMapping("/status/{status}")
	@Operation(summary = "启用/禁用员工状态")
	public Result<Void> setEmployeeStatus(@PathVariable Integer status, @NotNull(message = "员工ID不能为空") Long id) {
		log.info("员工状态：{}，员工id：{}", status, id);
		employeeService.setEmployeeStatus(status, id);

		return Result.success();
	}

	@GetMapping("/{id}")
	@Operation(summary = "根据ID查询员工")
	public Result<Employee> getEmployeeDetail(@PathVariable long id) {
		log.info("查询员工详情: {}", id);
		Employee employee = employeeService.getEmployeeDetail(id);

		return Result.success(employee);
	}

	@PutMapping
	@Operation(summary = "修改员工信息")
	public Result<Void> updateEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {
		log.info("修改员工信息: {}", employeeDTO);
		employeeService.updateEmployee(employeeDTO);

		return Result.success();
	}
}
