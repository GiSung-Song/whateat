package com.example.whateat.domain.recommendation.service;

import com.example.whateat.domain.food.entity.Food;
import com.example.whateat.domain.food.repository.FoodRepository;
import com.example.whateat.domain.recommendation.dto.*;
import com.example.whateat.domain.recommendation.entity.FoodRecommendationHistory;
import com.example.whateat.domain.recommendation.entity.RestaurantHistory;
import com.example.whateat.domain.recommendation.repository.FoodRecommendationHistoryRepository;
import com.example.whateat.domain.recommendation.repository.RestaurantHistoryRepository;
import com.example.whateat.domain.user.entity.User;
import com.example.whateat.domain.user.repository.UserRepository;
import com.example.whateat.global.exception.BusinessException;
import com.example.whateat.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RecommendationHistoryService {

    private final FoodRecommendationHistoryRepository foodHistoryRepository;
    private final RestaurantHistoryRepository restaurantHistoryRepository;
    private final FoodRepository foodRepository;
    private final UserRepository userRepository;

    @Transactional
    public FoodRecommendationHistoryResponse saveFoodRecommendation(Long userId, FoodRecommendationSaveRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        Food food = null;
        if (request.getFoodId() != null) {
            food = foodRepository.findById(request.getFoodId())
                    .orElseThrow(() -> new BusinessException(ErrorCode.FOOD_NOT_FOUND));
        }

        FoodRecommendationHistory history = FoodRecommendationHistory.builder()
                .user(user)
                .food(food)
                .foodName(request.getFoodName())
                .type(request.getType())
                .recommendedDate(LocalDate.now())
                .build();

        return new FoodRecommendationHistoryResponse(foodHistoryRepository.save(history));
    }

    public List<FoodRecommendationHistoryResponse> getHistory(Long userId) {
        return foodHistoryRepository.findByUserIdOrderByRecommendedDateDesc(userId)
                .stream()
                .map(FoodRecommendationHistoryResponse::new)
                .toList();
    }

    public List<Long> getTodayRecommendedFoodIds(Long userId) {
        return foodHistoryRepository.findTodayRecommendedFoodIds(userId, LocalDate.now());
    }

    @Transactional
    public RestaurantHistoryResponse saveRestaurantHistory(Long userId, RestaurantHistorySaveRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        RestaurantHistory history = RestaurantHistory.builder()
                .user(user)
                .restaurantName(request.getRestaurantName())
                .address(request.getAddress())
                .roadAddress(request.getRoadAddress())
                .phone(request.getPhone())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .searchFood(request.getSearchFood())
                .build();

        return new RestaurantHistoryResponse(restaurantHistoryRepository.save(history));
    }

    public List<RestaurantHistoryResponse> getRestaurantHistory(Long userId) {
        return restaurantHistoryRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(RestaurantHistoryResponse::new)
                .toList();
    }

    public List<RestaurantHistoryResponse> getBookmarks(Long userId) {
        return restaurantHistoryRepository.findByUserIdAndBookmarkedTrueOrderByCreatedAtDesc(userId)
                .stream()
                .map(RestaurantHistoryResponse::new)
                .toList();
    }

    @Transactional
    public RestaurantHistoryResponse toggleBookmark(Long userId, Long historyId) {
        RestaurantHistory history = restaurantHistoryRepository.findByIdAndUserId(historyId, userId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESTAURANT_HISTORY_NOT_FOUND));
        history.toggleBookmark();
        return new RestaurantHistoryResponse(history);
    }
}
