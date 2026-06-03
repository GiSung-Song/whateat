package com.example.whateat.domain.food.service;

import com.example.whateat.domain.food.dto.FoodResponse;
import com.example.whateat.domain.food.entity.Food;
import com.example.whateat.domain.food.repository.FoodRepository;
import com.example.whateat.global.exception.BusinessException;
import com.example.whateat.global.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FoodService {

    private final FoodRepository foodRepository;

    public List<FoodResponse> findAll() {
        return foodRepository.findAll().stream().map(FoodResponse::from).toList();
    }

    public FoodResponse findById(Long id) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.FOOD_NOT_FOUND));
        return FoodResponse.from(food);
    }

    // 이상형 월드컵: 전체 셔플해서 반환
    public List<FoodResponse> getTournamentCandidates() {
        List<Food> all = foodRepository.findAll();
        Collections.shuffle(all);
        // 토너먼트는 2의 거듭제곱 수로 맞춤 (최대 16개)
        int size = Math.min(all.size(), 16);
        int bracket = Integer.highestOneBit(size);
        return all.subList(0, bracket).stream().map(FoodResponse::from).toList();
    }

    public List<FoodResponse> findByWeatherTag(String tag) {
        return foodRepository.findByWeatherTag(tag).stream().map(FoodResponse::from).toList();
    }
}
