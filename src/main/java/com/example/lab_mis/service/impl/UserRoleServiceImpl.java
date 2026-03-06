package com.example.lab_mis.service.impl;

import com.example.lab_mis.entity.UserRole;
import com.example.lab_mis.mapper.UserRoleMapper;
import com.example.lab_mis.service.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
/**
@Service
public class UserRoleServiceImpl implements UserRoleService {

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Override
    public UserRole getById(Long id) {
        return userRoleMapper.selectById(id);
    }

    @Override
    public List<UserRole> getAll() {
        return userRoleMapper.selectAll();
    }

    @Override
    public List<UserRole> getByUserId(Long userId) {
        return userRoleMapper.selectByUserId(userId);
    }

    @Override
    public void add(UserRole userRole) {
        userRoleMapper.insert(userRole);
    }

    @Override
    public void delete(Long id) {
        userRoleMapper.delete(id);
    }

    @Override
    public void deleteByUserId(Long userId) {
        userRoleMapper.deleteByUserId(userId);
    }
}*/

@Service
public class UserRoleServiceImpl implements UserRoleService {

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Override
    public List<String> getRolesByUserId(Long userId) {
        return userRoleMapper.getRolesByUserId(userId);
    }
}

