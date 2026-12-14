# 내 폰 도우미: 안드로이드 기초 예제

Kotlin과 Jetpack Compose로 앱 하나("내 폰 도우미")를 9단계로 만드는 예제입니다. 폴더 하나가 그 단계까지 완성된 Android Studio 프로젝트입니다.

| 폴더 | 더하는 것 |
|---|---|
| step1_compose | Compose 화면과 상태 |
| step2_viewmodel | 생명주기와 ViewModel |
| step3_coroutine | 코루틴과 StateFlow |
| step4_app_list | 설치된 앱 목록(PackageManager, queries) |
| step5_intent | Intent로 앱 열기, 앱 정보 열기 |
| step6_battery | BroadcastReceiver로 배터리 받기 |
| step7_service | Foreground Service와 알림 |
| step8_test | 검색 로직 분리와 단위 테스트 |
| step9_home | 기본 홈 앱으로 등록 |

## 여는 법

1. 이 레포를 내려받습니다(Code > Download ZIP 또는 `git clone`).
2. Android Studio에서 File > Open을 누르고 `step9_home`처럼 단계 폴더 하나를 고릅니다. 레포 전체 폴더를 열지 않습니다.
3. Trust Project를 묻는 창이 뜨면 Trust Project를 누르고, Gradle Sync가 끝나면 기기를 골라 Run 합니다.

Kotlin 파일은 각 폴더의 `app/src/main/java/com/example/phonehelper/`, 단위 테스트는 `step8_test`부터 `app/src/test/java/com/example/phonehelper/`에 있습니다.

## 환경

- Android Studio는 최신판을 권합니다. 프로젝트는 AGP 8.13.2, Gradle 9.3.1, Kotlin 2.0.21, JDK 17(Android Studio에 들어 있는 JDK로 충분), compileSdk 36, minSdk 26을 씁니다.
- 처음 Sync 할 때 Gradle과 라이브러리를 내려받느라 몇 분 걸리고 인터넷이 필요합니다.
- 단계 폴더는 모두 같은 앱(applicationId)이라서, 다른 단계를 Run 하면 기기에 있던 앱 위에 덮어 설치됩니다.
- 3단계의 앱 목록 불러오기는 3분의 1 확률로 일부러 실패합니다. "불러오기 실패. 다시 시도" 버튼을 누르면 다시 불러옵니다.
- 9단계로 기본 홈 앱을 바꿨다면 확인 뒤 Settings > Apps > Default apps > Home app에서 원래 홈 앱으로 되돌립니다.
