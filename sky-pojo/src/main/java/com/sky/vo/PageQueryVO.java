package com.sky.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
@Schema(description = "分页查询返回的数据模型")
public class PageQueryVO<T> {
	@Schema(description = "总数")
	private long total;
	@Schema(description = "列表")
	private List<T> records;
}
