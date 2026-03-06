package com.example.lab_mis;
/*
启动类
 */
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication
@MapperScan("com.example.lab_mis.mapper")
public class LabMisApplication {

	public static void main(String[] args) {
		SpringApplication.run(LabMisApplication.class, args);
	}

}
