package com.example.orderservice.controller;

import com.alibaba.cloud.nacos.discovery.NacosDiscoveryClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * 订单服务控制器。
 * 演示如何通过 RestTemplate + Nacos 服务发现，远程调用 product-service 的接口。
 */
@RestController
@Slf4j
public class OrderController {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private DiscoveryClient DiscoveryClient;
    @Autowired
    private LoadBalancerClient loadBalancerClient;




    /**
     * 创建订单并远程查询商品信息。
     * 调用链路：
     * 浏览器 → order-service(/order/create/{productId})
     *        → RestTemplate 通过 Nacos 解析 "product-service" 为实际地址
     *        → HTTP GET 调用 product-service(/product/{productId})
     *        → 返回商品信息拼接订单结果
     *
     * @param productId 要关联的商品 ID
     * @return 订单创建结果，包含远程获取的商品信息
     */
    @GetMapping("/order/create/{productId}")
    public String createOrder(@PathVariable("productId") Long productId) {
        /*
         * 远程调用 product-service：
         * 这里的 URL 使用服务名 "product-service" 而非 localhost:8001，
         * @LoadBalanced RestTemplate 会自动通过 Nacos 将服务名解析为真实地址。
         */
        String productInfo= getProductInfoByLoadBalancerClient(productId);


        // 模拟订单创建逻辑，将远程获取的商品信息拼入结果
        return "订单创建成功！\n"
                + "订单编号: ORD-" + System.currentTimeMillis() + "\n"
                + "关联商品信息: " + productInfo;

    }

    public String getProductInfoByDiscoveryClient(@PathVariable("productId") Long productId) {
        List<ServiceInstance> instances = DiscoveryClient.getInstances("product-service");
        ServiceInstance instance = instances.get(0);
        String url = "http://product-service/product/" + productId;
        log.info("调用域名:"+url);
        return restTemplate.getForObject(url, String.class);
    }

    public String getProductInfoByLoadBalancerClient(@PathVariable("productId") Long productId) {
        ServiceInstance instance = loadBalancerClient.choose("product-service");
        String url = "http://product-service/product/" + productId;
        log.info("调用域名:http://product-service/product/" + productId
                +" 转换后实际ip+端口："+instance.getHost()+":"+instance.getPort());
        return restTemplate.getForObject(url, String.class);
    }
}
