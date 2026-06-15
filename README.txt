# 🌟 Bota e Përrallave — World of Fairy Tales

> An interactive educational desktop game built with Java Swing for children aged 3–6 years, designed to teach moral lessons through fairy tale characters.
---

## 📖 About the Project

**Bota e Përrallave** (World of Fairy Tales) is an educational Java desktop application developed as a final exam project for the **Computer Game Programming** course at **Kolegji AAB, Prishtina**.

The application targets children aged 3–6 and presents well-known fairy tale characters alongside their moral messages in a colorful, interactive, and audio-enriched interface. Each character is displayed with an emoji illustration, their name, and a short moral lesson — making learning fun and accessible for young children.

### 🎯 Problem Statement

Children aged 3–6 are at a critical stage of cognitive and emotional development. During this period, they learn moral and social values primarily through stories and narratives. There is a gap in the availability of digital, interactive tools that present these lessons visually and engagingly. **Bota e Përrallave** fills that gap by offering a safe, colorful, and intuitive environment where children can explore fairy tale characters and discover the moral values they represent.

---

## ✨ Features

- 🎨 **Colorful, child-friendly UI** — Large fonts, vibrant pastel colors, and emoji-based character illustrations
- 📖 **3 Classic fairy tales** — *Tri Derrkucat*, *Këpucëza e Kuqe*, *Borëbardha* (Three Little Pigs, Little Red Riding Hood, Snow White)
- 👥 **9 Characters** — Each with a unique moral message, emoji, and dynamic background color
- 🔊 **Programmatic audio** — Tones and melodies generated in real-time using `javax.sound.sampled` (no external audio files required)
- 🖥️ **3-screen flow** — Main Menu → Game Screen → Congratulations Screen
- ⬅️➡️ **Smooth navigation** — Forward/backward between characters, automatic story progression
- 🔄 **Replay support** — Full game reset and restart from any screen
- 💡 **Cross-platform** — Runs on any OS with Java installed

---

## 🔊 Audio Events

