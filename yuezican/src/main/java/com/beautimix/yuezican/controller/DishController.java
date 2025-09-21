package com.beautimix.yuezican.controller;

import com.beautimix.yuezican.domain.Dishes;
import com.beautimix.yuezican.dto.DishDTO;
import org.apache.ibatis.session.SqlSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dishes")
@CrossOrigin(origins = "http://localhost:5173")
public class DishController {

    private final SqlSession sqlSession;

    public DishController(SqlSession sqlSession) {
        this.sqlSession = sqlSession;
    }

    @GetMapping
    public List<DishDTO> list() {
    var mapper = sqlSession.getMapper(com.beautimix.yuezican.mapper.DishesMapper.class);
    var list = mapper.selectByExample(null);
        return list.stream().map(DtoMapper::toDto).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public DishDTO get(@PathVariable Integer id) {
    var mapper2 = sqlSession.getMapper(com.beautimix.yuezican.mapper.DishesMapper.class);
    return DtoMapper.toDto(mapper2.selectByPrimaryKey(id));
    }

    @PostMapping
    public DishDTO create(@RequestBody DishDTO payload) {
    Dishes d = DtoMapper.fromDto(payload);
    var mapper3 = sqlSession.getMapper(com.beautimix.yuezican.mapper.DishesMapper.class);
    mapper3.insertSelective(d);
        return DtoMapper.toDto(d);
    }

    @PutMapping("/{id}")
    public DishDTO update(@PathVariable Integer id, @RequestBody DishDTO payload) {
    Dishes d = DtoMapper.fromDto(payload);
    d.setDishId(id);
    var mapper4 = sqlSession.getMapper(com.beautimix.yuezican.mapper.DishesMapper.class);
    mapper4.updateByPrimaryKeySelective(d);
        return DtoMapper.toDto(d);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
    // remove any meal rows referencing this dish to satisfy foreign key constraints
    var mealMapper = sqlSession.getMapper(com.beautimix.yuezican.mapper.MealMapper.class);
    com.beautimix.yuezican.domain.MealExample ex = new com.beautimix.yuezican.domain.MealExample();
    ex.createCriteria().andDishIdEqualTo(id);
    mealMapper.deleteByExample(ex);

    var mapper5 = sqlSession.getMapper(com.beautimix.yuezican.mapper.DishesMapper.class);
    mapper5.deleteByPrimaryKey(id);
    }
}
