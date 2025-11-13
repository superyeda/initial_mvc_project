package com.hdhl.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDTO {
    private static final long serialVersionUID = 1L;

    @NotBlank(message = "用户名不能为空")
    @Size(min = 4, max = 64, message = "用户名长度需在4到64之间")
    private String userName;

    @NotBlank(message = "密码不能为空")
    // 注意：这里的密码是明文，后端接收后需要加密并生成 salt
    private String passWord;

    private Long deptId;

    private Long roleId;

    private String realName;

    private Integer sex;

    private Integer age;
    private Long createBy;
    @NotBlank(message = "手机号不能为空")
    private String phoneNum;
}
