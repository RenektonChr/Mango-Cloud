package com.mango.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MangoAuthApplication {
    public static void main(String[] args) {
        SpringApplication.run(MangoAuthApplication.class, args);

        System.out.println("Mango 认证授权中心启动成功！");
    }
}
