package com.example.lab_mis.controller;

import com.example.lab_mis.common.ApiResponse;
import com.example.lab_mis.entity.Equipment;
import com.example.lab_mis.service.EquipmentService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipment")
@CrossOrigin
public class EquipmentController {

    @Autowired
    private EquipmentService equipmentService;

    // ✅ 查询所有设备
    @GetMapping
    public ApiResponse<List<Equipment>> getAll() {
        return ApiResponse.success(equipmentService.getAll());
    }

    // ✅ 根据 ID 查询设备
    @GetMapping("/{id}")
    public ApiResponse<Equipment> getById(@PathVariable Long id) {
        Equipment eq = equipmentService.getById(id);
        return eq != null ? ApiResponse.success(eq) : ApiResponse.error("设备不存在");
    }


    @PostMapping
    public ApiResponse<String> add(@RequestBody Equipment equipment) {
        equipmentService.add(equipment); // manufacturer 已经是设备的属性
        return ApiResponse.success("设备新增成功", null);
    }

    @PutMapping
    public ApiResponse<String> update(@RequestBody Equipment equipment) {
        equipmentService.update(equipment);
        return ApiResponse.success("设备更新成功", null);
    }


    // ✅ 删除设备
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            return ApiResponse.error(401, "未登录或 Token 无效");
        }

        equipmentService.delete(id);
        return ApiResponse.success("设备删除成功", null);
    }

    // ✅ 搜索设备
    @GetMapping("/search")
    public ApiResponse<List<Equipment>> search(@RequestParam("q") String keyword) {
        return ApiResponse.success(equipmentService.search(keyword));
    }
}
