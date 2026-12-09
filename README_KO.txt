Vintage LP Music - Android Studio 프로젝트

포함 기능
- 고급 빈티지 LP 스타일 화면 및 회전 애니메이션
- YouTube Music 검색 이동
- 현재 재생 중인 미디어 세션에서 곡 제목, 아티스트, 앨범명, 앨범 커버, 재생 상태 읽기
- 재생 중인 곡의 앨범 커버를 LP 중앙 라벨에 자동 표시
- 곡 변경 및 재생/정지 상태를 화면에 주기적으로 반영

앨범 사진 연동 방법
1. 앱을 설치하고 실행합니다.
2. '앨범 사진 연동 권한 설정'을 누릅니다.
3. Android 설정의 알림 접근 메뉴에서 'Vintage LP 음악 정보 연결'을 허용합니다.
4. YouTube Music에서 음악을 재생합니다.
5. 앱으로 돌아오면 현재 재생 곡과 앨범 커버가 자동 표시됩니다.

주의사항
- 이 기능은 Android의 미디어 세션/알림 접근 권한을 사용합니다. 권한을 허용하지 않으면 곡 정보와 앨범 사진을 읽을 수 없습니다.
- YouTube Music의 모든 버전/재생 환경에서 앨범 아트가 제공되는 것은 아니며, 기기 설정이나 앱 업데이트에 따라 표시가 제한될 수 있습니다.
- 이 앱은 YouTube Music의 공식 스트리밍 API를 사용하는 것이 아닙니다. 음악 재생, 다음/이전 곡 및 실제 재생 제어는 YouTube Music 앱에서 수행합니다.
- 알림 접근 권한은 재생 메타데이터를 읽는 데 사용됩니다. 앱은 이를 외부 서버로 전송하지 않습니다.

APK 빌드 방법
1. PC에 Android Studio를 설치합니다.
2. Android Studio에서 이 폴더(VintageLP)를 Open 합니다.
3. Gradle Sync가 끝날 때까지 기다립니다. JDK 17 및 Android SDK Platform 35가 필요합니다.
4. Build > Build Bundle(s) / APK(s) > Build APK(s)를 선택합니다.
5. 생성된 APK는 app/build/outputs/apk/debug/app-debug.apk 에 있습니다.
6. APK를 갤럭시로 옮겨 설치합니다. 출처를 알 수 없는 앱 설치 허용이 필요할 수 있습니다.

패키지명: com.vintagelp.music
앱 이름: Vintage LP Music
