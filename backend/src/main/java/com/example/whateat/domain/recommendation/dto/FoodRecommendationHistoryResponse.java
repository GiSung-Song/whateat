package com.example.whateat.domain.recommendation.dto;

import com.example.whateat.domain.recommendation.entity.FoodRecommendationHistory;
import com.example.whateat.domain.recommendation.entity.FoodRecommendationHistory.RecommendationType;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class FoodRecommendationHistoryResponse {

    private final Long id;
    private final Long foodId;
    private final String foodName;
    private final RecommendationType type;
    private final LocalDate recommendedDate;

    public FoodRecommendationHistoryResponse(FoodRecommendationHistory history) {
        this.id = history.getId();
        this.foodId = history.getFood() != null ? history.getFood().getId() : null;
        this.foodName = history.getFoodName();
        this.type = history.getType();
        this.recommendedDate = history.getRecommendedDate();
    }
}
