package com.example.orderservice.controller;



import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RefreshScope
public class ConfigController {

    @Value("${app.name:默认订单服务}")
    private String appName;

    @Value("${app.version:默认版本}")
    private String appVersion;

    @Value("${app.limit:10}")
    private Integer appLimit;

    @GetMapping("/config")
    public String getConfig(){
        log.info("appName:" + appName+ " | appVersion:" + appVersion+ " | appLimit:" + appLimit);
        return "配置：" + appName + " | " + appVersion + " | " + appLimit;
    }
}