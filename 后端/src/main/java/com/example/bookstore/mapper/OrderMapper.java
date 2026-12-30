package com.example.bookstore.mapper;

import com.example.bookstore.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {

    // 新增订单
    @Insert("INSERT INTO orders(user_id, book_id, quantity, total_price, create_time) " +
            "VALUES(#{userId}, #{bookId}, #{quantity}, #{totalPrice}, NOW())")
    void insert(Order order);

    // 查询某个用户的所有订单，并关联查出书名、作者
    @Select("SELECT o.*, b.title AS bookTitle, b.author AS bookAuthor " +
            "FROM orders o LEFT JOIN books b ON o.book_id = b.id " +
            "WHERE o.user_id = #{userId} ORDER BY o.create_time DESC")
    List<Order> findByUserId(Integer userId);

    // 管理员查看全部订单
    @Select("SELECT o.*, b.title AS bookTitle, b.author AS bookAuthor, u.username AS username " +
            "FROM orders o " +
            "LEFT JOIN books b ON o.book_id = b.id " +
            "LEFT JOIN users u ON o.user_id = u.id " +
            "ORDER BY o.create_time DESC")
    List<Order> findAllOrders();

    // 修改订单状态
    @Update("UPDATE orders SET status = #{status} WHERE id = #{id}")
    void updateStatus(@Param("id") Integer id, @Param("status") String status);

    // 删除订单
    @Delete("DELETE FROM orders WHERE id = #{id}")
    void deleteById(Integer id);
}
