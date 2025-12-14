package com.sky.controller.user;

import com.sky.dto.UserLoginDTO;
import com.sky.result.Result;
import com.sky.service.UserService;
import com.sky.vo.UserLoginVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController("userController")
@RequestMapping("/user/user")
@Tag(name = "UserController(user)", description = "用户相关接口")
public class UserController {
	private final UserService userService;
	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping("/login")
	@Operation(summary = "微信用户登录")
	public Result<UserLoginVO> login(@Valid @RequestBody UserLoginDTO userLoginDTO) {
		log.info("微信用户登录，code：{}", userLoginDTO.getCode());
		return Result.success(userService.login(userLoginDTO.getCode()));
	}
}
