package com.moodnote.app.model

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

data class Note(
    val id: String = "n-" + UUID.randomUUID().toString().take(8),
    val title: String = "",
    val body: String = "",
    val emotionId: String = "neutral",
    val secondaryEmotionId: String? = null,
    val autoMode: Boolean = true,
    val confidence: Int = 0,
    val aiSource: String = "On-device AI",
    val aiReflection: String? = null,
    val aiTips: List<String> = emptyList(),
    val customBgHex: String? = null,
    val customAccentHex: String? = null,
    val matchedWords: List<String> = emptyList(),
    val tipSet: Int = 0,
    val checkedTips: List<Boolean> = listOf(false, false, false, false),
    val anchor: String = "",
    val updatedAt: Long = System.currentTimeMillis()
) {
    fun resolveTheme(): EmotionTheme {
        val base = Emotions.byId(emotionId)
        val blended = secondaryEmotionId?.let { base.blendWith(Emotions.byId(it), 0.24f) } ?: base
        return blended.withCustomHex(customBgHex, customAccentHex)
    }

    fun activeTips(): List<String> {
        if (aiTips.isNotEmpty()) return aiTips
        val emo = Emotions.byId(emotionId)
        return if (tipSet % 2 == 0) emo.tips else emo.altTips
    }
}

class NoteStore(context: Context) {
    private val prefs = context.getSharedPreferences("moodnote_prefs", Context.MODE_PRIVATE)

