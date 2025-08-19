# 알바몬 하이브리드 Android 앱

알바몬 모바일 웹사이트의 기능을 네이티브 Android 앱으로 구현한 하이브리드 애플리케이션입니다.

## 🚀 주요 기능

- **네이티브 검색 UI**: Material Design 3 기반의 직관적인 검색 인터페이스
- **WebView 통합**: 알바몬 모바일 사이트와 완벽한 통합
- **스마트 필터링**: 지역, 직종, 급여, 근무형태별 필터 기능
- **반응형 디자인**: 다양한 화면 크기 지원
- **생명주기 관리**: 메모리 최적화된 WebView 관리

## 🛠 기술 스택

### Frontend
- **Jetpack Compose**: 선언적 UI 프레임워크
- **Material Design 3**: 최신 디자인 시스템
- **Navigation Compose**: 화면 간 네비게이션

### Architecture
- **MVVM Pattern**: Model-View-ViewModel 아키텍처
- **Hilt**: 의존성 주입
- **StateFlow**: 반응형 상태 관리

### Libraries
- **WebView**: 웹 콘텐츠 렌더링
- **Coil**: 이미지 로딩
- **Retrofit**: 네트워크 통신
- **Room**: 로컬 데이터베이스
- **OkHttp**: HTTP 클라이언트

## 📱 화면 구성

1. **메인 화면 (MainScreen)**
   - 검색바 및 필터 버튼
   - 추천 채용공고 리스트
   - WebView 플레이스홀더

2. **검색 화면 (SearchScreen)**
   - 실시간 검색 기능
   - 필터 칩 인터페이스
   - 무한 스크롤 결과 리스트

3. **WebView 화면 (WebViewScreen)**
   - 알바몬 모바일 사이트 렌더링
   - 네비게이션 컨트롤
   - 오류 처리 및 새로고침

## 🏗 프로젝트 구조

```
app/src/main/java/com/albamon/app/
├── ui/
│   ├── components/          # 재사용 가능한 UI 컴포넌트
│   │   ├── SearchBar.kt
│   │   ├── FilterChips.kt
│   │   └── JobCard.kt
│   ├── screens/            # 화면별 UI 및 ViewModel
│   │   ├── main/
│   │   ├── search/
│   │   └── webview/
│   ├── theme/              # Material Design 테마
│   │   ├── Color.kt
│   │   ├── Theme.kt
│   │   └── Type.kt
│   └── navigation/         # 네비게이션 설정
├── data/
│   └── model/              # 데이터 모델
└── AlbamonApplication.kt   # Application 클래스
```

## 🔧 빌드 및 실행

### 요구사항
- Android Studio Arctic Fox 이상
- JDK 17 이상
- Android SDK 34
- Gradle 8.12

### 빌드 명령어
```bash
# 디버그 빌드
./gradlew assembleDebug

# 릴리즈 빌드
./gradlew assembleRelease

# 테스트 실행
./gradlew test
```

### APK 설치
```bash
# 에뮬레이터/디바이스에 설치
./gradlew installDebug
```

## 📋 개발 일정

- **1일차**: 프로젝트 설정 및 기본 구조 구축 ✅
- **2일차**: UI 컴포넌트 및 WebView 통합 ✅
- **3일차**: 테스트 및 최적화 🔄

## 🎯 향후 개발 계획

- [ ] 실제 알바몬 API 연동
- [ ] 푸시 알림 기능
- [ ] 오프라인 모드 지원
- [ ] 성능 최적화
- [ ] 접근성 개선

## 📄 라이선스

이 프로젝트는 개인 학습 목적으로 제작되었습니다.

## 👨‍💻 개발자

- **개발자**: 김경환
- **이메일**: gghwan93@gmail.com
- **GitHub**: https://github.com/gghwan
- **의아하실점**: 옆에 Contributor가 있는데, 본인 회사개발계정입니다.

---

**알바몬 하이브리드 앱**으로 더 나은 구직 경험을 제공합니다! 🚀
=======
# albamon
잡코리아 알바몬 챌린지
>>>>>>> c6b05fed33e58d6864054a76e89901039cb946ff
