package com.example.lab_mis.service;

import com.example.lab_mis.entity.Role;

import java.util.List;

public interface RoleService {
    Role getById(Long id);
    List<Role> getAll();
    void add(Role role);
    void update(Role role);
    void delete(Long id);
    List<Role> searchByName(String keyword);
}
