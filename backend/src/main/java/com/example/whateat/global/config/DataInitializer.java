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
            // 한식 KOREAN (20)
            Food.builder().name("삼겹살").description("두툼한 돼지 삼겹살 구이").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("냉면").description("시원한 여름 냉면").category(FoodCategory.KOREAN).weatherTags("hot").build(),
            Food.builder().name("김치찌개").description("얼큰한 김치찌개").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("된장찌개").description("구수한 된장찌개").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("비빔밥").description("알록달록 비빔밥").category(FoodCategory.KOREAN).weatherTags("hot,mild").build(),
            Food.builder().name("갈비탕").description("진한 국물의 갈비탕").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("순대국").description("얼큰한 순대국밥").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("불고기").description("달콤한 양념 불고기").category(FoodCategory.KOREAN).weatherTags("mild,cold").build(),
            Food.builder().name("삼계탕").description("보양식 삼계탕").category(FoodCategory.KOREAN).weatherTags("hot,cold").build(),
            Food.builder().name("설렁탕").description("뽀얀 국물 설렁탕").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("보쌈").description("수육과 김치로 먹는 보쌈").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("족발").description("쫄깃한 돼지 족발").category(FoodCategory.KOREAN).weatherTags("mild,cold").build(),
            Food.builder().name("제육볶음").description("매콤한 돼지고기 볶음").category(FoodCategory.KOREAN).weatherTags("mild").build(),
            Food.builder().name("갈비구이").description("달콤한 양념 갈비구이").category(FoodCategory.KOREAN).weatherTags("mild,cold").build(),
            Food.builder().name("해물파전").description("바삭한 해물 파전").category(FoodCategory.KOREAN).weatherTags("rainy").build(),
            Food.builder().name("닭갈비").description("매콤달콤 춘천 닭갈비").category(FoodCategory.KOREAN).weatherTags("mild,hot").build(),
            Food.builder().name("부대찌개").description("푸짐한 부대찌개").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("낙지볶음").description("매콤한 낙지볶음").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("청국장").description("구수한 청국장찌개").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),
            Food.builder().name("돼지국밥").description("뜨끈한 돼지국밥").category(FoodCategory.KOREAN).weatherTags("cold,rainy").build(),

            // 분식 SNACK (20)
            Food.builder().name("떡볶이").description("매콤달콤 떡볶이").category(FoodCategory.SNACK).weatherTags("cold,rainy").build(),
            Food.builder().name("김밥").description("든든한 한 줄 김밥").category(FoodCategory.SNACK).weatherTags("hot,mild").build(),
            Food.builder().name("라볶이").description("라면 넣은 떡볶이").category(FoodCategory.SNACK).weatherTags("cold,rainy").build(),
            Food.builder().name("순대").description("찰진 순대").category(FoodCategory.SNACK).weatherTags("cold,rainy").build(),
            Food.builder().name("튀김").description("바삭한 각종 튀김").category(FoodCategory.SNACK).weatherTags("mild,rainy").build(),
            Food.builder().name("핫도그").description("바삭한 핫도그").category(FoodCategory.SNACK).weatherTags("mild").build(),
            Food.builder().name("어묵탕").description("따뜻한 어묵탕").category(FoodCategory.SNACK).weatherTags("cold,rainy").build(),
            Food.builder().name("닭꼬치").description("달콤짭짤 닭꼬치").category(FoodCategory.SNACK).weatherTags("mild,cold").build(),
            Food.builder().name("소떡소떡").description("소시지와 떡 꼬치").category(FoodCategory.SNACK).weatherTags("mild").build(),
            Food.builder().name("쫄면").description("쫄깃한 쫄면").category(FoodCategory.SNACK).weatherTags("hot,mild").build(),
            Food.builder().name("비빔당면").description("매콤달콤 비빔당면").category(FoodCategory.SNACK).weatherTags("hot,mild").build(),
            Food.builder().name("즉석떡볶이").description("냄비에 끓여 먹는 즉석떡볶이").category(FoodCategory.SNACK).weatherTags("cold,rainy").build(),
            Food.builder().name("컵밥").description("간편한 컵밥").category(FoodCategory.SNACK).weatherTags("mild").build(),
            Food.builder().name("주먹밥").description("한 입 크기 주먹밥").category(FoodCategory.SNACK).weatherTags("mild,hot").build(),
            Food.builder().name("꼬마김밥").description("한 입 꼬마김밥").category(FoodCategory.SNACK).weatherTags("mild").build(),
            Food.builder().name("치즈스틱").description("늘어나는 치즈스틱").category(FoodCategory.SNACK).weatherTags("mild").build(),
            Food.builder().name("만두").description("바삭하거나 쫄깃한 만두").category(FoodCategory.SNACK).weatherTags("cold,rainy").build(),
            Food.builder().name("떡꼬치").description("달달한 떡꼬치").category(FoodCategory.SNACK).weatherTags("mild,cold").build(),
            Food.builder().name("국물떡볶이").description("시원한 국물떡볶이").category(FoodCategory.SNACK).weatherTags("cold,rainy").build(),
            Food.builder().name("오뎅꼬치").description("뜨끈한 오뎅꼬치").category(FoodCategory.SNACK).weatherTags("cold,rainy").build(),

            // 중식 CHINESE (20)
            Food.builder().name("짜장면").description("달콤한 짜장면").category(FoodCategory.CHINESE).weatherTags("rainy,mild").build(),
            Food.builder().name("짬뽕").description("얼큰한 짬뽕").category(FoodCategory.CHINESE).weatherTags("cold,rainy").build(),
            Food.builder().name("탕수육").description("바삭한 탕수육").category(FoodCategory.CHINESE).weatherTags("mild").build(),
            Food.builder().name("볶음밥").description("고소한 중국식 볶음밥").category(FoodCategory.CHINESE).weatherTags("mild,hot").build(),
            Food.builder().name("마파두부").description("얼큰한 마파두부").category(FoodCategory.CHINESE).weatherTags("cold,rainy").build(),
            Food.builder().name("깐풍기").description("바삭달콤 깐풍기").category(FoodCategory.CHINESE).weatherTags("mild").build(),
            Food.builder().name("유산슬").description("해물과 채소의 유산슬").category(FoodCategory.CHINESE).weatherTags("mild").build(),
            Food.builder().name("팔보채").description("8가지 재료의 팔보채").category(FoodCategory.CHINESE).weatherTags("mild").build(),
            Food.builder().name("양장피").description("새콤달콤 양장피").category(FoodCategory.CHINESE).weatherTags("hot,mild").build(),
            Food.builder().name("고추잡채").description("매콤한 고추잡채").category(FoodCategory.CHINESE).weatherTags("mild").build(),
            Food.builder().name("동파육").description("부드러운 동파육").category(FoodCategory.CHINESE).weatherTags("cold,mild").build(),
            Food.builder().name("게살볶음밥").description("고소한 게살볶음밥").category(FoodCategory.CHINESE).weatherTags("mild,hot").build(),
            Food.builder().name("새우볶음밥").description("탱글탱글 새우볶음밥").category(FoodCategory.CHINESE).weatherTags("mild,hot").build(),
            Food.builder().name("군만두").description("바삭한 군만두").category(FoodCategory.CHINESE).weatherTags("cold,rainy").build(),
            Food.builder().name("물만두").description("부드러운 물만두").category(FoodCategory.CHINESE).weatherTags("cold,rainy").build(),
            Food.builder().name("훠궈").description("얼큰한 중국식 샤브샤브").category(FoodCategory.CHINESE).weatherTags("cold,rainy").build(),
            Food.builder().name("마라탕").description("마라향 가득 마라탕").category(FoodCategory.CHINESE).weatherTags("cold,rainy").build(),
            Food.builder().name("마라샹궈").description("건더기 가득 마라샹궈").category(FoodCategory.CHINESE).weatherTags("cold,mild").build(),
            Food.builder().name("딤섬").description("다양한 중국식 딤섬").category(FoodCategory.CHINESE).weatherTags("mild").build(),
            Food.builder().name("깐소새우").description("매콤달콤 깐소새우").category(FoodCategory.CHINESE).weatherTags("mild").build(),

            // 일식 JAPANESE (20)
            Food.builder().name("초밥").description("신선한 초밥").category(FoodCategory.JAPANESE).weatherTags("hot,mild").build(),
            Food.builder().name("라멘").description("진한 국물 라멘").category(FoodCategory.JAPANESE).weatherTags("cold,rainy").build(),
            Food.builder().name("돈카츠").description("바삭한 돼지 돈카츠").category(FoodCategory.JAPANESE).weatherTags("mild,cold").build(),
            Food.builder().name("우동").description("따뜻한 우동").category(FoodCategory.JAPANESE).weatherTags("cold,rainy").build(),
            Food.builder().name("소바").description("시원하거나 따뜻한 소바").category(FoodCategory.JAPANESE).weatherTags("hot,mild").build(),
            Food.builder().name("오코노미야키").description("일본식 부침개 오코노미야키").category(FoodCategory.JAPANESE).weatherTags("rainy,mild").build(),
            Food.builder().name("타코야키").description("문어가 들어간 타코야키").category(FoodCategory.JAPANESE).weatherTags("mild").build(),
            Food.builder().name("규동").description("소고기 덮밥 규동").category(FoodCategory.JAPANESE).weatherTags("mild,hot").build(),
            Food.builder().name("텐동").description("튀김 덮밥 텐동").category(FoodCategory.JAPANESE).weatherTags("mild").build(),
            Food.builder().name("가라아게").description("일본식 닭튀김 가라아게").category(FoodCategory.JAPANESE).weatherTags("mild,cold").build(),
            Food.builder().name("나베").description("일본식 전골 나베").category(FoodCategory.JAPANESE).weatherTags("cold,rainy").build(),
            Food.builder().name("오야코동").description("닭고기 달걀 덮밥").category(FoodCategory.JAPANESE).weatherTags("mild").build(),
            Food.builder().name("가츠동").description("돈카츠 달걀 덮밥").category(FoodCategory.JAPANESE).weatherTags("mild,cold").build(),
            Food.builder().name("덴푸라").description("바삭한 일본식 튀김").category(FoodCategory.JAPANESE).weatherTags("mild").build(),
            Food.builder().name("샤브샤브").description("얇은 고기 전골 샤브샤브").category(FoodCategory.JAPANESE).weatherTags("cold,rainy").build(),
            Food.builder().name("야키소바").description("볶음 소바 야키소바").category(FoodCategory.JAPANESE).weatherTags("mild").build(),
            Food.builder().name("미소라멘").description("된장 국물 미소라멘").category(FoodCategory.JAPANESE).weatherTags("cold,rainy").build(),
            Food.builder().name("스키야키").description("달콤한 소고기 전골 스키야키").category(FoodCategory.JAPANESE).weatherTags("cold,rainy").build(),
            Food.builder().name("에비후라이").description("새우튀김 에비후라이").category(FoodCategory.JAPANESE).weatherTags("mild").build(),
            Food.builder().name("오니기리").description("삼각 주먹밥 오니기리").category(FoodCategory.JAPANESE).weatherTags("mild,hot").build(),

            // 양식 WESTERN (20)
            Food.builder().name("파스타").description("크리미한 파스타").category(FoodCategory.WESTERN).weatherTags("mild").build(),
            Food.builder().name("스테이크").description("육즙 가득 스테이크").category(FoodCategory.WESTERN).weatherTags("mild,cold").build(),
            Food.builder().name("샐러드").description("신선한 샐러드").category(FoodCategory.WESTERN).weatherTags("hot,mild").build(),
            Food.builder().name("리조또").description("크리미한 이탈리안 리조또").category(FoodCategory.WESTERN).weatherTags("mild,cold").build(),
            Food.builder().name("그라탱").description("치즈 가득 그라탱").category(FoodCategory.WESTERN).weatherTags("cold").build(),
            Food.builder().name("라자냐").description("층층이 쌓은 라자냐").category(FoodCategory.WESTERN).weatherTags("mild,cold").build(),
            Food.builder().name("에그베네딕트").description("홀랜다이즈 소스의 에그베네딕트").category(FoodCategory.WESTERN).weatherTags("mild,hot").build(),
            Food.builder().name("클럽샌드위치").description("든든한 클럽샌드위치").category(FoodCategory.WESTERN).weatherTags("mild,hot").build(),
            Food.builder().name("비프스튜").description("진한 비프스튜").category(FoodCategory.WESTERN).weatherTags("cold,rainy").build(),
            Food.builder().name("크림수프").description("부드러운 크림수프").category(FoodCategory.WESTERN).weatherTags("cold,rainy").build(),
            Food.builder().name("오믈렛").description("폭신한 오믈렛").category(FoodCategory.WESTERN).weatherTags("mild").build(),
            Food.builder().name("카르보나라").description("진한 카르보나라 파스타").category(FoodCategory.WESTERN).weatherTags("mild,cold").build(),
            Food.builder().name("봉골레").description("조개 파스타 봉골레").category(FoodCategory.WESTERN).weatherTags("mild,hot").build(),
            Food.builder().name("알리오올리오").description("마늘 파스타 알리오올리오").category(FoodCategory.WESTERN).weatherTags("mild").build(),
            Food.builder().name("함박스테이크").description("부드러운 함박스테이크").category(FoodCategory.WESTERN).weatherTags("mild,cold").build(),
            Food.builder().name("연어스테이크").description("담백한 연어스테이크").category(FoodCategory.WESTERN).weatherTags("mild").build(),
            Food.builder().name("크로크무슈").description("바삭한 프랑스 샌드위치").category(FoodCategory.WESTERN).weatherTags("mild").build(),
            Food.builder().name("포카치아").description("올리브오일 향의 포카치아").category(FoodCategory.WESTERN).weatherTags("mild").build(),
            Food.builder().name("클램차우더").description("조개 크림수프 클램차우더").category(FoodCategory.WESTERN).weatherTags("cold,rainy").build(),
            Food.builder().name("브런치플레이트").description("다양한 메뉴의 브런치플레이트").category(FoodCategory.WESTERN).weatherTags("hot,mild").build(),

            // 치킨 CHICKEN (20)
            Food.builder().name("후라이드치킨").description("바삭한 후라이드치킨").category(FoodCategory.CHICKEN).weatherTags("rainy,mild,cold").build(),
            Food.builder().name("양념치킨").description("달콤매콤 양념치킨").category(FoodCategory.CHICKEN).weatherTags("rainy,mild,cold").build(),
            Food.builder().name("간장치킨").description("달콤짭짤 간장치킨").category(FoodCategory.CHICKEN).weatherTags("mild,cold").build(),
            Food.builder().name("마늘치킨").description("고소한 마늘치킨").category(FoodCategory.CHICKEN).weatherTags("mild,cold").build(),
            Food.builder().name("파닭").description("파와 함께 먹는 파닭").category(FoodCategory.CHICKEN).weatherTags("mild,cold").build(),
            Food.builder().name("치즈치킨").description("치즈 듬뿍 치즈치킨").category(FoodCategory.CHICKEN).weatherTags("rainy,mild").build(),
            Food.builder().name("닭강정").description("달콤바삭 닭강정").category(FoodCategory.CHICKEN).weatherTags("mild").build(),
            Food.builder().name("순살치킨").description("뼈 없는 순살치킨").category(FoodCategory.CHICKEN).weatherTags("rainy,mild").build(),
            Food.builder().name("반반치킨").description("후라이드 반 양념 반").category(FoodCategory.CHICKEN).weatherTags("rainy,mild").build(),
            Food.builder().name("매운치킨").description("화끈한 매운치킨").category(FoodCategory.CHICKEN).weatherTags("cold,rainy").build(),
            Food.builder().name("허니치킨").description("달콤한 허니치킨").category(FoodCategory.CHICKEN).weatherTags("mild").build(),
            Food.builder().name("닭볶음탕").description("매콤한 닭볶음탕").category(FoodCategory.CHICKEN).weatherTags("cold,rainy").build(),
            Food.builder().name("찜닭").description("달콤짭짤 찜닭").category(FoodCategory.CHICKEN).weatherTags("cold,rainy").build(),
            Food.builder().name("안동찜닭").description("당면 가득 안동찜닭").category(FoodCategory.CHICKEN).weatherTags("cold,rainy").build(),
            Food.builder().name("한방치킨").description("건강한 한방치킨").category(FoodCategory.CHICKEN).weatherTags("cold").build(),
            Food.builder().name("숯불치킨").description("향긋한 숯불치킨").category(FoodCategory.CHICKEN).weatherTags("mild,cold").build(),
            Food.builder().name("로스트치킨").description("통으로 구운 로스트치킨").category(FoodCategory.CHICKEN).weatherTags("mild,cold").build(),
            Food.builder().name("텐더치킨").description("부드러운 치킨텐더").category(FoodCategory.CHICKEN).weatherTags("mild").build(),
            Food.builder().name("고추치킨").description("청양고추 매운 치킨").category(FoodCategory.CHICKEN).weatherTags("cold,rainy").build(),
            Food.builder().name("크리스피치킨").description("더욱 바삭한 크리스피치킨").category(FoodCategory.CHICKEN).weatherTags("mild,rainy").build(),

            // 피자 PIZZA (20)
            Food.builder().name("마르게리타").description("토마토 모짜렐라 마르게리타").category(FoodCategory.PIZZA).weatherTags("mild,rainy").build(),
            Food.builder().name("페퍼로니피자").description("클래식 페퍼로니피자").category(FoodCategory.PIZZA).weatherTags("mild,rainy").build(),
            Food.builder().name("불고기피자").description("한국식 불고기피자").category(FoodCategory.PIZZA).weatherTags("mild,rainy").build(),
            Food.builder().name("콤비네이션피자").description("다양한 토핑의 콤비네이션").category(FoodCategory.PIZZA).weatherTags("mild,rainy").build(),
            Food.builder().name("하와이안피자").description("파인애플 들어간 하와이안").category(FoodCategory.PIZZA).weatherTags("mild").build(),
            Food.builder().name("고구마피자").description("달콤한 고구마피자").category(FoodCategory.PIZZA).weatherTags("mild").build(),
            Food.builder().name("포테이토피자").description("포슬포슬 포테이토피자").category(FoodCategory.PIZZA).weatherTags("mild,cold").build(),
            Food.builder().name("BBQ치킨피자").description("바베큐 치킨피자").category(FoodCategory.PIZZA).weatherTags("mild,rainy").build(),
            Food.builder().name("새우피자").description("탱글탱글 새우피자").category(FoodCategory.PIZZA).weatherTags("mild").build(),
            Food.builder().name("카르보나라피자").description("크리미한 카르보나라피자").category(FoodCategory.PIZZA).weatherTags("mild,cold").build(),
            Food.builder().name("트러플피자").description("고급스러운 트러플피자").category(FoodCategory.PIZZA).weatherTags("mild,cold").build(),
            Food.builder().name("시카고딥디시").description("두툼한 시카고 딥디시").category(FoodCategory.PIZZA).weatherTags("cold,rainy").build(),
            Food.builder().name("명란피자").description("고소한 명란피자").category(FoodCategory.PIZZA).weatherTags("mild").build(),
            Food.builder().name("야채피자").description("신선한 야채피자").category(FoodCategory.PIZZA).weatherTags("hot,mild").build(),
            Food.builder().name("해산물피자").description("풍부한 해산물피자").category(FoodCategory.PIZZA).weatherTags("mild").build(),
            Food.builder().name("사천소스피자").description("매콤한 사천소스피자").category(FoodCategory.PIZZA).weatherTags("cold,rainy").build(),
            Food.builder().name("화이트피자").description("토마토소스 없는 화이트피자").category(FoodCategory.PIZZA).weatherTags("mild").build(),
            Food.builder().name("갈릭버터피자").description("향긋한 갈릭버터피자").category(FoodCategory.PIZZA).weatherTags("mild,rainy").build(),
            Food.builder().name("스테이크피자").description("고기 듬뿍 스테이크피자").category(FoodCategory.PIZZA).weatherTags("mild,cold").build(),
            Food.builder().name("콘치즈피자").description("달콤한 콘치즈피자").category(FoodCategory.PIZZA).weatherTags("mild").build(),

            // 버거 BURGER (20)
            Food.builder().name("클래식버거").description("기본에 충실한 클래식버거").category(FoodCategory.BURGER).weatherTags("hot,mild").build(),
            Food.builder().name("치즈버거").description("치즈 가득 치즈버거").category(FoodCategory.BURGER).weatherTags("hot,mild").build(),
            Food.builder().name("더블버거").description("패티 두 장 더블버거").category(FoodCategory.BURGER).weatherTags("mild").build(),
            Food.builder().name("베이컨버거").description("바삭한 베이컨버거").category(FoodCategory.BURGER).weatherTags("mild").build(),
            Food.builder().name("치킨버거").description("바삭한 치킨버거").category(FoodCategory.BURGER).weatherTags("hot,mild").build(),
            Food.builder().name("새우버거").description("탱글한 새우버거").category(FoodCategory.BURGER).weatherTags("hot,mild").build(),
            Food.builder().name("불고기버거").description("달콤한 불고기버거").category(FoodCategory.BURGER).weatherTags("mild").build(),
            Food.builder().name("크리스피버거").description("더욱 바삭한 크리스피버거").category(FoodCategory.BURGER).weatherTags("mild").build(),
            Food.builder().name("머쉬룸버거").description("버섯 가득 머쉬룸버거").category(FoodCategory.BURGER).weatherTags("mild").build(),
            Food.builder().name("아보카도버거").description("건강한 아보카도버거").category(FoodCategory.BURGER).weatherTags("hot,mild").build(),
            Food.builder().name("할라피뇨버거").description("매콤한 할라피뇨버거").category(FoodCategory.BURGER).weatherTags("cold,rainy").build(),
            Food.builder().name("에그버거").description("달걀 올린 에그버거").category(FoodCategory.BURGER).weatherTags("mild,hot").build(),
            Food.builder().name("베지버거").description("채소로 만든 베지버거").category(FoodCategory.BURGER).weatherTags("hot,mild").build(),
            Food.builder().name("스모키버거").description("훈연향 스모키버거").category(FoodCategory.BURGER).weatherTags("mild,cold").build(),
            Food.builder().name("트러플버거").description("고급스러운 트러플버거").category(FoodCategory.BURGER).weatherTags("mild").build(),
            Food.builder().name("BBQ버거").description("바베큐 소스 BBQ버거").category(FoodCategory.BURGER).weatherTags("mild").build(),
            Food.builder().name("더블치즈버거").description("치즈 두 장 더블치즈버거").category(FoodCategory.BURGER).weatherTags("mild,cold").build(),
            Food.builder().name("피쉬버거").description("생선 패티 피쉬버거").category(FoodCategory.BURGER).weatherTags("hot,mild").build(),
            Food.builder().name("갈릭버거").description("마늘 향 가득 갈릭버거").category(FoodCategory.BURGER).weatherTags("mild").build(),
            Food.builder().name("핫소스버거").description("매운 핫소스 버거").category(FoodCategory.BURGER).weatherTags("cold,rainy").build()
        );
        foodRepository.saveAll(foods);
    }
}
