package com.moodnote.app.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

enum class MicroToolType {
    PROMPT, BREATH, RELEASE, ANCHOR, STILLNESS, SPARK
}

data class EmotionTheme(
    val id: String,
    val label: String,
    val icon: String,
    val vibe: String,
    val isDark: Boolean,
    val bg1: Color,
    val bg2: Color,
    val bg3: Color,
    val ink: Color,
    val muted: Color,
    val surface: Color,
    val surfaceStrong: Color,
    val border: Color,
    val accent: Color,
    val accentInk: Color,
    val glow1: Color,
    val glow2: Color,
    val reflection: String,
    val sub: String,
    val tips: List<String>,
    val altTips: List<String>,
    val toolType: MicroToolType
) {
    /** Blends this emotion theme gently with a secondary emotion for nuanced mixed feelings. */
    fun blendWith(other: EmotionTheme?, factor: Float = 0.24f): EmotionTheme {
        if (other == null || other.id == id || other.id == "neutral") return this
        val f = factor.coerceIn(0f, 0.35f)
        return copy(
            bg1 = lerp(bg1, other.bg1, f),
            bg2 = lerp(bg2, other.bg2, f),
            bg3 = lerp(bg3, other.bg3, f),
            glow1 = lerp(glow1, other.glow1, f),
            glow2 = lerp(glow2, other.glow2, f),
            accent = lerp(accent, other.accent, f * 0.65f)
        )
    }

    /** Applies optional AI-suggested custom hex colors while preserving readability. */
    fun withCustomHex(bgHex: String?, accentHex: String?): EmotionTheme {
        val parsedBg = bgHex?.let { parseHexColor(it) }
        val parsedAccent = accentHex?.let { parseHexColor(it) }
        if (parsedBg == null && parsedAccent == null) return this
        val newBg1 = parsedBg?.let { lerp(bg1, it, 0.42f) } ?: bg1
        val newBg2 = parsedBg?.let { lerp(bg2, it, 0.35f) } ?: bg2
        val newAccent = parsedAccent ?: accent
        return copy(
            bg1 = newBg1,
            bg2 = newBg2,
            accent = newAccent,
            glow1 = (parsedAccent ?: glow1).copy(alpha = if (isDark) 0.26f else 0.40f)
        )
    }
}

fun parseHexColor(hex: String): Color? {
    return try {
        val clean = hex.trim().removePrefix("#")
        if (clean.length != 6) return null
        val value = clean.toLong(16) or 0xFF000000L
        Color(value)
    } catch (_: Exception) {
        null
    }
}

object Emotions {
    val neutral = EmotionTheme(
        id = "neutral",
        label = "Listening",
        icon = "✦",
        vibe = "Warm alabaster parchment",
        isDark = false,
        bg1 = Color(0xFFF5F2EC), bg2 = Color(0xFFEAE3D6), bg3 = Color(0xFFF2ECE2),
        ink = Color(0xFF2C2823), muted = Color(0xFF6B6258),
        surface = Color(0x94FFFFFF), surfaceStrong = Color(0xD4FFFFFF),
        border = Color(0x202C2823), accent = Color(0xFF7F6D5A), accentInk = Color.White,
        glow1 = Color(0x60D2BEA0), glow2 = Color(0x55E2D4C2),
        reflection = "Start writing freely — the AI listens to your tone and shapes this note’s entire theme around how you feel.",
        sub = "Every note saves its own colors, animated backdrop, and tailored suggestions.",
        tips = listOf(
            "Take one honest sentence and write what is sitting heaviest on your mind.",
            "Name one emotion word that feels closest right now, even if it is messy.",
            "Notice your shoulders and jaw — soften them before you write more.",
            "Write without editing; nobody else has to read this."
        ),
        altTips = listOf(
            "Describe what happened today in three simple lines.",
            "Check in with your body: rested, tense, hungry, wired, or numb?",
            "Write one small thing you wish someone understood right now.",
            "Leave space for what you don’t know yet."
        ),
        toolType = MicroToolType.PROMPT
    )

