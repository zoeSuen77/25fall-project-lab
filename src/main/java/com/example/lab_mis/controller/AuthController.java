package com.example.lab_mis.controller;

import com.example.lab_mis.common.ApiResponse;
import com.example.lab_mis.entity.User;
import com.example.lab_mis.service.UserRoleService;
import com.example.lab_mis.service.UserService;
import com.example.lab_mis.util.JwtUtil;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRoleService userRoleService;

    /**
     * 登录接口 - 返回 JWT + 用户信息 + 角色
     */
    @PostMapping("/login")
    public ApiResponse login(@RequestBody User loginUser) {
        User dbUser = userService.getByUsernameAndPassword(
                loginUser.getUsername(),
                loginUser.getPassword()
        );

        if (dbUser == null) {
            return ApiResponse.error("用户名或密码错误");
        }

/**
        // 获取角色
        List<String> roles = userRoleService.getRolesByUserId(dbUser.getId());
        String mainRole = roles.isEmpty() ? "user" : roles.get(0);

        // 生成 JWT，存 userId + role
        String token = JwtUtil.generateToken(dbUser.getId(), mainRole);
*/
        String token = JwtUtil.generateToken(dbUser.getId(), dbUser.getRole());

        // 返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("user", dbUser);
        result.put("roles", dbUser.getRole());
        //System.out.println("前端传入密码 = " + loginUser.getPassword());
       // User dbUser1 = userService.findByUsername(loginUser.getUsername());
       // System.out.println("数据库存储密码 = " + dbUser1.getPassword());

        return ApiResponse.success(result);
    }

    /**
     * 获取当前登录用户（基于 JWT，而不是 Session）
     */
    @GetMapping("/me")
    public ApiResponse getCurrentUser(@RequestHeader("Authorization") String authHeader) {
        System.out.println("AuthController.me 被调用了");

        try {
            String token = authHeader.replace("Bearer ", "");
            Claims claims = JwtUtil.parseToken(token);

            Long userId = claims.get("userId", Long.class);
            Integer role = claims.get("role",Integer.class);

            // 查用户基本信息（从数据库）
            User dbUser = userService.findById(userId);

            // 返回 token 里存的 role，而不是再查库
            Map<String, Object> result = new HashMap<>();
            result.put("user", dbUser);
            result.put("role", role);

            return ApiResponse.success(result);
        } catch (Exception e) {
            return ApiResponse.error("未登录或 token 无效");
        }
    }
    @PostMapping("/logout")
    public ApiResponse logout() {
        // JWT 无需服务端销毁，只需前端删除本地 token
        return ApiResponse.success("退出成功");
    }
}
