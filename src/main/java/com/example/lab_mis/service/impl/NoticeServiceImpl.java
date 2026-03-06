package com.example.lab_mis.service.impl;

import com.example.lab_mis.entity.Notice;
import com.example.lab_mis.mapper.NoticeMapper;
import com.example.lab_mis.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoticeServiceImpl implements NoticeService {

    @Autowired
    private NoticeMapper noticeMapper;

    @Override
    public Notice getById(Long id) {
        return noticeMapper.selectById(id);
    }

    @Override
    public List<Notice> getAll() {
        return noticeMapper.selectAll();
    }

    @Override
    public void add(Notice notice) {
        noticeMapper.insert(notice);
    }

    @Override
    public void update(Notice notice) {
        noticeMapper.update(notice);
    }

    @Override
    public void delete(Long id) {
        noticeMapper.delete(id);
    }

    @Override
    public List<Notice> getPinned() {
        return noticeMapper.selectPinned();
    }

    @Override
    public List<Notice> searchByTitle(String keyword) {
        return noticeMapper.searchByTitle(keyword);
    }
}
