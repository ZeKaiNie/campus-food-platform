package com.food.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WishLike {
    private Long id;
    private Long wishId;
    private Long userId;
    private LocalDateTime createTime;
}
