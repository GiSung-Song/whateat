package com.example.whateat.domain.recommendation.dto;

import com.example.whateat.domain.recommendation.entity.RestaurantHistory;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class RestaurantHistoryResponse {

    private final Long id;
    private final String restaurantName;
    private final String address;
    private final String roadAddress;
    private final String phone;
    private final Double latitude;
    private final Double longitude;
    private final String searchFood;
    private final boolean bookmarked;
    private final LocalDateTime createdAt;

    public RestaurantHistoryResponse(RestaurantHistory history) {
        this.id = history.getId();
        this.restaurantName = history.getRestaurantName();
        this.address = history.getAddress();
        this.roadAddress = history.getRoadAddress();
        this.phone = history.getPhone();
        this.latitude = history.getLatitude();
        this.longitude = history.getLongitude();
        this.searchFood = history.getSearchFood();
        this.bookmarked = history.isBookmarked();
        this.createdAt = history.getCreatedAt();
    }
}
