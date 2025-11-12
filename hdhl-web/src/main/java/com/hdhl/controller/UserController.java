package com.hdhl.controller;

import com.hdhl.common.response.Result;
import com.hdhl.service.IUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 用户增删改查接口
 */
@Slf4j
@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/user/")
public class UserController {

    @Resource
    private IUserService userService;

    /**
     * 新增用户：新增用户，用户名英文或数字组合且不可重复，所有字段必填
     */
//    @PostMapping
//    public Result add(){
//
//    }

}
