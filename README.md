# 📖 리딩데이 (ReadingDay)

읽은 페이지를 기록하면 완독 예상일을 알려 주는 안드로이드 독서 관리 앱입니다.
Java 콘솔 프로그램을 안드로이드 앱으로 확장한 프로젝트입니다.

## 주요 기능

- 책 등록, 목록, 상세, 삭제
- 읽은 만큼 페이지 추가 (같은 날짜는 누적), 현재 페이지 수정
- 진행률만큼 카드가 물결치며 채워지는 목록
- 완독 예상일: 최근 7일 읽은 양 ÷ 첫 기록일부터의 일수(최대 7일)
- 글자 크기, 라이트/다크/시스템 테마 설정

## 설치

1. [Releases](https://github.com/kim-ys-1/ReadingDay/releases)에서 APK를 내려받습니다.
2. 파일을 열고, 안내가 나오면 해당 앱의 "출처를 알 수 없는 앱 설치"를 허용합니다.

- Android 8.0 (API 26) 이상
- Android 개발자 인증 정책에 따라 일부 기기에서는 설치가 제한될 수 있습니다.

## 기술 스택

Java · XML Views · Material Components · Room · LiveData / ViewModel · SharedPreferences

## 구조

```
com.readingday.app
├── data/local        Room Entity, DAO, Database
├── data/repository   BookRepository
├── domain            완독일 계산
└── ui                목록, 등록, 상세, 설정 화면
```

## 직접 빌드하기

Android Studio에서 저장소 최상위 폴더를 열고 Gradle 동기화 후 실행합니다.

## 개인정보

책 정보와 독서 기록은 기기에 저장되며, 개발자 서버로 전송하지 않습니다.
기기의 백업 설정에 따라 Google 백업에 포함될 수 있습니다.

## 피드백

vicshootingstar@gmail.com
