package com.example.lab_mis.service.impl;

import com.example.lab_mis.entity.User;
import com.example.lab_mis.mapper.UserMapper;
import com.example.lab_mis.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    @Autowired
    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public List<User> findAll() {
        return userMapper.findAll();
    }

    @Override
    public User findById(Long id) {
        return userMapper.findById(id);
    }

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }


    @Override
    public User getByUsernameAndPassword(String username, String password) {
        return userMapper.getByUsernameAndPassword(username, password);

    }

    @Override
    public boolean addUser(User user) {
        if (userMapper.findByUsername(user.getUsername()) != null) {
            return false; // 用户名已存在，返回失败
        }
        return userMapper.insert(user) == 1;
    }

    @Override
    public boolean updateUser(User user) {
        return userMapper.update(user) == 1;
    }

    @Override
    public boolean deleteUser(Long id) {
        return userMapper.deleteById(id) == 1;
    }


}
