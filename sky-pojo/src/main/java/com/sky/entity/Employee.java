package com.sky.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "员工实体类")
public class Employee implements Serializable {
    @Schema(description = "员工ID", example = "1")
    private Long id;

    @Schema(description = "用户名", example = "zhangsan")
    private String username;

    @Schema(description = "姓名", example = "张三")
    private String name;

    @Schema(description = "密码", example = "123456")
    private String password;

    @Schema(description = "手机号", example = "13288888888")
    private String phone;

    @Schema(description = "性别", example = "男")
    private String sex;

    @Schema(description = "身份证号", example = "360728200512290000")
    private String idNumber;

    @Schema(description = "状态（0：禁用，1：启用）", example = "1")
    private Integer status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "创建时间", example = "2025-12-03 10:00:00")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "更新时间", example = "2025-12-03 11:00:00")
    private LocalDateTime updateTime;

    @Schema(description = "创建人ID", example = "1001")
    private Long createUser;

    @Schema(description = "更新人ID", example = "1001")
    private Long updateUser;
}
