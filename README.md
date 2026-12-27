# Moodnote

An emotion-adaptive feelings journal — available as a **native Android app (Kotlin + Jetpack Compose)** AND a **web app** — where **every single note understands your emotions, shifts the entire background theme, and suggests what to do next.**

## Android App (Native `.apk`)

The native Android app lives in [`android/`](android/) and is built automatically on GitHub Actions.

- **Download APK:** Go to **[Releases → Moodnote.apk](https://github.com/Ljnightfury/moodnote/releases)** on your Android phone, download `Moodnote.apk`, and tap to install.
- **Built with:** Kotlin, Jetpack Compose, Material 3, edge-to-edge dynamic system bar theming, animated Compose `Canvas` backgrounds, Coroutines, and private on-device `SharedPreferences` storage.

### AI Emotion Understanding & Theme Engine

1. **On-device AI (default, 100% offline, zero setup):**
   - Understands weighted phrases, keywords, emojis (😊 😭 😡 😰 🙏 ✨…), intensity amplifiers (*very, extremely, deeply*), softeners (*a bit, slightly*), and negation (*"not happy"*).
   - Automatically blends mixed emotions into a custom gradient theme per note.
2. **Optional Gemini 2.5 Flash Cloud AI:**
   - Open **Settings** inside the app and enter a free Gemini API key (stored privately on your device only).
   - Tap **Ask AI** on any note to get deep emotional understanding, a warm personalized reflection, 4 tailored action steps, and a custom theme color palette crafted for that specific note.

### Per-Note Emotion Themes

| Emotion | Theme Atmosphere | Grounding Micro-Tool |
| --- | --- | --- |
| **Joyful** | Sunlit apricot daylight + pulsing sun rings | Keep This Spark |
| **Calm** | Coastal sage + flowing water waves | 60-Second Pause |
| **Grateful** | Honey blush & linen + soft halos | Keep This Spark |
| **Inspired** | Crisp cerulean morning + light rays | Keep This Spark |
| **Anxious** | Cool twilight mist + breathing rings | 4-4-6 Guided Breath |
| **Sad** | Rainy dusk slate + drifting rain | One Small Kindness |
| **Frustrated** | Deep ember clay + grounded peaks | Let Off Steam (fade box) |
| **Overwhelmed** | Warm dusk moss + quiet horizon | 4-4-6 Guided Breath |
| **Listening** | Warm alabaster parchment | AI Theme Guide |

## Web App

**Live Web App:** https://ljnightfury.github.io/moodnote/
