package com.example.lab_mis.mapper;

import com.example.lab_mis.entity.Role;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RoleMapper {
    Role selectById(Long id);
    List<Role> selectAll();
    int insert(Role role);
    int update(Role role);
    int delete(Long id);
    List<Role> searchByName(String keyword);
}
