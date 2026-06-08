package com.example.productservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;


/**
 * 商品服务启动类，开启 Nacos 服务发现注册。
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ProductServiceApplication {

    /**
     * Spring Boot 应用启动入口。
     * 自动装配 Spring 上下文，启动内嵌 Web 服务器，
     * 并向 Nacos 注册中心注册当前服务。
     *
     * @param args 命令行传入的启动参数，可在启动时动态覆盖 application.properties 中的配置
     */

    public static void main(String[] args) {
        // 启动 Spring Boot 应用并初始化整个 IoC 容器
        SpringApplication.run(ProductServiceApplication.class, args);

    }

}
