package com.example.yoji

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.yoji.ui.theme.YojiTheme

private val Ink = Color(0xFF101116)
private val Muted = Color(0xFF92939D)
private val Accent = Color(0xFFB8F45C)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { YojiTheme { YojiHomeScreen() } }
    }
}

@Composable
fun YojiHomeScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }
    Scaffold(
        containerColor = Ink,
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF18191F), contentColor = Color.White) {
                listOf("Beranda", "Inspirasi", "Kotak masuk", "Saya").forEachIndexed { index, title ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Text(listOf("⌂", "✦", "▣", "●")[index], fontSize = 20.sp) },
                        label = { Text(title, fontSize = 10.sp) },
                        colors = androidx.compose.material3.NavigationBarItemDefaults.colors(
                            selectedIconColor = Accent,
                            selectedTextColor = Accent,
                            unselectedIconColor = Muted,
                            unselectedTextColor = Muted,
                            indicatorColor = Color.Transparent
                        )
                    )
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 18.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("yoji", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Black, letterSpacing = (-1).sp)
                    Surface(shape = CircleShape, color = Color(0xFF24252B), modifier = Modifier.size(42.dp).clickable { }) {
                        Box(contentAlignment = Alignment.Center) { Text("⚙", color = Color.White, fontSize = 19.sp) }
                    }
                }
            }
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ActionCard("＋", "Proyek baru", "Mulai edit video", Modifier.weight(1f), true)
                    ActionCard("✧", "AI Studio", "Buat dengan AI", Modifier.weight(1f), false)
                }
            }
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("Lanjutkan mengedit", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text("Karya terakhirmu menunggu", color = Muted, fontSize = 13.sp)
                    }
                    Text("Lihat semua  ›", color = Accent, fontSize = 12.sp, modifier = Modifier.clickable { })
                }
            }
            item { DraftCard() }
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Jelajahi fitur", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("Semua  ›", color = Accent, fontSize = 12.sp)
                }
            }
            item { FeatureCard("✦", "Hapus latar belakang", "Hilangkan background dengan sekali sentuh", Color(0xFF25223A), Color(0xFF9C84FF)) }
            item { FeatureCard("♫", "Foto jadi video", "Hidupkan foto dengan efek sinematik", Color(0xFF202C29), Accent) }
            item {
                Column {
                    Text("Inspirasi untukmu", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        InspirationTile("Cinematic", "#1C2734", Modifier.weight(1f))
                        InspirationTile("Daily vlog", "#332728", Modifier.weight(1f))
                        InspirationTile("Travel", "#25332A", Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun ActionCard(icon: String, title: String, subtitle: String, modifier: Modifier, primary: Boolean) {
    val background = if (primary) Brush.linearGradient(listOf(Color(0xFFD2FF83), Accent)) else Brush.linearGradient(listOf(Color(0xFF292A34), Color(0xFF202128)))
    val foreground = if (primary) Ink else Color.White
    Column(modifier.height(142.dp).clip(RoundedCornerShape(22.dp)).background(background).clickable { }.padding(17.dp), verticalArrangement = Arrangement.SpaceBetween) {
        Text(icon, color = foreground, fontSize = 30.sp, fontWeight = FontWeight.Light)
        Column {
            Text(title, color = foreground, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(3.dp))
            Text(subtitle, color = foreground.copy(alpha = .68f), fontSize = 12.sp)
        }
    }
}

@Composable
private fun DraftCard() {
    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(Color(0xFF1D1E24)).clickable { }.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(78.dp).clip(RoundedCornerShape(14.dp)).background(Brush.linearGradient(listOf(Color(0xFF41564A), Color(0xFF252F35)))), contentAlignment = Alignment.Center) {
            Text("▶", color = Color.White, fontSize = 23.sp)
        }
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text("Proyek tanpa judul", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(5.dp))
            Text("Terakhir diedit • Hari ini", color = Muted, fontSize = 12.sp)
        }
        Text("•••", color = Muted, fontSize = 18.sp, modifier = Modifier.padding(horizontal = 5.dp))
    }
}

@Composable
private fun FeatureCard(icon: String, title: String, description: String, tint: Color, iconTint: Color) {
    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(tint).clickable { }.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(48.dp).clip(RoundedCornerShape(15.dp)).background(iconTint.copy(alpha = .16f)), contentAlignment = Alignment.Center) {
            Text(icon, color = iconTint, fontSize = 23.sp)
        }
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            Text(description, color = Color.White.copy(alpha = .62f), fontSize = 12.sp)
        }
        Text("›", color = Color.White, fontSize = 24.sp)
    }
}

@Composable
private fun InspirationTile(title: String, color: String, modifier: Modifier) {
    val tileColor = Color(android.graphics.Color.parseColor(color))
    Box(modifier.height(100.dp).clip(RoundedCornerShape(16.dp)).background(Brush.verticalGradient(listOf(tileColor, Color(0xFF17181D)))), contentAlignment = Alignment.BottomStart) {
        Text(title, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(11.dp))
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF101116)
@Composable
private fun YojiHomePreview() { YojiTheme { YojiHomeScreen() } }

// Keep a simple Material 3 reference for previews and existing callers.
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = "Hello $name!", modifier = modifier, color = MaterialTheme.colorScheme.onBackground)
}

@Composable
fun GreetingPreview() { YojiTheme { Greeting("Android") } }
