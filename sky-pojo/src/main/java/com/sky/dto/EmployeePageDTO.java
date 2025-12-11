package com.sky.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(description = "分页查询员工传递的数据模型")
public class EmployeePageDTO implements Serializable {
	@Schema(description = "页码", example = "1")
	private Integer page = 1;

	@Schema(description = "每页记录数", example = "10")
	private Integer pageSize = 10;

	@Schema(description = "员工姓名", example = "张三")
	private String name;
}
