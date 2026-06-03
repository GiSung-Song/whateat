package com.example.whateat.domain.recommendation.service;

import com.example.whateat.domain.food.entity.Food;
import com.example.whateat.domain.food.entity.Food.FoodCategory;
import com.example.whateat.domain.food.repository.FoodRepository;
import com.example.whateat.domain.recommendation.dto.*;
import com.example.whateat.domain.recommendation.entity.FoodRecommendationHistory;
import com.example.whateat.domain.recommendation.entity.FoodRecommendationHistory.RecommendationType;
import com.example.whateat.domain.recommendation.entity.RestaurantHistory;
import com.example.whateat.domain.recommendation.repository.FoodRecommendationHistoryRepository;
import com.example.whateat.domain.recommendation.repository.RestaurantHistoryRepository;
import com.example.whateat.domain.user.entity.User;
import com.example.whateat.domain.user.repository.UserRepository;
import com.example.whateat.global.exception.BusinessException;
import com.example.whateat.global.exception.ErrorCode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class RecommendationHistoryServiceTest {

    @InjectMocks
    RecommendationHistoryService service;

    @Mock FoodRecommendationHistoryRepository foodHistoryRepository;
    @Mock RestaurantHistoryRepository restaurantHistoryRepository;
    @Mock FoodRepository foodRepository;
    @Mock UserRepository userRepository;

    private User testUser;
    private Food testFood;

    @BeforeEach
    void setUp() {
        testUser = User.builder().email("test@test.com").password("pw").nickname("테스터").build();
        ReflectionTestUtils.setField(testUser, "id", 1L);

        testFood = Food.builder().name("삼겹살").category(FoodCategory.KOREAN).weatherTags("cold").build();
        ReflectionTestUtils.setField(testFood, "id", 10L);
    }

    // ──────────────── FoodRecommendation ────────────────

    @Test
    @DisplayName("foodId로 음식 추천 기록 저장 성공")
    void saveFoodRecommendation_withFoodId_success() {
        FoodRecommendationSaveRequest request = new FoodRecommendationSaveRequest();
        ReflectionTestUtils.setField(request, "foodId", 10L);
        ReflectionTestUtils.setField(request, "type", RecommendationType.TOURNAMENT);

        given(userRepository.findById(1L)).willReturn(Optional.of(testUser));
        given(foodRepository.findById(10L)).willReturn(Optional.of(testFood));
        given(foodHistoryRepository.save(any())).willAnswer(inv -> inv.getArgument(0));

        FoodRecommendationHistoryResponse response = service.saveFoodRecommendation(1L, request);

        assertThat(response.getFoodId()).isEqualTo(10L);
        assertThat(response.getFoodName()).isEqualTo("삼겹살");
        assertThat(response.getType()).isEqualTo(RecommendationType.TOURNAMENT);
        assertThat(response.getRecommendedDate()).isEqualTo(LocalDate.now());
    }

    @Test
    @DisplayName("foodName만으로 추천 기록 저장 성공 (AI 추천)")
    void saveFoodRecommendation_withFoodNameOnly_success() {
        FoodRecommendationSaveRequest request = new FoodRecommendationSaveRequest();
        ReflectionTestUtils.setField(request, "foodName", "짜장면");
        ReflectionTestUtils.setField(request, "type", RecommendationType.AI);

        given(userRepository.findById(1L)).willReturn(Optional.of(testUser));
        given(foodHistoryRepository.save(any())).willAnswer(inv -> inv.getArgument(0));

        FoodRecommendationHistoryResponse response = service.saveFoodRecommendation(1L, request);

        assertThat(response.getFoodId()).isNull();
        assertThat(response.getFoodName()).isEqualTo("짜장면");
        assertThat(response.getType()).isEqualTo(RecommendationType.AI);
    }

    @Test
    @DisplayName("존재하지 않는 사용자면 예외 발생")
    void saveFoodRecommendation_userNotFound_throwsException() {
        FoodRecommendationSaveRequest request = new FoodRecommendationSaveRequest();
        ReflectionTestUtils.setField(request, "type", RecommendationType.WEATHER);

        given(userRepository.findById(1L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> service.saveFoodRecommendation(1L, request))
                .isInstanceOf(BusinessException.class)
                .extracting(e -> ((BusinessException) e).getErrorCode())
                .isEqualTo(ErrorCode.USER_NOT_FOUND);
    }

    @Test
    @DisplayName("존재하지 않는 음식 ID면 예외 발생")
    void saveFoodRecommendation_foodNotFound_throwsException() {
        FoodRecommendationSaveRequest request = new FoodRecommendationSaveRequest();
        ReflectionTestUtils.setField(request, "foodId", 999L);
        ReflectionTestUtils.setField(request, "type", RecommendationType.TOURNAMENT);

        given(userRepository.findById(1L)).willReturn(Optional.of(testUser));
        given(foodRepository.findById(999L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> service.saveFoodRecommendation(1L, request))
                .isInstanceOf(BusinessException.class)
                .extracting(e -> ((BusinessException) e).getErrorCode())
                .isEqualTo(ErrorCode.FOOD_NOT_FOUND);
    }

    @Test
    @DisplayName("추천 기록 전체 조회 성공")
    void getHistory_returnsList() {
        given(foodHistoryRepository.findByUserIdOrderByRecommendedDateDesc(1L)).willReturn(List.of());

        List<FoodRecommendationHistoryResponse> result = service.getHistory(1L);

        assertThat(result).isEmpty();
        verify(foodHistoryRepository).findByUserIdOrderByRecommendedDateDesc(1L);
    }

    @Test
    @DisplayName("오늘 추천된 음식 ID 목록 조회 성공")
    void getTodayRecommendedFoodIds_returnsIds() {
        given(foodHistoryRepository.findTodayRecommendedFoodIds(eq(1L), any(LocalDate.class)))
                .willReturn(List.of(10L, 20L));

        List<Long> ids = service.getTodayRecommendedFoodIds(1L);

        assertThat(ids).containsExactly(10L, 20L);
    }

    // ──────────────── RestaurantHistory ────────────────

    @Test
    @DisplayName("식당 기록 저장 성공 — 기본값 bookmarked=false")
    void saveRestaurantHistory_success() {
        RestaurantHistorySaveRequest request = new RestaurantHistorySaveRequest();
        ReflectionTestUtils.setField(request, "restaurantName", "맛있는 식당");
        ReflectionTestUtils.setField(request, "address", "서울시 강남구");
        ReflectionTestUtils.setField(request, "searchFood", "삼겹살");

        given(userRepository.findById(1L)).willReturn(Optional.of(testUser));
        given(restaurantHistoryRepository.save(any())).willAnswer(inv -> inv.getArgument(0));

        RestaurantHistoryResponse response = service.saveRestaurantHistory(1L, request);

        assertThat(response.getRestaurantName()).isEqualTo("맛있는 식당");
        assertThat(response.getSearchFood()).isEqualTo("삼겹살");
        assertThat(response.isBookmarked()).isFalse();
    }

    @Test
    @DisplayName("식당 기록 저장 — 사용자 없으면 예외 발생")
    void saveRestaurantHistory_userNotFound_throwsException() {
        RestaurantHistorySaveRequest request = new RestaurantHistorySaveRequest();
        ReflectionTestUtils.setField(request, "restaurantName", "식당");

        given(userRepository.findById(99L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> service.saveRestaurantHistory(99L, request))
                .isInstanceOf(BusinessException.class)
                .extracting(e -> ((BusinessException) e).getErrorCode())
                .isEqualTo(ErrorCode.USER_NOT_FOUND);
    }

    @Test
    @DisplayName("식당 기록 전체 조회 성공")
    void getRestaurantHistory_returnsList() {
        given(restaurantHistoryRepository.findByUserIdOrderByCreatedAtDesc(1L)).willReturn(List.of());

        List<RestaurantHistoryResponse> result = service.getRestaurantHistory(1L);

        assertThat(result).isEmpty();
        verify(restaurantHistoryRepository).findByUserIdOrderByCreatedAtDesc(1L);
    }

    @Test
    @DisplayName("즐겨찾기 목록 조회 — bookmarked=true인 것만 반환")
    void getBookmarks_returnsOnlyBookmarked() {
        given(restaurantHistoryRepository.findByUserIdAndBookmarkedTrueOrderByCreatedAtDesc(1L)).willReturn(List.of());

        List<RestaurantHistoryResponse> result = service.getBookmarks(1L);

        assertThat(result).isEmpty();
        verify(restaurantHistoryRepository).findByUserIdAndBookmarkedTrueOrderByCreatedAtDesc(1L);
    }

    @Test
    @DisplayName("즐겨찾기 토글 — false → true 변경 성공")
    void toggleBookmark_falseToTrue_success() {
        RestaurantHistory history = RestaurantHistory.builder()
                .user(testUser)
                .restaurantName("맛집")
                .build();
        ReflectionTestUtils.setField(history, "id", 1L);

        given(restaurantHistoryRepository.findByIdAndUserId(1L, 1L)).willReturn(Optional.of(history));

        RestaurantHistoryResponse response = service.toggleBookmark(1L, 1L);

        assertThat(response.isBookmarked()).isTrue();
    }

    @Test
    @DisplayName("즐겨찾기 토글 — true → false 변경 성공")
    void toggleBookmark_trueToFalse_success() {
        RestaurantHistory history = RestaurantHistory.builder()
                .user(testUser)
                .restaurantName("맛집")
                .build();
        history.toggleBookmark(); // true로 먼저 설정
        ReflectionTestUtils.setField(history, "id", 1L);

        given(restaurantHistoryRepository.findByIdAndUserId(1L, 1L)).willReturn(Optional.of(history));

        RestaurantHistoryResponse response = service.toggleBookmark(1L, 1L);

        assertThat(response.isBookmarked()).isFalse();
    }

    @Test
    @DisplayName("즐겨찾기 토글 — 기록 없으면 예외 발생")
    void toggleBookmark_historyNotFound_throwsException() {
        given(restaurantHistoryRepository.findByIdAndUserId(999L, 1L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> service.toggleBookmark(1L, 999L))
                .isInstanceOf(BusinessException.class)
                .extracting(e -> ((BusinessException) e).getErrorCode())
                .isEqualTo(ErrorCode.RESTAURANT_HISTORY_NOT_FOUND);
    }
}
