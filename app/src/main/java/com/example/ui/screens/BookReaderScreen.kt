package com.example.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Wallpaper
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.BookRepository
import com.example.data.PreferencesManager
import com.example.data.PromptItem
import com.example.ui.components.PageTurnContainer
import com.example.ui.pages.PageDispatcher
import com.example.ui.theme.ChinarGold
import com.example.ui.theme.ChinarFlame

@Composable
fun BookReaderScreen(
    prefs: PreferencesManager,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var currentPage by remember { mutableIntStateOf(prefs.lastReadPage) }
    var fontScale by remember { mutableFloatStateOf(prefs.fontScale) }
    var reducedMotion by remember { mutableStateOf(prefs.reducedMotion) }
    var themeMode by remember { mutableStateOf(prefs.themeMode) }

    var bookmarkedPages by remember { mutableStateOf(prefs.getBookmarkedPages()) }
    var favoritePromptIds by remember { mutableStateOf(prefs.getFavoritePromptIds()) }
    var customPrompts by remember { mutableStateOf(prefs.getCustomPrompts()) }
    var pageBgRefreshKey by remember { mutableIntStateOf(0) }

    var isDistractionFree by remember { mutableStateOf(false) }
    var showTocSheet by remember { mutableStateOf(false) }
    var showSearchScreen by remember { mutableStateOf(false) }
    var showBookmarksScreen by remember { mutableStateOf(false) }
    var showSettingsDialog by remember { mutableStateOf(false) }
    var showAboutDeveloper by remember { mutableStateOf(false) }
    var showAddPromptDialog by remember { mutableStateOf(false) }
    var showPageBgSheet by remember { mutableStateOf(false) }
    var showImageCommandStudio by remember { mutableStateOf(false) }
    var showChinarMiniPromptStudio by remember { mutableStateOf(false) }
    var showSignatureCollections by remember { mutableStateOf(false) }
    var isQuickSliderActive by remember { mutableStateOf(false) }

    val totalPages = BookRepository.pages.size
    val activePageObj = BookRepository.pages.find { it.pageNumber == currentPage } ?: BookRepository.pages.first()
    val isCurrentBookmarked = bookmarkedPages.contains(currentPage)

    fun navigateTo(page: Int) {
        val target = page.coerceIn(1, totalPages)
        currentPage = target
        prefs.lastReadPage = target
    }

    // Handle system back
    BackHandler(enabled = showImageCommandStudio || showChinarMiniPromptStudio || showSignatureCollections || showSearchScreen || showBookmarksScreen || showTocSheet || showSettingsDialog || showAboutDeveloper || showAddPromptDialog || showPageBgSheet) {
        when {
            showImageCommandStudio -> showImageCommandStudio = false
            showChinarMiniPromptStudio -> showChinarMiniPromptStudio = false
            showSignatureCollections -> showSignatureCollections = false
            showAddPromptDialog -> showAddPromptDialog = false
            showPageBgSheet -> showPageBgSheet = false
            showSearchScreen -> showSearchScreen = false
            showBookmarksScreen -> showBookmarksScreen = false
            showTocSheet -> showTocSheet = false
            showAboutDeveloper -> showAboutDeveloper = false
            showSettingsDialog -> showSettingsDialog = false
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Scaffold(
            topBar = {
                AnimatedVisibility(
                    visible = !isDistractionFree && !showImageCommandStudio && !showChinarMiniPromptStudio && !showSignatureCollections,
                    enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
                    exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.verticalGradient(listOf(Color(0xFF17132B), Color(0xFF0D0E20), Color(0xFF101126))))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            // Logo and Title
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .clickable { showTocSheet = true }
                                    .padding(4.dp)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.chinar_tree_logo),
                                    contentDescription = "Chinar Logo",
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .border(1.dp, ChinarGold, CircleShape)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Column {
                                    Text(
                                        text = "Chinar Prompts",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "p. $currentPage of $totalPages",
                                        fontSize = 10.sp,
                                        color = ChinarGold
                                    )
                                }
                            }

                            // Reader Action Icons
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                // Add Prompt Button
                                IconButton(onClick = { showAddPromptDialog = true }, modifier = Modifier.size(36.dp)) {
                                    Icon(Icons.Default.Add, contentDescription = "Add Custom Prompt", tint = ChinarGold)
                                }

                                // Change Background Button
                                IconButton(onClick = { showPageBgSheet = true }, modifier = Modifier.size(36.dp)) {
                                    Icon(Icons.Default.Wallpaper, contentDescription = "Change Page Background", tint = MaterialTheme.colorScheme.onSurface)
                                }

                                // Bookmark Button
                                IconButton(
                                    onClick = {
                                        val nowBookmarked = prefs.toggleBookmark(currentPage)
                                        bookmarkedPages = prefs.getBookmarkedPages()
                                        Toast.makeText(
                                            context,
                                            if (nowBookmarked) "Page $currentPage bookmarked" else "Bookmark removed",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    },
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Icon(
                                        imageVector = if (isCurrentBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                        contentDescription = "Bookmark Page",
                                        tint = if (isCurrentBookmarked) ChinarGold else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                // Search
                                IconButton(onClick = { showSearchScreen = true }, modifier = Modifier.size(36.dp)) {
                                    Icon(Icons.Default.Search, contentDescription = "Search", tint = MaterialTheme.colorScheme.onSurface)
                                }

                                // Favorites
                                IconButton(onClick = { showBookmarksScreen = true }, modifier = Modifier.size(36.dp)) {
                                    Icon(Icons.Default.Star, contentDescription = "Saved", tint = ChinarGold)
                                }

                                // TOC
                                IconButton(onClick = { showTocSheet = true }, modifier = Modifier.size(36.dp)) {
                                    Icon(Icons.Default.MenuBook, contentDescription = "Contents", tint = MaterialTheme.colorScheme.onSurface)
                                }

                                // Settings
                                IconButton(onClick = { showSettingsDialog = true }, modifier = Modifier.size(36.dp)) {
                                    Icon(Icons.Default.Settings, contentDescription = "Settings", tint = MaterialTheme.colorScheme.onSurface)
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 2.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Brush.horizontalGradient(listOf(Color(0xFF32175D), Color(0xFF7B286D), Color(0xFF6B4A20))))
                                .clickable { showSignatureCollections = true }
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text("✦  CHINAR SIGNATURE COLLECTIONS  •  50 ORIGINAL PROMPTS  →", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFFFD27A))
                        }

                        // Thin Progress Bar
                        LinearProgressIndicator(
                            progress = { currentPage.toFloat() / totalPages.toFloat() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(2.5.dp),
                            color = ChinarGold,
                            trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f)
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Brush.horizontalGradient(listOf(Color(0xFF241644), Color(0xFF3A1B4D), Color(0xFF241C30))))
                                .clickable { showImageCommandStudio = true }
                                .padding(horizontal = 12.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text("✦  AI IMAGE COMMAND STUDIO  •  1,000 PROMPTS  →", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = ChinarGold)
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 2.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Brush.horizontalGradient(listOf(Color(0xFF21143D), Color(0xFF4A1D52), Color(0xFF49351C))))
                                .clickable { showChinarMiniPromptStudio = true }
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Image(painter = painterResource(id = R.drawable.chinar_tree_logo), contentDescription = "Chinar Prompt logo", modifier = Modifier.size(20.dp).clip(CircleShape))
                            Spacer(Modifier.width(7.dp))
                            Text("CHINAR PROMPT  •  MINI ME 55 SCENES  →", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFFFD27A))
                        }
                    }
                }
            },
            bottomBar = {
                AnimatedVisibility(
                    visible = !isDistractionFree && !showChinarMiniPromptStudio && !showSignatureCollections,
                    enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                    exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        Color.Transparent,
                                        MaterialTheme.colorScheme.background.copy(alpha = 0.95f)
                                    )
                                )
                            )
                            .padding(horizontal = 16.dp, vertical = 10.dp)
                    ) {
                        if (isQuickSliderActive) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("p. 1", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Slider(
                                    value = currentPage.toFloat(),
                                    onValueChange = { navigateTo(it.toInt()) },
                                    valueRange = 1f..totalPages.toFloat(),
                                    steps = totalPages - 2,
                                    colors = SliderDefaults.colors(
                                        thumbColor = ChinarGold,
                                        activeTrackColor = ChinarGold
                                    ),
                                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
                                )
                                Text("p. $totalPages", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }

                        // Floating Pill Bar
                        Surface(
                            shape = RoundedCornerShape(24.dp),
                            color = Color(0xFF17152D),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF8C5BEA).copy(alpha = 0.38f)),
                            shadowElevation = 8.dp,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 7.dp),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(15.dp))
                                        .background(if (currentPage == 1) Color(0xFF32175D).copy(alpha = 0.9f) else Color.Transparent)
                                        .clickable { navigateTo(1) }.padding(vertical = 7.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("⌂", fontSize = if (currentPage == 1) 21.sp else 18.sp, color = if (currentPage == 1) Color(0xFFE6B8FF) else Color(0xFF9B91B8))
                                    Text("Home", fontSize = 9.sp, fontWeight = if (currentPage == 1) FontWeight.Bold else FontWeight.Medium, color = if (currentPage == 1) Color(0xFFE6B8FF) else Color(0xFFAAA3BC))
                                }
                                Column(
                                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(15.dp))
                                        .background(if (showTocSheet || currentPage in 2..totalPages) Color(0xFF32175D).copy(alpha = 0.9f) else Color.Transparent)
                                        .clickable { showTocSheet = true }.padding(vertical = 7.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("⌕", fontSize = if (showTocSheet || currentPage in 2..totalPages) 21.sp else 18.sp, color = if (showTocSheet || currentPage in 2..totalPages) Color(0xFFE6B8FF) else Color(0xFF9B91B8))
                                    Text("Explore", fontSize = 9.sp, fontWeight = if (showTocSheet || currentPage in 2..totalPages) FontWeight.Bold else FontWeight.Medium, color = if (showTocSheet || currentPage in 2..totalPages) Color(0xFFE6B8FF) else Color(0xFFAAA3BC))
                                }
                                Column(
                                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(15.dp))
                                        .background(if (showSignatureCollections) Color(0xFF32175D).copy(alpha = 0.9f) else Color.Transparent)
                                        .clickable { showSignatureCollections = true }.padding(vertical = 7.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("🍁", fontSize = if (showSignatureCollections) 21.sp else 18.sp, color = if (showSignatureCollections) Color(0xFFE6B8FF) else Color(0xFF9B91B8))
                                    Text("Chinar", fontSize = 9.sp, fontWeight = if (showSignatureCollections) FontWeight.Bold else FontWeight.Medium, color = if (showSignatureCollections) Color(0xFFE6B8FF) else Color(0xFFAAA3BC))
                                }
                                Column(
                                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(15.dp))
                                        .background(if (showBookmarksScreen) Color(0xFF32175D).copy(alpha = 0.9f) else Color.Transparent)
                                        .clickable { showBookmarksScreen = true }.padding(vertical = 7.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("♡", fontSize = if (showBookmarksScreen) 21.sp else 18.sp, color = if (showBookmarksScreen) Color(0xFFE6B8FF) else Color(0xFF9B91B8))
                                    Text("Favorites", fontSize = 9.sp, fontWeight = if (showBookmarksScreen) FontWeight.Bold else FontWeight.Medium, color = if (showBookmarksScreen) Color(0xFFE6B8FF) else Color(0xFFAAA3BC))
                                }
                                Column(
                                    modifier = Modifier.weight(1f).clip(RoundedCornerShape(15.dp))
                                        .background(if (showSettingsDialog) Color(0xFF32175D).copy(alpha = 0.9f) else Color.Transparent)
                                        .clickable { showSettingsDialog = true }.padding(vertical = 7.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("☷", fontSize = if (showSettingsDialog) 21.sp else 18.sp, color = if (showSettingsDialog) Color(0xFFE6B8FF) else Color(0xFF9B91B8))
                                    Text("More", fontSize = 9.sp, fontWeight = if (showSettingsDialog) FontWeight.Bold else FontWeight.Medium, color = if (showSettingsDialog) Color(0xFFE6B8FF) else Color(0xFFAAA3BC))
                                }
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .clickable {
                        if (isDistractionFree) {
                            isDistractionFree = false
                        }
                    }
            ) {
                // Read custom background for current page
                val customBg = remember(currentPage, pageBgRefreshKey) {
                    prefs.getPageBackgroundImage(currentPage)
                }

                PageTurnContainer(
                    currentPage = currentPage,
                    totalPages = totalPages,
                    reducedMotion = reducedMotion,
                    onNavigateNext = { navigateTo(currentPage + 1) },
                    onNavigatePrev = { navigateTo(currentPage - 1) },
                    modifier = Modifier.fillMaxSize()
                ) { pageNumber ->
                    val pageObj = BookRepository.pages.find { it.pageNumber == pageNumber } ?: BookRepository.pages.first()
                    val pageCustomPrompts = customPrompts.filter {
                        it.pageNumber == pageNumber || (pageNumber in 4..27 && it.category == pageObj.category)
                    }
                    val pageBg = prefs.getPageBackgroundImage(pageNumber)

                    PageDispatcher(
                        page = pageObj,
                        fontScale = fontScale,
                        isBookmarked = bookmarkedPages.contains(pageNumber),
                        prefs = prefs,
                        customPromptsForPage = pageCustomPrompts,
                        customBackgroundPath = pageBg,
                        onToggleBookmark = {
                            prefs.toggleBookmark(pageNumber)
                            bookmarkedPages = prefs.getBookmarkedPages()
                        },
                        onNavigateToPage = { navigateTo(it) },
                        isPromptFavorite = { prefs.isPromptFavorite(it) },
                        onToggleFavoritePrompt = {
                            prefs.toggleFavoritePrompt(it)
                            favoritePromptIds = prefs.getFavoritePromptIds()
                        },
                        onOpenAddPrompt = { showAddPromptDialog = true },
                        onOpenBackgroundCustomizer = { showPageBgSheet = true },
                        onOpenSearch = { showSearchScreen = true },
                        onOpenFavorites = { showBookmarksScreen = true },
                        onOpenSignatureCollections = { showSignatureCollections = true },
                        onOpenMiniPromptStudio = { showChinarMiniPromptStudio = true },
                        onPromptImageUpdated = { promptId, newPath ->
                            customPrompts = prefs.getCustomPrompts()
                        },
                        onDeleteCustomPrompt = { promptId ->
                            prefs.deleteCustomPrompt(promptId)
                            customPrompts = prefs.getCustomPrompts()
                            Toast.makeText(context, "Prompt deleted", Toast.LENGTH_SHORT).show()
                        }
                    )
                }

                if (isDistractionFree) {
                    FloatingActionButton(
                        onClick = { isDistractionFree = false },
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(20.dp),
                        containerColor = ChinarGold,
                        contentColor = Color(0xFF1E1000)
                    ) {
                        Icon(Icons.Default.FullscreenExit, contentDescription = "Exit Fullscreen")
                    }
                }
            }
        }

        // Add Custom Prompt Dialog
        if (showAddPromptDialog) {
            AddPromptDialog(
                prefs = prefs,
                defaultCategory = activePageObj.category,
                defaultPage = currentPage,
                onPromptAdded = { newPrompt ->
                    customPrompts = prefs.getCustomPrompts()
                },
                onDismiss = { showAddPromptDialog = false }
            )
        }

        // Page Background Customizer Sheet
        if (showPageBgSheet) {
            PageBackgroundSheet(
                pageNumber = currentPage,
                currentBgPath = prefs.getPageBackgroundImage(currentPage),
                prefs = prefs,
                onBackgroundChanged = {
                    pageBgRefreshKey++
                },
                onDismiss = { showPageBgSheet = false }
            )
        }

        // Table of Contents Sheet
        if (showTocSheet) {
            TableOfContentsSheet(
                currentPage = currentPage,
                onSelectPage = { navigateTo(it) },
                onDismiss = { showTocSheet = false }
            )
        }

        // Search Overlay Screen
        if (showSearchScreen) {
            SearchScreen(
                onNavigateToPage = { navigateTo(it) },
                onClose = { showSearchScreen = false },
                isPromptFavorite = { prefs.isPromptFavorite(it) },
                onToggleFavoritePrompt = {
                    prefs.toggleFavoritePrompt(it)
                    favoritePromptIds = prefs.getFavoritePromptIds()
                }
            )
        }

        // Bookmarks & Favorites Screen
        if (showBookmarksScreen) {
            BookmarksFavoritesScreen(
                bookmarkedPages = bookmarkedPages,
                favoritePromptIds = favoritePromptIds,
                onToggleBookmark = {
                    prefs.toggleBookmark(it)
                    bookmarkedPages = prefs.getBookmarkedPages()
                },
                onToggleFavoritePrompt = {
                    prefs.toggleFavoritePrompt(it)
                    favoritePromptIds = prefs.getFavoritePromptIds()
                },
                onNavigateToPage = { navigateTo(it) },
                onClose = { showBookmarksScreen = false }
            )
        }

        if (showImageCommandStudio) {
            ImageCommandStudio(onClose = { showImageCommandStudio = false })
        }

        if (showChinarMiniPromptStudio) {
            ChinarMiniPromptStudio(onClose = { showChinarMiniPromptStudio = false })
        }

        if (showSignatureCollections) {
            ChinarSignatureCollectionsScreen(onClose = { showSignatureCollections = false })
        }

        if (showAboutDeveloper) {
            AboutDeveloperScreen(onClose = { showAboutDeveloper = false })
        }

        // Settings Dialog
        if (showSettingsDialog) {
            SettingsDialog(
                currentTheme = themeMode,
                onSelectTheme = {
                    themeMode = it
                    prefs.themeMode = it
                },
                fontScale = fontScale,
                onFontScaleChange = {
                    fontScale = it
                    prefs.fontScale = it
                },
                reducedMotion = reducedMotion,
                onReducedMotionChange = {
                    reducedMotion = it
                    prefs.reducedMotion = it
                },
                currentPage = currentPage,
                totalPages = totalPages,
                onDismiss = { showSettingsDialog = false },
                onOpenDeveloper = { showAboutDeveloper = true }
            )
        }
    }
}
