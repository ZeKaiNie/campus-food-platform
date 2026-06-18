package com.food.service;

import com.food.entity.Wish;
import com.food.entity.WishLike;
import com.food.mapper.WishLikeMapper;
import com.food.mapper.WishMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WishService {

    @Autowired
    private WishMapper wishMapper;

    @Autowired
    private WishLikeMapper wishLikeMapper;

    public void create(Wish wish) {
        wishMapper.insert(wish);
    }

    public void delete(Long id) {
        wishMapper.deleteById(id);
    }

    public Wish getById(Long id) {
        return wishMapper.findById(id);
    }

    public List<Wish> listAll() {
        return wishMapper.findAll();
    }

    public List<Wish> getTopRanking() {
        return wishMapper.findTopByLikes();
    }

    public List<Wish> listByUser(Long userId) {
        return wishMapper.findByCreateBy(userId);
    }

    public boolean isLikedByUser(Long wishId, Long userId) {
        return wishLikeMapper.findByWishAndUser(wishId, userId) != null;
    }

    @Transactional
    public void toggleLike(Long wishId, Long userId) {
        Wish wish = wishMapper.findById(wishId);
        if (wish == null) {
            throw new RuntimeException("心愿不存在");
        }
        WishLike existing = wishLikeMapper.findByWishAndUser(wishId, userId);
        if (existing != null) {
            wishLikeMapper.deleteById(existing.getId());
            wishMapper.decrementLike(wishId);
        } else {
            WishLike wl = new WishLike();
            wl.setWishId(wishId);
            wl.setUserId(userId);
            wishLikeMapper.insert(wl);
            wishMapper.incrementLike(wishId);
        }
    }
}
