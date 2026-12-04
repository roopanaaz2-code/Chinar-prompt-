package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Card
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AccentPurple
import com.example.ui.theme.ChinarGold

@Composable
fun AboutDeveloperScreen(onClose: () -> Unit) {
    BackHandler(onBack = onClose)

    val pageBackground = Brush.verticalGradient(
        listOf(Color(0xFF080D1C), Color(0xFF11152B), Color(0xFF090D19))
    )
    val panel = Color(0xFF171D35)

    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF080D1C)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(pageBackground)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onClose) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = ChinarGold)
                }
                Text(
                    text = "ABOUT DEVELOPER",
                    color = ChinarGold,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 2.sp
                )
            }

            Spacer(Modifier.height(18.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFF29204D), Color(0xFF182846), Color(0xFF3B261D))
                        )
                    )
                    .border(1.dp, ChinarGold.copy(alpha = 0.45f), RoundedCornerShape(28.dp))
                    .padding(vertical = 30.dp, horizontal = 22.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(88.dp)
                            .clip(CircleShape)
                            .background(Brush.linearGradient(listOf(AccentPurple, ChinarGold)))
                            .border(2.dp, ChinarGold, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(painter = painterResource(id = com.example.R.drawable.salman_profile), contentDescription = "Salman Khan profile photo", modifier = Modifier.size(82.dp).clip(CircleShape))
                    }
                    Spacer(Modifier.height(18.dp))
                    Text(
                        "SALMAN KHAN",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.5.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(7.dp))
                    Text(
                        "APP DEVELOPER  •  DREAMER  •  BUILDER",
                        color = ChinarGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.2.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(14.dp))
                    Text(
                        "Every great creation begins with a simple idea — and the courage to keep building.",
                        color = Color(0xFFD8D8E8),
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(Modifier.height(22.dp))
            Text(
                "MY STORY",
                color = ChinarGold,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 2.sp
            )
            Spacer(Modifier.height(10.dp))
            Text(
                "My name is Salman Khan, and I come from Samar Bagh in Dir Lower, Pakistan. My journey is shaped by my roots, my curiosity, and the determination to keep learning and creating.",
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 14.sp,
                lineHeight = 23.sp
            )
            Spacer(Modifier.height(12.dp))
            Text(
                "I completed my FA education at G.H.S. Asharkor Bala in 2020. Along the way, PUBG MOBILE became one of my favourite interests — a game I still enjoy playing. My passion for technology has also led me into app development, where I turn ideas into practical experiences and keep improving with every project.",
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 14.sp,
                lineHeight = 23.sp
            )
            Spacer(Modifier.height(12.dp))
            Text(
                "For the past two years, I have also been working hard in Saudi Arabia while continuing to pursue my development goals. Balancing work, learning, gaming, and building apps is not always easy, but every step is part of the journey.",
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 14.sp,
                lineHeight = 23.sp
            )

            Spacer(Modifier.height(22.dp))
            Text(
                "THE JOURNEY SO FAR",
                color = ChinarGold,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 2.sp
            )
            Spacer(Modifier.height(12.dp))

            JourneyCard(Icons.Default.LocationOn, "ROOTS", "Samar Bagh, Dir Lower, Pakistan", panel)
            JourneyCard(Icons.Default.School, "EDUCATION", "FA passed • G.H.S. Asharkor Bala • 2020", panel)
            JourneyCard(Icons.Default.SportsEsports, "A FAVOURITE PASSION", "PUBG MOBILE player — still enjoying the game", panel)
            JourneyCard(Icons.Default.Work, "WORK EXPERIENCE", "Working hard in Saudi Arabia for the past two years", panel)
            JourneyCard(Icons.Default.Code, "CREATIVE PURSUIT", "Learning, building, and developing Android apps", panel)

            Spacer(Modifier.height(22.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = panel),
                border = androidx.compose.foundation.BorderStroke(1.dp, ChinarGold.copy(alpha = 0.5f))
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = ChinarGold, modifier = Modifier.size(26.dp))
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "A NOTE FROM THE DEVELOPER",
                        color = ChinarGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.5.sp
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Chinar Prompt is a part of my journey — built with patience, hard work, and a belief that even small ideas can grow into something meaningful. Thank you for being here and supporting this project.",
                        color = Color(0xFFE0E2F0),
                        fontSize = 13.sp,
                        lineHeight = 21.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(20.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(Brush.horizontalGradient(listOf(Color.Transparent, ChinarGold, AccentPurple, Color.Transparent)))
                    )
                    Spacer(Modifier.height(16.dp))
                    Text(
                        "Salman Khan",
                        color = Color(0xFFFFD98A),
                        fontSize = 36.sp,
                        fontFamily = FontFamily.Cursive,
                        fontStyle = FontStyle.Italic,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        "SALMAN KHAN",
                        color = Color(0xFF9FA8C5),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 3.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("Creator of this experience", color = Color(0xFFB8BBD0), fontSize = 11.sp)
                }
            }
            Spacer(Modifier.height(28.dp))
        }
    }
}

@Composable
private fun JourneyCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    heading: String,
    detail: String,
    panelColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 9.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = panelColor)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(42.dp).clip(RoundedCornerShape(13.dp))
                    .background(ChinarGold.copy(alpha = 0.13f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = ChinarGold, modifier = Modifier.size(21.dp))
            }
            Spacer(Modifier.width(13.dp))
            Column {
                Text(heading, color = ChinarGold, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
                Spacer(Modifier.height(4.dp))
                Text(detail, color = Color(0xFFE6E8F2), fontSize = 13.sp, lineHeight = 19.sp)
            }
        }
    }
}
