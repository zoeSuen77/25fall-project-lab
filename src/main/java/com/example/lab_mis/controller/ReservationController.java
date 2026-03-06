package com.example.lab_mis.controller;

import com.example.lab_mis.common.ApiResponse;
import com.example.lab_mis.entity.Lab;
import com.example.lab_mis.entity.Reservation;
import com.example.lab_mis.service.LabService;
import com.example.lab_mis.service.ReservationService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin
public class ReservationController {

    @Autowired
    private ReservationService reservationService;
    @Autowired
    private LabService labService;


    //  获取预约（区分角色）
    @GetMapping
    public ApiResponse<List<Reservation>> getReservations(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        Integer role = (Integer) request.getAttribute("role");

        if (role != null && role == 2) {
            // 管理员：返回所有预约
            return ApiResponse.success(reservationService.getAll());
        } else {
            // 学生：只返回自己提交的
            return ApiResponse.success(reservationService.getByUserId(userId));
        }
    }


    //  根据 ID 查询预约
    @GetMapping("/{id}")
    public ApiResponse<Reservation> getById(@PathVariable Long id) {
        Reservation reservation = reservationService.getById(id);
        if (reservation != null) {
            return ApiResponse.success(reservation);
        } else {
            return ApiResponse.error("未找到该预约");
        }
    }


    // 创建预约
    @PostMapping
    public ApiResponse<String> create(@RequestBody Reservation reservation, HttpServletRequest request) {
        //  从 Token/Session 中取 userId
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            return ApiResponse.error(401, "未登录或 Token 无效");
        }

        //  自动注入预约人
        reservation.setUserId(userId);

        //  默认状态：待审核
        reservation.setStatus(0);

        //  校验实验室是否启用
        Lab lab = labService.findById(reservation.getLabId());
        if (lab == null || lab.getStatus() == 0) {
            return ApiResponse.error("实验室未启用，无法预约");
        }

        reservationService.add(reservation);
        return ApiResponse.success("预约成功", null);
    }

    //  修改预约
    @PutMapping
    public ApiResponse<String> update(@RequestBody Reservation reservation) {
        reservationService.update(reservation);
        return ApiResponse.success("修改成功");
    }

    //  删除预约
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {
        reservationService.delete(id);
        return ApiResponse.success("删除成功");
    }

    //  取消预约
    @PutMapping("/cancel/{id}")
    public ApiResponse<Boolean> cancel(@PathVariable Long id) {
        boolean result = reservationService.cancel(id);
        return result ? ApiResponse.success(true) : ApiResponse.error("取消失败");
    }

    //  审批：获取待审批列表
    @GetMapping("/pending")
    public ApiResponse<List<Reservation>> getPending() {
        return ApiResponse.success(reservationService.getPending());
    }

    //  审批通过
    @PutMapping("/approve/{id}")
    public ApiResponse<Boolean> approve(@PathVariable Long id, @RequestBody ApprovalRequest req) {
        boolean result = reservationService.approve(id, req.getRemark(), req.getApproverId());
        return result ? ApiResponse.success(true) : ApiResponse.error("审批失败");
    }

    //  审批拒绝
    @PutMapping("/reject/{id}")
    public ApiResponse<Boolean> reject(@PathVariable Long id, @RequestBody ApprovalRequest req) {
        boolean result = reservationService.reject(id, req.getRemark(), req.getApproverId());
        return result ? ApiResponse.success(true) : ApiResponse.error("审批失败");
    }

    //  检查冲突（前端提交 startTime / endTime / labId）
    @GetMapping("/check-conflict")
    public ApiResponse<Boolean> checkConflict(@RequestParam Long labId,
                                              @RequestParam String startTime,
                                              @RequestParam String endTime) {
        boolean hasConflict = reservationService.hasConflict(labId, startTime, endTime);
        return ApiResponse.success(hasConflict);
    }


    // 内部类用于接收审批时的 JSON 请求体
    public static class ApprovalRequest {
        private String remark;
        private Long approverId;

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public Long getApproverId() {
            return approverId;
        }

        public void setApproverId(Long approverId) {
            this.approverId = approverId;
        }
    }
}

