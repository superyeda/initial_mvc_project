package com.hdhl.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseEntity {
    private static final long serialVersionUID = 1L;
    private String userName;
    private Long deptId;
    private Long roleId;
    private String realName;
    private Integer sex;
    private Integer age;
    private String phoneNum;
}