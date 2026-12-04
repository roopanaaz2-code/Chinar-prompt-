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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ChinarMiniPrompt
import com.example.data.ChinarMiniPromptData
import com.example.ui.theme.ChinarGold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChinarMiniPromptStudio(onClose: () -> Unit) {
    val context = LocalContext.current
    var searchText by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    var expandedId by remember { mutableStateOf(-1) }
    val categories = remember { listOf("All") + ChinarMiniPromptData.prompts.map { it.category }.distinct().sorted() }
    val filtered = remember(searchText, selectedCategory) {
        ChinarMiniPromptData.prompts.filter { prompt ->
            (selectedCategory == "All" || prompt.category == selectedCategory) &&
                (searchText.isBlank() || listOf(prompt.title, prompt.category, prompt.intendedOutput, prompt.prompt)
                    .any { it.contains(searchText, ignoreCase = true) })
        }
    }

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Row(
            Modifier.fillMaxWidth().background(Brush.horizontalGradient(listOf(Color(0xFF17132B), Color(0xFF24143C), Color(0xFF321A3C)))).padding(horizontal = 8.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onClose) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
            androidx.compose.foundation.Image(
                painter = painterResource(id = R.drawable.chinar_tree_logo),
                contentDescription = "Chinar Prompt logo",
                modifier = Modifier.size(38.dp).clip(CircleShape)
            )
            Spacer(Modifier.width(9.dp))
            Column(Modifier.weight(1f)) {
                Text("CHINAR PROMPT", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = ChinarGold)
                Text("MINI ME • 55 unique scenes", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        Box(
            Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Brush.linearGradient(listOf(Color(0xFF21143D), Color(0xFF4A1D52), Color(0xFF49351C))))
                .padding(14.dp)
        ) {
            Column {
                Text("✦ YOUR MINIATURE WORLD", color = Color(0xFFFFD27A), fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(4.dp))
                Text("55 individually written scenes. Choose a moment, copy its complete prompt, and use your own photo as the identity reference.", color = Color.White, fontSize = 11.sp, lineHeight = 16.sp)
                Spacer(Modifier.height(7.dp))
                Text("Original Chinar tree identity • Face-preservation instructions included", color = Color(0xFFFFE6B3), fontSize = 9.sp)
            }
        }

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 4.dp),
            singleLine = true,
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search prompts") },
            placeholder = { Text("Search activity, outfit, place or scene") },
            shape = RoundedCornerShape(14.dp)
        )

        androidx.compose.foundation.lazy.LazyRow(
            contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            items(categories) { category ->
                FilterChip(selected = selectedCategory == category, onClick = { selectedCategory = category }, label = { Text(category, fontSize = 10.sp) })
            }
        }

        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("${filtered.size} scenes", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = ChinarGold)
            Text("Open a card to see its full prompt", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(start = 12.dp, end = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            items(filtered, key = { it.id }) { prompt ->
                MiniPromptCard(
                    prompt = prompt,
                    expanded = expandedId == prompt.id,
                    onToggle = { expandedId = if (expandedId == prompt.id) -1 else prompt.id },
                    onCopy = { copyAndOpen(context, prompt) }
                )
            }
        }
    }
}

@Composable
private fun MiniPromptCard(prompt: ChinarMiniPrompt, expanded: Boolean, onToggle: () -> Unit, onCopy: () -> Unit) {
    Card(
        Modifier.fillMaxWidth().clickable(onClick = onToggle),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF17132B)),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF41D8B1).copy(alpha = 0.55f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Box(
                    Modifier.size(48.dp).clip(RoundedCornerShape(12.dp))
                        .background(Brush.linearGradient(listOf(Color(0xFF6D35B5), Color(0xFFB32D83), Color(0xFF9B7130)))),
                    contentAlignment = Alignment.Center
                ) { Text("✦", fontSize = 25.sp, color = Color(0xFFFFD27A)) }
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(prompt.title, fontSize = 13.sp, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    Text(prompt.category.uppercase(), fontSize = 9.sp, fontWeight = FontWeight.Bold, color = ChinarGold)
                    Spacer(Modifier.height(3.dp))
                    Text(prompt.intendedOutput, fontSize = 10.sp, lineHeight = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 3, overflow = TextOverflow.Ellipsis)
                }
            }
            Spacer(Modifier.height(8.dp))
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
                Spacer(Modifier.height(8.dp))
                Text("EXACT SCENE BRIEF", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = ChinarGold)
                Text(prompt.intendedOutput, fontSize = 11.sp, lineHeight = 16.sp)
                Spacer(Modifier.height(8.dp))
                Text("FULL IMAGE-GENERATION PROMPT", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = ChinarGold)
                Spacer(Modifier.height(4.dp))
                Text(prompt.prompt, fontSize = 10.sp, lineHeight = 15.sp)
            }
        }
    }
}

private fun copyAndOpen(context: Context, prompt: ChinarMiniPrompt) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText(prompt.title, prompt.prompt))
    Toast.makeText(context, "Chinar Prompt copied. Opening ChatGPT…", Toast.LENGTH_SHORT).show()
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://chatgpt.com/")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    } catch (_: Exception) {
        Toast.makeText(context, "Prompt copied. Open ChatGPT and paste it.", Toast.LENGTH_LONG).show()
    }
}
