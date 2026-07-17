package com.bookmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookManagerApplication {
    public static void main(String[] args) {
        SpringApplication.run(BookManagerApplication.class, args);
        System.out.println("============================================");
        System.out.println("  图书管理系统启动成功！");
        System.out.println("  访问地址: http://localhost:8081");
        System.out.println("  API 文档 (开发中)");
        System.out.println("============================================");
    }
}
