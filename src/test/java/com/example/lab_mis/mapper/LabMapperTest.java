package com.example.lab_mis.mapper;

import com.example.lab_mis.entity.Lab;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class LabMapperTest {

    @Autowired
    private LabMapper labMapper;

    @Test
    public void testInsertLab() {
        Lab lab = new Lab();
        lab.setName("测试实验室");
        lab.setBuilding("B栋");
        lab.setRoom("B201");
        lab.setCapacity(40);
        lab.setStatus(1);

        int rows = labMapper.insert(lab);
        assertEquals(1, rows);
        assertNotNull(lab.getId());

        System.out.println("✅ 插入成功，ID: " + lab.getId());
    }

    @Test
    public void testFindAllLabs() {
        List<Lab> labs = labMapper.findAll();
        assertNotNull(labs);
        assertTrue(labs.size() >= 0);

        System.out.println("✅ 实验室列表:");
        labs.forEach(System.out::println);
    }

    @Test
    public void testFindById() {
        Lab lab = labMapper.findById(1L); // 你可以根据实际已有数据调整 ID
        if (lab != null) {
            System.out.println("✅ 查询成功: " + lab);
        } else {
            System.out.println("⚠️ 没有找到 ID=1 的实验室");
        }
    }

    @Test
    public void testUpdateLab() {
        Lab lab = labMapper.findById(1L);
        if (lab != null) {
            lab.setName("更新后的实验室");
            int rows = labMapper.update(lab);
            assertEquals(1, rows);
            System.out.println("✅ 更新成功");
        } else {
            System.out.println("⚠️ 没有找到可更新的实验室");
        }
    }

    @Test
    public void testDeleteLab() {
        int rows = labMapper.deleteById(1L); // 根据实际 ID 选择
        System.out.println("✅ 删除行数：" + rows);
    }
}
