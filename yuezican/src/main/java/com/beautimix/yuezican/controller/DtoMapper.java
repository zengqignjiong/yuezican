package com.beautimix.yuezican.controller;

import com.beautimix.yuezican.domain.Dishes;
import com.beautimix.yuezican.dto.DishDTO;

public final class DtoMapper {
    private DtoMapper() {}

    public static DishDTO toDto(Dishes d) {
        if (d == null) return null;
        DishDTO dto = new DishDTO();
        dto.id = d.getDishId();
        dto.name = d.getDishName();
        dto.effectId = d.getEffectId();
        dto.note = null;
        return dto;
    }

    public static Dishes fromDto(DishDTO dto) {
        if (dto == null) return null;
        Dishes d = new Dishes();
        d.setDishId(dto.id);
        d.setDishName(dto.name);
        d.setEffectId(dto.effectId);
        return d;
    }
}
