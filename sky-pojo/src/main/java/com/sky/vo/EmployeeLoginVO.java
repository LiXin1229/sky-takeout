package com.sky.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "员工登录返回的数据格式")
public class EmployeeLoginVO implements Serializable {
    @Schema(description = "主键值", example = "1")
    private Long id;

    @Schema(description = "用户名", example = "isomer")
    private String userName;

    @Schema(description = "姓名", example = "同分且异构")
    private String name;

    @Schema(description = "token", example = "eyJhbGciOiJIUzI1NiJ9.eyJlbXBJZCI6MSwiZXhwIjoxNzY0NTk3MTc3fQ.9nJti3I131-CiOYf1KzQ5ix2ZbnORMop787Q46qYnT4")
    private String token;
}
