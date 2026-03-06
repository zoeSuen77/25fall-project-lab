package com.example.lab_mis.controller;

import com.example.lab_mis.common.ApiResponse;
import com.example.lab_mis.entity.Lab;
import com.example.lab_mis.service.LabService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/labs")
public class LabController {

    @Autowired
    private LabService labService;

    // ✅ 查询所有实验室
    @GetMapping
    public ApiResponse<List<Lab>> findAll() {
        return ApiResponse.success(labService.findAll());
    }


    // ✅ 根据 ID 查询实验室
    @GetMapping("/{id}")
    public ApiResponse<Lab> findById(@PathVariable Long id) {
        Lab lab = labService.findById(id);
        return lab != null ? ApiResponse.success(lab) : ApiResponse.error("实验室不存在");
    }

    // ✅ 添加实验室（记录当前操作用户）
    @PostMapping
    public ApiResponse<String> addLab(@RequestBody Lab lab, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            return ApiResponse.error(401, "未登录或 Token 无效");
        }
        boolean success = labService.addLab(lab);
        return success ? ApiResponse.success("实验室添加成功", null)
                : ApiResponse.error("实验室添加失败");
    }

    // ✅ 更新实验室
    @PutMapping("/{id}")
    public ApiResponse<String> updateLab(@PathVariable Long id,
                                         @RequestBody Lab lab,
                                         HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            return ApiResponse.error(401, "未登录或 Token 无效");
        }

        lab.setId(id);
        // lab.setUpdatedBy(userId); // 如果有 updatedBy 字段

        boolean success = labService.updateLab(lab);
        return success ? ApiResponse.success("实验室更新成功", null)
                : ApiResponse.error("实验室更新失败");
    }

    // ✅ 删除实验室
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteLab(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            return ApiResponse.error(401, "未登录或 Token 无效");
        }

        boolean success = labService.deleteLab(id);
        return success ? ApiResponse.success("实验室删除成功", null)
                : ApiResponse.error("实验室不存在或删除失败");
    }
}
