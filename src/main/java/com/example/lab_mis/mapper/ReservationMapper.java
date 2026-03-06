package com.example.lab_mis.mapper;

import com.example.lab_mis.entity.Reservation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ReservationMapper {

    Reservation selectById(Long id);

    List<Reservation> selectAll();

    List<Reservation> selectByUserId(Long userId);

    //
    List<Reservation> selectPending();

    int insert(Reservation reservation);

    int update(Reservation reservation);

    int delete(Long id);

    //

    int updateStatus(@Param("id") Long id,
                     @Param("status") Integer status,
                     @Param("remark") String remark,
                     @Param("approverId") Long approverId);

    int cancel(@Param("id") Long id);
    // 检查预约时间冲突
    List<Reservation> checkConflict(Long labId, String startTime, String endTime);
}
