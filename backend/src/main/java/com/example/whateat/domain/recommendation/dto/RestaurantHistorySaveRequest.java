package com.example.whateat.domain.recommendation.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class RestaurantHistorySaveRequest {

    @NotBlank(message = "식당 이름은 필수입니다.")
    private String restaurantName;

    private String address;
    private String roadAddress;
    private String phone;
    private Double latitude;
    private Double longitude;
    private String searchFood;
}
