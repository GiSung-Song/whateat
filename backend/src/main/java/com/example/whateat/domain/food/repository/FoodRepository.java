package com.example.whateat.domain.food.repository;

import com.example.whateat.domain.food.entity.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FoodRepository extends JpaRepository<Food, Long> {

    @Query("SELECT f FROM Food f WHERE f.weatherTags LIKE %:tag%")
    List<Food> findByWeatherTag(@Param("tag") String tag);
}
