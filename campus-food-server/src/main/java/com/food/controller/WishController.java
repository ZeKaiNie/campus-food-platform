package com.food.controller;

import com.food.dto.Result;
import com.food.entity.Wish;
import com.food.service.WishService;
import com.food.util.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishes")
public class WishController {

    @Autowired
    private WishService wishService;

    @GetMapping
    public Result<List<Wish>> list() {
        List<Wish> wishes = wishService.listAll();
        Long userId = UserContext.getUserId();
        for (Wish wish : wishes) {
            wish.setLiked(wishService.isLikedByUser(wish.getId(), userId));
        }
        return Result.success(wishes);
    }

    @PostMapping
    public Result<?> create(@RequestBody Wish wish) {
        wish.setCreateBy(UserContext.getUserId());
        wishService.create(wish);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        Wish wish = wishService.getById(id);
        if (wish == null) {
            return Result.error("心愿不存在");
        }
        Long userId = UserContext.getUserId();
        if (!wish.getCreateBy().equals(userId) && !"ADMIN".equals(UserContext.getRole())) {
            return Result.error("无权限操作");
        }
        wishService.delete(id);
        return Result.success();
    }

    @PostMapping("/{id}/like")
    public Result<?> like(@PathVariable Long id) {
        wishService.toggleLike(id, UserContext.getUserId());
        return Result.success();
    }
}
