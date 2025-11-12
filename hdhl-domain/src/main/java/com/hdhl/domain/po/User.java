package com.hdhl.domain.po;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User {
    /**
     * 用户ID，主键
     * 对应字段：user_id
     */
    private Long userId;

    /**
     * 用户名
     * 对应字段：user_name
     */
    private String userName;

    /**
     * 加密后的密码
     * 对应字段：pass_word
     */
    private String passWord;

    /**
     * 加密盐
     * 对应字段：salt
     */
    private String salt;

    /**
     * 部门ID
     * 对应字段：dept_id
     */
    private Long deptId;

    /**
     * 角色ID
     * 对应字段：role_id
     */
    private Long roleId;

    /**
     * 姓名
     * 对应字段：real_name
     */
    private String realName;

    /**
     * 性别 (0: 未知, 1: 男, 2: 女)
     * 对应字段：sex
     */
    private Integer sex;

    /**
     * 年龄
     * 对应字段：age
     */
    private Integer age;

    /**
     * 手机号
     * 对应字段：phone_num
     */
    private String phoneNum;

    /**
     * 用户状态 (0: 正常, 1: 锁定)
     * 对应字段：state
     */
    private Integer state;

    /**
     * 创建人ID
     * 对应字段：create_by
     */
    private Long createBy;

    /**
     * 创建时间
     * 对应字段：create_time
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     * 对应字段：update_time
     */
    private LocalDateTime updateTime;

    /**
     * 逻辑删除字段 (0: 正常, 1: 删除)
     * 对应字段：del_flg
     */
    private Integer delFlg;
}
