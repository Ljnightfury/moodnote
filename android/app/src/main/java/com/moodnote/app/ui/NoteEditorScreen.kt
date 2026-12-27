package com.moodnote.app.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.moodnote.app.model.EmotionTheme
import com.moodnote.app.model.Emotions
import com.moodnote.app.model.MicroToolType
import com.moodnote.app.model.Note
import kotlinx.coroutines.delay

@Composable
fun NoteEditorScreen(
    note: Note,
    theme: EmotionTheme,
    isAnalyzing: Boolean,
    hasGeminiKey: Boolean,
    onBack: () -> Unit,
    onUpdateNote: (Note) -> Unit,
    onAnalyzeWithAi: () -> Unit,
    onPickEmotion: (String?) -> Unit,
    onDeleteNote: () -> Unit
) {
    val ink by animateColorAsState(theme.ink, tween(500), label = "ink")
    val muted by animateColorAsState(theme.muted, tween(500), label = "muted")
    val accent by animateColorAsState(theme.accent, tween(500), label = "accent")
    val surfaceStrong by animateColorAsState(theme.surfaceStrong, tween(500), label = "surface")

    var showPicker by remember { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    val tips = note.activeTips()
    val checkedList = remember(note.checkedTips, tips.size) {
        if (note.checkedTips.size == tips.size) note.checkedTips else List(tips.size) { false }
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("Delete this note?") },
            text = { Text("This note and its saved emotion theme will be removed from your device.") },
            confirmButton = {
                TextButton(onClick = {
                    showDeleteConfirm = false
                    onDeleteNote()
                }) {
                    Text("Delete", color = Color(0xFFC94A4A))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        // Top Header Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back",
                        tint = ink
                    )
                }

                Box {
                    Row(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(accent.copy(alpha = 0.16f))
                            .border(1.dp, theme.border, CircleShape)
                            .clickable { showPicker = true }
                            .padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(9.dp)
                                .clip(CircleShape)
                                .background(accent)
                        )
                        Spacer(Modifier.width(7.dp))
                        Text(
                            text = theme.label + if (note.autoMode) " · Auto" else " · Custom",
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = ink
                        )
                    }

                    DropdownMenu(
                        expanded = showPicker,
                        onDismissRequest = { showPicker = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("✨ Auto-detect with AI") },
                            onClick = {
                                showPicker = false
                                onPickEmotion(null)
                            }
                        )
                        Emotions.all.forEach { emo ->
                            DropdownMenuItem(
                                text = { Text("${emo.icon}  ${emo.label}") },
                                onClick = {
                                    showPicker = false
                                    onPickEmotion(emo.id)
                                }
                            )
                        }
                    }
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                // Ask AI button
                Row(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(accent)
                        .clickable(enabled = !isAnalyzing, onClick = onAnalyzeWithAi)
                        .padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isAnalyzing) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(14.dp),
                            strokeWidth = 2.dp,
                            color = theme.accentInk
                        )
                    } else {
                        Icon(
                            Icons.Rounded.AutoAwesome,
                            contentDescription = "Analyze with AI",
                            tint = theme.accentInk,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                    Spacer(Modifier.width(5.dp))
                    Text(
                        text = if (isAnalyzing) "Reading…" else "Ask AI",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = theme.accentInk
                    )
                }

                IconButton(onClick = { showDeleteConfirm = true }) {
                    Icon(
                        Icons.Rounded.DeleteOutline,
                        contentDescription = "Delete note",
                        tint = muted
                    )
                }
            }
        }

        // Scrollable Writing + AI Guide Content
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Meta strip
            val wordCount = remember(note.body) {
                note.body.trim().takeIf { it.isNotEmpty() }?.split(Regex("\\s+"))?.size ?: 0
            }
            Text(
                text = "$wordCount word${if (wordCount == 1) "" else "s"} · ${note.aiSource}" +
                    (if (note.confidence > 0) " (${note.confidence}% match)" else ""),
                fontSize = 12.sp,
                color = muted
            )

            // Title input
            Box(modifier = Modifier.fillMaxWidth()) {
                if (note.title.isEmpty()) {
                    Text(
                        "Give this moment a title…",
                        fontFamily = FontFamily.Serif,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = muted.copy(alpha = 0.55f)
                    )
                }
                BasicTextField(
                    value = note.title,
                    onValueChange = { onUpdateNote(note.copy(title = it, updatedAt = System.currentTimeMillis())) },
                    textStyle = TextStyle(
                        fontFamily = FontFamily.Serif,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ink,
                        lineHeight = 33.sp
                    ),
                    cursorBrush = SolidColor(accent),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // AI Empathy Reflection Strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(surfaceStrong)
                    .border(1.dp, theme.border, RoundedCornerShape(16.dp))
                    .padding(14.dp),
                verticalAlignment = Alignment.Top
            ) {
                Text(theme.icon, fontSize = 18.sp, color = accent)
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(
                        text = note.aiReflection ?: theme.reflection,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Medium,
                        color = ink,
                        lineHeight = 19.sp
                    )
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = buildString {
                            append(theme.vibe)
                            if (note.secondaryEmotionId != null) {
                                append(" · hints of ${Emotions.byId(note.secondaryEmotionId).label}")
                            }
                            if (note.matchedWords.isNotEmpty()) {
                                append(" · from ${note.matchedWords.joinToString(", ")}")
                            }
                        },
                        fontSize = 11.5.sp,
                        color = muted
                    )
                }
            }

            // Body input
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
            ) {
                if (note.body.isEmpty()) {
                    Text(
                        "Write down how you're feeling right now…\n\nAs you write, the entire screen shifts to match your emotion. Tap \"Ask AI\" for deeper understanding and a custom theme.",
                        fontFamily = FontFamily.Serif,
                        fontSize = 17.sp,
                        color = muted.copy(alpha = 0.6f),
                        lineHeight = 26.sp
                    )
                }
                BasicTextField(
                    value = note.body,
                    onValueChange = { onUpdateNote(note.copy(body = it, updatedAt = System.currentTimeMillis())) },
                    textStyle = TextStyle(
                        fontFamily = FontFamily.Serif,
                        fontSize = 17.sp,
                        color = ink,
                        lineHeight = 27.sp
                    ),
                    cursorBrush = SolidColor(accent),
                    modifier = Modifier.fillMaxSize()
                )
            }

            // Actionable Suggestions Section
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "WHAT TO DO RIGHT NOW",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp,
                        color = muted
                    )
                    if (note.aiTips.isEmpty()) {
                        Row(
                            modifier = Modifier
                                .clickable {
                                    onUpdateNote(
                                        note.copy(
                                            tipSet = note.tipSet + 1,
                                            checkedTips = List(4) { false }
                                        )
                                    )
                                }
                                .padding(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Rounded.Refresh,
                                contentDescription = "Refresh suggestions",
                                tint = accent,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text("Refresh", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = accent)
                        }
                    } else {
                        Text(
                            text = if (hasGeminiKey) "Tailored by Gemini AI" else "Tailored by AI",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Medium,
                            color = accent
                        )
                    }
                }

                tips.forEachIndexed { idx, tip ->
                    val done = checkedList.getOrElse(idx) { false }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(surfaceStrong)
                            .border(1.dp, theme.border, RoundedCornerShape(14.dp))
                            .alpha(if (done) 0.65f else 1f)
                            .clickable {
                                val next = checkedList.toMutableList()
                                next[idx] = !done
                                onUpdateNote(note.copy(checkedTips = next))
                            }
                            .padding(13.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (done) accent else Color.Transparent)
                                .border(1.5.dp, accent, RoundedCornerShape(6.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            if (done) {
                                Icon(
                                    Icons.Rounded.Check,
                                    contentDescription = null,
                                    tint = theme.accentInk,
                                    modifier = Modifier.size(13.dp)
                                )
                            }
                        }
                        Spacer(Modifier.width(10.dp))
                        Text(
                            text = tip,
                            fontSize = 13.sp,
                            color = ink,
                            lineHeight = 19.sp,
                            textDecoration = if (done) TextDecoration.LineThrough else TextDecoration.None
                        )
                    }
                }
            }

            // Grounding Micro-Tool Card
            MicroToolCard(
                note = note,
                theme = theme,
                onUpdateNote = onUpdateNote
            )

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun MicroToolCard(
    note: Note,
    theme: EmotionTheme,
    onUpdateNote: (Note) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(theme.surfaceStrong)
            .border(1.dp, theme.border, RoundedCornerShape(18.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        when (theme.toolType) {
            MicroToolType.BREATH -> {
                var running by remember { mutableStateOf(false) }
                var phaseText by remember { mutableStateOf("Ready") }
                var targetScale by remember { mutableStateOf(1f) }
                val scale by animateFloatAsState(
                    targetValue = targetScale,
                    animationSpec = tween(3600),
                    label = "breath"
                )

                LaunchedEffect(running) {
                    if (!running) {
                        phaseText = "Ready"
                        targetScale = 1f
                        return@LaunchedEffect
                    }
                    while (running) {
                        phaseText = "Inhale"
                        targetScale = 1.24f
                        delay(4000)
                        phaseText = "Hold"
                        delay(4000)
                        phaseText = "Exhale"
                        targetScale = 0.88f
                        delay(6000)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Guided Breath", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = theme.ink)
                    Text("4 · 4 · 6", fontSize = 12.sp, color = theme.muted)
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(86.dp)
                            .scale(scale)
                            .clip(CircleShape)
                            .background(theme.accent.copy(alpha = 0.16f))
                            .border(2.dp, theme.accent, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(phaseText, fontSize = 12.5.sp, fontWeight = FontWeight.SemiBold, color = theme.ink)
                    }
                }
                Button(
                    onClick = { running = !running },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = theme.accent,
                        contentColor = theme.accentInk
                    ),
                    shape = CircleShape,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text(if (running) "Stop" else "Start breathing", fontSize = 12.5.sp)
                }
            }

            MicroToolType.RELEASE -> {
                var ventText by remember { mutableStateOf("") }
                var fading by remember { mutableStateOf(false) }
                val alpha by animateFloatAsState(if (fading) 0f else 1f, tween(600), label = "fade")

                LaunchedEffect(fading) {
                    if (fading) {
                        delay(650)
                        ventText = ""
                        fading = false
                    }
                }

                Text("Let Off Steam", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = theme.ink)
                Text(
                    "Write the raw thought you don’t want to keep, then release it.",
                    fontSize = 12.sp,
                    color = theme.muted
                )
                BasicTextField(
                    value = ventText,
                    onValueChange = { ventText = it },
                    textStyle = TextStyle(color = theme.ink, fontSize = 13.sp),
                    cursorBrush = SolidColor(theme.accent),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(68.dp)
                        .alpha(alpha)
                        .clip(RoundedCornerShape(12.dp))
                        .background(theme.surface)
                        .border(1.dp, theme.border, RoundedCornerShape(12.dp))
                        .padding(10.dp)
                )
                Button(
                    onClick = { if (ventText.isNotBlank()) fading = true },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = theme.accent,
                        contentColor = theme.accentInk
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Release & fade away", fontSize = 12.5.sp)
                }
            }

            MicroToolType.ANCHOR -> {
                Text("One Small Kindness", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = theme.ink)
                Text(
                    "Save one gentle comforting thing you can give yourself today.",
                    fontSize = 12.sp,
                    color = theme.muted
                )
                BasicTextField(
                    value = note.anchor,
                    onValueChange = { onUpdateNote(note.copy(anchor = it)) },
                    textStyle = TextStyle(color = theme.ink, fontSize = 13.sp),
                    cursorBrush = SolidColor(theme.accent),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(theme.surface)
                        .border(1.dp, theme.border, RoundedCornerShape(12.dp))
                        .padding(11.dp)
                )
            }

            MicroToolType.STILLNESS -> {
                var running by remember { mutableStateOf(false) }
                var secondsLeft by remember { mutableIntStateOf(60) }

                LaunchedEffect(running) {
                    while (running && secondsLeft > 0) {
                        delay(1000)
                        secondsLeft--
                    }
                    if (secondsLeft == 0) running = false
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("60-Second Pause", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = theme.ink)
                    Text(
                        if (secondsLeft == 0) "Done ✓" else "${secondsLeft}s",
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = theme.accent
                    )
                }
                Text(
                    "Soften your gaze and protect one quiet minute.",
                    fontSize = 12.sp,
                    color = theme.muted
                )
                Button(
                    onClick = {
                        if (secondsLeft == 0) secondsLeft = 60
                        running = !running
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = theme.accent,
                        contentColor = theme.accentInk
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (running) "Pause timer" else "Begin quiet minute", fontSize = 12.5.sp)
                }
            }

            MicroToolType.SPARK -> {
                Text("Keep This Spark", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = theme.ink)
                Text(
                    "Add a one-line highlight or tiny next step directly to your note.",
                    fontSize = 12.sp,
                    color = theme.muted
                )
                Button(
                    onClick = {
                        val prefix = if (theme.id == "inspired") "\n\nNext tiny step: " else "\n\nOne thing to remember: "
                        onUpdateNote(note.copy(body = note.body.trimEnd() + prefix, updatedAt = System.currentTimeMillis()))
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = theme.accent,
                        contentColor = theme.accentInk
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("+ Add highlight line", fontSize = 12.5.sp)
                }
            }

            MicroToolType.PROMPT -> {
                Text("AI Theme Engine", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = theme.ink)
                Text(
                    "Start typing your feelings. Moodnote detects your emotion, transforms the entire background theme, and suggests what to do next.",
                    fontSize = 12.sp,
                    color = theme.muted,
                    lineHeight = 17.sp
                )
            }
        }
    }
}
