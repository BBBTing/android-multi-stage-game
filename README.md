# Native Android Multi-Stage Game App

A native **Android** multi-stage interactive game application developed in **Java** with **Gradle Kotlin DSL**, featuring 6 playable stages, multi-threaded gameplay loops, SQLite local score persistence, and leaderboard views.

## Key Engineering Highlights
- **Multi-Activity Navigation**: Structured flow across `MainActivity`, `MainMenuActivity`, `StageMenuActivity`, `StageOneActivity`–`StageFiveActivity`, `UtStageActivity`, `RankingActivity`, and `RecordsActivity`.
- **SQLite Persistence (`DBHelper.java`)**: Local database storage and querying for player records and rankings.
- **Multi-Threading (`MyThread.java`)**: Background thread handling for responsive gameplay timing and state updates.
- **RecyclerView Leaderboard (`MyAdapter.java`, `MyViewHolder.java`, `OnRecyclerViewClickListener.java`)**: Efficient list rendering for score history and rankings.

## Build & Run
1. Open this folder in **Android Studio**.
2. Sync Gradle (SDK path will be generated automatically in `local.properties`).
3. Run on an Android Emulator or physical device:
   ```bash
   ./gradlew assembleDebug
   ```
