package com.example.productservice.bean;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 商品实体类。
 */
@Data
public class Product {
    private Long id;
    private BigDecimal price;
    private String productName;
    private String productColor;
    private Integer num;
}
