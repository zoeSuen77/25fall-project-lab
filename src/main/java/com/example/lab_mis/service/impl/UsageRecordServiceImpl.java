package com.example.lab_mis.service.impl;

import com.example.lab_mis.entity.UsageRecord;
import com.example.lab_mis.mapper.UsageRecordMapper;
import com.example.lab_mis.service.UsageRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsageRecordServiceImpl implements UsageRecordService {

    @Autowired
    private UsageRecordMapper usageRecordMapper;

    @Override
    public UsageRecord getById(Long id) {
        return usageRecordMapper.selectById(id);
    }

    @Override
    public List<UsageRecord> getAll() {
        return usageRecordMapper.selectAll();
    }

    @Override
    public List<UsageRecord> getByUserId(Long userId) {
        return usageRecordMapper.selectByUserId(userId);
    }

    @Override
    public List<UsageRecord> getByLabId(Long labId) {
        return usageRecordMapper.selectByLabId(labId);
    }

    @Override
    public void add(UsageRecord record) {
        usageRecordMapper.insert(record);
    }

    @Override
    public void update(UsageRecord record) {
        usageRecordMapper.update(record);
    }

    @Override
    public void delete(Long id) {
        usageRecordMapper.delete(id);
    }
}
