# Android Tetris Game

클래식 테트리스 게임의 안드로이드 버전입니다.

## 기능

- 7가지 테트리스 블록 (I, O, T, L, J, S, Z)
- 블록 회전 기능
- 줄 제거 및 점수 시스템
- 터치/스와이프 컨트롤
- 게임 오버 및 재시작

## 컨트롤

### 버튼
- **Left/Right**: 블록을 좌우로 이동
- **Rotate**: 블록 회전
- **Drop**: 블록을 즉시 하강

### 터치 제스처
- **탭**: 블록 회전
- **좌우 스와이프**: 블록 이동
- **아래 스와이프**: 블록 드롭

## 빌드 방법

```bash
./gradlew assembleDebug
```

## 실행 방법

Android Studio에서 프로젝트를 열고 실행하거나, 다음 명령어를 사용하세요:

```bash
./gradlew installDebug
```

## 요구사항

- Android SDK 24 (Android 7.0) 이상
- Android Studio Arctic Fox 이상 권장
