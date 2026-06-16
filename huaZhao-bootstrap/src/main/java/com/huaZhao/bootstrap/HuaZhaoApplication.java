package com.huaZhao.bootstrap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 华照服务启动类
 */
@SpringBootApplication(scanBasePackages = "com.huaZhao")
public class HuaZhaoApplication {

    public static void main(String[] args) {
        SpringApplication.run(HuaZhaoApplication.class, args);
    }
}