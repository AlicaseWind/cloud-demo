package com.example.orderservice.config;

import com.alibaba.cloud.nacos.NacosConfigManager;
import com.alibaba.nacos.api.config.listener.Listener;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.concurrent.Executor;

/**
 * Nacos 配置最新版监听（Spring Boot 3 专用）
 */
@Component
public class NacosConfigListener {

    // 新版本固定写法：注入 NacosConfigManager
    @Autowired
    private NacosConfigManager nacosConfigManager;

    /**
     * 项目启动就注册监听
     */
    @PostConstruct
    public void startListener() throws Exception {
        // 你的配置 Data ID 和 Group
        String dataId = "order-service.yml";
        String group = "DEFAULT_GROUP";

        // 获取 ConfigService 并添加监听
        nacosConfigManager.getConfigService().addListener(dataId, group, new Listener() {

            // 配置修改时自动触发
            @Override
            public void receiveConfigInfo(String newConfigContent) {
                System.out.println("==================================");
                System.out.println("【Nacos 配置已变更】");
                System.out.println("新配置内容：\n" + newConfigContent);
                System.out.println("==================================");

                // 你可以在这里写自定义逻辑：
                // 1. 更新缓存
                // 2. 刷新规则
                // 3. 发送通知
            }

            // 线程池：默认 null 即可
            @Override
            public Executor getExecutor() {
                return null;
            }
        });
    }
}