package com.example.lab_mis.service.impl;

import com.example.lab_mis.entity.Lab;
import com.example.lab_mis.mapper.LabMapper;
import com.example.lab_mis.service.LabService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LabServiceImpl implements LabService {

    private final LabMapper labMapper;

    @Autowired
    public LabServiceImpl(LabMapper labMapper) {
        this.labMapper = labMapper;
    }

    @Override
    public List<Lab> findAll() {
        return labMapper.findAll();
    }

    @Override
    public Lab findById(Long id) {
        return labMapper.findById(id);
    }

    @Override
    public boolean addLab(Lab lab) {
        return labMapper.insert(lab) == 1;
    }

    @Override
    public boolean updateLab(Lab lab) {
        return labMapper.update(lab) == 1;
    }

    @Override
    public boolean deleteLab(Long id) {
        return labMapper.deleteById(id) == 1;
    }
}
