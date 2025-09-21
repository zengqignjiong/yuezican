package com.beautimix.yuezican.controller;

import com.beautimix.yuezican.domain.Effect;
import com.beautimix.yuezican.domain.EffectExample;
import com.beautimix.yuezican.mapper.EffectMapper;
import org.apache.ibatis.session.SqlSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/effect")
@CrossOrigin(origins = "http://localhost:5173")
public class EffectController {
    private final SqlSession sqlSession;

    public EffectController(SqlSession sqlSession) {
        this.sqlSession = sqlSession;
    }

    @GetMapping
    public List<Effect> listAll() {
        EffectMapper mapper = sqlSession.getMapper(EffectMapper.class);
        EffectExample example = new EffectExample();
        example.setOrderByClause("effect_id");
        return mapper.selectByExample(example);
    }

    @GetMapping("/{id}")
    public Effect getById(@PathVariable("id") Integer id) {
        EffectMapper mapper = sqlSession.getMapper(EffectMapper.class);
        return mapper.selectByPrimaryKey(id);
    }
}
