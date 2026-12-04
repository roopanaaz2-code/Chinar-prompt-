package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ChinarSignaturePromptData
import com.example.data.SignaturePrompt
import com.example.ui.theme.ChinarGold

@Composable
fun ChinarSignatureCollectionsScreen(onClose: () -> Unit) {
    val context = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) }
    var searchText by remember { mutableStateOf("") }
    var expandedId by remember { mutableStateOf("") }

    val selectedCollection = if (selectedTab == 0) ChinarSignaturePromptData.MINIATURE_WORLDS else ChinarSignaturePromptData.CHINAR_ORIGINALS
    val filtered = remember(selectedTab, searchText) {
        ChinarSignaturePromptData.prompts.filter { prompt ->
            prompt.collection == selectedCollection &&
                (searchText.isBlank() || prompt.title.contains(searchText, ignoreCase = true) ||
                    prompt.scene.contains(searchText, ignoreCase = true))
        }
    }

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Row(
            Modifier.fillMaxWidth().background(Brush.horizontalGradient(listOf(Color(0xFF17132B), Color(0xFF24143C), Color(0xFF321A3C)))).padding(horizontal = 8.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onClose) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Column(Modifier.weight(1f)) {
                Text("CHINAR PROMPT", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = ChinarGold)
                Text("SIGNATURE COLLECTIONS • 50 ORIGINAL PROMPTS", fontSize = 9.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        Box(
            Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 9.dp)
                .clip(RoundedCornerShape(17.dp))
                .background(Brush.linearGradient(listOf(Color(0xFF21143D), Color(0xFF4A1D52), Color(0xFF49351C))))
                .padding(15.dp)
        ) {
            Column {
                Text("✦ THE CHINAR SIGNATURE EDITION", color = Color(0xFFFFD27A), fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(5.dp))
                Text("Two exclusive collections. Fifty individually written concepts. Copy a complete prompt and continue creating in ChatGPT.", color = Color.White, fontSize = 11.sp, lineHeight = 16.sp)
            }
        }

        TabRow(selectedTabIndex = selectedTab, containerColor = MaterialTheme.colorScheme.background, contentColor = ChinarGold) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0; expandedId = "" },
                text = { Text("08 • Miniature Worlds (25)", fontSize = 10.sp) }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1; expandedId = "" },
                text = { Text("12 • Chinar Originals (25)", fontSize = 10.sp) }
            )
        }

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 7.dp),
            singleLine = true,
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search prompts") },
            placeholder = { Text("Search this collection") },
            shape = RoundedCornerShape(14.dp)
        )

        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("${filtered.size} original prompts", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = ChinarGold)
            Text("Tap a card to expand", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(start = 12.dp, end = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            items(filtered, key = { it.id }) { prompt ->
                SignaturePromptCard(
                    prompt = prompt,
                    expanded = expandedId == prompt.id,
                    onToggle = { expandedId = if (expandedId == prompt.id) "" else prompt.id },
                    onCopy = { copyAndOpenChatGPT(context, prompt) }
                )
            }
        }
    }
}

@Composable
private fun SignaturePromptCard(
    prompt: SignaturePrompt,
    expanded: Boolean,
    onToggle: () -> Unit,
    onCopy: () -> Unit
) {
    Card(
        Modifier.fillMaxWidth().clickable(onClick = onToggle),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF17132B)),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF7549A8).copy(alpha = 0.6f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(Modifier.padding(13.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Box(
                    Modifier.size(44.dp).clip(RoundedCornerShape(12.dp))
                        .background(Brush.linearGradient(listOf(Color(0xFF6D35B5), Color(0xFFB32D83), Color(0xFF9B7130)))),
                    contentAlignment = Alignment.Center
                ) {
                    Text(if (prompt.collection == ChinarSignaturePromptData.MINIATURE_WORLDS) "08" else "12", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFFFD27A))
                }
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(prompt.title, fontSize = 13.sp, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    Text(if (prompt.collection == ChinarSignaturePromptData.MINIATURE_WORLDS) "MINIATURE WORLDS" else "CHINAR ORIGINALS", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = ChinarGold)
                    Spacer(Modifier.height(3.dp))
                    Text(prompt.scene, fontSize = 10.sp, lineHeight = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 3, overflow = TextOverflow.Ellipsis)
                }
            }
            Spacer(Modifier.height(9.dp))
            Button(
                onClick = onCopy,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8C2BFF), contentColor = Color.White),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(15.dp))
                Spacer(Modifier.width(6.dp))
                Text("Copy Full Prompt & Open ChatGPT", fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
            if (expanded) {
                Spacer(Modifier.height(9.dp))
                Text("FULL IMAGE-GENERATION PROMPT", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = ChinarGold)
                Spacer(Modifier.height(4.dp))
                Text(prompt.fullPrompt, fontSize = 10.sp, lineHeight = 15.sp, color = MaterialTheme.colorScheme.onSurface)
            }
        }
    }
}

private fun copyAndOpenChatGPT(context: Context, prompt: SignaturePrompt) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText(prompt.title, prompt.fullPrompt))
    Toast.makeText(context, "Chinar Prompt copied. Opening ChatGPT…", Toast.LENGTH_SHORT).show()
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://chatgpt.com/")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    } catch (_: Exception) {
        Toast.makeText(context, "Prompt copied. Open ChatGPT and paste it.", Toast.LENGTH_LONG).show()
    }
}