    val joy = EmotionTheme(
        id = "joy",
        label = "Joyful",
        icon = "☀",
        vibe = "Sunlit apricot daylight",
        isDark = false,
        bg1 = Color(0xFFFFF7E5), bg2 = Color(0xFFFDE5B8), bg3 = Color(0xFFFFDFBF),
        ink = Color(0xFF3A2815), muted = Color(0xFF7D5B36),
        surface = Color(0x99FFFAF0), surfaceStrong = Color(0xDAFFFCF5),
        border = Color(0x24825218), accent = Color(0xFFC76C0E), accentInk = Color.White,
        glow1 = Color(0x80FFCD6E), glow2 = Color(0x66FFAF80),
        reflection = "This reads bright and full of warmth. Hold onto this light for a moment.",
        sub = "Savoring good feelings makes them easier to return to on harder days.",
        tips = listOf(
            "Write down the exact detail that made you smile so you remember it later.",
            "Share this small win with one friend who will genuinely celebrate with you.",
            "Take a mental snapshot: notice what you see, hear, and feel right now.",
            "Turn this momentum into one kind gesture for your future self."
        ),
        altTips = listOf(
            "Bookmark this note — it will be gold on a rainy afternoon.",
            "Put on a song that matches this energy for three minutes.",
            "Write one thing you did to help create this good moment.",
            "Carry this lightness into your next conversation today."
        ),
        toolType = MicroToolType.SPARK
    )

    val calm = EmotionTheme(
        id = "calm",
        label = "Calm",
        icon = "◌",
        vibe = "Coastal sage & still water",
        isDark = false,
        bg1 = Color(0xFFE6F1ED), bg2 = Color(0xFFCFE4DE), bg3 = Color(0xFFE7F0F3),
        ink = Color(0xFF1D322D), muted = Color(0xFF4C6D65),
        surface = Color(0x94F5FBF9), surfaceStrong = Color(0xD6F8FDFB),
        border = Color(0x1F1D322D), accent = Color(0xFF2C6E63), accentInk = Color.White,
        glow1 = Color(0x6B82C4B8), glow2 = Color(0x5CA5CEE0),
        reflection = "There is a quiet steadiness in your words. Let yourself stay here a while.",
        sub = "Peace is worth protecting — move slowly if you can.",
        tips = listOf(
            "Keep your next 30 minutes unhurried — skip unnecessary notifications.",
            "Make a warm drink and enjoy the first five sips without a screen.",
            "Note what helped you reach this steady state so you can repeat it.",
            "Stretch your neck and shoulders slowly to anchor this calm in your body."
        ),
        altTips = listOf(
            "Step near a window and look at the farthest thing you can see.",
            "Let one task wait until tomorrow without guilt.",
            "Close your eyes for sixty seconds and just listen to the room.",
            "Carry this slow pace into the rest of your evening."
        ),
        toolType = MicroToolType.STILLNESS
    )

    val grateful = EmotionTheme(
        id = "grateful",
        label = "Grateful",
        icon = "❀",
        vibe = "Honey blush & warm linen",
        isDark = false,
        bg1 = Color(0xFFFCF1EC), bg2 = Color(0xFFF4D7CB), bg3 = Color(0xFFFAE7D7),
        ink = Color(0xFF3C2420), muted = Color(0xFF7D534B),
        surface = Color(0x96FFF8F5), surfaceStrong = Color(0xDAFFFAF8),
        border = Color(0x227D4137), accent = Color(0xFFB05146), accentInk = Color.White,
        glow1 = Color(0x78F4B4A2), glow2 = Color(0x6BF8CEA8),
        reflection = "Your words feel tender and appreciative. Noticing what is good softens everything.",
        sub = "Gratitude works best when it is specific and small.",
        tips = listOf(
            "Send a quick, honest “thank you” to one person who came to mind.",
            "Write down one ordinary comfort you usually overlook.",
            "Notice how gratitude feels physically — in your chest, face, or breathing.",
            "Keep a tiny phrase from this note to revisit when things feel scarce."
        ),
        altTips = listOf(
            "Appreciate one thing your own body or mind did for you today.",
            "Let yourself receive kindness without rushing to repay it.",
            "Name three things in this room that quietly serve you.",
            "End the note with one wish for someone you care about."
        ),
        toolType = MicroToolType.SPARK
    )

