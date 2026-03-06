package com.example.lab_mis.mapper;

import com.example.lab_mis.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserMapperTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    void testGetByUsernameAndPassword() {
        // 假设数据库里已经有一条用户记录:
        // username = "admin", password = "123456"
        String username = "testUser";
        String password = "test123";

        User user = userMapper.getByUsernameAndPassword(username, password);

        assertNotNull(user, "用户应该存在，但返回了 null");
        assertEquals(username, user.getUsername(), "用户名不匹配");
        assertEquals(password, user.getPassword(), "密码不匹配");

        System.out.println("查询到用户: " + user.getId() + " - " + user.getRealName());
    }

    @Test
    void testFindByUsername() {
        String username = "admin";
        User user = userMapper.findByUsername(username);

        assertNotNull(user, "根据用户名查询失败");
        assertEquals(username, user.getUsername());
    }

    @Test
    void testInsertUser() {
        User newUser = new User();
        newUser.setUsername("testUser");
        newUser.setPassword("test123");
        newUser.setRealName("测试用户");
        newUser.setRole(0);
        newUser.setEmail("test@example.com");
        newUser.setPhone("123456789");
        newUser.setStatus(1);

        int rows = userMapper.insert(newUser);
        assertEquals(1, rows, "插入用户失败");

        System.out.println("新建用户成功，ID: " + newUser.getId());
    }
}
