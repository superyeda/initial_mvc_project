package com.hdhl.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserQueryEntity {
    // --- 分页和排序 ---
    private Integer pageNum;
    private Integer pageSize;
    private String orderBy;
    private String isAsc;

    // --- 筛选条件 ---
    private Long userId;
    private String userName;
    private String realName;
    private Long deptId;
    private Long roleId;
    private Integer state;
    private Integer sex;
    private String phoneNum;

    // --- 时间范围 ---
    private LocalDateTime beginTime;
    private LocalDateTime endTime;
}
