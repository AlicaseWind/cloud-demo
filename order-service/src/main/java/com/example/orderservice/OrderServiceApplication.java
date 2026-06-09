package com.example.orderservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 订单服务启动类。
 * 注册到 Nacos 后，可通过 @LoadBalanced RestTemplate
 * 以服务名（product-service）远程调用商品服务。
 */
@EnableDiscoveryClient
@SpringBootApplication
public class OrderServiceApplication {

    /**
     * Spring Boot 应用启动入口。
     *0
     * @param args 命令行参数
     */
    public static void main(String[] args) {

        SpringApplication.run(OrderServiceApplication.class, args);
    }

}
