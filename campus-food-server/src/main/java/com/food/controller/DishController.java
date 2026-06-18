package com.food.controller;

import com.food.dto.Result;
import com.food.entity.Dish;
import com.food.service.DishService;
import com.food.util.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dishes")
public class DishController {

    @Autowired
    private DishService dishService;

    @GetMapping
    public Result<List<Dish>> list(@RequestParam(required = false) String canteen) {
        List<Dish> dishes;
        if (canteen != null && !canteen.isEmpty()) {
            dishes = dishService.listByCanteen(canteen);
        } else {
            dishes = dishService.listAll();
        }
        Long userId = UserContext.getUserId();
        for (Dish dish : dishes) {
            dish.setUserVote(dishService.getUserVoteType(dish.getId(), userId));
        }
        return Result.success(dishes);
    }

    @GetMapping("/{id}")
    public Result<Dish> detail(@PathVariable Long id) {
        Dish dish = dishService.getById(id);
        if (dish != null) {
            dish.setUserVote(dishService.getUserVoteType(id, UserContext.getUserId()));
        }
        return Result.success(dish);
    }

    @PostMapping
    public Result<?> create(@RequestBody Dish dish) {
        if (!"ADMIN".equals(UserContext.getRole())) {
            return Result.error("无权限操作");
        }
        dish.setCreateBy(UserContext.getUserId());
        dishService.create(dish);
        return Result.success();
    }

    @PutMapping("/{id}")
    public Result<?> update(@PathVariable Long id, @RequestBody Dish dish) {
        if (!"ADMIN".equals(UserContext.getRole())) {
            return Result.error("无权限操作");
        }
        dish.setId(id);
        dishService.update(dish);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        if (!"ADMIN".equals(UserContext.getRole())) {
            return Result.error("无权限操作");
        }
        dishService.delete(id);
        return Result.success();
    }

    @PostMapping("/{id}/vote")
    public Result<?> vote(@PathVariable Long id, @RequestBody Map<String, String> body) {
        dishService.vote(id, UserContext.getUserId(), body.get("type"));
        return Result.success();
    }
}
