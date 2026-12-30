package com.example.bookstore.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class Order {
    private Integer id;
    private Integer userId;
    private Integer bookId;
    private Integer quantity;
    private BigDecimal totalPrice;
    private Date createTime;

    // 联表查询时用于展示书名、作者
    private String bookTitle;
    private String bookAuthor;

    private String username;   // 下单用户名
    private String status;     // 订单状态
}
