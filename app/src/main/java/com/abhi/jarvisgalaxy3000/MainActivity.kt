package com.abhi.jarvisgalaxy3000

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import kotlinx.coroutines.delay
import kotlin.math.*

private val Void = Color(0xFF03070D)
private val Panel = Color(0xFF091521)
private val Cyan = Color(0xFF00E5FF)
private val Blue = Color(0xFF247BFF)
private val Muted = Color(0xFF8AA9BA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(3,7,13)
        window.navigationBarColor = android.graphics.Color.rgb(3,7,13)
        setContent { JarvisApp() }
    }
}

@Composable
fun JarvisApp() {
    var listening by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf("HOME") }
    var message by remember { mutableStateOf("Systems online. Awaiting your command.") }
    val items = listOf(
        Triple("AI BRAIN", Icons.Filled.Psychology, "Model hub"),
        Triple("PHONE", Icons.Filled.Smartphone, "Device controls"),
        Triple("MEMORY", Icons.Filled.Memory, "Personal memory"),
        Triple("AGENTS", Icons.Filled.Hub, "AI agent workspace"),
        Triple("VISION", Icons.Filled.Visibility, "Camera & screen"),
        Triple("SECURITY", Icons.Filled.Shield, "Privacy center"),
        Triple("CLOUD", Icons.Filled.Cloud, "Online services"),
        Triple("SYSTEM", Icons.Filled.Tune, "System status")
    )
    MaterialTheme(colorScheme = darkColorScheme(
        background = Void, surface = Panel, primary = Cyan, secondary = Blue,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Box(Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color(0xFF061421), Void, Color(0xFF020409)))
        )) {
            StarField()
            Column(
                Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()
                    .padding(horizontal = 18.dp)
            ) {
                Row(Modifier.fillMaxWidth().padding(top = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("ABHI JARVIS", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                        Text("GALAXY 3000  /  PERSONAL AI", color = Cyan, fontSize = 9.sp, letterSpacing = 2.sp)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("● SYSTEM ONLINE", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Text("LOCAL UI PREVIEW", color = Muted, fontSize = 8.sp)
                    }
                }
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    StatusChip("CORE", "READY")
                    Spacer(Modifier.width(7.dp)); StatusChip("MODE", "LOCAL")
                    Spacer(Modifier.width(7.dp)); StatusChip("VOICE", if (listening) "LISTENING" else "STANDBY")
                }
                Spacer(Modifier.height(5.dp))
                Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("PERSONAL INTELLIGENCE CORE", color = Muted, fontSize = 9.sp, letterSpacing = 2.sp)
                        Spacer(Modifier.height(2.dp))
                        HologramOrb(listening)
                        Text(if (listening) "LISTENING FOR COMMAND" else "TAP TO ACTIVATE VOICE", color = Cyan, fontSize = 10.sp, letterSpacing = 1.5.sp)
                        Spacer(Modifier.height(12.dp))
                        Text(message, color = Color(0xFFB8D5E4), fontSize = 11.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(horizontal = 12.dp))
                        Spacer(Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            QuickButton("VOICE", Icons.Filled.Mic, listening) {
                                listening = !listening
                                message = if (listening) "Voice interface activated. Speech engine will be connected in the next phase." else "Voice interface paused."
                            }
                            QuickButton("COMMANDS", Icons.Filled.Terminal, false) {
                                selected = "COMMANDS"; message = "Command center selected."
                            }
                        }
                    }
                }
                Text("COMMAND DECK", color = Muted, fontSize = 9.sp, letterSpacing = 2.sp, modifier = Modifier.padding(bottom = 8.dp))
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.height(210.dp),
                    horizontalArrangement = Arrangement.spacedBy(9.dp),
                    verticalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    items(items) { item ->
                        val active = selected == item.first
                        CardTile(item.first, item.third, item.second, active) {
                            selected = item.first
                            message = "${item.first} module selected. Feature setup is pending."
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                Row(Modifier.fillMaxWidth().padding(bottom = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("SECURE • PRIVATE • USER CONTROLLED", color = Muted, fontSize = 8.sp, letterSpacing = 1.sp)
                    Text("V1.0.0", color = Cyan, fontSize = 8.sp)
                }
            }
        }
    }
}

