package com.hdhl.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdhl.common.response.PageResult;
import com.hdhl.common.response.Result;
import com.hdhl.dao.IUserDao;
import com.hdhl.domain.entity.UserQueryEntity;
import com.hdhl.domain.entity.UserResponseEntity;
import com.hdhl.domain.po.User;
import com.hdhl.service.IUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static com.hdhl.common.constants.MessageConstant.*;

@Service
public class UserServiceImpl implements IUserService {

    @Resource
    private IUserDao userDao;

//    @Resource
//    private BCryptPasswordEncoder passwordEncoder;
    /**
     * 新增用户：userName为英文和数字组合不可重复
     * 1.
     * @param user
     * @return
     */
    @Override
    public Result<String> addUser(User user) {
        user.setUserId(9999L);
        user.setSalt("12313");
        user.setState(0);
        LocalDateTime now = LocalDateTime.now();
        user.setCreateTime(now);
        user.setUpdateTime(now);
        user.setDelFlg(0);
        String rawPassWord = user.getPassWord();
        // 使用BCrypt对原始密码加密
//        String encodedPassword = passwordEncoder.encode(rawPassWord);
        user.setPassWord(rawPassWord);
        user.setSalt(null);
        userDao.insert(user);
        return Result.success(ADD_USER_SUCCESS);
    }

    /**
     * 逻辑删除
     * @param userId
     * @return
     */
    @Override
    public Result<String> logicDel(Long userId) {
        User user = new User();
        user.setUserId(userId);
        LocalDateTime now = LocalDateTime.now();
        user.setUpdateTime(now);
        // 需要添加更新时间
        Integer isDelete = userDao.logicDelUser(user);
        if(isDelete==1)return Result.success(DELETE_USER_SUCCESS);
        return Result.error(DELETE_USER_FAIL);
    }

    /**
     * 用户名不可修改
     * @param user
     * @return
     */
    @Override
    public Result<String> updateUser(User user) {
        LocalDateTime now = LocalDateTime.now();
        user.setUpdateTime(now);
        Integer isSuccess = userDao.updateUser(user);
        if(isSuccess==1)return Result.success(UPDATE_USER_SUCCESS);
        return Result.error(UPDATE_USER_FAIL);
    }

    /**
     * 支持用户名、姓名、手机号等条件组合模糊查询，分页形式返回。
     * @param
     * @return
     */
    @Override
    public Result<PageResult<UserResponseEntity>> queryUser(UserQueryEntity userQueryEntity) {
        Integer pageNum = userQueryEntity.getPageNum();
        Integer pageSize = userQueryEntity.getPageSize();
        if(pageNum==null||pageNum<1)pageNum = 1;
        if (pageSize == null || pageSize < 1) pageSize = 10;
        PageHelper.startPage(pageNum,pageSize);
        List<User> userList = userDao.selectUserList(userQueryEntity);
        List<UserResponseEntity> userEntityList = new ArrayList<>();
        for (User user : userList) {
            UserResponseEntity userResponseEntity = new UserResponseEntity();
            BeanUtils.copyProperties(user,userResponseEntity);
            userEntityList.add(userResponseEntity);
        }
        PageInfo<UserResponseEntity> pageInfo = new PageInfo<>(userEntityList);
        // 封装为 PageResult 结构
        PageResult<UserResponseEntity> result = new PageResult<>();
        result.setTotal(pageInfo.getTotal());
        result.setRecords(pageInfo.getList());
        return Result.success(result);
    }
}

/**
 * TODO:
 * 1. 新增用户密码加密
 * 2.
 */