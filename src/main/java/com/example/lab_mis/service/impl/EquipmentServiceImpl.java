package com.example.lab_mis.service.impl;

import com.example.lab_mis.entity.Equipment;
import com.example.lab_mis.mapper.EquipmentMapper;
import com.example.lab_mis.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentServiceImpl implements EquipmentService {

    @Autowired
    private EquipmentMapper equipmentMapper;

    @Override
    public Equipment getById(Long id) {
        return equipmentMapper.selectById(id);
    }

    @Override
    public List<Equipment> getAll() {
        return equipmentMapper.selectAll();
    }

    @Override
    public void add(Equipment equipment) {
        equipmentMapper.insert(equipment);
    }

    @Override
    public void update(Equipment equipment) {
        equipmentMapper.update(equipment);
    }

    @Override
    public void delete(Long id) {
        equipmentMapper.delete(id);
    }

    @Override
    public List<Equipment> search(String keyword) {
        return equipmentMapper.search(keyword);
    }
}
