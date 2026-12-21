# Verification record

Browser companion preview: executed with Playwright and Chromium, all eight screens rendered, home-to-diagnosis, share-to-editor, history filtering/empty state, history delete return, community open/edit/new/delete return, blank form validation, restricted sample warning, zero-size validation, settings back and no unhandled JavaScript errors. Tested horizontal layout at 320, 412 and 600 CSS pixels. This is not a native Compose runtime test.

Android source: authored and manually inspected only. No Android SDK, Gradle installation, or emulator was available in the generation environment. Build, APK, on-device screenshots and native screen recording are outstanding. GitHub repository was publicly visible; source has not been pushed. Do not report native test or commit success until actually verified.

Optional browser checks: `pip install playwright`, install Chromium and set `CHROMIUM_PATH` to its executable, then `python docs/check_preview.py`. The script recreates browser captures only.

Premium design revision: bilingual headings, gradient hero and action treatments, rounded icon set, expanded design tokens and font asset hooks. Browser captures regenerated from revised HTML. Jameel Noori Nastaleeq is not present in this environment; available Noto Nastaliq Urdu rendered the preview. Native remains uncompiled.

Final revision (0.2.2): 8 Kotlin/Gradle files passed the Kotlin PSI syntax parser. Chromium/Playwright tests passed at 280x640, 320x568, 360x740, 390x844, 412x915, 480x900, 600x960, 768x1024, 740x360 and 1024x600. Checked main overflow and interactive control bounds/minimum 48px height on all eight screens. Verified navigation, invalid form states, empty search, filtering, mock deletion and calculator warning. These are browser mirror results, not Android certification. Exact Noori Nastaleeq Regular remains user-supplied; Noto Nastaliq Urdu Regular was available for captures.
