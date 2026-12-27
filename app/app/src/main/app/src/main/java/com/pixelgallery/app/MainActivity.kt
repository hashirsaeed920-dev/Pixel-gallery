
package com.pixelgallery.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101014)
private val CardColor = Color(0xFF1D1D25)
private val Purple = Color(0xFF9B72FF)
private val White = Color(0xFFF8F7FC)
private val Grey = Color(0xFF9999A8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PixelGalleryApp()
        }
    }
}

@Composable
fun PixelGalleryApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Purple,
            background = Background,
            surface = CardColor
        )
    ) {
        Scaffold(
            containerColor = Background,
            topBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("◉", color = Purple, fontSize = 30.sp)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text(
                            "PIXEL GALLERY",
                            color = White,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Share your moments.",
                            color = Grey,
                            fontSize = 11.sp
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    Text("⌕", color = White, fontSize = 30.sp)
                }
            },
            bottomBar = {
                NavigationBar(
                    containerColor = CardColor
                ) {
                    val tabs = listOf("⌂", "⌕", "＋", "♡", "♙")
                    val names = listOf(
                        "Home", "Explore", "Upload",
                        "Activity", "Profile"
                    )

                    tabs.forEachIndexed { index, icon ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = {
                                Text(icon, fontSize = 23.sp)
                            },
                            label = {
                                Text(names[index], fontSize = 9.sp)
                            }
                        )
                    }
                }
            }
        ) { padding ->
            when (selectedTab) {
                0 -> HomeScreen(Modifier.padding(padding))
                1 -> SimpleScreen("Explore", Modifier.padding(padding))
                2 -> SimpleScreen("Create a Post", Modifier.padding(padding))
                3 -> SimpleScreen("Activity", Modifier.padding(padding))
                4 -> SimpleScreen("Your Profile", Modifier.padding(padding))
            }
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val posts = listOf(
        "Mountain Dreams" to "Nature Photography",
        "City Lights" to "Urban Photography",
        "Beautiful Moments" to "Creative Photography"
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        item {
            Text(
                "Discover",
                color = White,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Explore moments from the community",
                color = Grey,
                fontSize = 13.sp
            )
            Spacer(Modifier.height(20.dp))
        }

        items(posts) { post ->
            var liked by remember { mutableStateOf(false) }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = CardColor
                ),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(Modifier.padding(14.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(Purple, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("PG", color = White, fontWeight = FontWeight.Bold)
                        }

                        Spacer(Modifier.width(10.dp))

                        Column {
                            Text("Pixel Creator", color = White,
                                fontWeight = FontWeight.Bold)
                            Text("@pixelcreator", color = Grey,
                                fontSize = 11.sp)
                        }
                    }

                    Spacer(Modifier.height(12.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                            .background(
                                Color(0xFF343047),
                                RoundedCornerShape(12.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("✦", color = Purple, fontSize = 65.sp)
                    }

                    Spacer(Modifier.height(12.dp))

                    Text(post.first, color = White,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold)

                    Text(post.second, color = Grey, fontSize = 12.sp)

                    Row(
                        modifier = Modifier.padding(top = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = { liked = !liked }) {
                            Text(
                                if (liked) "♥ Liked" else "♡ Like",
                                color = if (liked) Purple else White
                            )
                        }

                        TextButton(onClick = {}) {
                            Text("Comment", color = White)
                        }

                        Spacer(Modifier.weight(1f))

                        Text("Share ↗", color = Grey, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun SimpleScreen(title: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Background),
        contentAlignment = Alignment.Center
    ) {
        Text(
            title,
            color = White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
