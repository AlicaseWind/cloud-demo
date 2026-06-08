package com.example.orderservice.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * RestTemplate 配置类。
 * 注入一个具备负载均衡能力的 RestTemplate，使其能够通过服务名（而非 IP:端口）
 * 发起 HTTP 调用，由 Nacos + LoadBalancer 自动解析为实际的实例地址。
 */
@Configuration
public class RestTemplateConfig {

    /**
     * 创建带有 @LoadBalanced 注解的 RestTemplate Bean。
     * 负载均衡流程：
     * 1. 调用方使用服务名（如 "product-service"）替代 IP:端口
     * 2. RestTemplate 拦截器从 Nacos 拉取该服务的所有实例列表
     * 3. LoadBalancer 按策略（默认轮询）选择一个实例
     * 4. 将服务名替换为选中实例的真实 IP:端口，发起 HTTP 请求
     *
     * @return 具备负载均衡能力的 RestTemplate 实例
     */
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
