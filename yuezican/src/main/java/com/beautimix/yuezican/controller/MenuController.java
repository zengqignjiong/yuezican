package com.beautimix.yuezican.controller;

import com.beautimix.yuezican.domain.Dishes;
import org.apache.ibatis.session.SqlSession;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final SqlSession sqlSession;

    public MenuController(SqlSession sqlSession) {
        this.sqlSession = sqlSession;
    }

    @GetMapping("/week")
    public List<com.beautimix.yuezican.domain.Meal> week(@RequestParam(name = "week", required = false) Integer weekParam) {
        var mealMapper = sqlSession.getMapper(com.beautimix.yuezican.mapper.MealMapper.class);
        List<com.beautimix.yuezican.domain.Meal> meals;
        if (weekParam != null) {
            com.beautimix.yuezican.domain.MealExample ex = new com.beautimix.yuezican.domain.MealExample();
            ex.createCriteria().andWeekEqualTo(weekParam);
            meals = mealMapper.selectByExample(ex);
        } else {
            meals = mealMapper.selectByExample(null);
        }

        // Return raw meal rows for the requested week (frontend will aggregate into 7x4)
        return meals;
    }
}
