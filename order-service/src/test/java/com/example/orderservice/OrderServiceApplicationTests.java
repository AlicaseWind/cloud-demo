package com.example.orderservice;

import com.alibaba.cloud.nacos.discovery.NacosDiscoveryClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

@SpringBootTest
class OrderServiceApplicationTests {
    @Autowired
    private DiscoveryClient discoveryClient;
    @Autowired
    private NacosDiscoveryClient nacosDiscoveryClient;


    @Test
    void discoveryClientTest() {
        System.out.println();
        for (String service : discoveryClient.getServices()) {
            System.out.print(service+":");
            for (ServiceInstance instance : discoveryClient.getInstances(service)) {
                System.out.println(instance.getHost()+":"+instance.getPort());
            }
        }
    }
    @Test
    void  NacosDiscoveryClientTeat(){
        for (String service : nacosDiscoveryClient.getServices()) {
            System.out.println("service="+service);
            for (ServiceInstance instance : nacosDiscoveryClient.getInstances(service)) {
                System.out.println("ip="+instance.getHost()+" port="+instance.getPort());
            }
        }
    }

}
