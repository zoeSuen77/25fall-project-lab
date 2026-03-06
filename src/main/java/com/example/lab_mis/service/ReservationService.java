package com.example.lab_mis.service;

import com.example.lab_mis.entity.Reservation;

import java.util.List;

public interface ReservationService {
    Reservation getById(Long id);
    List<Reservation> getAll();
    List<Reservation> getByUserId(Long userId);
    List<Reservation> getPending();  //  待审核列表

    void add(Reservation reservation);
    void update(Reservation reservation);
    void delete(Long id);
    boolean hasConflict(Long labId, String startTime, String endTime);

    boolean cancel(Long id);  //  学生取消预约

    boolean approve(Long id, String remark, Long approverId);  //  审批通过

    boolean reject(Long id, String remark, Long approverId);   //  审批拒绝
}