@Composable
fun StarField() {
    val transition = rememberInfiniteTransition(label = "stars")
    val phase by transition.animateFloat(0f, 1f, infiniteRepeatable(tween(9000, easing = LinearEasing)), label = "phase")
    Canvas(Modifier.fillMaxSize()) {
        for (i in 0 until 65) {
            val x = ((i * 79) % size.width.toInt()).toFloat()
            val y = ((i * 137) % size.height.toInt()).toFloat()
            val alpha = 0.12f + 0.22f * abs(sin(phase * 2 * PI + i))
            drawCircle(Cyan.copy(alpha = alpha.toFloat()), radius = if (i % 7 == 0) 1.8f else 0.8f, center = Offset(x,y))
        }
    }
}

@Composable
fun HologramOrb(listening: Boolean) {
    val transition = rememberInfiniteTransition(label = "orb")
    val rotation by transition.animateFloat(0f, 360f, infiniteRepeatable(tween(9000, easing = LinearEasing)), label = "rotation")
    val pulse by transition.animateFloat(0.94f, 1.05f, infiniteRepeatable(tween(1500, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "pulse")
    Canvas(Modifier.size(258.dp).graphicsLayer { scaleX = pulse; scaleY = pulse }) {
        val c = Offset(size.width/2, size.height/2)
        val r = size.minDimension * 0.29f
        drawCircle(Brush.radialGradient(listOf(Cyan.copy(alpha=.28f), Blue.copy(alpha=.12f), Color.Transparent), c, r*2.2f), radius=r*2.2f, center=c)
        drawCircle(Brush.radialGradient(listOf(Color(0xFFB9FFFF), Cyan, Color(0xFF075DAD), Color(0xFF06101D)), c, r), radius=r, center=c)
        drawCircle(Cyan.copy(alpha=.8f), radius=r, center=c, style=Stroke(width=2.2f))
        drawCircle(Color.White.copy(alpha=.5f), radius=r*.77f, center=c, style=Stroke(width=1f))
        for (ring in 0..2) {
            val rr = r * (1.25f + ring*.22f)
            drawCircle(Cyan.copy(alpha=.32f-ring*.07f), radius=rr, center=c, style=Stroke(width=1.2f))
        }
        val angle = Math.toRadians(rotation.toDouble())
        for (i in 0 until 24) {
            val a = angle + i * (2*PI/24)
            val inner = r*1.38f
            val outer = inner + if (i%3==0) 13f else 5f
            drawLine(Cyan.copy(alpha=if(i%3==0) .9f else .35f),
                Offset(c.x+cos(a).toFloat()*inner,c.y+sin(a).toFloat()*inner),
                Offset(c.x+cos(a).toFloat()*outer,c.y+sin(a).toFloat()*outer),
                strokeWidth=if(i%3==0) 2f else 1f)
        }
        drawCircle(Color.White.copy(alpha=.85f), radius=3f, center=Offset(c.x-r*.28f,c.y-r*.32f))
    }
}

@Composable
fun StatusChip(label: String, value: String) {
    Row(Modifier.clip(CircleShape).background(Color(0xFF0B2230)).border(1.dp, Cyan.copy(alpha=.22f), CircleShape).padding(horizontal=9.dp, vertical=6.dp), verticalAlignment = Alignment.CenterVertically) {
        Text("$label  ", color = Muted, fontSize = 8.sp)
        Text(value, color = Cyan, fontSize = 8.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun QuickButton(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, active: Boolean, onClick: () -> Unit) {
    Row(Modifier.clip(RoundedCornerShape(14.dp)).background(if(active) Cyan.copy(alpha=.18f) else Panel).border(1.dp, Cyan.copy(alpha=.45f), RoundedCornerShape(14.dp)).clickable(onClick=onClick).padding(horizontal=17.dp, vertical=11.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = Cyan, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(7.dp))
        Text(label, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun CardTile(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, active: Boolean, onClick: () -> Unit) {
    Column(Modifier.fillMaxWidth().height(91.dp).clip(RoundedCornerShape(16.dp))
        .background(Brush.linearGradient(listOf(Color(0xFF102A3B), Color(0xFF07111C))))
        .border(1.dp, (if(active) Cyan else Cyan.copy(alpha=.22f)), RoundedCornerShape(16.dp))
        .clickable(onClick=onClick).padding(12.dp), verticalArrangement = Arrangement.SpaceBetween) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = Cyan, modifier = Modifier.size(20.dp))
            Box(Modifier.size(6.dp).clip(CircleShape).background(if(active) Cyan else Color(0xFF315061)))
        }
        Column {
            Text(title, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Text(subtitle, color = Muted, fontSize = 8.sp)
        }
    }
}