| User Action | Sound |
|---|---|
| App launches / Main menu opens | 🎵 Welcome melody (C–E–G ascending) |
| Character appears | 🎵 Soft 3-note tone (A–C#–E) |
| "Next ▶" button | 🔔 Short high-pitched note |
| "◀ Back" button | 🔔 Short low-pitched note |
| "🔊 Listen Again" button | 🎵 Replays the message melody |
| "← Menu" button | 🎵 Two descending notes |
| Game complete (Bravo screen) | 🎺 7-note victory fanfare |
| "Play Again" button | 🎵 Fresh welcome melody |

> All sounds are generated mathematically using sine waves via `javax.sound.sampled` — **no .wav or .mp3 files needed**.

---

## 🏗️ Project Structure

```
BotaPerrallave/
├── README.md
└── src/
    ├── BotaPerrallave.java    # Main class — JFrame + CardLayout screen manager
    ├── GameController.java    # Game logic — navigation, state, data loading
    ├── Perralla.java          # Model — represents a fairy tale with its characters
    ├── Karakteri.java         # Model — represents a single character (name, message, emoji, color)
    ├── MenuPaneli.java        # View — main menu screen (GridBagLayout)
    ├── LojaPaneli.java        # View — game screen with character display (BorderLayout)
    ├── FunditPaneli.java      # View — congratulations/end screen (GridBagLayout)
    └── AudioPlayer.java       # Utility — programmatic tone generator (javax.sound.sampled)
```

---

## 🧱 OOP Design

The project follows core Object-Oriented Programming principles:

| Principle | Implementation |
|---|---|
| **Encapsulation** | All fields are `private`; accessed only through public getters |
| **Inheritance** | `MenuPaneli`, `LojaPaneli`, `FunditPaneli` extend `JPanel`; `BotaPerrallave` extends `JFrame` |
| **Polymorphism** | `ActionListener` behaves differently per panel (onFillo / onKthehu / onFundit) |
| **Abstraction** | `GameController` hides navigation logic; panels don't know how data is stored |
| **Composition** | `GameController` contains `ArrayList<Perralla>`; each `Perralla` contains `ArrayList<Karakteri>` |

### Class Diagram (simplified)

```
BotaPerrallave (JFrame)
│
├── GameController
│   └── ArrayList<Perralla>
│       └── ArrayList<Karakteri>
│
├── MenuPaneli   (JPanel)
├── LojaPaneli   (JPanel)  ──uses──► GameController
├── FunditPaneli (JPanel)
└── AudioPlayer  (utility)
```

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| `Java 25 (OpenJDK Temurin)` | Core programming language |
| `javax.swing` | GUI components — JFrame, JPanel, JButton, JLabel, CardLayout |
| `java.awt` | Layout managers — GridBagLayout, BorderLayout, FlowLayout; Color, Font |
| `java.awt.event` | Event handling — ActionListener, MouseAdapter |
| `javax.sound.sampled` | Real-time audio tone generation |
| `java.util.ArrayList` | Data structures for fairy tales and characters |

---

## ▶️ Getting Started

### Prerequisites

- Java JDK **8 or higher** (tested on OpenJDK 25)
- Any OS: Windows, macOS, Linux

### Installation & Run

**1. Clone the repository**
```bash
git clone https://github.com/xhevrije12/bota-perrallave.git
cd bota-perrallave
```

**2. Navigate to the source folder**
```bash
cd src
```

**3. Compile all Java files**
```bash
javac *.java
```

**4. Run the application**
```bash
java BotaPerrallave
```

> **Windows users:** If `java` is not recognized, make sure your JDK `bin` folder is added to the system `PATH` environment variable.

---

## 🎮 How to Play

1. Launch the app — the **Main Menu** appears with a welcome melody
2. Click **"✨ Fillo Lojën"** (Start Game) to begin
3. A fairy tale character appears with their **moral message**
4. Use **"Tjetri ▶"** (Next) to go to the next character
5. Use **"◀ Prapa"** (Back) to revisit the previous character
6. Click **"🔊 Dëgjo Sërish"** (Listen Again) to replay the audio tone
7. After all 9 characters across 3 fairy tales, the **Congratulations screen** appears
8. Click **"🔄 Luaj Përsëri"** (Play Again) to restart

---

## 📋 Functional Requirements

| ID | Requirement |
|---|---|
| F1 | Display main menu with title and "Start Game" button |
| F2 | Show current character with emoji, name, and moral message |
| F3 | Navigate forward/backward between characters |
| F4 | Automatically advance to the next fairy tale after the last character |
| F5 | Display end screen when all characters have been viewed |
| F6 | "Play Again" button resets and restarts the game |
| F7 | "← Menu" button returns to the main menu from anywhere |
| F8 | Panel background changes dynamically based on character color |

## 📋 Non-Functional Requirements

| ID | Requirement |
|---|---|
| NF1 | Usability — Interface designed for children aged 3–6 (large buttons, large fonts) |
| NF2 | Performance — Application launches within 3 seconds |
| NF3 | Visual design — Bright, warm pastel color palette |
| NF4 | Reliability — No crashes during normal navigation |
| NF5 | Portability — Runs on any OS with JRE 8+ installed |
| NF6 | Maintainability — Clean OOP structure with Javadoc comments |

---

## ⚠️ Known Limitations

| # | Limitation | Possible Solution |
|---|---|---|
| 1 | No complex animations (Swing limitation) | Use `Timer` + `repaint()` for fade effects |
| 2 | No native touch-screen support | Migrate to JavaFX or Android |
| 3 | Requires JRE installed on host machine | Package as `.exe` using Launch4j |
| 4 | `javax.sound` supports `.wav` only (no `.mp3`) | Add JLayer library for MP3 support |
| 5 | Emoji rendering varies across operating systems | Bundle custom `.png` assets |

---

## 📚 Course Information

| | |
|---|---|
| **Course** | Programimi i Lojërave Kompjuterike (Computer Game Programming) |
| **Institution** | Kolegji Universitar AAB — Prishtina, Kosovo |
| **Instructor** | Ardian Isufi, PhD(c) |
| **Semester** | Semester 5 — Academic Year 2025/2026 |
| **Submission** | 22 April 2026 |

---

## 👨‍💻 Author

**Xheki**
- GitHub: [@xhevrije12](https://github.com/xhevrije12)

---

## 📄 License

This project was developed for academic purposes at Kolegji AAB.  
Feel free to use it as a reference for learning Java Swing and OOP principles.

---
