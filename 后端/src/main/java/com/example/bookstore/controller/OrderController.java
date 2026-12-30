package com.example.bookstore.controller;

import com.example.bookstore.entity.Book;
import com.example.bookstore.entity.Order;
import com.example.bookstore.mapper.BookMapper;
import com.example.bookstore.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private BookMapper bookMapper;

    // 购买/创建订单
    @PostMapping
    public Map<String, Object> createOrder(@RequestBody Order order) {
        Map<String, Object> result = new HashMap<>();
        Book book = bookMapper.findById(order.getBookId());
        if (book == null) {
            result.put("success", false);
            result.put("message", "图书不存在");
            return result;
        }
        int quantity = order.getQuantity() == null ? 1 : order.getQuantity();
        order.setQuantity(quantity);
        // 后端根据数据库价格计算总价，防止前端篡改
        order.setTotalPrice(book.getPrice().multiply(BigDecimal.valueOf(quantity)));

        orderMapper.insert(order);
        result.put("success", true);
        result.put("message", "购买成功");
        return result;
    }

    // 查看某个用户的订单
    @GetMapping("/user/{userId}")
    public List<Order> getUserOrders(@PathVariable Integer userId) {
        return orderMapper.findByUserId(userId);
    }

    // 管理员：查看所有订单
    @GetMapping("/admin/all")
    public List<Order> getAllOrders() {
        return orderMapper.findAllOrders();
    }

    // 管理员：发货/改状态
    @PutMapping("/{id}/status")
    public String updateStatus(@PathVariable Integer id, @RequestParam String status) {
        orderMapper.updateStatus(id, status);
        return "success";
    }

    // 管理员：删除订单
    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Integer id) {
        orderMapper.deleteById(id);
        return "success";
    }
}