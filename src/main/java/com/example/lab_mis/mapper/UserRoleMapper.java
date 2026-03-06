package com.example.lab_mis.mapper;

import com.example.lab_mis.entity.UserRole;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
/**
@Mapper
public interface UserRoleMapper {

    UserRole selectById(Long id);

    List<UserRole> selectAll();

    List<UserRole> selectByUserId(Long userId);

    int insert(UserRole userRole);

    int delete(Long id);

    int deleteByUserId(Long userId); // 用于重新分配角色

}
*/

@Mapper
public interface UserRoleMapper {
    UserRole selectById(Long id);
    List<UserRole> selectAll();
    List<UserRole> selectByUserId(Long userId);
    int insert(UserRole userRole);
    int delete(Long id);
    int deleteByUserId(Long userId);

    // ✅ 获取某用户的所有角色名
    List<String> getRolesByUserId(Long userId);
}
