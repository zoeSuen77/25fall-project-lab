package com.example.lab_mis.service;

import com.example.lab_mis.entity.UserRole;

import java.util.List;
/**
public interface UserRoleService {
    UserRole getById(Long id);
    List<UserRole> getAll();
    List<UserRole> getByUserId(Long userId);
    void add(UserRole userRole);
    void delete(Long id);
    void deleteByUserId(Long userId); // 用于重新分配角色
}
*/

public interface UserRoleService {
    List<String> getRolesByUserId(Long userId);
}
