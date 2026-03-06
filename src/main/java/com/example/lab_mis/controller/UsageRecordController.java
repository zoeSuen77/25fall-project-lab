package com.example.lab_mis.controller;

import com.example.lab_mis.entity.UsageRecord;
import com.example.lab_mis.service.UsageRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usage-records")
@CrossOrigin
public class UsageRecordController {

    @Autowired
    private UsageRecordService usageRecordService;

    @GetMapping
    public List<UsageRecord> getAll() {
        return usageRecordService.getAll();
    }

    @GetMapping("/{id}")
    public UsageRecord getById(@PathVariable Long id) {
        return usageRecordService.getById(id);
    }

    @GetMapping("/user/{userId}")
    public List<UsageRecord> getByUserId(@PathVariable Long userId) {
        return usageRecordService.getByUserId(userId);
    }

    @GetMapping("/lab/{labId}")
    public List<UsageRecord> getByLabId(@PathVariable Long labId) {
        return usageRecordService.getByLabId(labId);
    }

    @PostMapping
    public void add(@RequestBody UsageRecord record) {
        usageRecordService.add(record);
    }

    @PutMapping
    public void update(@RequestBody UsageRecord record) {
        usageRecordService.update(record);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        usageRecordService.delete(id);
    }
}
