package com.example.bookstore.mapper;

import com.example.bookstore.entity.Book;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BookMapper {
    @Select("SELECT * FROM books WHERE status = 1 ORDER BY created_time DESC")
    List<Book> findAllSortedByTime();

    @Select("SELECT * FROM books WHERE status = 1 ORDER BY like_count DESC")
    List<Book> findAllSortedByLike();

    @Select("SELECT * FROM books WHERE id = #{id}")
    Book findById(Integer id);

    @Insert("INSERT INTO books(title, description, price, seller_id, stock, author, category, created_time) " +
            "VALUES(#{title}, #{description}, #{price}, #{sellerId}, #{stock}, #{author}, #{category}, NOW())")
    void insert(Book book);

    @Update("UPDATE books SET status = 0 WHERE id = #{id}")
    void deleteById(Integer id);

    @Update("UPDATE books SET like_count = like_count + 1 WHERE id = #{id}")
    void likeBook(Integer id);

    @Select("SELECT * FROM books WHERE title LIKE CONCAT('%',#{keyword},'%') AND status=1")
    List<Book> searchByTitle(String keyword);

    @Select("SELECT * FROM books WHERE status = 1 AND category = #{category} ORDER BY created_time DESC")
    List<Book> findByCategory(String category);

    @Insert("INSERT IGNORE INTO favorites(user_id, book_id) VALUES(#{userId}, #{bookId})")
    void insertFavorite(@Param("userId") Integer userId, @Param("bookId") Integer bookId);

    @Select("SELECT b.* FROM books b INNER JOIN favorites f ON b.id = f.book_id WHERE f.user_id = #{userId}")
    List<Book> findFavoritesByUserId(Integer userId);

    // 管理员查看所有图书（包含已下架 status=0 的）
    @Select("SELECT * FROM books ORDER BY id DESC")
    List<Book> findAllForAdmin();

    // 修改图书信息
    @Update("UPDATE books SET title=#{title}, description=#{description}, price=#{price}, " +
            "stock=#{stock}, author=#{author}, category=#{category}, updated_time=NOW() WHERE id=#{id}")
    void updateBook(Book book);

    // 下架（status=0）
    @Update("UPDATE books SET status = 0 WHERE id = #{id}")
    void offlineBook(Integer id);

    // 重新上架（status=1）
    @Update("UPDATE books SET status = 1 WHERE id = #{id}")
    void onlineBook(Integer id);

    // 物理删除（真正删掉记录）
    @Delete("DELETE FROM books WHERE id = #{id}")
    void hardDeleteById(Integer id);
}
