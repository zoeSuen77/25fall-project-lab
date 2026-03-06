package com.example.lab_mis.mapper;

import com.example.lab_mis.entity.Notice;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface NoticeMapper {

    Notice selectById(Long id);

    List<Notice> selectAll();

    int insert(Notice notice);

    int update(Notice notice);

    int delete(Long id);

    List<Notice> selectPinned(); // 查询置顶公告

    List<Notice> searchByTitle(String keyword); // 按标题搜索
}
