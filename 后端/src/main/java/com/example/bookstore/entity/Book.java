package com.example.bookstore.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

// Book.java
@Data
public class Book {
    private Integer id;
    private String title;
    private String description;
    private BigDecimal price;
    private Integer sellerId;
    private Integer stock;
    private String author;
    private Date createdTime;
    private Date updatedTime;
    private Integer likeCount;
    private Integer commentCount;
    private String category;
    private Integer status;
}
