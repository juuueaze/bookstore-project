package com.example.bookstore.mapper;

import com.example.bookstore.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("SELECT * FROM users WHERE username = #{username}")
    User findByUsername(String username);

    @Insert("INSERT INTO users(username, password, nickname, role) " +
            "VALUES(#{username}, #{password}, #{nickname}, #{role})")
    void insert(User user);
}
