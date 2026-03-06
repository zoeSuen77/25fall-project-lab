package com.example.lab_mis.service;

import com.example.lab_mis.entity.Lab;

import java.util.List;

public interface LabService {
    List<Lab> findAll();
    Lab findById(Long id);
    boolean addLab(Lab lab);
    boolean updateLab(Lab lab);
    boolean deleteLab(Long id);
}
