package com.hdhl.service;

import com.hdhl.common.response.PageResult;
import com.hdhl.common.response.Result;
import com.hdhl.domain.entity.UserQueryEntity;
import com.hdhl.domain.entity.UserResponseEntity;
import com.hdhl.domain.po.User;

public interface IUserService {
    // 新增用户
    Result<String> addUser(User user);

    // 删除用户：逻辑删除
    Result<String> logicDel(Long id);
    // 修改用户：用户名不可修改
    Result<String> updateUser(User newUser);
    // 查询用户
    Result<PageResult<UserResponseEntity>> queryUser(UserQueryEntity userQueryDTO);

}
