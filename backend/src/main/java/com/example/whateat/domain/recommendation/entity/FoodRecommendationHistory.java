package com.example.whateat.domain.recommendation.entity;

import com.example.whateat.domain.food.entity.Food;
import com.example.whateat.domain.user.entity.User;
import com.example.whateat.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "food_recommendation_histories")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class FoodRecommendationHistory extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "food_id")
    private Food food;

    @Column(length = 50)
    private String foodName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RecommendationType type;

    @Column(nullable = false)
    private LocalDate recommendedDate;

    public enum RecommendationType {
        TOURNAMENT, WEATHER, AI
    }

    @Builder
    private FoodRecommendationHistory(User user, Food food, String foodName, RecommendationType type, LocalDate recommendedDate) {
        this.user = user;
        this.food = food;
        this.foodName = foodName != null ? foodName : (food != null ? food.getName() : null);
        this.type = type;
        this.recommendedDate = recommendedDate;
    }
}
