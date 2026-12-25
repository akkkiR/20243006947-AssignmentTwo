# COMPX202/Y05853 – Assignment Two: Whack-a-Mole

Student ID: **20243006947**

An Android implementation of the classic "Whack-a-Mole" arcade game, built for
COMPX202/Y05853 Assignment Two (Android, UML and Design Patterns).

## Gameplay

- A 3×3 grid of mole holes is shown for **30 seconds**.
- A mole pops up in a random hole once every second; the same hole is never
  chosen twice in a row.
- Tap the visible mole before it disappears to score **1 point**. Tapping an
  empty hole does nothing.
- When the countdown reaches zero the player is taken to the score screen,
  where they enter a name and pick one of six avatar colours.
- Submitting adds the result to the leaderboard, which keeps the **top five**
  scores in descending order.

## Screens (Activities)

| Activity | Purpose |
|---|---|
| `MainActivity` | Entry screen with the banner, **Play Game** and **Leaderboard** buttons. |
| `GameActivity` | The 30 second game: timer, score and the 3×3 mole grid. |
| `PlayerActivity` | Shows the final score and collects the player's name and avatar colour. |
| `LeaderboardActivity` | Displays the top five scores (avatar, name and score). |

Screen flow (UML state diagram):

```
MainActivity --"Play Game"--> GameActivity --timer finishes--> PlayerActivity --"Submit"--> LeaderboardActivity
MainActivity --"Leaderboard"--> LeaderboardActivity
Back returns from GameActivity/LeaderboardActivity/PlayerActivity to MainActivity.
```

## Classes (UML class diagram)

| Class | Responsibility |
|---|---|
| `Mole` | One hole: index, `ImageView`, visible flag. |
| `Player` | Immutable player result: name, avatar `Drawable`, score. |
| `Leaderboard` | Singleton holding the sorted top five `Player` entries. |
| `GameLogic` | All gameplay rules: countdown timer, mole loop (`Handler`), scoring. |
| `MainActivity`, `GameActivity`, `PlayerActivity`, `LeaderboardActivity` | User interface and navigation. |

## Project structure

```
app/src/main/
├── AndroidManifest.xml
├── java/com/example/a20243006947_assignmenttwo/
│   ├── MainActivity.java
│   ├── GameActivity.java
│   ├── GameLogic.java
│   ├── Mole.java
│   ├── PlayerActivity.java
│   ├── Player.java
│   ├── Leaderboard.java
│   └── LeaderboardActivity.java
└── res/
    ├── layout/       activity_main.xml, activity_game.xml,
    │                 activity_player.xml, activity_leaderboard.xml
    ├── drawable/     supplied game images (banner, title, holes, avatars)
    └── values/       colors.xml, strings.xml, themes.xml
```

## Building and running

Open the project folder in Android Studio and press **Run**, or from a terminal:

```bash
# Windows
gradlew.bat assembleDebug

# macOS / Linux
./gradlew assembleDebug
```

The debug APK is written to `app/build/outputs/apk/debug/app-debug.apk`.
The project targets Android 16 (API 37) with a minimum SDK of 24 and uses
Material 3 with the purple accent `#6750A4` given in the specification.

## Notes

- `GameActivity` is declared with `android:noHistory="true"` so an abandoned or
  finished game is removed from the back stack, and `GameLogic.stopGame()` is
  called from `onDestroy()` to cancel the timer and Handler callbacks.
- The leaderboard is stored in memory by the `Leaderboard` singleton (as
  specified by the UML class diagram), so it resets when the app process ends.
- Each activity root layout uses `android:fitsSystemWindows="true"` so the
  content is drawn below the status bar on Android 15+ where edge-to-edge
  layout is enforced.