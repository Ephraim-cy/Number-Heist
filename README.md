<!-- markdownlint-disable MD033 MD041 -->
<div align="center">

# 🎰 Number Heist

**Crack the vault. Find the secret number. Keep your lives.**

A polished number-guessing game built with Java Swing, with four difficulty levels, a countdown timer, power-ups, and a risk/reward streak system.

![Java](https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk&logoColor=white)

![GUI](https://img.shields.io/badge/GUI-Swing-blue)

![Platform](https://img.shields.io/badge/Platform-Windows%20%7C%20macOS%20%7C%20Linux-lightgrey)

</div>

## 📸 Screenshots

| Main Menu | Gameplay |
|-----------|----------|
| 

![Main menu](docs/menu.jpg)

 | 

![Gameplay](docs/gameplay.jpg)

 |

---

## ✨ Features

- 🎯 **4 difficulty levels** that strip away your hints as you climb
- ⏱️ **Per-guess countdown timer**: run out of time and the guess is wasted
- ❤️ **Lives and win streaks** with real stakes
- ⚡️ **Power-ups**: Cut, Shield, Peek, and Freeze
- 🏆 **Persistent stats**: high scores, best streaks, and inventory are saved between sessions
- 🎨 **Crisp SVG icons and sound effects**

---

## 🎮 Gameplay

### Difficulty levels

The secret number is always random. What changes is **how much help you get** finding it.

| Level | Range | Guesses | Help you get | Score |
| ------- | ------- | --------- | -------------- | ------- |
| 🟢 Beginner | 1–50 | 15 | Warm/cold hints, range text, number line | ×1 |
| 🟡 Medium | 1–100 | 10 | Warm/cold hints, range text | ×2 |
| 🟠 Hard | 1–500 | 9 | Range text only | ×3 |
| 🔴 Expert | 1–1000 | 7 | Only "Higher" or "Lower"; counter hidden | ×5 |

### Stakes: lives and win streak

| Mechanic | How it works |
| ---------- | -------------- |
| ❤️ **Lives** | You start each run with **5 lives**. Every loss costs one: too many wrong guesses, the timer running out on your last guess, or abandoning a game. Lose them all and the run resets. |
| 🔥 **Win streak** | Each consecutive win raises your score multiplier by **+0.5**, from ×1.0 up to a **×5.0** cap. One loss resets it to zero. |
| 💚 **Streak bonus** | Every **3 wins** in a row earns **+1 life** back (max 5). |

Your lives and streak are always visible on the in-game stakes bar and the main menu.

### Power-ups

Winning a game grants a random power-up (hold up to 2 of each). If your inventory is empty when you start a game, you get one free pick.

| Power-up | Effect |
| ---------- | -------- |
| ✂️ **Cut** | Eliminates the wrong half of the remaining range (always safe) |
| 🛡 **Shield** | Your next wrong guess won't cost a turn |
| 👀 **Peek** | Reveals whether the secret number is odd or even |
| ❄️ **Freeze** | Pauses the countdown for 15 seconds |

### Scoring

> **Final score** = guess efficiency (80%) + time bonus (20%), scaled by the level multiplier, then multiplied by your streak multiplier.

Stats are saved to `game_stats.properties` in your user home directory, so they survive rebuilds.

---

## 🚀 Getting Started

### Requirements

- JDK 8 or higher
- `lib/svgSalamander.jar` in the `lib` folder (renders the SVG icons)

### Clone

```bash
git clone https://github.com/Ephraim-cy/Number-Heist.git
cd Number-Heist
```

### Run on Windows

```bat
compile.bat
run.bat
```

`compile.bat` builds into `out\` and copies the icon and audio assets. `run.bat` launches the game.

### Run manually (any OS)

```bash
# 1. Compile
javac -cp "lib/svgSalamander.jar" -d out -sourcepath src src/Main.java

# 2. Copy assets so icons and audio load at runtime
#    resources/icons -> out/icons
#    resources/audio -> out/audio

# 3. Run (use ; instead of : on Windows)
java -cp "out:lib/svgSalamander.jar" Main
```

### Run in an IDE

Open the project folder in VS Code or NetBeans, add `lib/svgSalamander.jar` to the classpath, and run the `Main` class.

---

## 📁 Project Structure

```
Number-Heist/
├── src/
│   ├── Main.java                     # App entry point
│   └── com/guessinggame/
│       ├── model/
│       │   ├── GameSession.java      # One round: secret number, guesses, hints, scoring
│       │   ├── Level.java            # Difficulty levels and hint rules
│       │   ├── PowerUp.java          # Power-up types and effects
│       │   └── SessionStats.java     # Lives, streak, scores, persistence
│       ├── gui/
│       │   ├── MainFrame.java        # Window and screen switching
│       │   ├── WelcomePanel.java     # Menu: level cards and stats bar
│       │   └── GamePanel.java        # Play screen: input, timer, lives
│       └── util/
│           ├── UIConstants.java      # Colors, fonts, SVG icon loaders
│           ├── SoundPlayer.java      # Sound effects
│           └── AudioPlayer.java      # Audio playback helper
├── resources/
│   ├── icons/                        # SVG icons
│   └── audio/                        # Sound effects
├── lib/svgSalamander.jar             # SVG rendering library
├── compile.bat / run.bat             # Build and run scripts (Windows)
└── README.md
```

---

## 🙌 Credits

Number Heist started as a school project, *Number Guessing Game*, created with Abel. It was extended with new levels, stakes, and power-ups by YOUR_NAME.

## 👤 Author

**Ephrem**: [@Ephraim-cy](https://github.com/Ephraim-cy)
