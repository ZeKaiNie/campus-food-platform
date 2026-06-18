package com.food.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Vote {
    private Long id;
    private Long dishId;
    private Long userId;
    private String type;
    private LocalDateTime createTime;
}
