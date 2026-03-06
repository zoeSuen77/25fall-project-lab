package com.example.lab_mis.mapper;

import com.example.lab_mis.entity.Lab;

import java.util.List;

public interface LabMapper {
    List<Lab> findAll();
    Lab findById(Long id);
    int insert(Lab lab);
    int update(Lab lab);
    int deleteById(Long id);
}
