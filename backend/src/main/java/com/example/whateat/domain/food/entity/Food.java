package com.example.whateat.domain.food.entity;

import com.example.whateat.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "foods")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Food extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @Column(length = 100)
    private String description;

    @Column(length = 255)
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FoodCategory category;

    // 날씨 추천 태그
    @Column(length = 255)
    private String weatherTags; // "hot,cold,rainy" 형태

    public enum FoodCategory {
        KOREAN, CHINESE, JAPANESE, WESTERN, CHICKEN, PIZZA, BURGER, SNACK, SOUP, ETC
    }

    @Builder
    private Food(String name, String description, String imageUrl, FoodCategory category, String weatherTags) {
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.category = category;
        this.weatherTags = weatherTags;
    }
}
