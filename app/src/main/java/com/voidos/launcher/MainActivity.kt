package com.voidos.launcher

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Void = Color(0xFF050607)
private val Glass = Color(0xFF15191D)
private val Muted = Color(0xFF929AA3)
private val White = Color(0xFFF2F4F6)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(5, 6, 7)
        window.navigationBarColor = android.graphics.Color.rgb(5, 6, 7)
        setContent { VoidHome() }
    }
}

@Composable
fun VoidHome() {
    val context = androidx.compose.ui.platform.LocalContext.current
    var panel by remember { mutableStateOf(false) }
    val apps = remember {
        context.packageManager.getInstalledApplications(0)
            .filter { context.packageManager.getLaunchIntentForPackage(it.packageName) != null && it.packageName != context.packageName }
            .sortedBy { context.packageManager.getApplicationLabel(it).toString().lowercase() }
            .take(48)
    }
    MaterialTheme(colorScheme = darkColorScheme(background = Void, surface = Glass, primary = White, onBackground = White, onSurface = White, secondary = Muted)) {
        Box(Modifier.fillMaxSize().background(Void)) {
            Column(Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 26.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("VOID", color = White, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 5.sp)
                        Text("YOUR SPACE", color = Muted, fontSize = 9.sp, letterSpacing = 2.sp)
                    }
                    Icon(Icons.Rounded.Tune, "Control center", tint = White, modifier = Modifier.size(24.dp).clickable { panel = !panel })
                }
                Spacer(Modifier.height(42.dp))
                Text(java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(java.util.Date()), color = White, fontSize = 64.sp, fontWeight = FontWeight.Light, letterSpacing = (-3).sp)
                Text(java.text.SimpleDateFormat("EEEE, d MMMM", java.util.Locale.getDefault()).format(java.util.Date()).uppercase(), color = Muted, fontSize = 11.sp, letterSpacing = 2.sp)
                Spacer(Modifier.height(28.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    QuickTile("Settings", Icons.Rounded.Settings, Modifier.weight(1f)) { context.startActivity(Intent(Settings.ACTION_SETTINGS)) }
                    QuickTile("Wi-Fi", Icons.Rounded.Wifi, Modifier.weight(1f)) { context.startActivity(Intent(Settings.ACTION_WIFI_SETTINGS)) }
                    QuickTile("Display", Icons.Rounded.Brightness6, Modifier.weight(1f)) { context.startActivity(Intent(Settings.ACTION_DISPLAY_SETTINGS)) }
                }
                Spacer(Modifier.height(30.dp))
                Text("YOUR APPS", color = Muted, fontSize = 10.sp, letterSpacing = 3.sp)
                Spacer(Modifier.height(14.dp))
                LazyVerticalGrid(columns = GridCells.Fixed(4), verticalArrangement = Arrangement.spacedBy(18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
                    items(apps) { app ->
                        val label = context.packageManager.getApplicationLabel(app).toString()
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable {
                            context.packageManager.getLaunchIntentForPackage(app.packageName)?.let(context::startActivity)
                        }.padding(vertical = 4.dp)) {
                            Box(Modifier.size(48.dp).background(Glass, RoundedCornerShape(17.dp)), contentAlignment = Alignment.Center) {
                                Text(label.take(1).uppercase(), color = White, fontSize = 19.sp, fontWeight = FontWeight.Light)
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(label, color = White, fontSize = 10.sp, maxLines = 1)
                        }
                    }
                }
                Row(Modifier.fillMaxWidth().background(Glass, RoundedCornerShape(24.dp)).padding(12.dp), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Phone, "Phone", tint = White, modifier = Modifier.clickable { context.startActivity(Intent(Intent.ACTION_DIAL)) })
                    Icon(Icons.Rounded.Message, "Messages", tint = White, modifier = Modifier.clickable {
                        context.packageManager.getLaunchIntentForPackage("com.google.android.apps.messaging")?.let(context::startActivity)
                    })
                    Icon(Icons.Rounded.CameraAlt, "Camera", tint = White, modifier = Modifier.clickable { runCatching { context.startActivity(Intent("android.media.action.IMAGE_CAPTURE")) } })
                    Icon(Icons.Rounded.GridView, "Apps", tint = White, modifier = Modifier.clickable { panel = !panel })
                }
            }
            if (panel) {
                Column(Modifier.align(Alignment.TopCenter).fillMaxWidth().padding(12.dp).background(Color(0xF21A1E22), RoundedCornerShape(28.dp)).padding(20.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("CONTROL", color = White, letterSpacing = 3.sp, fontSize = 11.sp)
                        Icon(Icons.Rounded.Close, "Close", tint = Muted, modifier = Modifier.clickable { panel = false })
                    }
                    Spacer(Modifier.height(18.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickTile("Internet", Icons.Rounded.Wifi, Modifier.weight(1f)) { context.startActivity(Intent(Settings.ACTION_WIFI_SETTINGS)) }
                        QuickTile("Bluetooth", Icons.Rounded.Bluetooth, Modifier.weight(1f)) { context.startActivity(Intent(Settings.ACTION_BLUETOOTH_SETTINGS)) }
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickTile("Sound", Icons.Rounded.VolumeUp, Modifier.weight(1f)) { context.startActivity(Intent(Settings.ACTION_SOUND_SETTINGS)) }
                        QuickTile("Settings", Icons.Rounded.Settings, Modifier.weight(1f)) { context.startActivity(Intent(Settings.ACTION_SETTINGS)) }
                    }
                    Spacer(Modifier.height(14.dp))
                    Text("System brightness and notification controls remain managed by Android.", color = Muted, fontSize = 11.sp)
                }
            }
        }
    }
}

@Composable
fun QuickTile(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier, action: () -> Unit) {
    Column(modifier.background(Glass, RoundedCornerShape(18.dp)).clickable(onClick = action).padding(14.dp), horizontalAlignment = Alignment.Start) {
        Icon(icon, title, tint = White, modifier = Modifier.size(21.dp))
        Spacer(Modifier.height(10.dp))
        Text(title, color = White, fontSize = 11.sp)
    }
}
