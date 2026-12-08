package com.bayram.plexo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101114)
private val SurfaceDark = Color(0xFF1B1D22)
private val Accent = Color(0xFFF28C28)
private val Muted = Color(0xFFB7BAC2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Accent,
                    background = Background,
                    surface = SurfaceDark,
                    onPrimary = Color.Black,
                    onBackground = Color.White,
                    onSurface = Color.White
                )
            ) {
                PlexoApp()
            }
        }
    }
}

@Composable
private fun PlexoApp() {
    var selectedTab by remember { mutableStateOf("الرئيسية") }
    var showSourceDialog by remember { mutableStateOf(false) }
    val tabs = listOf("الرئيسية", "البث المباشر", "الأفلام", "المسلسلات")

    Row(
        modifier = Modifier.fillMaxSize().background(Background).padding(28.dp),
        horizontalArrangement = Arrangement.spacedBy(28.dp)
    ) {
        Column(
            modifier = Modifier.width(190.dp).fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text("PLEXO", color = Accent, fontSize = 30.sp, fontWeight = FontWeight.Black)
            Text("ترفيهك في مكان واحد", color = Muted, fontSize = 13.sp)
            Spacer(Modifier.height(18.dp))
            tabs.forEach { tab ->
                val active = selectedTab == tab
                Surface(
                    onClick = { selectedTab = tab },
                    color = if (active) Accent else SurfaceDark,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        tab,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 13.dp),
                        color = if (active) Color.Black else Color.White,
                        fontWeight = if (active) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
            Spacer(Modifier.weight(1f))
            Button(onClick = { showSourceDialog = true }) {
                Text("إضافة مصدر")
            }
        }

        Column(
            modifier = Modifier.weight(1f).fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text("مرحباً بك في PLEXO", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Text(
                "واجهة تجريبية أولية — اربط مصدرك المرخّص للبدء.",
                color = Muted,
                fontSize = 16.sp
            )
            Surface(
                color = SurfaceDark,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth().height(165.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(selectedTab, color = Accent, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("اكتشف محتواك المفضل", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                    Text("سيظهر المحتوى هنا بعد ربط واجهة الخادم.", color = Muted)
                }
            }
            Text("ابدأ من هنا", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(listOf("البث المباشر", "أحدث الأفلام", "المسلسلات", "المفضلة")) { item ->
                    Surface(
                        color = SurfaceDark,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.width(170.dp).height(95.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(item, color = Color.White, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }

    if (showSourceDialog) {
        SourceDialog(onDismiss = { showSourceDialog = false })
    }
}

@Composable
private fun SourceDialog(onDismiss: () -> Unit) {
    var method by remember { mutableStateOf("بيانات المستخدم") }
    var user by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var server by remember { mutableStateOf("") }
    var activation by remember { mutableStateOf("") }
    var m3u by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("إضافة مصدر محتوى") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Text("اختر طريقة الدخول", color = Muted, fontSize = 13.sp)
                listOf("بيانات المستخدم", "كود تفعيل", "رابط M3U", "بيانات الخادم").forEach {
                    FilterChip(
                        selected = method == it,
                        onClick = { method = it },
                        label = { Text(it) }
                    )
                }
                when (method) {
                    "بيانات المستخدم" -> {
                        OutlinedTextField(user, { user = it }, label = { Text("اسم المستخدم") }, singleLine = true)
                        OutlinedTextField(password, { password = it }, label = { Text("كلمة المرور") }, singleLine = true)
                    }
                    "كود تفعيل" -> OutlinedTextField(
                        activation, { if (it.length <= 12 && it.all(Char::isDigit)) activation = it },
                        label = { Text("كود من 12 رقماً") }, singleLine = true
                    )
                    "رابط M3U" -> OutlinedTextField(m3u, { m3u = it }, label = { Text("رابط M3U") }, singleLine = true)
                    "بيانات الخادم" -> {
                        OutlinedTextField(server, { server = it }, label = { Text("رابط الخادم") }, singleLine = true)
                        OutlinedTextField(user, { user = it }, label = { Text("اسم المستخدم") }, singleLine = true)
                        OutlinedTextField(password, { password = it }, label = { Text("كلمة المرور") }, singleLine = true)
                    }
                }
                Text(
                    "هذه الشاشة تجريبية فقط؛ لم يتم ربط تسجيل الدخول أو حفظ البيانات بعد.",
                    color = Muted,
                    fontSize = 11.sp
                )
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("إغلاق") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("إلغاء") } }
    )
}
