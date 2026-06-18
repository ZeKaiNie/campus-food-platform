package com.food.mapper;

import com.food.entity.Vote;
import org.apache.ibatis.annotations.*;

@Mapper
public interface VoteMapper {

    @Insert("INSERT INTO vote(dish_id, user_id, type) VALUES(#{dishId}, #{userId}, #{type})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Vote vote);

    @Select("SELECT * FROM vote WHERE dish_id = #{dishId} AND user_id = #{userId}")
    Vote findByDishAndUser(@Param("dishId") Long dishId, @Param("userId") Long userId);

    @Delete("DELETE FROM vote WHERE id = #{id}")
    void deleteById(Long id);

    @Delete("DELETE FROM vote WHERE dish_id = #{dishId} AND user_id = #{userId}")
    void deleteByDishAndUser(@Param("dishId") Long dishId, @Param("userId") Long userId);
}
