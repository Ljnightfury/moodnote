package com.moodnote.app.ai

import com.moodnote.app.model.Emotions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

data class AiAnalysisResult(
    val emotionId: String,
    val secondaryEmotionId: String? = null,
    val confidence: Int,
    val matchedWords: List<String> = emptyList(),
    val reflection: String? = null,
    val tips: List<String> = emptyList(),
    val customBgHex: String? = null,
    val customAccentHex: String? = null,
    val source: String = "On-device AI"
)

/**
 * Dual-layer Emotion AI:
 * 1. Enhanced offline heuristic + emoji + modifier + negation engine (instant, zero key).
 * 2. Optional Gemini 2.5 Flash cloud AI when user enters an API key in Settings.
 */
object EmotionAiEngine {

    private val amplifiers = listOf("very", "really", "so", "extremely", "super", "deeply", "totally", "completely", "honestly", "insanely", "too", "quite")
    private val softeners = listOf("slightly", "kinda", "kind of", "a bit", "a little", "maybe", "somewhat")
    private val negators = listOf("not", "no", "never", "hardly", "barely", "don't", "dont", "didn't", "didnt", "isn't", "isnt", "wasn't", "wasnt")

    private val emojiMap = mapOf(
        "joy" to listOf("😊", "😄", "😁", "🥳", "🎉", "😂", "🤣", "✨", "☀️", "💛", "😍", "🥰"),
        "calm" to listOf("😌", "🌿", "🍃", "🌊", "🕊️", "☁️", "🧘", "🍵"),
        "grateful" to listOf("🙏", "💖", "❤️", "🤍", "🥹", "🌸", "💐", "🫂"),
        "inspired" to listOf("💡", "🚀", "🔥", "⚡", "🌟", "🎨", "🎯", "📈"),
        "anxious" to listOf("😰", "😟", "😬", "😨", "🫨", "💭", "😵‍💫"),
        "sad" to listOf("😢", "😭", "💔", "😔", "😞", "🌧️", "🥀", "☹️"),
        "angry" to listOf("😡", "😠", "😤", "🤬", "💢", "🙄"),
        "overwhelmed" to listOf("😫", "😩", "😵", "🫠", "🤯", "😴", "🥱", "😓")
    )

    private val phrases = mapOf(
        "joy" to listOf("best day", "so happy", "made my day", "can't stop smiling", "cant stop smiling", "over the moon", "good news", "great mood", "really happy", "feeling good", "so good", "pure joy"),
        "calm" to listOf("at peace", "deep breath", "feeling calm", "quiet morning", "slow down", "clear head", "taking it easy", "feels good to rest", "nothing rushed", "still water", "peace of mind"),
        "grateful" to listOf("thankful for", "grateful for", "means a lot", "so lucky", "appreciate them", "warm heart", "feel supported", "glad to have", "so blessed", "heart feels full"),
        "inspired" to listOf("new idea", "can't wait to", "cant wait to", "feeling motivated", "ready to start", "want to build", "fresh start", "big dream", "clear vision", "excited to", "clicked into place"),
        "anxious" to listOf("what if", "can't stop thinking", "cant stop thinking", "so stressed", "heart is racing", "mind won't stop", "feeling anxious", "scared about", "worried about", "keep overthinking", "on edge", "tight chest", "freaking out", "can't sleep"),
        "sad" to listOf("feel so alone", "want to cry", "miss them", "feeling down", "really hurt", "so lonely", "heavy heart", "nothing feels right", "don't feel like", "heart aches", "feel empty"),
        "angry" to listOf("so angry", "fed up", "sick of", "so unfair", "drives me crazy", "makes me mad", "so frustrated", "can't stand", "losing my patience", "pushed my limits", "so mad", "sharp reply"),
        "overwhelmed" to listOf("too much", "burned out", "burnt out", "so tired", "so exhausted", "falling behind", "can't keep up", "cant keep up", "brain is fried", "need a break", "stretched thin", "can't cope", "worn out", "drowning in")
    )

