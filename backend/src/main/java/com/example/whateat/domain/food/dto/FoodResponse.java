package com.example.whateat.domain.food.dto;

import com.example.whateat.domain.food.entity.Food;
import lombok.Getter;

@Getter
public class FoodResponse {

    private final Long id;
    private final String name;
    private final String description;
    private final String imageUrl;
    private final String category;

    private FoodResponse(Food food) {
        this.id = food.getId();
        this.name = food.getName();
        this.description = food.getDescription();
        this.imageUrl = food.getImageUrl();
        this.category = food.getCategory().name();
    }

    public static FoodResponse from(Food food) {
        return new FoodResponse(food);
    }
}
