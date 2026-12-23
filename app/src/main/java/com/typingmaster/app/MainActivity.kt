package com.typingmaster.app

import android.os.Bundle
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Calendar
import java.util.Locale

private val Pink = Color(0xFFE94F91)
private val DeepPink = Color(0xFFB92D70)
private val SoftPink = Color(0xFFFFE8F1)
private val Ink = Color(0xFF292331)
private val Muted = Color(0xFF817783)
private val SurfaceBg = Color(0xFFFFF8FB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TypingMasterApp() }
    }
}

@Composable
fun TypingMasterApp() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("typing_master_stats", Context.MODE_PRIVATE) }
    var language by remember { mutableStateOf("English") }
    var difficulty by remember { mutableStateOf(prefs.getString("difficulty", "Beginner") ?: "Beginner") }
    var darkMode by remember { mutableStateOf(prefs.getBoolean("dark_mode", false)) }
    val ink = if (darkMode) Color(0xFFF7EAF0) else Ink
    val muted = if (darkMode) Color(0xFFB9AAB2) else Muted
    val pageBg = if (darkMode) Color(0xFF171219) else SurfaceBg
    val panel = if (darkMode) Color(0xFF261D28) else Color.White
    val softAccent = if (darkMode) Color(0xFF493044) else SoftPink
    var typed by remember { mutableStateOf("") }
    var seconds by remember { mutableIntStateOf(0) }
    var running by remember { mutableStateOf(false) }
    var duration by remember { mutableIntStateOf(60) }
    var sessionSaved by remember { mutableStateOf(false) }
    var totalSessions by remember { mutableIntStateOf(prefs.getInt("total_sessions", 0)) }
    var bestWpm by remember { mutableIntStateOf(prefs.getInt("best_wpm", 0)) }
    var todaySessions by remember { mutableIntStateOf(0) }
    var streakCount by remember { mutableIntStateOf(prefs.getInt("streak_count", 0)) }
    var weeklyCounts by remember { mutableStateOf((0..6).map { 0 }) }
    var recentHistory by remember { mutableStateOf(prefs.getString("recent_history", "") ?: "") }
    val today = remember { SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date()) }
    LaunchedEffect(Unit) {
        todaySessions = if (prefs.getString("session_day", "") == today) prefs.getInt("today_sessions", 0) else 0
        weeklyCounts = (6 downTo 0).map { offset ->
            val dayCal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -offset) }
            val key = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(dayCal.time)
            prefs.getInt("practice_$key", 0)
        }
    }
    val target = when (language) {
        "English" -> when (difficulty) {
            "Intermediate" -> "Good typing requires steady rhythm, careful attention, and regular practice. Focus on accuracy first, then gradually improve your speed."
            "Advanced" -> "Consistent practice develops efficient muscle memory, reduces hesitation, and improves precision. Challenge yourself with longer sentences and varied vocabulary."
            else -> "I practice typing every day. I take my time, press each key carefully, and try to make fewer mistakes."
        }
        else -> when (difficulty) {
            "Intermediate" -> "নিয়মিত অনুশীলন, মনোযোগ এবং সঠিক ছন্দ বজায় রাখলে টাইপিংয়ের দক্ষতা বাড়ে। প্রথমে নির্ভুলতার দিকে খেয়াল করুন, পরে গতি বাড়ান।"
            "Advanced" -> "ধারাবাহিক অনুশীলনের মাধ্যমে আঙুলের দক্ষতা, মনোযোগ এবং নির্ভুলতা উন্নত হয়। দীর্ঘ বাক্য ও নতুন শব্দ দিয়ে নিজের দক্ষতা যাচাই করুন।"
            else -> "আমি প্রতিদিন টাইপিং অনুশীলন করি। ধীরে ধীরে প্রতিটি অক্ষর লিখি এবং ভুল কমানোর চেষ্টা করি।"
        }
    }
    val correct = typed.indices.count { it < target.length && typed[it] == target[it] }
    val errors = typed.length - correct
    val accuracy = if (typed.isEmpty()) 100 else correct * 100 / typed.length
    val wpm = if (seconds == 0) 0 else ((correct / 5.0) / (seconds / 60.0)).toInt()

    fun resetSession() {
        typed = ""
        seconds = 0
        running = false
        sessionSaved = false
    }
    fun saveSession() {
        if (sessionSaved || typed.isEmpty()) return
        val newTotal = totalSessions + 1
        val newToday = if (prefs.getString("session_day", "") == today) todaySessions + 1 else 1
        val newBest = maxOf(bestWpm, wpm)
        val lastPractice = prefs.getString("last_practice_day", "") ?: ""
        val yesterdayCal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -1) }
        val yesterday = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(yesterdayCal.time)
        val newStreak = when (lastPractice) {
            today -> streakCount
            yesterday -> streakCount + 1
            else -> 1
        }
        val dayCount = prefs.getInt("practice_$today", 0) + 1
        prefs.edit().putInt("streak_count", newStreak).putString("last_practice_day", today)
            .putInt("practice_$today", dayCount)
            .putInt("total_sessions", newTotal).putInt("today_sessions", newToday)
            .putString("session_day", today).putInt("best_wpm", newBest)
            .putString("recent_history", (today + " • " + language + " • " + duration + "s • " + wpm + " WPM • " + accuracy + "%\n" + recentHistory).lineSequence().take(5).joinToString("\n")).apply()
        totalSessions = newTotal
        todaySessions = newToday
        streakCount = newStreak
        weeklyCounts = (6 downTo 0).map { offset ->
            val dayCal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -offset) }
            val key = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(dayCal.time)
            prefs.getInt("practice_$key", 0)
        }
        bestWpm = newBest
        recentHistory = prefs.getString("recent_history", "") ?: recentHistory
        sessionSaved = true
    }

    LaunchedEffect(running, seconds, duration) {
        if (running && seconds < duration) {
            delay(1000)
            seconds += 1
            if (seconds >= duration) {
                running = false
                saveSession()
            }
        }
    }

    MaterialTheme(colorScheme = if (darkMode) darkColorScheme(primary = Pink, secondary = DeepPink, background = pageBg, surface = panel, onSurface = ink) else lightColorScheme(primary = Pink, secondary = DeepPink, background = pageBg, surface = panel, onSurface = ink)) {
        Column(Modifier.fillMaxSize().background(pageBg).verticalScroll(rememberScrollState()).padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = RoundedCornerShape(16.dp), color = softAccent) {
                    Icon(Icons.Default.Keyboard, null, tint = DeepPink, modifier = Modifier.padding(12.dp).size(27.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("Typing Master", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = ink)
                    Text("Your daily typing workout", color = muted, fontSize = 12.sp)
                }
                Surface(color = Color(0xFFE8F7EF), shape = RoundedCornerShape(30.dp)) {
                    Text(if (darkMode) "● Dark" else "● Light", color = Color(0xFF248653), modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp), fontSize = 11.sp)
                }
            }
            TextButton(onClick = { darkMode = !darkMode; prefs.edit().putBoolean("dark_mode", darkMode).apply() }) { Text(if (darkMode) "Switch to Light Mode" else "Switch to Dark Mode") }
            Spacer(Modifier.height(24.dp))
            Text("LET’S IMPROVE TODAY", color = DeepPink, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
            Text("Every word makes you better.", color = ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Text("Build speed, accuracy and confidence — one session at a time.", color = muted, fontSize = 14.sp)
            Spacer(Modifier.height(18.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                MetricCard("WPM", wpm.toString(), Icons.Default.Speed, Modifier.weight(1f))
                MetricCard("Accuracy", accuracy.toString() + "%", Icons.Default.EmojiEvents, Modifier.weight(1f))
                MetricCard("Time", seconds.toString() + " s", Icons.Default.Timer, Modifier.weight(1f))
            }
            Spacer(Modifier.height(12.dp))
            Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = panel)) {
                Column {
                    Row(Modifier.fillMaxWidth().padding(15.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text("BEST SPEED", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text(bestWpm.toString() + " WPM", color = DeepPink, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("TODAY’S PRACTICE", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text(todaySessions.toString() + " / 3 sessions", color = Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    LinearProgressIndicator(progress = { (todaySessions / 3f).coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth().height(5.dp), color = Pink, trackColor = softAccent)
                }
            }
            Spacer(Modifier.height(14.dp))
            Card(colors = CardDefaults.cardColors(containerColor = panel), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.fillMaxWidth().padding(15.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("🔥", fontSize = 22.sp)
                        Spacer(Modifier.width(9.dp))
                        Column(Modifier.weight(1f)) {
                            Text("Daily streak", color = ink, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text("Practice on consecutive days to grow your streak.", color = muted, fontSize = 11.sp)
                        }
                        Text("$streakCount days", color = DeepPink, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                    }
                    Spacer(Modifier.height(14.dp))
                    Text("LAST 7 DAYS", color = muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(9.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(7.dp), verticalAlignment = Alignment.Bottom) {
                        weeklyCounts.forEachIndexed { index, count ->
                            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Bottom) {
                                Text(if (count > 0) count.toString() else "·", color = muted, fontSize = 10.sp)
                                Box(Modifier.fillMaxWidth().height((10 + count.coerceAtMost(5) * 9).dp).background(if (count > 0) Pink else softAccent, RoundedCornerShape(6.dp)))
                                Text(listOf("M","T","W","T","F","S","S")[(Calendar.getInstance().get(Calendar.DAY_OF_WEEK) + index) % 7], color = muted, fontSize = 9.sp)
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(22.dp))
            Text("Choose your language", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = ink)
            Spacer(Modifier.height(9.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                LanguageButton("English", language == "English", Modifier.weight(1f)) { language = "English"; resetSession() }
                LanguageButton("বাংলা", language == "বাংলা", Modifier.weight(1f)) { language = "বাংলা"; resetSession() }
            }
            Spacer(Modifier.height(18.dp))
            Text("Difficulty level", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = ink)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Beginner", "Intermediate", "Advanced").forEach { level ->
                    FilterChip(selected = difficulty == level, onClick = {
                        difficulty = level
                        prefs.edit().putString("difficulty", level).apply()
                        resetSession()
                    }, label = { Text(level) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = softAccent, selectedLabelColor = DeepPink))
                }
            }
            Spacer(Modifier.height(20.dp))
            Text("Test duration", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = ink)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(30, 60, 120).forEach { option ->
                    FilterChip(selected = duration == option, onClick = { duration = option; resetSession() },
                        label = { Text(option.toString() + " sec") },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = softAccent, selectedLabelColor = DeepPink))
                }
            }
            Spacer(Modifier.height(18.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Typing practice", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = ink, modifier = Modifier.weight(1f))
                Text(duration.toString() + " SECOND TEST", color = DeepPink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(10.dp))
            Card(colors = CardDefaults.cardColors(containerColor = panel), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.padding(17.dp)) {
                    Text("TYPE THIS TEXT", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Spacer(Modifier.height(12.dp))
                    Text(target, fontSize = 18.sp, lineHeight = 29.sp, color = ink, fontWeight = FontWeight.Medium)
                    Spacer(Modifier.height(16.dp))
                    HorizontalDivider(color = softAccent)
                    Spacer(Modifier.height(14.dp))
                    Text("YOUR TYPING", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Spacer(Modifier.height(8.dp))
                    BasicTextField(value = typed, onValueChange = { value ->
                        if (!sessionSaved && value.length <= target.length) {
                            typed = value
                            if (value.isNotEmpty()) running = true
                            if (value.length == target.length) {
                                running = false
                                saveSession()
                            }
                        }
                    }, modifier = Modifier.fillMaxWidth().heightIn(min = 92.dp),
                        textStyle = androidx.compose.ui.text.TextStyle(color = ink, fontSize = 17.sp, lineHeight = 27.sp),
                        decorationBox = { inner ->
                            Box {
                                if (typed.isEmpty()) Text("Start typing here…", color = muted, fontSize = 16.sp)
                                inner()
                            }
                        })
                    Spacer(Modifier.height(10.dp))
                    Text("Level: " + difficulty + " • " + errors.toString() + " errors  •  " + typed.length + "/" + target.length + " characters", color = Muted, fontSize = 11.sp)
                    Spacer(Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { resetSession() }, colors = ButtonDefaults.buttonColors(containerColor = Pink), shape = RoundedCornerShape(13.dp), modifier = Modifier.weight(1f)) { Text("Restart") }
                        OutlinedButton(onClick = {
                            if (running) running = false
                            else if (seconds < duration && !sessionSaved) running = true
                        }, shape = RoundedCornerShape(13.dp), modifier = Modifier.weight(1f)) {
                            Text(if (running) "Pause" else if (seconds > 0) "Resume" else "Start")
                        }
                    }
                    if (sessionSaved) {
                        Spacer(Modifier.height(12.dp))
                        Text("✓ Session saved on this phone", color = Color(0xFF248653), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(20.dp))
            Card(colors = CardDefaults.cardColors(containerColor = softAccent), shape = RoundedCornerShape(20.dp)) {
                Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("✦", color = DeepPink, fontSize = 25.sp)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Small practice, big progress", color = DeepPink, fontWeight = FontWeight.Bold)
                        Text("A little practice every day builds lasting skill.", color = Ink, fontSize = 12.sp)
                    }
                }
            }
            Spacer(Modifier.height(20.dp))
            Text("RECENT PRACTICE", color = DeepPink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Card(colors = CardDefaults.cardColors(containerColor = panel), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.fillMaxWidth().padding(14.dp)) {
                    if (recentHistory.isBlank()) Text("Your completed tests will appear here.", color = Muted, fontSize = 12.sp)
                    else recentHistory.lineSequence().filter { it.isNotBlank() }.take(5).forEach { entry -> Text(entry, color = ink, fontSize = 12.sp, modifier = Modifier.padding(vertical = 5.dp)) }
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(totalSessions.toString() + " total practice sessions saved", color = Muted, fontSize = 11.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            Text("TYPING MASTER  •  VERSION 1.2.0", color = muted, fontSize = 10.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun MetricCard(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(17.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Column(Modifier.padding(12.dp)) {
            Icon(icon, null, tint = Pink, modifier = Modifier.size(19.dp))
            Spacer(Modifier.height(9.dp))
            Text(value, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
            Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 10.sp)
        }
    }
}

@Composable
private fun LanguageButton(label: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = modifier.height(48.dp), shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(containerColor = if (selected) Pink else MaterialTheme.colorScheme.surface, contentColor = if (selected) Color.White else MaterialTheme.colorScheme.onSurface),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = if (selected) 3.dp else 0.dp)
    ) { Text(label, fontWeight = FontWeight.Bold) }
}
