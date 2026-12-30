package com.example.bookstore.controller;

import com.example.bookstore.entity.Book;
import com.example.bookstore.mapper.BookMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin // 允许跨域
public class BookController {
    @Autowired
    private BookMapper bookMapper;

    // 首页/排序/分类/搜索 (整合)
    @GetMapping
    public List<Book> getBooks(@RequestParam(required = false) String sort,
                               @RequestParam(required = false) String category,
                               @RequestParam(required = false) String keyword) {
        // 1. 搜索优先
        if (keyword != null && !keyword.isEmpty()) {
            return bookMapper.searchByTitle(keyword);
        }
        // 2. 分类筛选
        if (category != null && !category.isEmpty()) {
            return bookMapper.findByCategory(category);
        }
        // 3. 按收藏数排序
        if ("like".equals(sort)) {
            return bookMapper.findAllSortedByLike();
        }
        // 4. 默认按最新上架排序
        return bookMapper.findAllSortedByTime();
    }

    // 图书详情
    @GetMapping("/{id}")
    public Book getBook(@PathVariable Integer id) {
        return bookMapper.findById(id);
    }

    // 管理端：新增
    @PostMapping
    public String addBook(@RequestBody Book book) {
        book.setSellerId(1); // 演示用，实际从token获取
        bookMapper.insert(book);
        return "success";
    }

    // 管理端：删除(下架)
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Integer id) {
        bookMapper.deleteById(id);
        return "success";
    }

    // 收藏(点赞)
    @PostMapping("/{id}/like")
    public String like(@PathVariable Integer id, @RequestParam Integer userId) {
        bookMapper.likeBook(id);
        bookMapper.insertFavorite(userId, id);
        return "success";
    }

    // 查询某用户的收藏图书
    @GetMapping("/favorites/{userId}")
    public List<Book> getFavorites(@PathVariable Integer userId) {
        return bookMapper.findFavoritesByUserId(userId);
    }

    // 管理员：查看全部图书（含下架）
    @GetMapping("/admin/all")
    public List<Book> getAllForAdmin() {
        return bookMapper.findAllForAdmin();
    }

    // 管理员：修改图书
    @PutMapping("/{id}")
    public String updateBook(@PathVariable Integer id, @RequestBody Book book) {
        book.setId(id);
        bookMapper.updateBook(book);
        return "success";
    }

    // 管理员：下架
    @PutMapping("/{id}/offline")
    public String offline(@PathVariable Integer id) {
        bookMapper.offlineBook(id);
        return "success";
    }

    // 管理员：重新上架
    @PutMapping("/{id}/online")
    public String online(@PathVariable Integer id) {
        bookMapper.onlineBook(id);
        return "success";
    }

    // 管理员：物理删除
    @DeleteMapping("/{id}/hard")
    public String hardDelete(@PathVariable Integer id) {
        bookMapper.hardDeleteById(id);
        return "success";
    }
}
