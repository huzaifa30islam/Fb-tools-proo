package com.example.fbxtoolspro

import android.os.Bundle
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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF10172A)
private val Panel = Color(0xFF1B2740)
private val Blue = Color(0xFF4F8CFF)
private val Mint = Color(0xFF42D6B2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme(colorScheme = darkColorScheme(primary = Blue, background = Navy, surface = Panel)) { FBXApp() } }
    }
}

data class ToolItem(val title: String, val subtitle: String, val icon: ImageVector)
val tools = listOf(
    ToolItem("Page & Profile Checklist", "Organize your public profile tasks", Icons.Default.Person),
    ToolItem("Post Planner", "Draft and schedule your content plan", Icons.Default.Edit),
    ToolItem("Engagement Tracker", "Record your own post performance", Icons.Default.Insights),
    ToolItem("Account Security", "Review security best practices", Icons.Default.Security),
    ToolItem("Recovery Guide", "Steps to recover your own account", Icons.Default.Restore),
    ToolItem("2FA Guide", "Set up two-factor authentication", Icons.Default.VerifiedUser)
)

@Composable fun FBXApp() {
    var tab by remember { mutableStateOf("Home") }
    var selected by remember { mutableStateOf<ToolItem?>(null) }
    var query by remember { mutableStateOf("") }
    var notice by remember { mutableStateOf("Your workspace is ready") }
    Scaffold(
        containerColor = Navy,
        bottomBar = {
            NavigationBar(containerColor = Panel, contentColor = Color.White) {
                listOf("Home" to Icons.Default.Home, "Tools" to Icons.Default.GridView, "Activity" to Icons.Default.History, "Profile" to Icons.Default.AccountCircle).forEach { (label, icon) ->
                    NavigationBarItem(selected = tab == label, onClick = { tab = label; selected = null }, icon = { Icon(icon, null) }, label = { Text(label) })
                }
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).background(Navy).padding(horizontal = 18.dp)) {
            Spacer(Modifier.height(18.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(42.dp).background(Brush.linearGradient(listOf(Blue, Mint)), RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Bolt, null, tint = Color.White)
                }
                Spacer(Modifier.width(11.dp))
                Column(Modifier.weight(1f)) {
                    Text("FB X TOOLS", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("PRO WORKSPACE", color = Mint, fontSize = 10.sp, letterSpacing = 2.sp)
                }
                Icon(Icons.Default.NotificationsNone, null, tint = Color.White)
            }
            Spacer(Modifier.height(22.dp))
            when {
                selected != null -> ToolDetail(selected!!, onBack = { selected = null })
                tab == "Home" -> {
                    Box(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Color(0xFF254D91), Color(0xFF26345C), Color(0xFF245B65))), RoundedCornerShape(24.dp)).padding(20.dp)) {
                        Column {
                            Text("WELCOME BACK", color = Color(0xFFBFD4FF), fontSize = 11.sp, letterSpacing = 2.sp)
                            Spacer(Modifier.height(8.dp))
                            Text("Your social workspace.", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(7.dp))
                            Text("Plan content, track progress and keep your account secure.", color = Color(0xFFE0E9FF), fontSize = 13.sp)
                            Spacer(Modifier.height(16.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Shield, null, tint = Mint, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(7.dp))
                                Text("Safety-first tools", color = Color.White, fontSize = 12.sp)
                            }
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    Text("QUICK TOOLS", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Spacer(Modifier.height(12.dp))
                    ToolGrid(items = tools.take(4), onSelect = { selected = it })
                    Spacer(Modifier.height(18.dp))
                    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Lightbulb, null, tint = Mint)
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text("Tip of the day", color = Color.White, fontWeight = FontWeight.SemiBold)
                                Text("Turn on two-factor authentication to better protect your account.", color = Color(0xFFB7C4DA), fontSize = 12.sp)
                            }
                        }
                    }
                }
                tab == "Tools" -> {
                    Text("ALL TOOLS", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(value = query, onValueChange = { query = it }, modifier = Modifier.fillMaxWidth(), placeholder = { Text("Search tools...") }, leadingIcon = { Icon(Icons.Default.Search, null) }, singleLine = true)
                    Spacer(Modifier.height(12.dp))
                    ToolGrid(items = tools.filter { it.title.contains(query, true) || it.subtitle.contains(query, true) }, onSelect = { selected = it })
                }
                tab == "Activity" -> {
                    Text("ACTIVITY", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(14.dp))
                    Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
                        Column(Modifier.padding(18.dp)) {
                            Icon(Icons.Default.History, null, tint = Mint, modifier = Modifier.size(30.dp))
                            Spacer(Modifier.height(8.dp))
                            Text("No activity yet", color = Color.White, fontWeight = FontWeight.Bold)
                            Text("Your completed planning and tracking actions will appear here.", color = Color(0xFFB7C4DA), fontSize = 13.sp)
                        }
                    }
                }
                else -> {
                    Text("MY PROFILE", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(14.dp))
                    Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
                        Column(Modifier.padding(18.dp)) {
                            Icon(Icons.Default.AccountCircle, null, tint = Blue, modifier = Modifier.size(48.dp))
                            Spacer(Modifier.height(10.dp))
                            Text("Guest Workspace", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text("Local demo • No account connected", color = Color(0xFFB7C4DA), fontSize = 12.sp)
                            Spacer(Modifier.height(14.dp))
                            Text("Sign-in and cloud sync can be connected in the next development stage.", color = Color(0xFFB7C4DA), fontSize = 13.sp)
                        }
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable fun ToolGrid(items: List<ToolItem>, onSelect: (ToolItem) -> Unit) {
    LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp), contentPadding = PaddingValues(bottom = 12.dp)) {
        items(items) { item ->
            Card(modifier = Modifier.fillMaxWidth().height(142.dp).clickable { onSelect(item) }, colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.SpaceBetween) {
                    Box(Modifier.size(38.dp).background(Color(0xFF293D62), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) { Icon(item.icon, null, tint = Mint) }
                    Column {
                        Text(item.title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        Text(item.subtitle, color = Color(0xFF9EADC5), fontSize = 10.sp, lineHeight = 13.sp)
                    }
                }
            }
        }
    }
}

@Composable fun ToolDetail(item: ToolItem, onBack: () -> Unit) {
    var checked by remember { mutableStateOf(false) }
    Column {
        TextButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null); Text("  Back") }
        Spacer(Modifier.height(10.dp))
        Icon(item.icon, null, tint = Mint, modifier = Modifier.size(42.dp))
        Spacer(Modifier.height(12.dp))
        Text(item.title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text(item.subtitle, color = Color(0xFFB7C4DA), fontSize = 13.sp)
        Spacer(Modifier.height(18.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(18.dp)) {
                Text("Your checklist", color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = checked, onCheckedChange = { checked = it })
                    Text(if (checked) "Marked as reviewed" else "Mark this item as reviewed", color = Color.White, fontSize = 13.sp)
                }
                Text("This starter screen is a safe planning guide. It does not log in to Facebook or perform actions on another account.", color = Color(0xFF9EADC5), fontSize = 12.sp)
            }
        }
    }
}
