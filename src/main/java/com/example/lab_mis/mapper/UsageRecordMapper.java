package com.example.lab_mis.mapper;

import com.example.lab_mis.entity.UsageRecord;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UsageRecordMapper {

    UsageRecord selectById(Long id);

    List<UsageRecord> selectAll();

    List<UsageRecord> selectByUserId(Long userId);

    List<UsageRecord> selectByLabId(Long labId);

    int insert(UsageRecord usageRecord);

    int update(UsageRecord usageRecord);

    int delete(Long id);
}
