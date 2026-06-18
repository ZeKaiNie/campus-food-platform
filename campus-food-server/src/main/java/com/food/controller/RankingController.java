package com.food.controller;

import com.food.dto.Result;
import com.food.entity.Dish;
import com.food.entity.Wish;
import com.food.service.DishService;
import com.food.service.WishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ranking")
public class RankingController {

    @Autowired
    private DishService dishService;

    @Autowired
    private WishService wishService;

    @GetMapping("/dishes")
    public Result<List<Dish>> dishRanking() {
        return Result.success(dishService.getTopRanking());
    }

    @GetMapping("/wishes")
    public Result<List<Wish>> wishRanking() {
        return Result.success(wishService.getTopRanking());
    }
}
