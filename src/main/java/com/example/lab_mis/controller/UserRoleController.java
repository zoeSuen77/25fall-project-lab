package com.example.lab_mis.controller;

import com.example.lab_mis.entity.UserRole;
import com.example.lab_mis.service.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
/**
@RestController
@RequestMapping("/api/user-roles")
@CrossOrigin
public class UserRoleController {

    @Autowired
    private UserRoleService userRoleService;

    @GetMapping
    public List<UserRole> getAll() {
        return userRoleService.getAll();
    }

    @GetMapping("/{id}")
    public UserRole getById(@PathVariable Long id) {
        return userRoleService.getById(id);
    }

    @GetMapping("/user/{userId}")
    public List<UserRole> getByUserId(@PathVariable Long userId) {
        return userRoleService.getByUserId(userId);
    }

    @PostMapping
    public void add(@RequestBody UserRole userRole) {
        userRole.setCreatedAt(LocalDateTime.now());
        userRoleService.add(userRole);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userRoleService.delete(id);
    }

    @DeleteMapping("/user/{userId}")
    public void deleteByUserId(@PathVariable Long userId) {
        userRoleService.deleteByUserId(userId);
    }
}*/
