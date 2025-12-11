package com.sky.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Schema(description = "分类实体类")
public class Category extends BaseEntity implements Serializable {
	@Schema(description = "分类ID（主键）", example = "1")
	private Long id;

	@Schema(description = "分类名称（唯一）", example = "川菜")
	private String name;

	@Schema(description = "分类类型（1：菜品分类，2：套餐分类）", example = "1")
	private Integer type;

	@Schema(description = "排序字段（用于分类数据排序）", example = "10")
	private Integer sort;

	@Schema(description = "状态（1：启用，0：禁用）", example = "1")
	private Integer status;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@Schema(description = "创建时间", example = "2025-12-04 10:00:00")
	private LocalDateTime createTime;

	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@Schema(description = "最后修改时间", example = "2025-12-04 11:00:00")
	private LocalDateTime updateTime;

	@Schema(description = "创建人ID", example = "1001")
	private Long createUser;

	@Schema(description = "最后修改人ID", example = "1001")
	private Long updateUser;
}
