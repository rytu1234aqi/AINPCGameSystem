package com.example.aigamenpc;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.aigamenpc.mapper")
public class AiGameNpcApplication {
    public static void main(String[] args) {
        SpringApplication.run(AiGameNpcApplication.class, args);
    }
}
