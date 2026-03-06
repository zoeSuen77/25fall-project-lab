package com.example.lab_mis.service;

import com.example.lab_mis.entity.User;

import java.util.List;

public interface UserService {

    List<User> findAll();

    User findById(Long id);

    User findByUsername(String username);

    User getByUsernameAndPassword(String username, String password); // ✅ 登录用


    boolean addUser(User user);

    boolean updateUser(User user);

    boolean deleteUser(Long id);

}
