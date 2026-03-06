package com.example.lab_mis.controller;

import com.example.lab_mis.entity.Role;
import com.example.lab_mis.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
@CrossOrigin
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    public List<Role> getAll() {
        return roleService.getAll();
    }

    @GetMapping("/{id}")
    public Role getById(@PathVariable Long id) {
        return roleService.getById(id);
    }

    @PostMapping
    public void add(@RequestBody Role role) {
        roleService.add(role);
    }

    @PutMapping
    public void update(@RequestBody Role role) {
        roleService.update(role);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        roleService.delete(id);
    }

    @GetMapping("/search")
    public List<Role> search(@RequestParam("q") String keyword) {
        return roleService.searchByName(keyword);
    }
}
