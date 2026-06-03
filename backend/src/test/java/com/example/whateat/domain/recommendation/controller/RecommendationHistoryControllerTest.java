package com.example.whateat.domain.recommendation.controller;

import com.example.whateat.domain.food.entity.Food;
import com.example.whateat.domain.food.entity.Food.FoodCategory;
import com.example.whateat.domain.recommendation.dto.*;
import com.example.whateat.domain.recommendation.entity.FoodRecommendationHistory;
import com.example.whateat.domain.recommendation.entity.FoodRecommendationHistory.RecommendationType;
import com.example.whateat.domain.recommendation.entity.RestaurantHistory;
import com.example.whateat.domain.recommendation.service.RecommendationHistoryService;
import com.example.whateat.domain.user.entity.User;
import com.example.whateat.global.exception.BusinessException;
import com.example.whateat.global.exception.ErrorCode;
import com.example.whateat.global.exception.GlobalExceptionHandler;
import com.example.whateat.global.security.jwt.JwtProvider;
import com.example.whateat.global.security.userdetails.CustomUserDetails;
import com.example.whateat.global.security.userdetails.CustomUserDetailsService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RecommendationHistoryController.class)
@Import(GlobalExceptionHandler.class)
class RecommendationHistoryControllerTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;

    @MockitoBean RecommendationHistoryService service;
    @MockitoBean JwtProvider jwtProvider;
    @MockitoBean CustomUserDetailsService customUserDetailsService;

    private Authentication auth;
    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = User.builder().email("test@test.com").password("pw").nickname("테스터").build();
        ReflectionTestUtils.setField(testUser, "id", 1L);
        CustomUserDetails userDetails = new CustomUserDetails(testUser);
        auth = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
    }

    // ──────────────── 음식 추천 기록 ────────────────

    @Test
    @DisplayName("POST /api/recommendations — 추천 기록 저장 성공")
    void saveRecommendation_returns200() throws Exception {
        FoodRecommendationHistoryResponse response = buildFoodResponse(10L, "삼겹살", RecommendationType.TOURNAMENT);
        given(service.saveFoodRecommendation(eq(1L), any())).willReturn(response);

        String body = """
                {"foodId": 10, "type": "TOURNAMENT"}
                """;

        mockMvc.perform(post("/api/recommendations")
                        .with(authentication(auth)).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.foodName").value("삼겹살"))
                .andExpect(jsonPath("$.data.type").value("TOURNAMENT"));
    }

    @Test
    @DisplayName("POST /api/recommendations — type 누락 시 400")
    void saveRecommendation_missingType_returns400() throws Exception {
        mockMvc.perform(post("/api/recommendations")
                        .with(authentication(auth)).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    @DisplayName("GET /api/recommendations — 추천 기록 조회 성공")
    void getHistory_returns200() throws Exception {
        given(service.getHistory(1L)).willReturn(List.of());

        mockMvc.perform(get("/api/recommendations").with(authentication(auth)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    @DisplayName("GET /api/recommendations/today-ids — 오늘 추천 ID 조회 성공")
    void getTodayIds_returns200() throws Exception {
        given(service.getTodayRecommendedFoodIds(1L)).willReturn(List.of(10L, 20L));

        mockMvc.perform(get("/api/recommendations/today-ids").with(authentication(auth)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0]").value(10))
                .andExpect(jsonPath("$.data[1]").value(20));
    }

    // ──────────────── 식당 기록 ────────────────

    @Test
    @DisplayName("POST /api/restaurants/history — 식당 기록 저장 성공")
    void saveRestaurantHistory_returns200() throws Exception {
        RestaurantHistoryResponse response = buildRestaurantResponse("맛있는 식당", false);
        given(service.saveRestaurantHistory(eq(1L), any())).willReturn(response);

        String body = """
                {"restaurantName": "맛있는 식당", "searchFood": "삼겹살"}
                """;

        mockMvc.perform(post("/api/restaurants/history")
                        .with(authentication(auth)).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.restaurantName").value("맛있는 식당"))
                .andExpect(jsonPath("$.data.bookmarked").value(false));
    }

    @Test
    @DisplayName("POST /api/restaurants/history — restaurantName 누락 시 400")
    void saveRestaurantHistory_missingName_returns400() throws Exception {
        mockMvc.perform(post("/api/restaurants/history")
                        .with(authentication(auth)).with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("GET /api/restaurants/history — 식당 기록 조회 성공")
    void getRestaurantHistory_returns200() throws Exception {
        given(service.getRestaurantHistory(1L)).willReturn(List.of());

        mockMvc.perform(get("/api/restaurants/history").with(authentication(auth)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test
    @DisplayName("GET /api/restaurants/bookmarks — 즐겨찾기 조회 성공")
    void getBookmarks_returns200() throws Exception {
        RestaurantHistoryResponse bookmarked = buildRestaurantResponse("즐겨찾기식당", true);
        given(service.getBookmarks(1L)).willReturn(List.of(bookmarked));

        mockMvc.perform(get("/api/restaurants/bookmarks").with(authentication(auth)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].bookmarked").value(true));
    }

    @Test
    @DisplayName("PATCH /api/restaurants/history/{id}/bookmark — 즐겨찾기 토글 성공")
    void toggleBookmark_returns200() throws Exception {
        RestaurantHistoryResponse toggled = buildRestaurantResponse("맛집", true);
        given(service.toggleBookmark(1L, 1L)).willReturn(toggled);

        mockMvc.perform(patch("/api/restaurants/history/1/bookmark").with(authentication(auth)).with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.bookmarked").value(true));
    }

    @Test
    @DisplayName("PATCH /api/restaurants/history/{id}/bookmark — 없는 기록이면 404")
    void toggleBookmark_notFound_returns404() throws Exception {
        given(service.toggleBookmark(1L, 999L))
                .willThrow(new BusinessException(ErrorCode.RESTAURANT_HISTORY_NOT_FOUND));

        mockMvc.perform(patch("/api/restaurants/history/999/bookmark").with(authentication(auth)).with(csrf()))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false));
    }

    // ──────────────── 헬퍼 ────────────────

    private FoodRecommendationHistoryResponse buildFoodResponse(Long foodId, String foodName, RecommendationType type) {
        Food food = Food.builder().name(foodName).category(FoodCategory.KOREAN).weatherTags("cold").build();
        ReflectionTestUtils.setField(food, "id", foodId);

        FoodRecommendationHistory history = FoodRecommendationHistory.builder()
                .user(testUser).food(food).type(type).recommendedDate(LocalDate.now()).build();
        ReflectionTestUtils.setField(history, "id", 1L);

        return new FoodRecommendationHistoryResponse(history);
    }

    private RestaurantHistoryResponse buildRestaurantResponse(String name, boolean bookmarked) {
        RestaurantHistory history = RestaurantHistory.builder()
                .user(testUser).restaurantName(name).build();
        if (bookmarked) history.toggleBookmark();
        ReflectionTestUtils.setField(history, "id", 1L);

        return new RestaurantHistoryResponse(history);
    }
}
