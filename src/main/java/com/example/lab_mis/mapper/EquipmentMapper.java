package com.example.lab_mis.mapper;

import com.example.lab_mis.entity.Equipment;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EquipmentMapper {

    Equipment selectById(Long id);

    List<Equipment> selectAll();

    int insert(Equipment equipment);

    int update(Equipment equipment);

    int delete(Long id);

    List<Equipment> search(String keyword); // 搜索功能（按名称或型号）
}
