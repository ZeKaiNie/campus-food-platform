package com.food.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Dish {
    private Long id;
    private String name;
    private Double price;
    private String description;
    private String imageUrl;
    private Integer likeCount;
    private Integer dislikeCount;
    private Integer hotScore;
    private String canteen;
    private Long createBy;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    private String userVote;
}
