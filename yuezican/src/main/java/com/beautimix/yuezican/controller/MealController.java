package com.beautimix.yuezican.controller;

import com.beautimix.yuezican.domain.Meal;
import com.beautimix.yuezican.domain.MealExample;
import org.apache.ibatis.session.SqlSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meal")
@CrossOrigin(origins = "http://localhost:5173")
public class MealController {

    private final SqlSession sqlSession;

    public MealController(SqlSession sqlSession) {
        this.sqlSession = sqlSession;
    }

    @GetMapping
    public List<Meal> list(@RequestParam(required = false) Integer week) {
        var mapper = sqlSession.getMapper(com.beautimix.yuezican.mapper.MealMapper.class);
        if (week != null) {
            MealExample ex = new MealExample();
            ex.createCriteria().andWeekEqualTo(week);
            return mapper.selectByExample(ex);
        }
        return mapper.selectByExample(null);
    }

    @GetMapping("/{id}")
    public Meal get(@PathVariable Integer id) {
        var mapper = sqlSession.getMapper(com.beautimix.yuezican.mapper.MealMapper.class);
        return mapper.selectByPrimaryKey(id);
    }

    @PostMapping
    public Meal create(@RequestBody Meal payload) {
        var mapper = sqlSession.getMapper(com.beautimix.yuezican.mapper.MealMapper.class);
        mapper.insertSelective(payload);
        return payload;
    }

    @PutMapping("/{id}")
    public Meal update(@PathVariable Integer id, @RequestBody Meal payload) {
        payload.setMealId(id);
        var mapper = sqlSession.getMapper(com.beautimix.yuezican.mapper.MealMapper.class);
        mapper.updateByPrimaryKeySelective(payload);
        return payload;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        var mapper = sqlSession.getMapper(com.beautimix.yuezican.mapper.MealMapper.class);
        mapper.deleteByPrimaryKey(id);
    }
}
