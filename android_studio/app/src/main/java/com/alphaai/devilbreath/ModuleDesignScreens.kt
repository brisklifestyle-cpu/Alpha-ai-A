package com.alphaai.devilbreath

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DesignBg = Color(0xFF080808)
private val DesignPanel = Color(0xFF171717)
private val DesignRed = Color(0xFFE32636)
private val DesignText = Color(0xFFF5F5F5)
private val DesignMuted = Color(0xFF9A9A9A)

private data class DesignCard(val title: String, val detail: String, val icon: ImageVector)

@Composable
fun DesignModuleScreen(page: String, onNavigate: (String) -> Unit = {}) {
    val heading: String
    val subtitle: String
    val cards: List<DesignCard>
    when (page) {
        "Phone" -> {
            heading = "PHONE MANAGER"; subtitle = "Calls • Contacts • Caller protection"
            cards = listOf(
                DesignCard("Call Dashboard", "Recent, incoming and outgoing call overview", Icons.Default.Call),
                DesignCard("Contacts", "Contact list and organized contact details", Icons.Default.Contacts),
                DesignCard("Caller ID & Spam", "Unknown caller review and spam warning layout", Icons.Default.Security),
                DesignCard("Unknown Numbers", "A separate space for numbers not in contacts", Icons.Default.PersonSearch),
                DesignCard("Call History", "History view with manual deletion controls", Icons.Default.History)
            )
        }
        "WhatsApp" -> {
            heading = "WHATSAPP MANAGER"; subtitle = "Number-wise conversations • Backup overview"
            cards = listOf(
                DesignCard("All Conversations", "Conversation list and unread status layout", Icons.Default.Chat),
                DesignCard("Number Folders", "One separate folder for each phone number", Icons.Default.Folder),
                DesignCard("Media & Documents", "Photos, videos, voice notes and shared files", Icons.Default.AttachFile),
                DesignCard("Backup Overview", "On-device and separate cloud backup status", Icons.Default.CloudSync)
            )
        }
        "Backup" -> {
            heading = "BACKUP CENTER"; subtitle = "Daily schedule • Cloud destination • Encryption"
            cards = listOf(
                DesignCard("Backup Status", "Last backup, next schedule and storage summary", Icons.Default.Backup),
                DesignCard("Daily Schedule", "Daily backup schedule overview", Icons.Default.CalendarMonth),
                DesignCard("Cloud Destination", "Google Drive or another configured cloud target", Icons.Default.Cloud),
                DesignCard("Encryption", "Encrypted backup status and security information", Icons.Default.Lock),
                DesignCard("Restore Center", "Restore and recovery screen layout", Icons.Default.Restore)
            )
        }
        "SmartHome" -> {
            heading = "SMART HOME CENTER"; subtitle = "Alif Bedroom TV • Home devices"
            cards = listOf(
                DesignCard("Hisense VIDAA TV", "Alif Bedroom TV • 43A6Q", Icons.Default.Tv),
                DesignCard("TV Remote", "Remote control layout and connection status", Icons.Default.Gamepad),
                DesignCard("Now Playing", "What is playing on the TV", Icons.Default.PlayCircle),
                DesignCard("Sound Output", "TV audio and connected speaker overview", Icons.Default.Speaker),
                DesignCard("Device Status", "Wi-Fi and device connection overview", Icons.Default.Wifi)
            )
        }
        "SoundStudio" -> {
            heading = "SOUND STUDIO"; subtitle = "Audio profiles • Equalizer • Output device"
            cards = listOf(
                DesignCard("MEGABOOM 3", "Bluetooth speaker overview and status", Icons.Default.Speaker),
                DesignCard("Equalizer", "Bass, mid, treble and clarity profile layout", Icons.Default.Equalizer),
                DesignCard("Sound Profiles", "Music, movie, voice and custom profiles", Icons.Default.GraphicEq),
                DesignCard("Volume Control", "Current audio output and volume overview", Icons.Default.VolumeUp)
            )
        }
        "Clone" -> {
            heading = "PHONE CLONE"; subtitle = "Transfer • Select • Review"
            cards = listOf(
                DesignCard("Device Overview", "Source and destination device summary", Icons.Default.PhoneAndroid),
                DesignCard("Select Content", "Contacts, photos, videos and documents", Icons.Default.Checklist),
                DesignCard("Transfer History", "Previous transfer summary and status", Icons.Default.SwapHoriz),
                DesignCard("Security", "Permission and encrypted transfer overview", Icons.Default.Shield)
            )
        }
        "Social" -> {
            heading = "SOCIAL MEDIA MANAGER"; subtitle = "Your social apps in one organized space"
            cards = listOf(
                DesignCard("Social Accounts", "Connected app overview", Icons.Default.AccountCircle),
                DesignCard("Messages", "Message workspace layout", Icons.Default.Forum),
                DesignCard("Content Planner", "Drafts and scheduled content overview", Icons.Default.EditCalendar),
                DesignCard("Activity", "Recent social activity overview", Icons.Default.Analytics)
            )
        }
        else -> {
            heading = "SETTINGS"; subtitle = "Alpha AI • Personalization • Security"
            cards = listOf(
                DesignCard("AI & Language", "Bengali and English preferences", Icons.Default.Language),
                DesignCard("Voice Assistant", "Voice, speech and response preferences", Icons.Default.Mic),
                DesignCard("Permissions", "Review access before device actions", Icons.Default.AdminPanelSettings),
                DesignCard("Privacy & Security", "API key, encryption and privacy overview", Icons.Default.Security),
                DesignCard("About Alpha AI", "Version and application information", Icons.Default.Info)
            )
        }
    }

    Column(Modifier.fillMaxSize().background(DesignBg).padding(horizontal = 16.dp)) {
        Spacer(Modifier.height(18.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(heading, color = DesignRed, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.5.sp)
                Text(subtitle, color = DesignMuted, fontSize = 11.sp)
            }
            Surface(color = Color(0xFF321016), shape = RoundedCornerShape(50)) {
                Icon(Icons.Default.Bolt, null, tint = DesignRed, modifier = Modifier.padding(10.dp).size(22.dp))
            }
        }
        Spacer(Modifier.height(18.dp))
        Surface(color = Color(0xFF1A0D10), shape = RoundedCornerShape(20.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF70202B))) {
            Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AutoAwesome, null, tint = DesignRed, modifier = Modifier.size(30.dp))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("DEVIL BREATH", color = DesignText, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Text("Module design preview", color = DesignMuted, fontSize = 11.sp)
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Text("MODULES", color = DesignMuted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Spacer(Modifier.height(8.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 24.dp)) {
            items(cards.size) { index ->
                val card = cards[index]
                Surface(color = DesignPanel, shape = RoundedCornerShape(17.dp), border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF3A171D))) {
                    Row(Modifier.fillMaxWidth().padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Color(0xFF351116), shape = RoundedCornerShape(13.dp)) {
                            Icon(card.icon, null, tint = DesignRed, modifier = Modifier.padding(12.dp).size(25.dp))
                        }
                        Spacer(Modifier.width(13.dp))
                        Column(Modifier.weight(1f)) {
                            Text(card.title, color = DesignText, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                            Spacer(Modifier.height(3.dp))
                            Text(card.detail, color = DesignMuted, fontSize = 11.sp, lineHeight = 15.sp)
                        }
                        Icon(Icons.Default.ChevronRight, null, tint = DesignRed)
                    }
                }
            }
        }
    }
}
