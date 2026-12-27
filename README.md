# Moodnote

An emotion-adaptive feelings journal where **every single note gets its own full-screen theme, background motif, and tailored suggestions** based on what you write.

**Live App:** https://ljnightfury.github.io/moodnote/

## Features

- **Per-note full-screen theme transformation** — Switching between notes smoothly shifts the entire background gradient, glowing orbs, animated SVG motif, glass surfaces, and accent colors.
- **Unique atmosphere per note** — Each note combines its detected emotion with a deterministic seed so even two notes with the same emotion get subtly different glow positions and motif rotation.
- **Automatic emotion detection + manual override** — Detects tone as you write across 8 emotions (plus a neutral listening state), highlights secondary moods, and lets you lock any custom theme.
- **Actionable "What to do right now" guide** — Rotating, checkable suggestions saved per note.
- **Built-in grounding micro-tools** — Guided 4-4-6 breathing circle, vent & release fade box, one small kindness anchor, 60-second stillness timer, and highlight spark button.
- **Private & offline-ready** — Zero external CDN dependencies. All notes save locally in your browser via `localStorage`, with one-click JSON backup export.
- **Mobile & desktop friendly** — Responsive master-detail layout and PWA manifest so you can add it to your phone's home screen.

## Emotion Themes

| Emotion | Background Mood | Grounding Tool |
| --- | --- | --- |
| **Joyful** | Sunlit apricot daylight | Keep This Spark |
| **Calm** | Coastal sage & still water | 60-Second Pause |
| **Grateful** | Honey blush & warm linen | Keep This Spark |
| **Inspired** | Crisp cerulean morning | Keep This Spark |
| **Anxious** | Cool twilight mist | 4-4-6 Guided Breath |
| **Sad** | Rainy dusk & slate blue | One Small Kindness |
| **Frustrated** | Deep ember & grounded clay | Let Off Steam (fade box) |
| **Overwhelmed** | Warm dusk moss & taupe | 4-4-6 Guided Breath |
| **Listening** | Warm alabaster parchment | Theme guide |

## Run Locally

Just open `index.html` in any modern browser, or serve the folder with any static server:

```bash
python3 -m http.server 8080
```
