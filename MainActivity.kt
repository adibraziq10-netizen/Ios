package com.adib.iosify

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090B10)
private val Panel = Color(0xFF171B24)
private val Accent = Color(0xFF9BBEFF)
private val Muted = Color(0xFF9AA4B5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { IOSifyApp() }
    }
}

@Composable
fun IOSifyApp() {
    val context = LocalContext.current
    var tab by remember { mutableStateOf("Home") }
    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Bg, surface = Panel, primary = Accent,
            onBackground = Color.White, onSurface = Color.White
        )
    ) {
        Scaffold(containerColor = Bg, bottomBar = {
            NavigationBar(containerColor = Panel) {
                listOf("Home", "Font", "Emoji", "Keyboard").forEach { item ->
                    NavigationBarItem(
                        selected = tab == item,
                        onClick = { tab = item },
                        icon = {
                            Icon(
                                when(item) {
                                    "Font" -> Icons.Rounded.TextFields
                                    "Emoji" -> Icons.Rounded.EmojiEmotions
                                    "Keyboard" -> Icons.Rounded.Keyboard
                                    else -> Icons.Rounded.Dashboard
                                }, contentDescription = item
                            )
                        },
                        label = { Text(item) }
                    )
                }
            }
        }) { padding ->
            when(tab) {
                "Font" -> FontScreen(Modifier.padding(padding))
                "Emoji" -> EmojiScreen(Modifier.padding(padding))
                "Keyboard" -> KeyboardScreen(context, Modifier.padding(padding))
                else -> HomeScreen(Modifier.padding(padding)) { tab = it }
            }
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier, navigate: (String) -> Unit) {
    LazyColumn(modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        item {
            Spacer(Modifier.height(28.dp))
            Text("iOSify", fontSize = 34.sp, fontWeight = FontWeight.Bold)
            Text("Your Android, with an iOS touch.", color = Muted)
            Spacer(Modifier.height(24.dp))
            Surface(shape = RoundedCornerShape(28.dp), color = Panel) {
                Column(Modifier.padding(20.dp)) {
                    Text("iOS 26 • DARK EDITION", color = Accent, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    Text("A calmer look.\nA familiar feel.", fontSize = 27.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(10.dp))
                    Text("Kustomisasi tipografi, preview emoji, dan keyboard alternatif dalam satu tempat.", color = Muted)
                }
            }
            Spacer(Modifier.height(20.dp))
        }
        item { FeatureCard("Font Studio", "Lihat preview font dan panduan penerapan HyperOS.", Icons.Rounded.TextFields) { navigate("Font") } }
        item { FeatureCard("Emoji Studio", "Jelajahi contoh emoji bergaya Apple.", Icons.Rounded.EmojiEmotions) { navigate("Emoji") } }
        item { FeatureCard("iOSify Keyboard", "Aktifkan keyboard alternatif dari pengaturan Android.", Icons.Rounded.Keyboard) { navigate("Keyboard") } }
        item {
            Spacer(Modifier.height(12.dp))
            Text("Catatan kompatibilitas", color = Accent, fontWeight = FontWeight.Bold)
            Text("Tanpa root, aplikasi tidak dapat mengganti font atau emoji sistem secara universal. Perubahan font bergantung pada dukungan Themes HyperOS.", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
fun FeatureCard(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Surface(onClick = onClick, color = Panel, shape = RoundedCornerShape(20.dp), modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = Accent, modifier = Modifier.size(28.dp))
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(subtitle, color = Muted, fontSize = 12.sp)
            }
            Icon(Icons.Rounded.ChevronRight, null, tint = Muted)
        }
    }
}

@Composable
fun FontScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Text("Font Studio", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Preview and compatibility", color = Muted)
        Spacer(Modifier.height(20.dp))
        Surface(color = Panel, shape = RoundedCornerShape(24.dp)) {
            Column(Modifier.padding(20.dp)) {
                Text("San Francisco-style preview", color = Accent, fontSize = 12.sp)
                Text("The quick brown fox", fontSize = 25.sp, fontWeight = FontWeight.Medium)
                Text("0123456789  Aa Bb Cc", fontSize = 18.sp)
                Text("Tipografi sistem tetap mengikuti font aktif Android.", color = Muted, fontSize = 12.sp)
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("Cara menerapkan di HyperOS", fontWeight = FontWeight.Bold)
        Text("1. Buka aplikasi Themes Xiaomi.\\n2. Cari font yang kompatibel dan memiliki lisensi distribusi yang sesuai.\\n3. Terapkan melalui Themes, lalu ikuti instruksi perangkat.", color = Muted)
        Spacer(Modifier.height(16.dp))
        Text("iOSify tidak memasang font sistem secara diam-diam dan tidak memodifikasi partisi sistem.", color = Accent, fontSize = 13.sp)
    }
}

@Composable
fun EmojiScreen(modifier: Modifier = Modifier) {
    val samples = listOf("😀 😁 😂 🤣 😊 😎", "🥹 🥰 😍 🤩 🥳", "❤️ 🧡 💛 💚 💙 💜", "🌸 🌙 ✨ ☁️ 🌈", "🍎 🍓 🍒 🥑 🍰")
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Text("Emoji Studio", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Emoji preview", color = Muted)
        Spacer(Modifier.height(20.dp))
        samples.forEach { sample ->
            Surface(color = Panel, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)) {
                Text(sample, Modifier.padding(18.dp), fontSize = 27.sp)
            }
        }
        Text("Tampilan emoji pada preview dapat berbeda dari emoji di aplikasi lain. Desain akhir mengikuti font emoji perangkat atau aplikasi tujuan.", color = Muted, fontSize = 12.sp)
    }
}

@Composable
fun KeyboardScreen(context: Context, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp)) {
        Text("iOSify Keyboard", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Keyboard alternatif dengan tampilan gelap.", color = Muted)
        Spacer(Modifier.height(20.dp))
        Surface(color = Panel, shape = RoundedCornerShape(24.dp)) {
            Column(Modifier.padding(18.dp)) {
                Text("Preview", color = Accent, fontWeight = FontWeight.Bold)
                Text("Q  W  E  R  T  Y  U  I  O  P", fontSize = 17.sp)
                Text("A  S  D  F  G  H  J  K  L", fontSize = 17.sp)
                Text("⇧  Z  X  C  V  B  N  M  ⌫", fontSize = 17.sp)
                Text("🌐       😀        English / Indonesia       ↵", fontSize = 15.sp)
            }
        }
        Spacer(Modifier.height(18.dp))
        Button(onClick = {
            context.startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }, modifier = Modifier.fillMaxWidth()) { Text("Buka pengaturan keyboard") }
        Spacer(Modifier.height(10.dp))
        OutlinedButton(onClick = {
            val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showInputMethodPicker()
        }, modifier = Modifier.fillMaxWidth()) { Text("Pilih iOSify Keyboard") }
        Text("Keyboard ini merupakan metode input terpisah. Ketika diaktifkan, Android akan menampilkan peringatan standar untuk keyboard pihak ketiga.", color = Muted, fontSize = 12.sp)
    }
}
