package com.sky.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "用户登录返回的数据模型")
public class UserLoginVO {
	@Schema(description = "用户ID", requiredMode = Schema.RequiredMode.REQUIRED)
	private Long id;

	@Schema(description = "微信用户唯一标识", requiredMode = Schema.RequiredMode.REQUIRED)
	private String openid;

	@Schema(description = "令牌", requiredMode = Schema.RequiredMode.REQUIRED)
	private String token;
}
