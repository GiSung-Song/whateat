package com.example.whateat.domain.recommendation.repository;

import com.example.whateat.domain.food.entity.Food;
import com.example.whateat.domain.food.entity.Food.FoodCategory;
import com.example.whateat.domain.recommendation.entity.FoodRecommendationHistory;
import com.example.whateat.domain.recommendation.entity.FoodRecommendationHistory.RecommendationType;
import com.example.whateat.domain.user.entity.User;
import com.example.whateat.global.config.JpaConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(JpaConfig.class)
@TestPropertySource(properties = "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect")
class FoodRecommendationHistoryRepositoryTest {

    @Autowired TestEntityManager em;
    @Autowired FoodRecommendationHistoryRepository repository;

    private User user;
    private User otherUser;
    private Food food;
    private Food food2;

    @BeforeEach
    void setUp() {
        user = em.persistAndFlush(User.builder()
                .email("test@test.com").password("pw").nickname("테스터").build());
        otherUser = em.persistAndFlush(User.builder()
                .email("other@test.com").password("pw").nickname("다른사람").build());
        food = em.persistAndFlush(Food.builder()
                .name("삼겹살").category(FoodCategory.KOREAN).weatherTags("cold").build());
        food2 = em.persistAndFlush(Food.builder()
                .name("냉면").category(FoodCategory.KOREAN).weatherTags("hot").build());
    }

    @Test
    @DisplayName("사용자 추천 기록 날짜 내림차순 조회 — 본인 기록만 반환")
    void findByUserIdOrderByRecommendedDateDesc_returnsOnlyOwnHistory() {
        em.persistAndFlush(FoodRecommendationHistory.builder()
                .user(user).food(food).type(RecommendationType.TOURNAMENT)
                .recommendedDate(LocalDate.now().minusDays(1)).build());
        em.persistAndFlush(FoodRecommendationHistory.builder()
                .user(user).food(food2).type(RecommendationType.WEATHER)
                .recommendedDate(LocalDate.now()).build());
        em.persistAndFlush(FoodRecommendationHistory.builder()
                .user(otherUser).food(food).type(RecommendationType.AI)
                .recommendedDate(LocalDate.now()).build());

        List<FoodRecommendationHistory> result =
                repository.findByUserIdOrderByRecommendedDateDesc(user.getId());

        assertThat(result).hasSize(2);
        assertThat(result).noneMatch(h -> h.getUser().getId().equals(otherUser.getId()));
        // 날짜 내림차순 확인
        assertThat(result.get(0).getRecommendedDate()).isAfterOrEqualTo(result.get(1).getRecommendedDate());
    }

    @Test
    @DisplayName("오늘 날짜 추천 기록만 조회")
    void findTodayByUserId_returnsOnlyToday() {
        em.persistAndFlush(FoodRecommendationHistory.builder()
                .user(user).food(food).type(RecommendationType.TOURNAMENT)
                .recommendedDate(LocalDate.now().minusDays(1)).build());
        em.persistAndFlush(FoodRecommendationHistory.builder()
                .user(user).food(food2).type(RecommendationType.WEATHER)
                .recommendedDate(LocalDate.now()).build());

        List<FoodRecommendationHistory> result =
                repository.findTodayByUserId(user.getId(), LocalDate.now());

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getRecommendedDate()).isEqualTo(LocalDate.now());
    }

    @Test
    @DisplayName("오늘 추천된 foodId 목록 조회 — food가 null인 기록은 제외")
    void findTodayRecommendedFoodIds_excludesNullFood() {
        em.persistAndFlush(FoodRecommendationHistory.builder()
                .user(user).food(food).type(RecommendationType.TOURNAMENT)
                .recommendedDate(LocalDate.now()).build());
        em.persistAndFlush(FoodRecommendationHistory.builder()
                .user(user).food(food2).type(RecommendationType.WEATHER)
                .recommendedDate(LocalDate.now()).build());
        // AI 추천 — food 없이 이름만
        em.persistAndFlush(FoodRecommendationHistory.builder()
                .user(user).foodName("외부음식").type(RecommendationType.AI)
                .recommendedDate(LocalDate.now()).build());

        List<Long> ids = repository.findTodayRecommendedFoodIds(user.getId(), LocalDate.now());

        assertThat(ids).hasSize(2);
        assertThat(ids).containsExactlyInAnyOrder(food.getId(), food2.getId());
    }

    @Test
    @DisplayName("오늘 추천된 foodId 목록 — 다른 사용자 기록은 제외")
    void findTodayRecommendedFoodIds_excludesOtherUser() {
        em.persistAndFlush(FoodRecommendationHistory.builder()
                .user(user).food(food).type(RecommendationType.TOURNAMENT)
                .recommendedDate(LocalDate.now()).build());
        em.persistAndFlush(FoodRecommendationHistory.builder()
                .user(otherUser).food(food2).type(RecommendationType.TOURNAMENT)
                .recommendedDate(LocalDate.now()).build());

        List<Long> ids = repository.findTodayRecommendedFoodIds(user.getId(), LocalDate.now());

        assertThat(ids).containsExactly(food.getId());
    }
}
