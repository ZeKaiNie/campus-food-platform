package com.food.service;

import com.food.entity.Dish;
import com.food.entity.Vote;
import com.food.mapper.DishMapper;
import com.food.mapper.VoteMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DishService {

    @Autowired
    private DishMapper dishMapper;

    @Autowired
    private VoteMapper voteMapper;

    public void create(Dish dish) {
        dishMapper.insert(dish);
    }

    public void update(Dish dish) {
        dishMapper.update(dish);
    }

    public void delete(Long id) {
        dishMapper.deleteById(id);
    }

    public Dish getById(Long id) {
        return dishMapper.findById(id);
    }

    public List<Dish> listAll() {
        return dishMapper.findAll();
    }

    public List<Dish> listByCanteen(String canteen) {
        return dishMapper.findByCanteen(canteen);
    }

    public List<Dish> getTopRanking() {
        return dishMapper.findTopByLikes();
    }

    public List<Dish> listByUser(Long userId) {
        return dishMapper.findByCreateBy(userId);
    }

    public String getUserVoteType(Long dishId, Long userId) {
        Vote vote = voteMapper.findByDishAndUser(dishId, userId);
        return vote != null ? vote.getType() : null;
    }

    @Transactional
    public void vote(Long dishId, Long userId, String type) {
        Vote existing = voteMapper.findByDishAndUser(dishId, userId);
        Dish dish = dishMapper.findById(dishId);
        if (dish == null) {
            throw new RuntimeException("菜品不存在");
        }

        if (existing != null) {
            if (existing.getType().equals(type)) {
                voteMapper.deleteById(existing.getId());
                if ("LIKE".equals(type)) {
                    dishMapper.decrementLike(dishId);
                } else {
                    dishMapper.decrementDislike(dishId);
                }
            } else {
                existing.setType(type);
                voteMapper.deleteById(existing.getId());
                voteMapper.insert(existing);
                if ("LIKE".equals(type)) {
                    dishMapper.decrementDislike(dishId);
                    dishMapper.incrementLike(dishId);
                } else {
                    dishMapper.decrementLike(dishId);
                    dishMapper.incrementDislike(dishId);
                }
            }
        } else {
            Vote vote = new Vote();
            vote.setDishId(dishId);
            vote.setUserId(userId);
            vote.setType(type);
            voteMapper.insert(vote);
            if ("LIKE".equals(type)) {
                dishMapper.incrementLike(dishId);
            } else {
                dishMapper.incrementDislike(dishId);
            }
        }
    }
}
