package com.example.whateat.domain.recommendation.repository;

import com.example.whateat.domain.recommendation.entity.RestaurantHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RestaurantHistoryRepository extends JpaRepository<RestaurantHistory, Long> {

    List<RestaurantHistory> findByUserIdOrderByCreatedAtDesc(Long userId);

    List<RestaurantHistory> findByUserIdAndBookmarkedTrueOrderByCreatedAtDesc(Long userId);

    Optional<RestaurantHistory> findByIdAndUserId(Long id, Long userId);
}
