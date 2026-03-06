package com.example.lab_mis.service.impl;

import com.example.lab_mis.entity.Reservation;
import com.example.lab_mis.mapper.ReservationMapper;
import com.example.lab_mis.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private ReservationMapper reservationMapper;

    @Override
    public Reservation getById(Long id) {
        return reservationMapper.selectById(id);
    }

    @Override
    public List<Reservation> getAll() {
        return reservationMapper.selectAll();
    }

    @Override
    public List<Reservation> getByUserId(Long userId) {
        return reservationMapper.selectByUserId(userId);
    }

    @Override
    public List<Reservation> getPending() {
        return reservationMapper.selectPending();
    }

    @Override
    public void add(Reservation reservation) {
        reservationMapper.insert(reservation);
    }

    @Override
    public void update(Reservation reservation) {
        reservationMapper.update(reservation);
    }

    @Override
    public void delete(Long id) {
        reservationMapper.delete(id);
    }

    @Override
    public boolean hasConflict(Long labId, String startTime, String endTime) {
        return !reservationMapper.checkConflict(labId, startTime, endTime).isEmpty();
    }

    @Override
    public boolean cancel(Long id) {
        return reservationMapper.cancel(id) > 0;
    }

    @Override
    public boolean approve(Long id, String remark, Long approverId) {
        return reservationMapper.updateStatus(id, 1, remark, approverId) > 0;
    }

    @Override
    public boolean reject(Long id, String remark, Long approverId) {
        return reservationMapper.updateStatus(id, 2, remark, approverId) > 0;
    }
}
