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

## Notion 개발 일지 자동화

기능 구현이 완료되고 커밋까지 끝나면 Notion MCP를 사용해 개발 일지를 자동으로 작성한다.

### Notion 데이터베이스 정보
- 데이터베이스 ID: `37470d7f-ce8c-80ba-8254-f9cce677630e`

### 로깅 규칙
커밋 완료 후 아래 항목을 채워 Notion 데이터베이스에 페이지를 생성한다.

| 속성 | 내용 |
|---|---|
| 제목 | [N단계] 기능명 (예: [2단계] 음식 이상형 월드컵) |
| 날짜 | 작업 날짜 |
| 단계 | 개발 순서 단계 |
| 구현 내용 | 이번 작업에서 구현한 기능 목록 |
| 발생 오류 | 작업 중 발생한 오류 및 에러 메시지 |
| 해결 방법 | 오류를 해결한 방법 |

### MCP 설정 위치
`C:\Users\GiSung\.claude\settings.json` — Notion MCP 서버 설정

## Redis 키 설계
| Key | 용도 | TTL |
|---|---|---|
| `refresh:token:{userId}` | JWT Refresh Token | 7일 |
| `weather:recommend:{tag}` | 날씨별 추천 캐싱 | 30분 |
| `search:{food}:{location}` | 식당 검색 결과 캐싱 | 10분 |

## 실행 규칙

프로젝트 관련 셸 스크립트 및 명령어는 실행 여부를 묻지 않고 바로 실행한다.
(예: gradlew 빌드/실행, docker-compose, npm, git 명령어 등)

## 개발 워크플로우

### 기능 구현 후 필수 절차
1. **테스트 여부 확인** — 기능 구현이 끝나면 테스트 코드를 작성할지 사용자에게 묻는다
2. **테스트 실행 & 확인** — 테스트 작성 시 모든 테스트가 통과한 것을 확인한다
3. **커밋 여부 확인** — 커밋할지 사용자에게 묻고, 승인 시 변경 내용을 분석해 커밋 메시지를 자동으로 생성하고 커밋한다
4. **Push 여부 확인** — 커밋 성공 후 Push할지 사용자에게 묻고, 승인 시 Push한다

### 커밋 메시지 규칙
```
{type}: {내용} (한국어)

type 목록:
- feat     새로운 기능
- fix      버그 수정
- refactor 리팩토링
- test     테스트 코드
- chore    빌드/설정 변경
- docs     문서 수정
```

## 개발 진행 순서
- [x] 1단계: 프로젝트 세팅 (Spring Boot + React + Docker)
- [x] 회원가입 / 로그인 (JWT), Food 도메인, DataInitializer
- [ ] 2단계: 음식 이상형 월드컵 UI 완성
- [ ] 3단계: 날씨 기반 추천 (OpenWeatherMap 연동)
- [ ] 4단계: 주변 식당 검색 (카카오 Local API 연동)
- [ ] 5단계: AI 추천 (Claude API 연동)
- [ ] 6단계: UI/UX 개선 및 스타일링
