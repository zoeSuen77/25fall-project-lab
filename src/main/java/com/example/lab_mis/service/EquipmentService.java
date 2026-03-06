package com.example.lab_mis.service;

import com.example.lab_mis.entity.Equipment;

import java.util.List;

public interface EquipmentService {
    Equipment getById(Long id);
    List<Equipment> getAll();
    void add(Equipment equipment);
    void update(Equipment equipment);
    void delete(Long id);
    List<Equipment> search(String keyword);
}
