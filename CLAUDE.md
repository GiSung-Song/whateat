# WhatEat — 음식 추천 서비스

오늘 뭐 먹을지 고민될 때 도와주는 음식 추천 웹 서비스.

## 기술 스택

### Backend
- Java 17, Spring Boot 3.5.0
- Spring Data JPA, Spring Security + JWT (jjwt 0.12.6)
- MySQL 8.0 (포트 3307), Redis 7.2 (포트 6380)
- Lombok, Spring Validation

### Frontend
- React (JavaScript), Vite
- Axios, React Router DOM, Zustand

### 외부 API
- 카카오 Local REST API — 주변 식당 검색
- OpenWeatherMap API — 날씨 기반 추천
- Claude API (Anthropic) — AI 음식 추천

### 인프라
- Docker Compose (MySQL:3307, Redis:6380)
- 백엔드 포트: 8081 (matzip 8080과 충돌 방지)

## 디렉토리 구조

```
D:\whateat\
├── docker-compose.yml
├── backend/
│   └── src/main/java/com/example/whateat/
│       ├── domain/
│       │   ├── user/         # 회원가입·로그인
│       │   └── food/         # 음식 목록 (이상형 월드컵용)
│       ├── global/
│       │   ├── config/       # Security, Web, Jpa, DataInitializer
│       │   ├── entity/       # BaseEntity
│       │   ├── exception/    # ErrorCode, BusinessException, Handler
│       │   ├── response/     # ApiResponse
│       │   └── security/     # JWT, UserDetails
│       └── infra/
│           ├── kakao/        # 카카오 장소 검색 클라이언트
│           ├── weather/      # OpenWeatherMap 클라이언트
│           ├── ai/           # Claude API 클라이언트
│           └── redis/
└── frontend/src/
    ├── api/          # axios 인스턴스 + API 함수
    ├── pages/
    │   ├── auth/     # 로그인·회원가입
    │   ├── home/     # 메인 허브
    │   ├── tournament/ # 음식 이상형 월드컵
    │   ├── search/   # 주변 식당 검색 (카카오 키 필요)
    │   └── weather/  # 날씨 추천 (OpenWeather 키 필요)
    └── store/        # Zustand 전역 상태
```

## 핵심 기능

1. **음식 이상형 월드컵** — 16강/8강/4강/결승으로 음식 선택
2. **날씨 기반 추천** — 현재 날씨 → 어울리는 음식 추천
3. **AI 추천** — 취향/상황 설명 → Claude API 응답
4. **주변 식당 검색** — 선택한 음식 + 위치 → 카카오 API 식당 목록

## 코딩 컨벤션

### Backend
- 엔티티: `@NoArgsConstructor(PROTECTED)` + `@Builder` (private)
- 연관관계: 모두 `FetchType.LAZY`
- 비즈니스 예외: `BusinessException(ErrorCode)` 사용
- 응답 형식: `ApiResponse<T>` 통일
- 패키지 구조: `domain/{도메인}/controller|service|repository|entity|dto`

### Frontend
- API 호출: `src/api/axios.js` 인스턴스 사용
- 전역 상태: Zustand (`src/store/`)

## API 키 설정 (application-local.yml 환경변수)

```
KAKAO_REST_API_KEY=발급한키
OPENWEATHER_API_KEY=발급한키
CLAUDE_API_KEY=발급한키
```

## 실행 방법

```bash
# 1. Docker 컨테이너 (MySQL:3307, Redis:6380)
cd D:\whateat
docker-compose up -d

# 2. 백엔드 (포트 8081)
cd D:\whateat\backend
./gradlew bootRun

# 3. 프론트엔드 (포트 5173)
cd D:\whateat\frontend
npm run dev
```

## 실행 규칙

프로젝트 관련 셸 명령어는 확인 없이 바로 실행한다.

## 개발 워크플로우

### 기능 구현 후 필수 절차
1. **테스트 여부 확인** — 테스트 코드 작성 여부 사용자에게 확인
2. **커밋 여부 확인** — 커밋 메시지 자동 생성 후 커밋
3. **Push 여부 확인**

### 커밋 메시지 규칙
```
{type}: {내용} (한국어)

type: feat | fix | refactor | test | chore | docs
```

## 개발 진행 순서
- [x] 1단계: 프로젝트 세팅 (Spring Boot + React + Docker)
- [x] 회원가입 / 로그인 (JWT), Food 도메인, DataInitializer
- [ ] 2단계: 음식 이상형 월드컵 UI 완성
- [ ] 3단계: 날씨 기반 추천 (OpenWeatherMap 연동)
- [ ] 4단계: 주변 식당 검색 (카카오 Local API 연동)
- [ ] 5단계: AI 추천 (Claude API 연동)
- [ ] 6단계: UI/UX 개선 및 스타일링
