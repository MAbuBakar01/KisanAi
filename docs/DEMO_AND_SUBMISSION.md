# Demo and submission checklist

## 90-second Android recording (after successful build)
Use Android Studio emulator's screen recorder (Extended controls > Record and Playback; or use your phone's built-in screen recorder). Record the real native app, not the companion web preview. Demonstrate the following at a steady pace; use the stopwatch only as a guide.

| Time | Actions |
|---|---|
| 0–10s | Start Home, tap Camera and Gallery mock actions, select Wheat, tap Diagnose. |
| 10–22s | Show Diagnosis result, status/notes, tap Share to Community; show prefilled editor and Cancel/Back. |
| 22–34s | Back to Home, open last diagnosis and back; select History, filter and open a record; confirm simulated delete returns to History. |
| 34–47s | Community tab, open first post, show comments, Edit, save or cancel; back to post and confirm simulated delete. |
| 47–60s | New Post, tap Save empty to show validation, enter title and description, save (mock). Search a nonexistent post for empty state, clear. |
| 60–73s | Calculator tab, enter 8 kanal, Calculate, show static result; select restricted sample and show warning. |
| 73–90s | Return Home, Settings, switch a preference, show About and clear-data confirmation, cancel and return Home. |

## Native acceptance checklist (not yet run)
- Build and cold-launch; Home is start screen.
- Visit all eight screens, switch four tabs, exercise every flow and system back; no crash.
- Verify mock Camera/Gallery selection, diagnosis matches supported crop, no network calls.
- History and Community searches show an empty state; filters/sort change visible samples.
- New post validates missing title/description; calculator rejects zero/invalid size; comment rejects blank.
- Check delete confirmation and cancel, correct return list; sample fixtures stay unchanged.
- Test portrait small phone (320dp) and large phone (411dp+), tablet, landscape, keyboard and enlarged fonts (1.3x and 2x); verify scrolling, readable labels and 48dp touch targets using Layout Inspector/Accessibility Scanner.
- Run airplane mode; UI should remain available. A3 persistence is not implemented.

## Capture actual screenshots
Navigate to each screen in the order below and use Android Studio Device Manager screenshot or `adb shell screencap -p /sdcard/a2.png` then `adb pull /sdcard/a2.png docs/screenshots/01-home.png`. Use unique names. The report generator accepts these files and can replace preview images. Use calculator's result state; create/edit should show filled demo data; settings should show its default layout.
`01-home.png`, `02-diagnosis.png`, `03-history.png`, `04-community.png`, `05-post.png`, `06-editor.png`, `07-calculator.png`, `08-settings.png`.
After capture: install Python 3 and `pip install reportlab`, then run `python docs/make_report.py --native` from project root. The script refuses missing evidence. Verify the final four-page PDF visually; edit the contribution notes only to reflect your actual work. Do not use `--native` with non-native images.

## GitHub (existing A1 repo)
The public repo was visible with README and .gitignore only. This package is not pushed. Clone your existing repo locally, then copy the project files into it, preserving `.git` and any A1 files. Avoid replacing existing work blindly. Suggested actual commit sequence (do not backdate/fabricate):
1. `git checkout -b feature/a2-project` — stage Gradle config, manifest, resources and theme; commit `Set up Compose app and central theme`.
2. Commit mock models and shared components: `Add static data and reusable UI components`.
3. Commit MainActivity and Screens: `Implement eight screens and navigation`.
4. Commit README and docs after native verification: `Document UI demo and test evidence`.
5. `git push -u origin feature/a2-project`, review/merge via PR or locally, then push main. Confirm repo opens while signed out. Keep actual commit author identity and timestamps.

## Teams submission
Subject: KisanAI — Assignment 2 — Individual (B24F1022SE026). Attach `KisanAI_Assignment2.pdf` (max 4 pages), actual native 1–2 minute video, and public repository link https://github.com/MAbuBakar01/KisanAi. If instructor assigned a numeric group despite A1 individual status, replace subject accordingly. Deadline: 10 December 2026.

## Exact Urdu type
Install your licensed regular TTF as `app/src/main/assets/fonts/noori_nastaleeq_regular.ttf`, rebuild and capture real screens. Verify Urdu diacritics and descending glyphs are not clipped, including with large font scale. If using the fallback, record it accurately in the report.
