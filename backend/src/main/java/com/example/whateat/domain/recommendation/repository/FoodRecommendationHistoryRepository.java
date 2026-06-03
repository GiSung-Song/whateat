package com.example.whateat.domain.recommendation.repository;

import com.example.whateat.domain.recommendation.entity.FoodRecommendationHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface FoodRecommendationHistoryRepository extends JpaRepository<FoodRecommendationHistory, Long> {

    List<FoodRecommendationHistory> findByUserIdOrderByRecommendedDateDesc(Long userId);

    @Query("SELECT h FROM FoodRecommendationHistory h WHERE h.user.id = :userId AND h.recommendedDate = :date")
    List<FoodRecommendationHistory> findTodayByUserId(@Param("userId") Long userId, @Param("date") LocalDate date);

    @Query("SELECT h.food.id FROM FoodRecommendationHistory h WHERE h.user.id = :userId AND h.recommendedDate = :date AND h.food IS NOT NULL")
    List<Long> findTodayRecommendedFoodIds(@Param("userId") Long userId, @Param("date") LocalDate date);
}