    val inspired = EmotionTheme(
        id = "inspired",
        label = "Inspired",
        icon = "✧",
        vibe = "Crisp cerulean morning",
        isDark = false,
        bg1 = Color(0xFFEAF4FC), bg2 = Color(0xFFCCE3F6), bg3 = Color(0xFFE7F4ED),
        ink = Color(0xFF162A3D), muted = Color(0xFF42607A),
        surface = Color(0x94F6FBFF), surfaceStrong = Color(0xDAF9FDFF),
        border = Color(0x1F162A3D), accent = Color(0xFF1B64A6), accentInk = Color.White,
        glow1 = Color(0x7082BEF4), glow2 = Color(0x5C9BE0C4),
        reflection = "There is a spark of curiosity and forward energy here. Capture it before it fades.",
        sub = "One tiny concrete step beats waiting for the perfect plan.",
        tips = listOf(
            "Shrink this idea into a 10-minute first step you can do today.",
            "Write the rough version first — perfection slows momentum.",
            "Block a small window of focus time before the spark cools.",
            "List three words that describe the feeling you want to create."
        ),
        altTips = listOf(
            "Share the seed of the idea with someone whose taste you trust.",
            "Clear one distraction so you can begin cleanly.",
            "Ask: what is the simplest version that already works?",
            "Save any loose fragments right here in this note."
        ),
        toolType = MicroToolType.SPARK
    )

    val anxious = EmotionTheme(
        id = "anxious",
        label = "Anxious",
        icon = "≈",
        vibe = "Cool twilight mist",
        isDark = true,
        bg1 = Color(0xFF1A2430), bg2 = Color(0xFF223140), bg3 = Color(0xFF18222D),
        ink = Color(0xFFE7EEF5), muted = Color(0xFF99AEC2),
        surface = Color(0xA31E2B3A), surfaceStrong = Color(0xD6243345),
        border = Color(0x26B4D2E8), accent = Color(0xFF78BAC9), accentInk = Color(0xFF12202A),
        glow1 = Color(0x405CA0B2), glow2 = Color(0x385480A8),
        reflection = "It sounds like your mind is racing ahead to protect you. You don’t have to solve everything this minute.",
        sub = "Try slowing your exhale first — your thoughts will follow.",
        tips = listOf(
            "Do 3 rounds of the guided breath below (long exhale signals safety).",
            "Name 5 things you can see and 3 things you can physically touch.",
            "Separate what you know for a fact from what your mind is predicting.",
            "Drink a glass of cool water and unclench your hands."
        ),
        altTips = listOf(
            "Write the worst-case worry in one line, then one realistic outcome.",
            "Put your phone face down for 15 minutes to lower input noise.",
            "Ask: what is one tiny thing inside my control today?",
            "Tell yourself you can revisit heavy worries tomorrow morning."
        ),
        toolType = MicroToolType.BREATH
    )

