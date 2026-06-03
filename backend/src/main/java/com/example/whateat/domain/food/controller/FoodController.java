package com.example.whateat.domain.food.controller;

import com.example.whateat.domain.food.dto.FoodResponse;
import com.example.whateat.domain.food.service.FoodService;
import com.example.whateat.global.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
@RequiredArgsConstructor
public class FoodController {

    private final FoodService foodService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<FoodResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok(foodService.findAll()));
    }

    @GetMapping("/tournament")
    public ResponseEntity<ApiResponse<List<FoodResponse>>> getTournament() {
        return ResponseEntity.ok(ApiResponse.ok(foodService.getTournamentCandidates()));
    }

    @GetMapping("/weather")
    public ResponseEntity<ApiResponse<List<FoodResponse>>> getByWeather(@RequestParam String tag) {
        return ResponseEntity.ok(ApiResponse.ok(foodService.findByWeatherTag(tag)));
    }
}
