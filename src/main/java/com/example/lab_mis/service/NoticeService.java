package com.example.lab_mis.service;

import com.example.lab_mis.entity.Notice;

import java.util.List;

public interface NoticeService {
    Notice getById(Long id);
    List<Notice> getAll();
    void add(Notice notice);
    void update(Notice notice);
    void delete(Long id);
    List<Notice> getPinned();
    List<Notice> searchByTitle(String keyword);
}
