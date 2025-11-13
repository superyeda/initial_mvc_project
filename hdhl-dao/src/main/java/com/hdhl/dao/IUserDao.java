package com.hdhl.dao;

import com.hdhl.domain.entity.UserQueryEntity;
import com.hdhl.domain.entity.UserResponseEntity;
import com.hdhl.domain.po.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface IUserDao {
     void insert(User user);

     Integer logicDelUser(User user);

    Integer updateUser(User user);

    List<User> selectUserList(UserQueryEntity userQueryEntity);
}
