package com.example.whateat.domain.recommendation.controller;

import com.example.whateat.domain.recommendation.dto.*;
import com.example.whateat.domain.recommendation.service.RecommendationHistoryService;
import com.example.whateat.global.response.ApiResponse;
import com.example.whateat.global.security.userdetails.CustomUserDetails;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RecommendationHistoryController {

    private final RecommendationHistoryService service;

    @PostMapping("/recommendations")
    public ResponseEntity<ApiResponse<FoodRecommendationHistoryResponse>> saveRecommendation(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody FoodRecommendationSaveRequest request) {
        FoodRecommendationHistoryResponse response = service.saveFoodRecommendation(userDetails.getUser().getId(), request);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @GetMapping("/recommendations")
    public ResponseEntity<ApiResponse<List<FoodRecommendationHistoryResponse>>> getHistory(
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.ok(service.getHistory(userDetails.getUser().getId())));
    }

    @GetMapping("/recommendations/today-ids")
    public ResponseEntity<ApiResponse<List<Long>>> getTodayRecommendedIds(
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.ok(service.getTodayRecommendedFoodIds(userDetails.getUser().getId())));
    }

    @PostMapping("/restaurants/history")
    public ResponseEntity<ApiResponse<RestaurantHistoryResponse>> saveRestaurantHistory(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody RestaurantHistorySaveRequest request) {
        RestaurantHistoryResponse response = service.saveRestaurantHistory(userDetails.getUser().getId(), request);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @GetMapping("/restaurants/history")
    public ResponseEntity<ApiResponse<List<RestaurantHistoryResponse>>> getRestaurantHistory(
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.ok(service.getRestaurantHistory(userDetails.getUser().getId())));
    }

    @GetMapping("/restaurants/bookmarks")
    public ResponseEntity<ApiResponse<List<RestaurantHistoryResponse>>> getBookmarks(
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.ok(service.getBookmarks(userDetails.getUser().getId())));
    }

    @PatchMapping("/restaurants/history/{id}/bookmark")
    public ResponseEntity<ApiResponse<RestaurantHistoryResponse>> toggleBookmark(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable Long id) {
        RestaurantHistoryResponse response = service.toggleBookmark(userDetails.getUser().getId(), id);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }
}
