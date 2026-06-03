package com.example.whateat.domain.recommendation.repository;

import com.example.whateat.domain.recommendation.entity.RestaurantHistory;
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

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(JpaConfig.class)
@TestPropertySource(properties = "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect")
class RestaurantHistoryRepositoryTest {

    @Autowired TestEntityManager em;
    @Autowired RestaurantHistoryRepository repository;

    private User user;
    private User otherUser;

    @BeforeEach
    void setUp() {
        user = em.persistAndFlush(User.builder()
                .email("test@test.com").password("pw").nickname("테스터").build());
        otherUser = em.persistAndFlush(User.builder()
                .email("other@test.com").password("pw").nickname("다른사람").build());
    }

    @Test
    @DisplayName("사용자 식당 기록 조회 — 본인 기록만 반환")
    void findByUserIdOrderByCreatedAtDesc_returnsOnlyOwnHistory() {
        em.persistAndFlush(RestaurantHistory.builder().user(user).restaurantName("식당A").build());
        em.persistAndFlush(RestaurantHistory.builder().user(user).restaurantName("식당B").build());
        em.persistAndFlush(RestaurantHistory.builder().user(otherUser).restaurantName("식당C").build());

        List<RestaurantHistory> result = repository.findByUserIdOrderByCreatedAtDesc(user.getId());

        assertThat(result).hasSize(2);
        assertThat(result).noneMatch(h -> h.getRestaurantName().equals("식당C"));
    }

    @Test
    @DisplayName("즐겨찾기된 식당만 조회")
    void findByUserIdAndBookmarkedTrue_returnsOnlyBookmarked() {
        RestaurantHistory bookmarked = em.persistAndFlush(
                RestaurantHistory.builder().user(user).restaurantName("즐겨찾기식당").build());
        bookmarked.toggleBookmark();
        em.persistAndFlush(bookmarked);

        em.persistAndFlush(RestaurantHistory.builder().user(user).restaurantName("일반식당").build());

        List<RestaurantHistory> result =
                repository.findByUserIdAndBookmarkedTrueOrderByCreatedAtDesc(user.getId());

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getRestaurantName()).isEqualTo("즐겨찾기식당");
        assertThat(result.get(0).isBookmarked()).isTrue();
    }

    @Test
    @DisplayName("ID와 사용자 ID로 기록 조회 — 성공")
    void findByIdAndUserId_success() {
        RestaurantHistory history = em.persistAndFlush(
                RestaurantHistory.builder().user(user).restaurantName("식당A").build());

        Optional<RestaurantHistory> result =
                repository.findByIdAndUserId(history.getId(), user.getId());

        assertThat(result).isPresent();
        assertThat(result.get().getRestaurantName()).isEqualTo("식당A");
    }

    @Test
    @DisplayName("ID와 사용자 ID로 기록 조회 — 다른 사용자는 조회 불가")
    void findByIdAndUserId_wrongUser_returnsEmpty() {
        RestaurantHistory history = em.persistAndFlush(
                RestaurantHistory.builder().user(user).restaurantName("식당A").build());

        Optional<RestaurantHistory> result =
                repository.findByIdAndUserId(history.getId(), otherUser.getId());

        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("즐겨찾기가 없으면 빈 목록 반환")
    void findByUserIdAndBookmarkedTrue_noBookmarks_returnsEmpty() {
        em.persistAndFlush(RestaurantHistory.builder().user(user).restaurantName("일반식당").build());

        List<RestaurantHistory> result =
                repository.findByUserIdAndBookmarkedTrueOrderByCreatedAtDesc(user.getId());

        assertThat(result).isEmpty();
    }
}
