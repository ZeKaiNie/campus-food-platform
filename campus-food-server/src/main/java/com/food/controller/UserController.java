package com.food.controller;

import com.food.dto.Result;
import com.food.entity.Dish;
import com.food.entity.User;
import com.food.entity.Wish;
import com.food.service.DishService;
import com.food.service.UserService;
import com.food.service.WishService;
import com.food.util.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private DishService dishService;

    @Autowired
    private WishService wishService;

    @GetMapping("/profile")
    public Result<?> profile() {
        User user = userService.getById(UserContext.getUserId());
        if (user != null) {
            user.setPassword(null);
        }
        return Result.success(user);
    }

    @GetMapping("/dishes")
    public Result<List<Dish>> myDishes() {
        return Result.success(dishService.listByUser(UserContext.getUserId()));
    }

    @GetMapping("/wishes")
    public Result<List<Wish>> myWishes() {
        return Result.success(wishService.listByUser(UserContext.getUserId()));
    }

    @GetMapping("/posts")
    public Result<?> myPosts() {
        List<Dish> dishes = dishService.listByUser(UserContext.getUserId());
        List<Wish> wishes = wishService.listByUser(UserContext.getUserId());
        Map<String, Object> data = new HashMap<>();
        data.put("dishes", dishes);
        data.put("wishes", wishes);
        return Result.success(data);
    }
}