    private val keywords = mapOf(
        "joy" to listOf("happy", "joy", "joyful", "excited", "smile", "smiling", "laugh", "laughed", "laughing", "amazing", "wonderful", "great", "awesome", "yay", "celebrate", "love", "loved", "bright", "sunny", "thrilled", "delighted", "fun", "cheerful", "glad", "ecstatic", "best", "elated", "proud", "win", "woohoo"),
        "calm" to listOf("calm", "peace", "peaceful", "quiet", "serene", "still", "relaxed", "relax", "gentle", "soft", "breathe", "breathing", "slow", "steady", "balanced", "grounded", "rested", "tranquil", "content", "ease", "cozy", "clear", "settled", "mindful", "present", "breeze"),
        "grateful" to listOf("grateful", "thankful", "thanks", "thank", "appreciate", "appreciative", "gratitude", "blessing", "lucky", "fortunate", "kindness", "kind", "warm", "heart", "cherish", "support", "supported", "sweet", "tender", "family", "friend", "friends", "home", "comfort", "care", "caring", "hug"),
        "inspired" to listOf("inspired", "idea", "ideas", "creative", "create", "build", "dream", "dreaming", "motivated", "motivation", "energy", "energized", "curious", "wonder", "possibility", "future", "goal", "goals", "plan", "focus", "spark", "art", "music", "design", "learn", "ready", "determined", "hopeful", "hope", "ambitious", "vision"),
        "anxious" to listOf("anxious", "anxiety", "worried", "worry", "nervous", "scared", "afraid", "panic", "panicking", "overthinking", "racing", "tense", "uneasy", "restless", "dread", "uncertain", "stress", "stressed", "butterflies", "fear", "spiraling", "insomnia", "shaking", "doubt"),
        "sad" to listOf("sad", "down", "cry", "cried", "crying", "tears", "lonely", "alone", "hurt", "heartbroken", "grief", "miss", "missing", "empty", "blue", "heavy", "low", "disappointed", "hopeless", "lost", "numb", "dark", "gloomy", "ache", "aching", "unhappy", "depressed", "broken"),
        "angry" to listOf("angry", "anger", "mad", "furious", "frustrated", "frustrating", "annoyed", "annoying", "irritated", "hate", "unfair", "rage", "pissed", "livid", "upset", "bitter", "resent", "argument", "fight", "yell", "scream", "boiling", "disrespected", "infuriating"),
        "overwhelmed" to listOf("overwhelmed", "tired", "exhausted", "drained", "burnout", "busy", "swamped", "behind", "deadline", "deadlines", "pressure", "confused", "stuck", "foggy", "sleepy", "weary", "drowning", "stretched", "chaos", "chaotic", "exhausting", "fatigued", "overloaded")
    )

    fun analyzeOffline(title: String, body: String): AiAnalysisResult {
        val raw = "$title $body"
        val normalized = raw.lowercase().replace('’', '\'').trim()
        if (normalized.length < 3) {
            return AiAnalysisResult(emotionId = "neutral", confidence = 0, source = "On-device AI")
        }

        val tokens = normalized.split(Regex("[^a-z']+")).filter { it.isNotBlank() }
        val scores = mutableMapOf<String, Double>()
        val hits = mutableMapOf<String, MutableList<String>>()

        for (emo in Emotions.all) {
            if (emo.id == "neutral") continue
            var score = 0.0
            val matched = mutableListOf<String>()

            // Emoji scoring (strong explicit feeling signal)
            emojiMap[emo.id]?.forEach { em ->
                if (raw.contains(em)) {
                    score += 3.0
                    if (em !in matched) matched.add(em)
                }
            }

            // Phrase scoring
            phrases[emo.id]?.forEach { phrase ->
                if (normalized.contains(phrase)) {
                    score += 3.4
                    if (phrase !in matched) matched.add(phrase)
                }
            }

            // Token scoring with modifier & negation window
            val kwSet = keywords[emo.id]?.toSet() ?: emptySet()
            tokens.forEachIndexed { idx, tok ->
                if (tok in kwSet) {
                    val prev = if (idx > 0) tokens[idx - 1] else ""
                    val prev2 = if (idx > 1) tokens[idx - 2] else ""
                    var weight = 1.6

                    if (prev in amplifiers || prev2 in amplifiers) weight *= 1.45
                    if (prev in softeners || prev2 in softeners) weight *= 0.72

                    val negated = prev in negators || prev2 in negators
                    if (negated) {
                        // Flip negated positive emotions mildly into sad/anxious
                        if (emo.id in listOf("joy", "calm", "grateful", "inspired")) {
                            scores["sad"] = (scores["sad"] ?: 0.0) + 1.0
                            weight = 0.0
                        } else {
                            weight = -0.8
                        }
                    }

                    score += weight
                    if (weight > 0 && tok !in matched) matched.add(tok)
                }
            }

            // Punctuation energy boost
            if (emo.id in listOf("joy", "inspired", "angry") && raw.contains("!") && score > 0) {
                score += 0.65
            }
            if (emo.id in listOf("anxious", "overwhelmed") && raw.contains("?") && score > 0) {
                score += 0.5
            }

            if (score > 0.2) {
                scores[emo.id] = score
                hits[emo.id] = matched.take(4).toMutableList()
            }
        }

        val ranked = scores.entries.sortedByDescending { it.value }
        if (ranked.isEmpty()) {
            return AiAnalysisResult(emotionId = "neutral", confidence = 0, source = "On-device AI")
        }

        val top = ranked[0]
        val secondary = ranked.getOrNull(1)?.takeIf { it.value >= top.value * 0.42 }?.key
        val confidence = (48 + top.value * 10.5).toInt().coerceIn(50, 98)

        return AiAnalysisResult(
            emotionId = top.key,
            secondaryEmotionId = secondary,
            confidence = confidence,
            matchedWords = hits[top.key] ?: emptyList(),
            source = "On-device AI"
        )
    }

