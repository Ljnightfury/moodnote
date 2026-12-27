package com.moodnote.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.moodnote.app.model.EmotionTheme
import com.moodnote.app.model.Emotions
import com.moodnote.app.model.Note
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun NoteListScreen(
    notes: List<Note>,
    activeTheme: EmotionTheme,
    hasGeminiKey: Boolean,
    onSelectNote: (Note) -> Unit,
    onNewNote: () -> Unit,
    onOpenSettings: () -> Unit
) {
    var search by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("all") }

    val usedEmotions = remember(notes) {
        listOf("all") + Emotions.all.map { it.id }.filter { id -> notes.any { it.emotionId == id } }
    }

    val filtered = remember(notes, search, filter) {
        val q = search.trim().lowercase()
        notes
            .filter { filter == "all" || it.emotionId == filter }
            .filter {
                q.isEmpty() ||
                    it.title.lowercase().contains(q) ||
                    it.body.lowercase().contains(q) ||
                    Emotions.byId(it.emotionId).label.lowercase().contains(q)
            }
            .sortedByDescending { it.updatedAt }
    }

    val topEmotion = remember(notes) {
        notes.filter { it.emotionId != "neutral" }
            .groupingBy { it.emotionId }
            .eachCount()
            .maxByOrNull { it.value }
            ?.key
            ?.let { Emotions.byId(it) }
    }

    Scaffold(
        containerColor = Color.Transparent,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNewNote,
                containerColor = activeTheme.accent,
                contentColor = activeTheme.accentInk,
                shape = RoundedCornerShape(18.dp)
            ) {
                Icon(Icons.Rounded.Add, contentDescription = "New note")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(bottom = padding.calculateBottomPadding())
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(activeTheme.accent),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = activeTheme.accentInk,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Moodnote",
                            fontFamily = FontFamily.Serif,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = activeTheme.ink
                        )
                        Text(
                            text = if (hasGeminiKey) "Gemini AI connected" else "On-device AI · Every note has a theme",
                            fontSize = 12.sp,
                            color = activeTheme.muted
                        )
                    }
                }
                IconButton(onClick = onOpenSettings) {
                    Icon(
                        Icons.Rounded.Settings,
                        contentDescription = "AI Settings",
                        tint = activeTheme.ink
                    )
                }
            }

            // Search bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(activeTheme.surfaceStrong)
                    .border(1.dp, activeTheme.border, RoundedCornerShape(14.dp))
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Rounded.Search,
                    contentDescription = null,
                    tint = activeTheme.muted,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(8.dp))
                Box(modifier = Modifier.weight(1f)) {
                    if (search.isEmpty()) {
                        Text(
                            "Search notes or emotions…",
                            color = activeTheme.muted.copy(alpha = 0.7f),
                            fontSize = 14.sp
                        )
                    }
                    BasicTextField(
                        value = search,
                        onValueChange = { search = it },
                        singleLine = true,
                        textStyle = TextStyle(color = activeTheme.ink, fontSize = 14.sp),
                        cursorBrush = SolidColor(activeTheme.accent),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                if (search.isNotEmpty()) {
                    Icon(
                        Icons.Rounded.Close,
                        contentDescription = "Clear search",
                        tint = activeTheme.muted,
                        modifier = Modifier
                            .size(18.dp)
                            .clickable { search = "" }
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Emotion Filter Chips
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(usedEmotions) { id ->
                    val selected = filter == id
                    val emo = if (id == "all") null else Emotions.byId(id)
                    Row(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(if (selected) activeTheme.accent else activeTheme.surfaceStrong)
                            .border(
                                1.dp,
                                if (selected) Color.Transparent else activeTheme.border,
                                CircleShape
                            )
                            .clickable { filter = id }
                            .padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (emo != null) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(if (selected) activeTheme.accentInk else emo.accent)
                            )
                            Spacer(Modifier.width(6.dp))
                        }
                        Text(
                            text = if (emo == null) "All (${notes.size})" else emo.label,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (selected) activeTheme.accentInk else activeTheme.ink
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // Mood insight strip
            if (topEmotion != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${notes.size} notes · Most felt: ${topEmotion.icon} ${topEmotion.label}",
                        fontSize = 12.sp,
                        color = activeTheme.muted
                    )
                }
                Spacer(Modifier.height(6.dp))
            }

            // Notes list — each card previews its own emotion theme gradient
            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                if (filtered.isEmpty()) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 56.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("No notes match yet.", color = activeTheme.muted, fontSize = 14.sp)
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Tap + to write how you feel",
                                color = activeTheme.accent,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.clickable(onClick = onNewNote)
                            )
                        }
                    }
                } else {
                    items(filtered, key = { it.id }) { note ->
                        val noteTheme = note.resolveTheme()
                        val done = note.checkedTips.count { it }
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            noteTheme.bg1.copy(alpha = 0.92f),
                                            noteTheme.bg2.copy(alpha = 0.92f)
                                        )
                                    )
                                )
                                .border(1.dp, noteTheme.border, RoundedCornerShape(18.dp))
                                .clickable { onSelectNote(note) }
                                .padding(15.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .clip(CircleShape)
                                            .background(noteTheme.accent)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        text = noteTheme.label + (note.secondaryEmotionId?.let { " + ${Emotions.byId(it).label}" } ?: ""),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = noteTheme.accent
                                    )
                                }
                                Text(
                                    text = formatRelative(note.updatedAt),
                                    fontSize = 11.5.sp,
                                    color = noteTheme.muted
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = note.title.ifBlank { "Untitled note" },
                                fontFamily = FontFamily.Serif,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = noteTheme.ink,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(Modifier.height(3.dp))
                            Text(
                                text = note.body.ifBlank { "Write down how you're feeling…" },
                                fontSize = 13.sp,
                                color = noteTheme.muted,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                lineHeight = 18.sp
                            )
                            if (done > 0 || note.aiSource == "Gemini AI") {
                                Spacer(Modifier.height(8.dp))
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    if (done > 0) {
                                        Text(
                                            text = "✓ $done action${if (done > 1) "s" else ""} done",
                                            fontSize = 11.5.sp,
                                            color = noteTheme.muted
                                        )
                                    }
                                    if (note.aiSource == "Gemini AI") {
                                        Text(
                                            text = "✨ AI themed",
                                            fontSize = 11.5.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = noteTheme.accent
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun formatRelative(ts: Long): String {
    val diff = (System.currentTimeMillis() - ts).coerceAtLeast(0L)
    val mins = diff / 60_000L
    if (mins < 1) return "Just now"
    if (mins < 60) return "${mins}m ago"
    val hrs = mins / 60
    if (hrs < 24) return "${hrs}h ago"
    val days = hrs / 24
    if (days == 1L) return "Yesterday"
    if (days < 7) return "${days}d ago"
    return SimpleDateFormat("MMM d", Locale.getDefault()).format(Date(ts))
}
