package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(description = "微信用户登录传递的数据模型")
public class UserLoginDTO {
	@Schema(description = "微信授权码", example = "0e3T3ull2nokPg45F4ml2rXgT21T3ult", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "微信授权码不能为空")
	private String code;
}
