package com.example.whateat.domain.recommendation.dto;

import com.example.whateat.domain.recommendation.entity.FoodRecommendationHistory.RecommendationType;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class FoodRecommendationSaveRequest {

    private Long foodId;

    private String foodName;

    @NotNull(message = "추천 유형은 필수입니다.")
    private RecommendationType type;
}
