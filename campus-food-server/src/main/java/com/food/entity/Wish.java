package com.food.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Wish {
    private Long id;
    private String title;
    private String description;
    private Integer likeCount;
    private Long createBy;
    private LocalDateTime createTime;

    private Boolean liked;
}
