package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "新增员工传递的数据模型")
public class EmployeeDTO implements Serializable {
	@Schema(description = "员工ID")
	private Long id;

	@Schema(description = "用户名", example = "zhangsan", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "用户名不能为空")
	private String username;

	@Schema(description = "姓名", example = "张三", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "姓名不能为空")
	private String name;

	@Schema(description = "手机号", example = "13288888888", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "手机号不能为空")
	private String phone;

	@Schema(description = "性别", example = "男", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "性别不能为空")
	private String sex;

	@Schema(description = "身份证", example = "360728200512290000", requiredMode = Schema.RequiredMode.REQUIRED)
	@NotBlank(message = "身份证不能为空")
	private String idNumber;
}
