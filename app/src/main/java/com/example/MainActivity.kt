package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.JoyaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val viewModel: JoyaViewModel = viewModel()

                // Bottom Tab selection state
                var currentTab by remember { mutableStateOf(0) }

                // Database states
                val notes by viewModel.notes.collectAsState()
                val tasks by viewModel.tasks.collectAsState()
                val reminders by viewModel.reminders.collectAsState()

                // Chat states
                val chatMessages by viewModel.chatMessages.collectAsState()
                val isChatLoading by viewModel.isChatLoading.collectAsState()

                // Translation states
                val translationInput by viewModel.translationInput.collectAsState()
                val translationOutput by viewModel.translationOutput.collectAsState()
                val isTranslationLoading by viewModel.isTranslationLoading.collectAsState()

                // Image generation states
                val creativePrompt by viewModel.generatedImagePrompt.collectAsState()
                val refinedImageDetails by viewModel.refinedPromptDetails.collectAsState()
                val isGeneratingImage by viewModel.isGeneratingImage.collectAsState()

                // Weather states
                val weatherLoc by viewModel.weatherLocation.collectAsState()
                val weatherSum by viewModel.weatherSummary.collectAsState()
                val isWeatherLoading by viewModel.isWeatherLoading.collectAsState()

                // Deep web search states
                val queriedSearch by viewModel.searchQuery.collectAsState()
                val searchResultSummary by viewModel.searchResult.collectAsState()
                val isSearchingWeb by viewModel.isSearching.collectAsState()

                // Speech synthesis
                val isSpeaking by viewModel.isSpeaking.collectAsState()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar(
                            containerColor = Color(0xEB050508),
                            tonalElevation = 8.dp,
                            modifier = Modifier
                                .border(BorderStroke(0.5.dp, CardBorder), RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                                .testTag("joya_bottom_navigation_bar"),
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            NavigationBarItem(
                                selected = currentTab == 0,
                                onClick = { currentTab = 0 },
                                icon = { Icon(Icons.Default.Home, contentDescription = "Home tab") },
                                label = { Text("Core", fontSize = 11.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = VoidBackground,
                                    selectedTextColor = NeonBlue,
                                    indicatorColor = NeonBlue,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary
                                ),
                                modifier = Modifier.testTag("nav_item_home")
                            )

                            NavigationBarItem(
                                selected = currentTab == 1,
                                onClick = { currentTab = 1 },
                                icon = { Icon(Icons.Default.Chat, contentDescription = "AI Chat") },
                                label = { Text("Chat", fontSize = 11.sp) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = VoidBackground,
                                    selectedTextColor = NeonBlue,
                                    indicatorColor = NeonBlue,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary
                                ),
                                modifier = Modifier.testTag("nav_item_chat")
                            )

                            NavigationBarItem(
                                selected = currentTab == 2,
                                onClick = { currentTab = 2 },
                                icon = { Icon(Icons.Default.CalendarMonth, contentDescription = "Planner tab") },
                                label = { Text("Planner", fontSize = 11.sp) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = VoidBackground,
                                    selectedTextColor = NeonBlue,
                                    indicatorColor = NeonBlue,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary
                                ),
                                modifier = Modifier.testTag("nav_item_planner")
                            )

                            NavigationBarItem(
                                selected = currentTab == 3,
                                onClick = { currentTab = 3 },
                                icon = { Icon(Icons.Default.Palette, contentDescription = "AI Image Creator") },
                                label = { Text("Creator", fontSize = 11.sp) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = VoidBackground,
                                    selectedTextColor = NeonBlue,
                                    indicatorColor = NeonBlue,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary
                                ),
                                modifier = Modifier.testTag("nav_item_creator")
                            )

                            NavigationBarItem(
                                selected = currentTab == 4,
                                onClick = { currentTab = 4 },
                                icon = { Icon(Icons.Default.SpaceDashboard, contentDescription = "Power Dashboard") },
                                label = { Text("Power", fontSize = 11.sp) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = VoidBackground,
                                    selectedTextColor = NeonBlue,
                                    indicatorColor = NeonBlue,
                                    unselectedIconColor = TextSecondary,
                                    unselectedTextColor = TextSecondary
                                ),
                                modifier = Modifier.testTag("nav_item_dashboard")
                            )
                        }
                    },
                    containerColor = VoidBackground,
                    contentWindowInsets = WindowInsets.statusBars
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .drawBehind {
                                // Background glow circles
                                drawCircle(
                                    brush = Brush.radialGradient(
                                        colors = listOf(NeonBlue.copy(alpha = 0.20f), Color.Transparent),
                                        center = Offset(0f, 0f),
                                        radius = size.width * 0.8f
                                    ),
                                    radius = size.width * 0.8f,
                                    center = Offset(0f, 0f)
                                )
                                drawCircle(
                                    brush = Brush.radialGradient(
                                        colors = listOf(ElectricViolet.copy(alpha = 0.20f), Color.Transparent),
                                        center = Offset(size.width, size.height * 0.8f),
                                        radius = size.width * 0.9f
                                    ),
                                    radius = size.width * 0.9f,
                                    center = Offset(size.width, size.height * 0.8f)
                                )
                            }
                            .padding(innerPadding)
                    ) {
                        when (currentTab) {
                            0 -> HomeScreen(
                                onNavigateToTab = { currentTab = it },
                                onSpeakGreeting = {
                                    viewModel.speak("Synchronizing core neural frequencies. Greetings! I am JOYA, your decentralized quantum logic platform. My system arrays are fully operational.")
                                },
                                isSpeaking = isSpeaking
                            )
                            1 -> ChatScreen(
                                messages = chatMessages,
                                isLoading = isChatLoading,
                                isSpeaking = isSpeaking,
                                onSendMessage = { viewModel.sendChatMessage(it) },
                                onStopSpeaking = { viewModel.stopSpeaking() },
                                onSpeakText = { viewModel.speak(it) }
                            )
                            2 -> PlannerScreen(
                                notes = notes,
                                tasks = tasks,
                                reminders = reminders,
                                onAddNote = { t, c -> viewModel.addNote(t, c) },
                                onDeleteNote = { viewModel.deleteNote(it) },
                                onAddTask = { t, tm, p, d -> viewModel.addTask(t, tm, p, d) },
                                onToggleTask = { id, done -> viewModel.toggleTask(id, done) },
                                onDeleteTask = { viewModel.deleteTask(it) },
                                onAddReminder = { t, tr -> viewModel.addReminder(t, tr) },
                                onToggleReminder = { id, act -> viewModel.toggleReminder(id, act) },
                                onDeleteReminder = { viewModel.deleteReminder(it) }
                            )
                            3 -> CreativeScreen(
                                prompt = creativePrompt,
                                refinedDetails = refinedImageDetails,
                                isLoading = isGeneratingImage,
                                onGenerate = { viewModel.generateCreativeImage(it) }
                            )
                            4 -> DashboardScreen(
                                notesCount = notes.size,
                                tasksCount = tasks.size,
                                completedTasksCount = tasks.count { it.isCompleted },
                                remindersCount = reminders.count { it.isActive },
                                translationInput = translationInput,
                                translationOutput = translationOutput,
                                isTranslationLoading = isTranslationLoading,
                                onTranslate = { txt, src, trg -> viewModel.translateText(txt, src, trg) },
                                weatherLocation = weatherLoc,
                                weatherSummary = weatherSum,
                                isWeatherLoading = isWeatherLoading,
                                onFetchWeather = { viewModel.fetchWeather(it) },
                                searchQuery = queriedSearch,
                                searchResult = searchResultSummary,
                                isSearching = isSearchingWeb,
                                onPerformSearch = { viewModel.performSearch(it) }
                            )
                        }
                    }
                }
            }
        }
    }
}
