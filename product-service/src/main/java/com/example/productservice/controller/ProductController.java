package com.example.productservice.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.nacos.shaded.com.google.gson.internal.JsonReaderInternalAccess;
import com.example.productservice.bean.Product;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.lang.reflect.Type;
import java.math.BigDecimal;

/**
 * 商品服务控制器，对外暴露商品查询的 REST API。
 */
@RestController
@Slf4j
public class ProductController {

    /**
     * 根据商品 ID 查询商品详情。
     * 该接口可被其他微服务通过 HTTP 远程调用。
     *
     * @param productId 商品 ID
     * @return 拼接了商品信息的字符串
     */
    @GetMapping("/product/{productId}")
    public Product getProduct(@PathVariable("productId") Long productId) {
        log.info("调用---------------------------");
        // 模拟从数据库查询商品
        Product product = new Product();
        product.setId(productId);
        product.setProductName("示例商品-" + productId);
        product.setPrice(new BigDecimal("99.99"));
        product.setProductColor("红色");
        product.setNum(100);
        return product;
        //return JSON.parseObject(product.toString(), (Type) Product.class);
        /**
        // 返回商品信息，供调用方（如 order-service）解析使用
        return "商品ID: " + product.getId()
                + ", 名称: " + product.getProductName()
                + ", 价格: " + product.getPrice()
                + ", 颜色: " + product.getProductColor()
                + ", 库存: " + product.getNum();
         */
    }
}
