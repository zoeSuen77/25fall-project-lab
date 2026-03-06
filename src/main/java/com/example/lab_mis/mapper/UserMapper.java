package com.example.lab_mis.mapper;

import com.example.lab_mis.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {

    // 查询所有用户
    List<User> findAll();

    // 根据 ID 查询用户
    User findById(Long id);

    // 根据用户名查询用户（用于登录）
    User findByUsername(String username);


    // ✅ 新增：根据用户名和密码查询（登录用）
    User getByUsernameAndPassword(@Param("username") String username,
                                  @Param("password") String password);


    // 新增用户
    int insert(User user);

    // 更新用户
    int update(User user);

    // 删除用户
    int deleteById(Long id);


}
