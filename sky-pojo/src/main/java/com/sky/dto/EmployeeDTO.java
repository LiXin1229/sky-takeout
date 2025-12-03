package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "新增员工传递的数据模型")
public class EmployeeDTO implements Serializable {
	@Schema(description = "员工ID")
	private Long id;

	@Schema(description = "用户名", example = "zhangsan", requiredMode = Schema.RequiredMode.REQUIRED)
	private String username;

	@Schema(description = "姓名", example = "张三", requiredMode = Schema.RequiredMode.REQUIRED)
	private String name;

	@Schema(description = "手机号", example = "13288888888", requiredMode = Schema.RequiredMode.REQUIRED)
	private String phone;

	@Schema(description = "性别", example = "男", requiredMode = Schema.RequiredMode.REQUIRED)
	private String sex;

	@Schema(description = "身份证", example = "360728200512290000", requiredMode = Schema.RequiredMode.REQUIRED)
	private String idNumber;
}
