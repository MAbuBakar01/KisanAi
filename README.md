# KisanAi
KisanAI – Android crop-care app for Pakistani farmers: AI crop disease diagnosis from a photo, pesticide calculator and a private community board. Built with Kotlin, Jetpack Compose and Room.
# KisanAI – Har Kisan Ka Digital Ustaad

An Android crop-care assistant for small-scale Pakistani farmers. Take a photo of a sick crop, get an AI diagnosis, calculate pesticide quantities in kanal and marla, and keep a private record of every case on your phone.

| | |
|---|---|
| **App name** | KisanAI |
| **Group name** | Individual submission (no group) |
| **Member** | Muhammad Abu Bakar – B24F1022SE026 |
| **Course** | Mobile Application Development |
| **Assignment** | Assignment 1: Plan, Design and Prototype |
| **Platform** | Android (native) |

## Project description
Farmers often notice crop disease late and guess the wrong pesticide or dose. KisanAI sends a crop photo to the Gemini API and shows the likely disease, severity and treatment in plain language. Every diagnosis is saved on the phone so a field can be tracked over a season. A pesticide calculator works in acre, kanal and marla and warns about banned products. A private Community Board stores the farmer's own posts and comments. All data is stored on the device (Room), so History, Community Board and Calculator work offline; only the AI diagnosis needs internet.

**Target user:** small-scale farmers (about 1–12 acres) across Pakistan who own an Android smartphone and read English or Urdu.

## Planned features

### Must have
- Capture a crop photo with the camera or pick one from the gallery
- Gemini diagnosis: crop, disease, severity, confidence, cause and treatment steps
- Save each diagnosis locally and view it in History (Create, Read)
- Edit a record's crop name, status and notes; delete a record (Update, Delete)
- Search, filter (crop, severity) and sort History
- Community Board: create, edit and delete posts; add and delete comments; search posts
- Pesticide/fertilizer calculator (acre, kanal, marla) with banned-product warning, fully offline

### Should have
- Multi-photo diagnosis (up to 5 photos)
- English/Urdu language switch, voice input and read-aloud

### Could have
- Weather-based irrigation advisor (Open-Meteo + GPS)
- Cloud-synced community so other farmers can reply
- Optional login

### Won't have (this version)
- Buyer–farmer marketplace and payments
- WhatsApp or SMS access channel
- Live mandi price feed and iOS version

## Screens (8)
Home / Capture • Diagnosis Result / Record Detail • History • Community Board • Post Detail + Comments • Create / Edit Post • Pesticide Calculator • Settings

Navigation: bottom tab bar (Home, History, Community, Calculator) plus stack screens. See `docs/` for the screen-flow diagram and wireframes.

## Tech stack
| Area | Choice |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose (Material 3), Navigation Compose |
| Architecture | MVVM (ViewModel, StateFlow, Repository) |
| Local storage | Room (SQLite) and DataStore; photos in app storage |
| Camera | CameraX and the system photo picker |
| AI integration | Gemini API |
| Tools | Android Studio, Android Emulator / physical phone, Git and GitHub |

Approach: native Android app.

## Project plan
| Assignment | Focus |
|---|---|
| A1 | Plan, design, wireframes, repository, Hello World app |
| A2 | All 8 screens and navigation with static data |
| A3 | Room database, CRUD, search/filter/sort, calculator logic, camera and Gemini integration |
| A4 | Testing, error and empty states, Should features, release APK, demo |

## Repository structure
```
docs/        report (PDF), screen-flow diagram, wireframes, screenshots
app/         Android source code
README.md
.gitignore
```

## Disclaimer
AI advice in this app is guidance only. Always confirm pesticide choices with a local agriculture office.
