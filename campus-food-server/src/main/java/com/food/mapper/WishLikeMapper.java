package com.food.mapper;

import com.food.entity.WishLike;
import org.apache.ibatis.annotations.*;

@Mapper
public interface WishLikeMapper {

    @Insert("INSERT INTO wish_like(wish_id, user_id) VALUES(#{wishId}, #{userId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(WishLike wishLike);

    @Select("SELECT * FROM wish_like WHERE wish_id = #{wishId} AND user_id = #{userId}")
    WishLike findByWishAndUser(@Param("wishId") Long wishId, @Param("userId") Long userId);

    @Delete("DELETE FROM wish_like WHERE id = #{id}")
    void deleteById(Long id);
}
