# KisanAI — Assignment 2: User Interface and Navigation
**Muhammad Abu Bakar | B24F1022SE026 | Individual | PAF-IAST**

KisanAI is a native Android crop-care UI for Pakistani farmers. This version uses Kotlin, Jetpack Compose Material 3 and Navigation Compose. It deliberately uses static data: no API key, Room, actual camera, persistent storage or pesticide calculations are required. The app has no internet permission. All diagnosis and calculator examples are illustrative, not real agricultural advice.

## Run in Android Studio
1. Extract the package, open its project root (`KisanAI_Final`, containing `settings.gradle.kts`) in Android Studio. Use JDK 17 (Settings > Build, Execution, Deployment > Build Tools > Gradle > Gradle JDK). Install Android SDK Platform 35 in SDK Manager.
2. On Windows, right-click `setup-gradle.ps1` or run `powershell -ExecutionPolicy Bypass -File .\setup-gradle.ps1` from the project directory. It downloads Gradle 8.9 and generates the standard wrapper (requires internet and a JDK). Alternatively, use Gradle 8.9 manually. A wrapper JAR could not be generated here because the SDK/Gradle/network are unavailable. If Android Studio asks for a Gradle installation, download the Gradle 8.9 binary distribution from https://gradle.org/releases/, extract it, then select the local Gradle distribution in Gradle settings. Alternatively run `gradle wrapper --gradle-version 8.9` using that Gradle distribution before syncing. Keep the generated wrapper files in Git.
3. Sync Gradle. Dependencies download on first sync. Select an API 29+ emulator or a USB-debugging-enabled Android phone. Run the `app` configuration. No secrets or backend setup are needed.
4. Optional command-line build after generating wrapper: `gradlew.bat assembleDebug` (Windows) or `./gradlew assembleDebug` (Linux/macOS). APK location: `app/build/outputs/apk/debug/app-debug.apk`.

## Eight screens
1. Home / Capture (start; camera/gallery mock selection, crop choice, diagnose, last record, Settings).
2. Diagnosis Result / Record Detail (mock result, editable crop/status/notes, simulated save/delete and share).
3. History (static list, search, crop/severity filters, sort, empty state).
4. Community Board (static list, search, empty state, new post).
5. Post Detail + Comments (view, edit, simulated comment and delete actions).
6. Create / Edit Post (new, edit and share modes; input validation; sample photo toggle).
7. Pesticide Calculator (mock product/field/unit/crop form, static result and restricted-example warning).
8. Settings (preview preferences, disclaimer, clear-data confirmation).

Bottom tabs: Home, History, Community, Calculator. Detail/editor/settings use a back stack. History opens diagnosis, Community opens post and editor, diagnosis shares to editor, post opens editor. Delete confirmations return to the appropriate list; sample data remains unchanged. The original A1 flow arrows ambiguously pointed from History to Post and Calculator to New Post; these are corrected to the corresponding wireframes. The Community new-post control is an explicit button instead of FAB for visibility. System sans-serif is used as an offline fallback to the planned Noto Sans; English/Urdu translation and voice are deferred to A4. Crop photo thumbnails are extracted from the submitted A1 wireframes for continuity. No independent claims about their provenance or diagnosis are made.

## Structure
- `Theme.kt`: central colors, shapes, typography and spacing.
- `MockData.kt`: immutable sample models and fixtures.
- `Components.kt`: reusable Panel, Action, Field, Choice, Tag, Photo, RecordCard (in Screens), Notice, Empty, Confirm, ScreenBody.
- `MainActivity.kt`: app shell, tabs, Navigation Compose graph, feedback.
- `Screens.kt`: eight composable screens with temporary UI state.
- `preview/index.html`: independent browser preview, not the native app; open locally to explore the eight layouts without Android Studio.
- `docs/`: walkthrough, test checklist and report (preview evidence only until Android captures are substituted).

## Verification status
All eight Kotlin/Gradle files passed syntax parsing; Android source was statically reviewed, but not compiled or executed here (no Android SDK, emulator or Gradle). Do not claim native runtime verification. Run the checklist in `docs/DEMO_AND_SUBMISSION.md`. Replace preview captures in the report with Android screenshots and record the native app before submission.

## Assignment 3
Implement camera/gallery, Gemini API, Room entities and DAOs/repositories, CRUD, search/filter/sort on stored data, verified calculator logic and banned-list checks, and persistence tests. No actual agricultural treatment advice is provided in A2.

AI assistance: ChatGPT was used to draft the Android project, browser preview, documentation and report. Student review, Android verification and Git commits/push are required.

## Typography and final UI (0.2.2)
The Urdu type uses normal weight only, RTL text direction, extra line height and padding for Nastaleeq. To activate your licensed copy of Noor/Noori or Jameel Noori Nastaleeq Regular, rename the TTF `noori_nastaleeq_regular.ttf` and place it in `app/src/main/assets/fonts/`. Rebuild. For the standalone HTML preview, install the font in Windows then reopen Chrome, or put a copy in `preview/fonts/noori_nastaleeq_regular.ttf` and open `preview/index.html`. The standalone exported HTML can also use a sibling `fonts/` folder. Android uses a system serif fallback if the font is absent or invalid; browser uses Noto Nastaliq Urdu Regular when available. No font binaries are distributed. Font binaries are git-ignored; document the local install and only redistribute fonts when licensing permits. Optional English Noto Sans TTFs: `noto_sans_regular.ttf`, `noto_sans_bold.ttf` in Android assets.

Paired form controls adapt to usable width and font scale; all screens scroll vertically, and content is capped at 600dp on larger displays. Browser tests cover 10 viewport configurations from 280 to 1024 CSS px, including landscape, navigation, empty/error states, and 48px control bounds. Actual native performance, device font fallback and large-font layouts still require device testing. App copy excludes assignment instructions; concise demo and agricultural safety labels remain.
