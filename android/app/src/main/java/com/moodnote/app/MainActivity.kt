package com.moodnote.app

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.moodnote.app.ai.EmotionAiEngine
import com.moodnote.app.model.Note
import com.moodnote.app.model.NoteStore
import com.moodnote.app.ui.MoodBackground
import com.moodnote.app.ui.NoteEditorScreen
import com.moodnote.app.ui.NoteListScreen
import com.moodnote.app.ui.SettingsDialog
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                MoodnoteApp()
            }
        }
    }
}

@Composable
fun MoodnoteApp() {
    val context = LocalContext.current
    val store = remember { NoteStore(context) }
    val scope = rememberCoroutineScope()

    var notes by remember { mutableStateOf(store.loadNotes()) }
    var activeNoteId by remember { mutableStateOf<String?>(null) }
    var apiKey by remember { mutableStateOf(store.getGeminiApiKey()) }
    var autoAiEnabled by remember { mutableStateOf(store.isAutoAiEnabled()) }
    var showSettings by remember { mutableStateOf(false) }
    var isAnalyzing by remember { mutableStateOf(false) }

    val activeNote = notes.firstOrNull { it.id == activeNoteId }
    val bgNote = activeNote ?: notes.maxByOrNull { it.updatedAt } ?: Note()
    val activeTheme = bgNote.resolveTheme()

    // Tint Android system bar icons based on whether active emotion theme is light or dark
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !activeTheme.isDark
            insetsController.isAppearanceLightNavigationBars = !activeTheme.isDark
        }
    }

    fun persist(updated: List<Note>) {
        notes = updated
        store.saveNotes(updated)
    }

    fun replaceNote(updated: Note) {
        persist(notes.map { if (it.id == updated.id) updated else it })
    }

    // Live debounced on-device AI emotion shift while typing
    LaunchedEffect(activeNote?.id, activeNote?.title, activeNote?.body, activeNote?.autoMode, autoAiEnabled) {
        val current = activeNote ?: return@LaunchedEffect
        if (!current.autoMode || !autoAiEnabled) return@LaunchedEffect
        delay(260)
        val result = EmotionAiEngine.analyzeOffline(current.title, current.body)
        if (result.emotionId != current.emotionId ||
            result.secondaryEmotionId != current.secondaryEmotionId ||
            result.confidence != current.confidence
        ) {
            replaceNote(
                current.copy(
                    emotionId = result.emotionId,
                    secondaryEmotionId = result.secondaryEmotionId,
                    confidence = result.confidence,
                    matchedWords = result.matchedWords,
                    aiSource = if (current.aiSource == "Gemini AI" && result.emotionId == current.emotionId) "Gemini AI" else "On-device AI"
                )
            )
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        MoodBackground(theme = activeTheme, noteId = bgNote.id)

        if (activeNote == null) {
            NoteListScreen(
                notes = notes,
                activeTheme = activeTheme,
                hasGeminiKey = apiKey.isNotBlank(),
                onSelectNote = { activeNoteId = it.id },
                onNewNote = {
                    val fresh = Note()
                    persist(listOf(fresh) + notes)
                    activeNoteId = fresh.id
                },
                onOpenSettings = { showSettings = true }
            )
        } else {
            NoteEditorScreen(
                note = activeNote,
                theme = activeTheme,
                isAnalyzing = isAnalyzing,
                hasGeminiKey = apiKey.isNotBlank(),
                onBack = { activeNoteId = null },
                onUpdateNote = { replaceNote(it) },
                onAnalyzeWithAi = {
                    val target = activeNote
                    scope.launch {
                        isAnalyzing = true
                        val result = if (apiKey.isNotBlank()) {
                            EmotionAiEngine.analyzeWithGemini(target.title, target.body, apiKey)
                        } else {
                            EmotionAiEngine.analyzeOffline(target.title, target.body)
                        }
                        replaceNote(
                            target.copy(
                                emotionId = result.emotionId,
                                secondaryEmotionId = result.secondaryEmotionId,
                                autoMode = true,
                                confidence = result.confidence,
                                matchedWords = result.matchedWords,
                                aiReflection = result.reflection,
                                aiTips = result.tips,
                                customBgHex = result.customBgHex,
                                customAccentHex = result.customAccentHex,
                                aiSource = result.source,
                                checkedTips = List(4) { false },
                                updatedAt = System.currentTimeMillis()
                            )
                        )
                        isAnalyzing = false
                    }
                },
                onPickEmotion = { pickedId ->
                    if (pickedId == null) {
                        val det = EmotionAiEngine.analyzeOffline(activeNote.title, activeNote.body)
                        replaceNote(
                            activeNote.copy(
                                autoMode = true,
                                emotionId = det.emotionId,
                                secondaryEmotionId = det.secondaryEmotionId,
                                confidence = det.confidence,
                                matchedWords = det.matchedWords,
                                customBgHex = null,
                                customAccentHex = null,
                                aiReflection = null,
                                aiTips = emptyList()
                            )
                        )
                    } else {
                        replaceNote(
                            activeNote.copy(
                                autoMode = false,
                                emotionId = pickedId,
                                secondaryEmotionId = null,
                                confidence = 100,
                                customBgHex = null,
                                customAccentHex = null,
                                aiReflection = null,
                                aiTips = emptyList(),
                                aiSource = "Custom theme"
                            )
                        )
                    }
                },
                onDeleteNote = {
                    val remaining = notes.filter { it.id != activeNote.id }
                    persist(remaining)
                    activeNoteId = null
                }
            )
        }

        if (showSettings) {
            SettingsDialog(
                currentApiKey = apiKey,
                autoAiEnabled = autoAiEnabled,
                onDismiss = { showSettings = false },
                onSave = { newKey, newAuto ->
                    apiKey = newKey
                    autoAiEnabled = newAuto
                    store.setGeminiApiKey(newKey)
                    store.setAutoAiEnabled(newAuto)
                    showSettings = false
                }
            )
        }
    }
}
