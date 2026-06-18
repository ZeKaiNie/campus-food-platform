package com.food.mapper;

import com.food.entity.Dish;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DishMapper {

    @Insert("INSERT INTO dish(name, price, description, image_url, like_count, dislike_count, hot_score, canteen, create_by) " +
            "VALUES(#{name}, #{price}, #{description}, #{imageUrl}, 0, 0, 0, #{canteen}, #{createBy})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Dish dish);

    @Update("UPDATE dish SET name=#{name}, price=#{price}, description=#{description}, image_url=#{imageUrl}, canteen=#{canteen} WHERE id=#{id}")
    void update(Dish dish);

    @Delete("DELETE FROM dish WHERE id = #{id}")
    void deleteById(Long id);

    @Select("SELECT * FROM dish WHERE id = #{id}")
    Dish findById(Long id);

    @Select("SELECT * FROM dish WHERE canteen = #{canteen} ORDER BY hot_score DESC, create_time DESC")
    List<Dish> findByCanteen(String canteen);

    @Select("SELECT * FROM dish ORDER BY hot_score DESC, create_time DESC")
    List<Dish> findAll();

    @Select("SELECT * FROM dish ORDER BY like_count DESC LIMIT 10")
    List<Dish> findTopByLikes();

    @Select("SELECT * FROM dish WHERE create_by = #{userId} ORDER BY create_time DESC")
    List<Dish> findByCreateBy(Long userId);

    @Update("UPDATE dish SET like_count = like_count + 1, hot_score = hot_score + 2 WHERE id = #{id}")
    void incrementLike(Long id);

    @Update("UPDATE dish SET like_count = like_count - 1, hot_score = hot_score - 2 WHERE id = #{id} AND like_count > 0")
    void decrementLike(Long id);

    @Update("UPDATE dish SET dislike_count = dislike_count + 1, hot_score = hot_score - 1 WHERE id = #{id}")
    void incrementDislike(Long id);

    @Update("UPDATE dish SET dislike_count = dislike_count - 1, hot_score = hot_score + 1 WHERE id = #{id} AND dislike_count > 0")
    void decrementDislike(Long id);
}
