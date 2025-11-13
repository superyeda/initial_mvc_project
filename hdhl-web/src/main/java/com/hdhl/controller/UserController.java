package com.hdhl.controller;

import com.hdhl.common.response.PageResult;
import com.hdhl.common.response.Result;
import com.hdhl.controller.dto.UserQueryDTO;
import com.hdhl.controller.dto.UserRequestDTO;
import com.hdhl.domain.entity.UserQueryEntity;
import com.hdhl.domain.entity.UserResponseEntity;
import com.hdhl.domain.po.User;
import com.hdhl.service.IUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 用户增删改查接口
 * 1. 新增用户
 * 2. 删除用户
 * 3. 修改用户
 * 4. 查询用户
 */
@Slf4j
@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/user/")
public class UserController {

    @Resource
    private IUserService userService;

    @GetMapping
    public Result test(){
        log.info("用户登录接口");
        return Result.success();
    }
    /**
     * 新增用户：新增用户，用户名英文或数字组合且不可重复，所有字段必填
     */
    @PostMapping
    public Result<String> add(@RequestBody UserRequestDTO userRequestDTO){
        log.info("用户登录接口,{}", userRequestDTO.getUserName());

        // DTO转PO
        User newUser = new User();
        BeanUtils.copyProperties(userRequestDTO,newUser);
        return userService.addUser(newUser);
    }

    /**
     * 用户逻辑删除
     */
    @PutMapping("delete/{id}")
    public Result<String> logicDel(@PathVariable Long id){
        log.info("（逻辑）删除用户：{}",id);
        return userService.logicDel(id);
    }

    /**
     * 修改用户信息
     */
    @PutMapping()
    public Result<String> updateInfo(@RequestBody UserRequestDTO user){
        User newUser = new User();
        BeanUtils.copyProperties(user,newUser);
        return userService.updateUser(newUser);
    }

    /**
     * 用户分页查询
     */
    @PostMapping("page")
    public Result<PageResult<UserResponseEntity>> pageQuery(@RequestBody UserQueryDTO userQueryDTO){
        log.info("用户分页查询，{}",userQueryDTO.getPageNum());
        UserQueryEntity userQueryEntity = new UserQueryEntity();
        BeanUtils.copyProperties(userQueryDTO,userQueryEntity);
        return userService.queryUser(userQueryEntity);
    }


}
