package com.mango.system;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MangoSystemApplication {
    private static final Logger log = LoggerFactory.getLogger(MangoSystemApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(MangoSystemApplication.class, args);

        log.info("Mango 系统管理服务启动成功！");
    }
}
