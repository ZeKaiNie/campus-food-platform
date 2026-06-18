package com.food.mapper;

import com.food.entity.Wish;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface WishMapper {

    @Insert("INSERT INTO wish(title, description, like_count, create_by) VALUES(#{title}, #{description}, 0, #{createBy})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Wish wish);

    @Delete("DELETE FROM wish WHERE id = #{id}")
    void deleteById(Long id);

    @Select("SELECT * FROM wish WHERE id = #{id}")
    Wish findById(Long id);

    @Select("SELECT * FROM wish ORDER BY like_count DESC, create_time DESC")
    List<Wish> findAll();

    @Select("SELECT * FROM wish ORDER BY like_count DESC LIMIT 10")
    List<Wish> findTopByLikes();

    @Update("UPDATE wish SET like_count = like_count + 1 WHERE id = #{id}")
    void incrementLike(Long id);

    @Update("UPDATE wish SET like_count = like_count - 1 WHERE id = #{id} AND like_count > 0")
    void decrementLike(Long id);

    @Select("SELECT * FROM wish WHERE create_by = #{userId} ORDER BY create_time DESC")
    List<Wish> findByCreateBy(Long userId);
}