    fun loadNotes(): List<Note> {
        val raw = prefs.getString("notes_json", null) ?: return sampleNotes()
        return try {
            val arr = JSONArray(raw)
            val list = mutableListOf<Note>()
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                list.add(
                    Note(
                        id = o.optString("id", "n-$i"),
                        title = o.optString("title", ""),
                        body = o.optString("body", ""),
                        emotionId = o.optString("emotionId", "neutral"),
                        secondaryEmotionId = o.optString("secondaryEmotionId").takeIf { it.isNotBlank() && it != "null" },
                        autoMode = o.optBoolean("autoMode", true),
                        confidence = o.optInt("confidence", 0),
                        aiSource = o.optString("aiSource", "On-device AI"),
                        aiReflection = o.optString("aiReflection").takeIf { it.isNotBlank() && it != "null" },
                        aiTips = jsonToStringList(o.optJSONArray("aiTips")),
                        customBgHex = o.optString("customBgHex").takeIf { it.isNotBlank() && it != "null" },
                        customAccentHex = o.optString("customAccentHex").takeIf { it.isNotBlank() && it != "null" },
                        matchedWords = jsonToStringList(o.optJSONArray("matchedWords")),
                        tipSet = o.optInt("tipSet", 0),
                        checkedTips = jsonToBoolList(o.optJSONArray("checkedTips")),
                        anchor = o.optString("anchor", ""),
                        updatedAt = o.optLong("updatedAt", System.currentTimeMillis())
                    )
                )
            }
            if (list.isEmpty()) sampleNotes() else list
        } catch (_: Exception) {
            sampleNotes()
        }
    }

    fun saveNotes(notes: List<Note>) {
        val arr = JSONArray()
        for (n in notes) {
            val o = JSONObject()
                .put("id", n.id)
                .put("title", n.title)
                .put("body", n.body)
                .put("emotionId", n.emotionId)
                .put("secondaryEmotionId", n.secondaryEmotionId ?: "")
                .put("autoMode", n.autoMode)
                .put("confidence", n.confidence)
                .put("aiSource", n.aiSource)
                .put("aiReflection", n.aiReflection ?: "")
                .put("aiTips", JSONArray(n.aiTips))
                .put("customBgHex", n.customBgHex ?: "")
                .put("customAccentHex", n.customAccentHex ?: "")
                .put("matchedWords", JSONArray(n.matchedWords))
                .put("tipSet", n.tipSet)
                .put("checkedTips", JSONArray(n.checkedTips))
                .put("anchor", n.anchor)
                .put("updatedAt", n.updatedAt)
            arr.put(o)
        }
        prefs.edit().putString("notes_json", arr.toString()).apply()
    }

    fun getGeminiApiKey(): String = prefs.getString("gemini_api_key", "") ?: ""
    fun setGeminiApiKey(key: String) = prefs.edit().putString("gemini_api_key", key.trim()).apply()

    fun isAutoAiEnabled(): Boolean = prefs.getBoolean("auto_ai_enabled", true)
    fun setAutoAiEnabled(enabled: Boolean) = prefs.edit().putBoolean("auto_ai_enabled", enabled).apply()

    private fun jsonToStringList(arr: JSONArray?): List<String> {
        if (arr == null) return emptyList()
        return (0 until arr.length()).map { arr.optString(it) }.filter { it.isNotBlank() }
    }

    private fun jsonToBoolList(arr: JSONArray?): List<Boolean> {
        if (arr == null || arr.length() == 0) return listOf(false, false, false, false)
        return (0 until arr.length()).map { arr.optBoolean(it, false) }
    }

    private fun sampleNotes(): List<Note> {
        val now = System.currentTimeMillis()
        val hr = 1000L * 60 * 60
        return listOf(
            Note(
                id = "n-calm-1",
                title = "Early morning with the window open",
                body = "Everything in the house is quiet right now. The air feels cool and my shoulders finally dropped. No rush, just slow breathing and a clear head before the day starts.",
                emotionId = "calm",
                confidence = 86,
                matchedWords = listOf("quiet", "slow", "clear head"),
                checkedTips = listOf(true, false, false, false),
                updatedAt = now - 30 * 60_000L
            ),
            Note(
                id = "n-joy-1",
                title = "That unexpected laugh at lunch",
                body = "We laughed so hard I almost forgot what was stressing me out all week. Honestly feeling so happy and excited right now! Best little surprise and it made my day.",
                emotionId = "joy",
                confidence = 94,
                matchedWords = listOf("laughed", "happy", "made my day"),
                checkedTips = listOf(false, true, false, false),
                updatedAt = now - 5 * hr
            ),
            Note(
                id = "n-anxious-1",
                title = "Mind spinning before tomorrow",
                body = "I keep overthinking every detail about tomorrow’s presentation. My chest feels tight and I’m worried I’ll forget what to say. What if I freeze up?",
                emotionId = "anxious",
                secondaryEmotionId = "overwhelmed",
                confidence = 91,
                matchedWords = listOf("overthinking", "worried", "what if"),
                updatedAt = now - 22 * hr
            ),
            Note(
                id = "n-grateful-1",
                title = "Small kindness that stuck with me",
                body = "A friend dropped by just to check in and brought warm tea. I feel so lucky and grateful for people who care quietly. My heart feels full tonight.",
                emotionId = "grateful",
                confidence = 88,
                matchedWords = listOf("grateful", "lucky", "care"),
                updatedAt = now - 48 * hr
            ),
            Note(
                id = "n-sad-1",
                title = "A quiet, heavy evening",
                body = "I feel lonely and a little down today. Nothing dramatic happened, just a heavy ache I can’t quite shake and I miss how easy things used to feel.",
                emotionId = "sad",
                confidence = 87,
                matchedWords = listOf("lonely", "down", "miss"),
                anchor = "Made a warm cup of tea and sat by the window.",
                updatedAt = now - 76 * hr
            ),
            Note(
                id = "n-angry-1",
                title = "Running out of patience",
                body = "I am honestly so frustrated and mad about how that meeting went. Everyone talked over the plan and it felt unfair. Trying not to send a sharp reply right now.",
                emotionId = "angry",
                confidence = 89,
                matchedWords = listOf("frustrated", "mad", "unfair"),
                updatedAt = now - 110 * hr
            ),
            Note(
                id = "n-inspired-1",
                title = "A new idea clicked into place",
                body = "Suddenly I can see how to build that weekend project I’ve been dreaming about! I feel energized and curious again. Can’t wait to sketch the first version tonight.",
                emotionId = "inspired",
                confidence = 90,
                matchedWords = listOf("idea", "energized", "can't wait"),
                updatedAt = now - 140 * hr
            )
        )
    }
}