    /** Calls Gemini 2.5 Flash to deeply understand nuanced feelings and return a custom theme + action plan. */
    suspend fun analyzeWithGemini(title: String, body: String, apiKey: String): AiAnalysisResult =
        withContext(Dispatchers.IO) {
            if (apiKey.isBlank() || "$title $body".trim().length < 4) {
                return@withContext analyzeOffline(title, body)
            }

            val prompt = """
                You are an empathetic emotional-awareness assistant inside a private journal app called Moodnote.
                Read the user's note carefully and understand the real emotions underneath (including subtle tone, sarcasm, exhaustion, or mixed feelings).
                Respond ONLY with a valid JSON object matching this exact schema (no markdown, no extra text):
                {
                  "emotionId": one of ["joy","calm","grateful","inspired","anxious","sad","angry","overwhelmed","neutral"],
                  "secondaryEmotionId": one of ["joy","calm","grateful","inspired","anxious","sad","angry","overwhelmed"] or null,
                  "confidence": integer 55 to 99,
                  "reflection": one warm empathetic sentence acknowledging how they feel (max 22 words),
                  "tips": array of exactly 4 concrete, gentle, actionable suggestions tailored specifically to what they wrote (each max 18 words),
                  "customBgHex": a harmonious hex background tint color suited to this exact note (e.g. "#1f2a38" for dark moods, "#fdf0db" for warm moods),
                  "customAccentHex": a legible harmonious accent hex color matching the theme,
                  "keywords": array of up to 4 short words/phrases from the note that revealed the feeling
                }

                Note Title: ${title.ifBlank { "(untitled)" }}
                Note Body: $body
            """.trimIndent()

            try {
                val url = URL("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=$apiKey")
                val conn = (url.openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    connectTimeout = 9000
                    readTimeout = 14000
                    doOutput = true
                    setRequestProperty("Content-Type", "application/json")
                }

                val payload = JSONObject().put(
                    "contents",
                    JSONArray().put(
                        JSONObject().put(
                            "parts",
                            JSONArray().put(JSONObject().put("text", prompt))
                        )
                    )
                ).put(
                    "generationConfig",
                    JSONObject()
                        .put("temperature", 0.55)
                        .put("responseMimeType", "application/json")
                )

                OutputStreamWriter(conn.outputStream).use { it.write(payload.toString()) }

                val code = conn.responseCode
                if (code !in 200..299) {
                    return@withContext analyzeOffline(title, body).copy(source = "On-device AI (offline fallback)")
                }

                val responseText = BufferedReader(InputStreamReader(conn.inputStream)).use { it.readText() }
                val root = JSONObject(responseText)
                val text = root
                    .getJSONArray("candidates")
                    .getJSONObject(0)
                    .getJSONObject("content")
                    .getJSONArray("parts")
                    .getJSONObject(0)
                    .getString("text")
                    .trim()

                val parsed = JSONObject(text)
                val emoId = parsed.optString("emotionId", "neutral").lowercase()
                    .takeIf { id -> Emotions.all.any { it.id == id } } ?: "neutral"
                val secId = parsed.optString("secondaryEmotionId").lowercase()
                    .takeIf { id -> id != emoId && id != "neutral" && id != "null" && Emotions.all.any { it.id == id } }
                val tipsArr = parsed.optJSONArray("tips")
                val tips = if (tipsArr != null) {
                    (0 until tipsArr.length()).map { tipsArr.optString(it) }.filter { it.isNotBlank() }.take(4)
                } else emptyList()
                val kwArr = parsed.optJSONArray("keywords")
                val kws = if (kwArr != null) {
                    (0 until kwArr.length()).map { kwArr.optString(it) }.filter { it.isNotBlank() }.take(4)
                } else emptyList()

                AiAnalysisResult(
                    emotionId = emoId,
                    secondaryEmotionId = secId,
                    confidence = parsed.optInt("confidence", 85).coerceIn(50, 99),
                    matchedWords = kws,
                    reflection = parsed.optString("reflection").takeIf { it.isNotBlank() },
                    tips = tips,
                    customBgHex = parsed.optString("customBgHex").takeIf { it.startsWith("#") && it.length == 7 },
                    customAccentHex = parsed.optString("customAccentHex").takeIf { it.startsWith("#") && it.length == 7 },
                    source = "Gemini AI"
                )
            } catch (_: Exception) {
                analyzeOffline(title, body).copy(source = "On-device AI (offline fallback)")
            }
        }
}
