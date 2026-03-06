package com.example.lab_mis.controller;

import com.example.lab_mis.common.ApiResponse;
import com.example.lab_mis.entity.User;
import com.example.lab_mis.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import jakarta.servlet.http.HttpSession;


import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true") // 允许跨域，开发阶段可加
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 查询所有用户
    @GetMapping

    public ApiResponse<List<User>> getAllUsers() {
        return ApiResponse.success(userService.findAll());
    }

    // 根据 ID 查询单个用户
    @GetMapping("/{id}")
    public ApiResponse<User> getUserById(@PathVariable Long id) {
        User user = userService.findById(id);
        return user != null ? ApiResponse.success(user) : ApiResponse.error("用户不存在");
    }


    // 根据用户名查询用户（可用于登录验证）
    @GetMapping("/username/{username}")
    public ApiResponse<User> getUserByUsername(@PathVariable String username) {
        User user = userService.findByUsername(username);
        return user != null ? ApiResponse.success(user) : ApiResponse.error("用户不存在");
    }

    // 新增用户
    @PostMapping

    public ApiResponse<String> addUser(@RequestBody User user) {
        boolean success = userService.addUser(user);
        return success ? ApiResponse.success("用户创建成功") : ApiResponse.error("用户名已存在");
    }
    // 更新用户
    @PutMapping
    public ApiResponse<String> updateUser(@RequestBody User user) {

        boolean success = userService.updateUser(user);
        return success ? ApiResponse.success("用户更新成功") : ApiResponse.error("更新失败");

    }

    // 删除用户
    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteUser(@PathVariable Long id) {

        boolean success = userService.deleteUser(id);
     //   return success ? ResponseEntity.ok("User deleted") : ResponseEntity.status(404).body("User not found");
        return success ? ApiResponse.success("用户删除成功", null) : ApiResponse.error("用户不存在");
    }


     //修改当前登录用户的个人信息

    @PutMapping("/profile")
   // public Object updateProfile(@RequestBody User updateForm, HttpSession session) {
    public ApiResponse<String> updateProfile(@RequestBody User updateForm, HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId"); // 从 JWT 注入

       // User sessionUser = (User) session.getAttribute("user");
      //  if (sessionUser == null) {
           // return "未登录，请重新登录";
        if (userId == null) {
            return ApiResponse.error(401, "未登录或 Token 无效");

        }

        // 设置 ID 为当前登录用户的 ID，防止恶意操作其他用户
        //updateForm.setId(sessionUser.getId());
        updateForm.setId(userId);


        boolean success = userService.updateUser(updateForm);
        return success ? ApiResponse.success("信息修改成功", null) : ApiResponse.error("修改失败");


    }
    // ✅ 获取当前登录用户信息（基于 JWT）
    @GetMapping("/me")
    public ApiResponse<User> getCurrentUser(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            return ApiResponse.error(401, "未登录或 Token 无效");
        }
        User user = userService.findById(userId);
        return user != null ? ApiResponse.success(user) : ApiResponse.error("用户不存在");
    }
    // ✅ 修改密码
    // ✅ 修改密码
    @PutMapping("/change-password")
    public ApiResponse<String> changePassword(@RequestBody Map<String, String> pwdForm,
                                              HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        if (userId == null) {
            return ApiResponse.error(401, "未登录或 Token 无效");
        }

        String oldPassword = pwdForm.get("oldPassword");
        String newPassword = pwdForm.get("newPassword");

        User user = userService.findById(userId);
        if (user == null) {
            return ApiResponse.error("用户不存在");
        }

        // 校验旧密码
        if (!user.getPassword().equals(oldPassword)) {
            return ApiResponse.error("旧密码错误");
        }

        // 更新为新密码
        user.setPassword(newPassword);
        boolean success = userService.updateUser(user);
        return success ? ApiResponse.success("密码修改成功", null)
                : ApiResponse.error("密码修改失败");
    }



}
