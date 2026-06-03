package com.example.whateat.global.config;

import com.example.whateat.domain.food.entity.Food;
import com.example.whateat.domain.food.entity.Food.FoodCategory;
import com.example.whateat.domain.food.repository.FoodRepository;
import com.example.whateat.domain.user.entity.User;
import com.example.whateat.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final FoodRepository foodRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        initAdmin();
        initFoods();
    }

    private void initAdmin() {
        if (userRepository.existsByEmail("admin@whateat.com")) return;
        User admin = User.builder()
                .email("admin@whateat.com")
                .password(passwordEncoder.encode("admin1234!"))
                .nickname("관리자")
                .build();
        userRepository.save(admin);
    }

    private void initFoods() {
        if (foodRepository.count() > 0) return;

        List<Food> foods = List.of(
            Food.builder().name("삼겹살").description("두툼한 돼지 삼겹살 구이").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("냉면").description("시원한 여름 냉면").category(FoodCategory.KOREAN).weatherTags("hot").build(),
            Food.builder().name("김치찌개").description("얼큰한 김치찌개").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("된장찌개").description("구수한 된장찌개").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("비빔밥").description("알록달록 비빔밥").category(FoodCategory.KOREAN).weatherTags("hot,mild").build(),
            Food.builder().name("갈비탕").description("진한 국물의 갈비탕").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("순대국").description("얼큰한 순대국밥").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("치킨").description("바삭한 후라이드 치킨").category(FoodCategory.CHICKEN).weatherTags("rainy,mild,cold").build(),
            Food.builder().name("피자").description("치즈가 듬뿍 피자").category(FoodCategory.PIZZA).weatherTags("rainy,mild").build(),
            Food.builder().name("햄버거").description("든든한 햄버거").category(FoodCategory.BURGER).weatherTags("hot,mild").build(),
            Food.builder().name("짜장면").description("달콤한 짜장면").category(FoodCategory.CHINESE).weatherTags("rainy,mild").build(),
            Food.builder().name("짬뽕").description("얼큰한 짬뽕").category(FoodCategory.CHINESE).weatherTags("cold,rainy").build(),
            Food.builder().name("탕수육").description("바삭한 탕수육").category(FoodCategory.CHINESE).weatherTags("mild").build(),
            Food.builder().name("초밥").description("신선한 초밥").category(FoodCategory.JAPANESE).weatherTags("hot,mild").build(),
            Food.builder().name("라멘").description("진한 국물 라멘").category(FoodCategory.JAPANESE).weatherTags("cold,rainy").build(),
            Food.builder().name("파스타").description("크리미한 파스타").category(FoodCategory.WESTERN).weatherTags("mild").build()
        );
        foodRepository.saveAll(foods);
    }
}
