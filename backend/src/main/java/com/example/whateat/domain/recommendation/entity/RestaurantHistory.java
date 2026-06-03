package com.example.whateat.domain.recommendation.entity;

import com.example.whateat.domain.user.entity.User;
import com.example.whateat.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "restaurant_histories")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RestaurantHistory extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 100)
    private String restaurantName;

    @Column(length = 200)
    private String address;

    @Column(length = 200)
    private String roadAddress;

    @Column(length = 20)
    private String phone;

    private Double latitude;

    private Double longitude;

    @Column(length = 50)
    private String searchFood;

    @Column(nullable = false)
    private boolean bookmarked = false;

    @Builder
    private RestaurantHistory(User user, String restaurantName, String address, String roadAddress,
                               String phone, Double latitude, Double longitude, String searchFood) {
        this.user = user;
        this.restaurantName = restaurantName;
        this.address = address;
        this.roadAddress = roadAddress;
        this.phone = phone;
        this.latitude = latitude;
        this.longitude = longitude;
        this.searchFood = searchFood;
        this.bookmarked = false;
    }

    public void toggleBookmark() {
        this.bookmarked = !this.bookmarked;
    }
}
