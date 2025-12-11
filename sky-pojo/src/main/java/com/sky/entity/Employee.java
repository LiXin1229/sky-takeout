package com.sky.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false) // 明确不调用父类 equals/hashCode
@Schema(description = "员工实体类")
public class Employee extends BaseEntity implements Serializable {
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
}
