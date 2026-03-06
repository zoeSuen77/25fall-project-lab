package com.example.lab_mis.controller;

import com.example.lab_mis.common.ApiResponse;
import com.example.lab_mis.entity.Notice;
import com.example.lab_mis.service.NoticeService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notices")
@CrossOrigin
public class NoticeController {

    @Autowired
    private NoticeService noticeService;

    // ✅ 所有人：获取全部公告
    @GetMapping
    public ApiResponse<List<Notice>> getAll() {
        return ApiResponse.success(noticeService.getAll());
    }

    // ✅ 所有人：根据 ID 查询公告
    @GetMapping("/{id}")
    public ApiResponse<Notice> getById(@PathVariable Long id) {
        Notice notice = noticeService.getById(id);
        return notice != null ? ApiResponse.success(notice) : ApiResponse.error("公告不存在");
    }

    // ✅ 管理员：新增公告
    @PostMapping
    public ApiResponse<String> add(@RequestBody Notice notice, HttpServletRequest request) {
        Integer role = (Integer) request.getAttribute("role");
        if (role == null || role != 2) { // 2 = 管理员
            return ApiResponse.error(403, "无权限发布公告");
        }

        noticeService.add(notice);
        return ApiResponse.success("公告发布成功", null);
    }

    // ✅ 管理员：修改公告
    @PutMapping
    public ApiResponse<String> update(@RequestBody Notice notice, HttpServletRequest request) {
        Integer role = (Integer) request.getAttribute("role");
        if (role == null || role != 2) {
            return ApiResponse.error(403, "无权限修改公告");
        }

        noticeService.update(notice);
        return ApiResponse.success("公告修改成功", null);
    }

    // ✅ 管理员：删除公告
    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id, HttpServletRequest request) {
        Integer role = (Integer) request.getAttribute("role");
        if (role == null || role != 2) {
            return ApiResponse.error(403, "无权限删除公告");
        }

        noticeService.delete(id);
        return ApiResponse.success("公告删除成功", null);
    }

    // ✅ 所有人：获取置顶公告
    @GetMapping("/pinned")
    public ApiResponse<List<Notice>> getPinned() {
        return ApiResponse.success(noticeService.getPinned());
    }

    // ✅ 所有人：按标题搜索公告
    @GetMapping("/search")
    public ApiResponse<List<Notice>> searchByTitle(@RequestParam("q") String keyword) {
        return ApiResponse.success(noticeService.searchByTitle(keyword));
    }
}
