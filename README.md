# 🎬 Video Player App (Android)

A modern Android video player application built using Kotlin and Media3 (ExoPlayer), supporting local video selection, persistent storage using Room Database, and Material Design UI.

---

## 🚀 Features

- 📂 Select videos from device storage
- 💾 Persistent storage using Room Database
- ▶️ Play selected videos using Media3 (ExoPlayer)
- 📋 RecyclerView-based video listing
- 🗑 Delete videos with long-press options
- ℹ View video metadata (name, size)
- 🎨 Material Design UI with BottomSheetDialog

---

## 🏗 Tech Stack

- **Language:** Kotlin
- **Media Engine:** AndroidX Media3 (ExoPlayer)
- **Database:** Room (SQLite abstraction)
- **UI Components:**
    - RecyclerView
    - CardView
    - FloatingActionButton
    - BottomSheetDialog
- **Architecture:** Single Activity + Room Persistence

---

## 🗄 Database Design

### Entity: `VideoEntity`

| Field | Type | Description |
|-------|------|------------|
| id | Int | Auto-generated primary key |
| userId | String | User identifier |
| videoName | String | Display name |
| videoUri | String | Content URI reference |

Videos are stored as URI references using Android's Storage Access Framework.

---

## 📱 How It Works

1. User selects a video using `ACTION_OPEN_DOCUMENT`
2. URI permission is persisted
3. Video metadata is stored in Room database
4. RecyclerView loads videos from database
5. On click → video plays in MainActivity
6. On long press → BottomSheet shows options

---

## 🛠 How to Run

1. Clone repository
2. Open in Android Studio
3. Sync Gradle
4. Run on emulator or device (API 24+)

---

## 🎓 Academic Highlights

- Lifecycle-aware Media3 implementation
- Room database with coroutine support
- Separation of UI, data, and media layers
- Material Design compliant components

---

## 👨‍💻 Author

Developed by Hardik Sonar  
Engineering Student
