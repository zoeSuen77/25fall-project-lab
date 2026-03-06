package com.example.lab_mis.service;

import com.example.lab_mis.entity.UsageRecord;

import java.util.List;

public interface UsageRecordService {

    UsageRecord getById(Long id);

    List<UsageRecord> getAll();

    List<UsageRecord> getByUserId(Long userId);

    List<UsageRecord> getByLabId(Long labId);

    void add(UsageRecord record);

    void update(UsageRecord record);

    void delete(Long id);
}