    val sad = EmotionTheme(
        id = "sad",
        label = "Sad",
        icon = "☂",
        vibe = "Rainy dusk & slate blue",
        isDark = true,
        bg1 = Color(0xFF1B2230), bg2 = Color(0xFF242E42), bg3 = Color(0xFF1E2736),
        ink = Color(0xFFE1E7F2), muted = Color(0xFF99A8C4),
        surface = Color(0xA31E2638), surfaceStrong = Color(0xD6252F44),
        border = Color(0x24B0C6E8), accent = Color(0xFF8CB0E6), accentInk = Color(0xFF131B2B),
        glow1 = Color(0x407494CE), glow2 = Color(0x355C76AC),
        reflection = "This feels heavy and tender. You are allowed to feel sad without rushing to fix it.",
        sub = "Be extra gentle with yourself while this wave passes through.",
        tips = listOf(
            "Lower the bar today — doing only the essentials is completely enough.",
            "Wrap yourself in something warm or wash your face with gentle water.",
            "Reach out to one safe person, even with just a short text.",
            "Let yourself feel it for 10 minutes without arguing with the sadness."
        ),
        altTips = listOf(
            "Eat something simple and nourishing, even if appetite is low.",
            "Play quiet, comforting music or sit near natural daylight.",
            "Write one sentence of kindness you would say to a close friend.",
            "Feelings move like weather; you don’t have to outrun the cloud."
        ),
        toolType = MicroToolType.ANCHOR
    )

    val angry = EmotionTheme(
        id = "angry",
        label = "Frustrated",
        icon = "▲",
        vibe = "Deep ember & grounded clay",
        isDark = true,
        bg1 = Color(0xFF281816), bg2 = Color(0xFF3A201C), bg3 = Color(0xFF241614),
        ink = Color(0xFFF6E9E4), muted = Color(0xFFC29C92),
        surface = Color(0xA6301C19), surfaceStrong = Color(0xD93A221E),
        border = Color(0x2AE8AE9E), accent = Color(0xFFE38063), accentInk = Color(0xFF24110D),
        glow1 = Color(0x42DA6C4C), glow2 = Color(0x38BA5842),
        reflection = "I can hear real heat and frustration here. Anger often points to a boundary that matters to you.",
        sub = "Let the steam out safely before deciding how to respond.",
        tips = listOf(
            "Wait before sending any reply — give yourself a 20-minute buffer.",
            "Use the release box below to vent the raw thought and watch it fade.",
            "Move the tension physically: a brisk walk or cold water on your wrists.",
            "Ask yourself: what boundary feels crossed right now?"
        ),
        altTips = listOf(
            "Drop your tongue from the roof of your mouth and relax your jaw.",
            "Write what you actually need underneath the frustration.",
            "Separate the person from the situation to see clearly.",
            "Take 5 slow exhales before choosing your next word."
        ),
        toolType = MicroToolType.RELEASE
    )

    val overwhelmed = EmotionTheme(
        id = "overwhelmed",
        label = "Overwhelmed",
        icon = "☰",
        vibe = "Warm dusk moss & taupe",
        isDark = true,
        bg1 = Color(0xFF24221F), bg2 = Color(0xFF312D28), bg3 = Color(0xFF211F1C),
        ink = Color(0xFFEDE8E0), muted = Color(0xFFA99F91),
        surface = Color(0xA62A2722), surfaceStrong = Color(0xD9322E28),
        border = Color(0x24DACEBC), accent = Color(0xFFC8AB83), accentInk = Color(0xFF201C16),
        glow1 = Color(0x3CC4A67E), glow2 = Color(0x36948A76),
        reflection = "You are carrying too much at once. You do not have to hold it all in your head together.",
        sub = "Drop the mental tabs — pick just one gentle next thing.",
        tips = listOf(
            "Write down everything swirling in your head, then pick ONLY ONE for today.",
            "Pause for 5 minutes away from every screen — close your eyes.",
            "Ask yourself what can safely be postponed or made smaller.",
            "Drink water and eat something small — fatigue amplifies stress."
        ),
        altTips = listOf(
            "Give yourself permission to do the “good enough” version.",
            "Try the 4-4-6 breath below twice to settle your nervous system.",
            "Close tabs or tasks you don’t need for the next hour.",
            "Draft one short message asking for help if you need it."
        ),
        toolType = MicroToolType.BREATH
    )

    val all: List<EmotionTheme> = listOf(
        neutral, joy, calm, grateful, inspired, anxious, sad, angry, overwhelmed
    )

    fun byId(id: String?): EmotionTheme = all.firstOrNull { it.id == id } ?: neutral
}
