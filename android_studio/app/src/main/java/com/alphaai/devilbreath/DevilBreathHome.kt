package com.alphaai.devilbreath

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DevilRed = Color(0xFFFF2638)
private val DevilWhite = Color(0xFFF5F5F5)

/** Full-screen home matching the supplied Devil Breath voice-assistant reference. */
@Composable
fun DevilBreathHome(onNavigate: (String) -> Unit, onVoiceClick: () -> Unit) {
    val quick = listOf(
        Triple("Turn on TV", Icons.Default.Power, "TV"),
        Triple("Play Music", Icons.Default.MusicNote, "Sound"),
        Triple("Open YouTube", Icons.Default.PlayCircle, "AI Chat"),
        Triple("Show Battery", Icons.Default.BatteryFull, "Contacts"),
        Triple("Call Someone", Icons.Default.Call, "Caller"),
        Triple("More…", Icons.Default.MoreHoriz, "Devices")
    )
    Box(Modifier.fillMaxSize().background(Color.Black)) {
        LazyColumn(
            Modifier.fillMaxSize().padding(horizontal = 22.dp),
            contentPadding = PaddingValues(top = 24.dp, bottom = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                DevilAvatar(Modifier.size(218.dp))
                Spacer(Modifier.height(14.dp))
                Text("Hello! I'm Devil Breath", color = DevilWhite, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(5.dp))
                Text("How can I help you today?", color = Color(0xFFB7B7C0), fontSize = 19.sp)
                Spacer(Modifier.height(42.dp))
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    quick.chunked(3).forEach { group ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                            group.forEach { (label, _, destination) ->
                                Surface(
                                    onClick = { onNavigate(destination) },
                                    modifier = Modifier.weight(1f).height(64.dp),
                                    color = Color(0xFF14141D),
                                    shape = RoundedCornerShape(32.dp),
                                    border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF343440))
                                ) {
                                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                        Text(label, color = DevilWhite, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(Modifier.height(42.dp))
            }
            item {
                Canvas(Modifier.fillMaxWidth().height(100.dp)) {
                    val heights = listOf(3,5,8,13,22,38,19,30,52,24,42,65,31,48,88,130,74,40,23,13,8,5,7,11,16,10,7,5,4,9,15,26,42,18,9,5,3)
                    val gap = size.width / (heights.size + 1f)
                    heights.forEachIndexed { i, h ->
                        val x = gap * (i + 1)
                        val half = h.dp.toPx() / 2f
                        drawLine(DevilRed.copy(alpha = .95f), Offset(x, size.height / 2 - half), Offset(x, size.height / 2 + half), strokeWidth = 4.dp.toPx())
                    }
                }
                Spacer(Modifier.height(35.dp))
            }
            item {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Surface(onClick = { onNavigate("AI Chat") }, modifier = Modifier.size(82.dp), shape = RoundedCornerShape(50), color = Color(0xFF11111A), border = androidx.compose.foundation.BorderStroke(2.dp, Color(0xFF30303A))) {
                        Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.Keyboard, "Keyboard", tint = DevilWhite, modifier = Modifier.size(34.dp)) }
                    }
                    Surface(onClick = onVoiceClick, modifier = Modifier.size(174.dp), shape = RoundedCornerShape(100), color = Color(0xFF18070C), border = androidx.compose.foundation.BorderStroke(4.dp, DevilRed), shadowElevation = 22.dp) {
                        Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.Mic, "Tap to Speak", tint = DevilWhite, modifier = Modifier.size(78.dp)) }
                    }
                    Surface(onClick = onVoiceClick, modifier = Modifier.size(82.dp), shape = RoundedCornerShape(50), color = Color(0xFF11111A), border = androidx.compose.foundation.BorderStroke(2.dp, Color(0xFF30303A))) {
                        Box(contentAlignment = Alignment.Center) { Icon(Icons.Default.GraphicEq, "Voice mode", tint = DevilWhite, modifier = Modifier.size(36.dp)) }
                    }
                }
                Spacer(Modifier.height(22.dp))
                Text("Tap to Speak", color = DevilWhite, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun DevilAvatar(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val c = Offset(size.width / 2f, size.height / 2f)
        val r = size.minDimension * .47f
        drawCircle(Color(0xFF260811), r, c)
        drawCircle(DevilRed.copy(alpha = .18f), r * 1.08f, c, style = Stroke(width = 15f))
        drawCircle(DevilRed, r, c, style = Stroke(width = 4f))
        drawCircle(Color(0xFF080A16), r * .82f, c)
        val hood = Path().apply {
            moveTo(c.x - r * .76f, c.y + r * .58f)
            lineTo(c.x - r * .56f, c.y - r * .30f)
            quadraticTo(c.x - r * .30f, c.y - r * .92f, c.x, c.y - r * .83f)
            quadraticTo(c.x + r * .34f, c.y - r * .92f, c.x + r * .60f, c.y - r * .26f)
            lineTo(c.x + r * .78f, c.y + r * .58f)
            quadraticTo(c.x, c.y + r * 1.02f, c.x - r * .76f, c.y + r * .58f)
            close()
        }
        drawPath(hood, Color(0xFF101522))
        drawOval(Color(0xFF030407), topLeft = Offset(c.x - r * .48f, c.y - r * .30f), size = androidx.compose.ui.geometry.Size(r * .96f, r * 1.02f))
        drawOval(DevilRed.copy(alpha = .30f), topLeft = Offset(c.x - r * .34f, c.y - r * .02f), size = androidx.compose.ui.geometry.Size(r * .22f, r * .10f))
        drawOval(DevilRed.copy(alpha = .30f), topLeft = Offset(c.x + r * .12f, c.y - r * .02f), size = androidx.compose.ui.geometry.Size(r * .22f, r * .10f))
        drawOval(DevilRed, topLeft = Offset(c.x - r * .31f, c.y + r * .01f), size = androidx.compose.ui.geometry.Size(r * .16f, r * .055f))
        drawOval(DevilRed, topLeft = Offset(c.x + r * .15f, c.y + r * .01f), size = androidx.compose.ui.geometry.Size(r * .16f, r * .055f))
    }
}
