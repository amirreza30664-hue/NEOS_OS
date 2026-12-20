package com.neos.os

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF080B16)
private val Glass = Color(0xCC202943)
private val Cyan = Color(0xFF68D9FF)
private val Violet = Color(0xFF9B83FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(8, 11, 22)
        window.navigationBarColor = android.graphics.Color.rgb(8, 11, 22)
        setContent { NeosHome() }
    }
}

@Composable
fun NeosHome() {
    var panel by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf("Home") }
    var wifi by remember { mutableStateOf(true) }
    var bluetooth by remember { mutableStateOf(false) }
    Box(Modifier.fillMaxSize().background(Brush.linearGradient(listOf(Night, Color(0xFF151B36), Color(0xFF080B16))))) {
        Column(Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 28.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("NEOS", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold, letterSpacing = 4.sp)
                Text("20:26  •  ●  86%", color = Color(0xFFB8C6E8), fontSize = 12.sp, modifier = Modifier.clickable { panel = !panel })
            }
            Spacer(Modifier.height(52.dp))
            Text("20:26", color = Color.White, fontSize = 62.sp, fontWeight = FontWeight.Light)
            Text("Sunday, December 20", color = Color(0xFF9EACCE), fontSize = 14.sp)
            Spacer(Modifier.height(34.dp))
            GlassCard(Modifier.fillMaxWidth()) {
                Text("Welcome to NEOS", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(7.dp))
                Text("A new space. A clearer experience.", color = Color(0xFFB9C6E5), fontSize = 13.sp)
            }
            Spacer(Modifier.height(18.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AppTile("Files", Icons.Rounded.Folder, Modifier.weight(1f)) { selected = "Files" }
                AppTile("Gallery", Icons.Rounded.Photo, Modifier.weight(1f)) { selected = "Gallery" }
                AppTile("Settings", Icons.Rounded.Settings, Modifier.weight(1f)) { selected = "Settings" }
            }
            Spacer(Modifier.weight(1f))
            GlassCard(Modifier.fillMaxWidth()) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    DockItem("Phone", Icons.Rounded.Call) { selected = "Phone" }
                    DockItem("Browser", Icons.Rounded.Language) { selected = "Browser" }
                    DockItem("Music", Icons.Rounded.MusicNote) { selected = "Music" }
                    DockItem("Apps", Icons.Rounded.GridView) { selected = "Apps" }
                }
            }
            Spacer(Modifier.height(12.dp))
            Text("NEOS OS  •  CONCEPT BUILD 0.1", color = Color(0xFF667493), fontSize = 9.sp, letterSpacing = 2.sp)
        }
        if (panel) {
            Column(Modifier.align(Alignment.TopCenter).fillMaxWidth().padding(12.dp).background(Glass, RoundedCornerShape(28.dp)).padding(20.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Control Center", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("✕", color = Color.White, modifier = Modifier.clickable { panel = false })
                }
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ControlTile("Wi-Fi", wifi, Modifier.weight(1f)) { wifi = !wifi }
                    ControlTile("Bluetooth", bluetooth, Modifier.weight(1f)) { bluetooth = !bluetooth }
                }
                Spacer(Modifier.height(12.dp))
                ControlTile("Focus mode", false, Modifier.fillMaxWidth()) { }
                Spacer(Modifier.height(12.dp))
                Text("Brightness", color = Color.White)
                var brightness by remember { mutableFloatStateOf(.7f) }
                Slider(value = brightness, onValueChange = { brightness = it }, colors = SliderDefaults.colors(thumbColor = Cyan, activeTrackColor = Cyan))
            }
        }
        if (selected != "Home") {
            Box(Modifier.fillMaxSize().background(Color(0xEE080B16)).clickable { selected = "Home" }, contentAlignment = Alignment.Center) {
                GlassCard(Modifier.padding(28.dp)) {
                    Text(selected, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("This NEOS module is coming soon.", color = Color(0xFFB9C6E5))
                    Spacer(Modifier.height(14.dp))
                    Text("Tap anywhere to return", color = Cyan, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun GlassCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(modifier.background(Brush.linearGradient(listOf(Color(0xCC303D60), Color(0x99202A45))), RoundedCornerShape(25.dp)).padding(18.dp), content = content)
}

@Composable
fun AppTile(name: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Column(modifier.background(Glass, RoundedCornerShape(22.dp)).clickable(onClick = onClick).padding(vertical = 18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, null, tint = Cyan, modifier = Modifier.size(28.dp))
        Spacer(Modifier.height(8.dp))
        Text(name, color = Color.White, fontSize = 12.sp)
    }
}

@Composable
fun DockItem(name: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable(onClick = onClick)) {
        Icon(icon, null, tint = Color.White, modifier = Modifier.size(25.dp))
        Text(name, color = Color(0xFFCAD5EF), fontSize = 9.sp)
    }
}

@Composable
fun ControlTile(name: String, active: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Row(modifier.background(if (active) Color(0xFF28577B) else Glass, RoundedCornerShape(17.dp)).clickable(onClick = onClick).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(name, color = Color.White, fontSize = 14.sp)
        Spacer(Modifier.weight(1f))
        if (active) Icon(Icons.Rounded.CheckCircle, null, tint = Cyan)
    }
}
