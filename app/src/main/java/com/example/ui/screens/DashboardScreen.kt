package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun DashboardScreen(
    notesCount: Int,
    tasksCount: Int,
    completedTasksCount: Int,
    remindersCount: Int,
    // Translator
    translationInput: String,
    translationOutput: String,
    isTranslationLoading: Boolean,
    onTranslate: (String, String, String) -> Unit,
    // Weather
    weatherLocation: String,
    weatherSummary: String,
    isWeatherLoading: Boolean,
    onFetchWeather: (String) -> Unit,
    // Search
    searchQuery: String,
    searchResult: String,
    isSearching: Boolean,
    onPerformSearch: (String) -> Unit
) {
    val scrollState = rememberScrollState()

    // Sub sections selection state
    var activeSubSection by remember { mutableStateOf(0) } // 0: Stats, 1: Translator, 2: Weather, 3: Web Deep Search

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SectionHeader(
            title = "COGNITIVE DASHBOARD",
            subtitle = "Atmosphere, Linguistics, Queries, and Productivity Matrix"
        )

        // Glassmorphic navigation chips
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val sections = listOf(
                DashboardSectionItem("SYNAPSE STATS", Icons.Default.Assessment, 0),
                DashboardSectionItem("LINGUISTIC MATRIX", Icons.Default.Language, 1),
                DashboardSectionItem("METEORO ATMOS", Icons.Default.Cloud, 2),
                DashboardSectionItem("DEEP SEARCH", Icons.Default.Search, 3)
            )

            sections.take(2).forEach { section ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (activeSubSection == section.id) MaterialTheme.colorScheme.primary else SolidSurface)
                        .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                        .clickable { activeSubSection = section.id }
                        .padding(vertical = 12.dp, horizontal = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = section.icon,
                            contentDescription = section.label,
                            tint = if (activeSubSection == section.id) VoidBackground else NeonBlue,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = section.label,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (activeSubSection == section.id) VoidBackground else Color.White
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val sections = listOf(
                DashboardSectionItem("SYNAPSE STATS", Icons.Default.Assessment, 0),
                DashboardSectionItem("LINGUISTIC MATRIX", Icons.Default.Language, 1),
                DashboardSectionItem("METEORO ATMOS", Icons.Default.Cloud, 2),
                DashboardSectionItem("DEEP SEARCH", Icons.Default.Search, 3)
            )

            sections.drop(2).forEach { section ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (activeSubSection == section.id) MaterialTheme.colorScheme.primary else SolidSurface)
                        .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                        .clickable { activeSubSection = section.id }
                        .padding(vertical = 12.dp, horizontal = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = section.icon,
                            contentDescription = section.label,
                            tint = if (activeSubSection == section.id) VoidBackground else NeonBlue,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = section.label,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (activeSubSection == section.id) VoidBackground else Color.White
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Context Display
        when (activeSubSection) {
            0 -> {
                ProductivityStatsComponent(
                    notesCount = notesCount,
                    tasksCount = tasksCount,
                    completedCount = completedTasksCount,
                    remindersCount = remindersCount
                )
            }
            1 -> {
                LinguisticMatrixComponent(
                    inputValue = translationInput,
                    outputValue = translationOutput,
                    isLoading = isTranslationLoading,
                    onTranslate = onTranslate
                )
            }
            2 -> {
                MeteorologyAtmosComponent(
                    location = weatherLocation,
                    summary = weatherSummary,
                    isLoading = isWeatherLoading,
                    onFetch = onFetchWeather
                )
            }
            3 -> {
                QuantumDeepSearchComponent(
                    query = searchQuery,
                    result = searchResult,
                    isLoading = isSearching,
                    onSearch = onPerformSearch
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

data class DashboardSectionItem(
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val id: Int
)

// ------ Dashboard Component Views ------

@Composable
fun ProductivityStatsComponent(
    notesCount: Int,
    tasksCount: Int,
    completedCount: Int,
    remindersCount: Int
) {
    Column {
        SectionHeader(
            title = "SYSTEM COGNITIVE METRICS",
            subtitle = "Active index distribution"
        )

        // Double Columns with summary points
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlassCard(
                modifier = Modifier.weight(1f),
                borderColor = NeonBlue.copy(alpha = 0.5f)
            ) {
                Text("NOTES FILED", fontSize = 10.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = notesCount.toString(),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    color = NeonBlue
                )
            }

            GlassCard(
                modifier = Modifier.weight(1f),
                borderColor = CyberPink.copy(alpha = 0.5f)
            ) {
                Text("ALERTS ENGAGED", fontSize = 10.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = remindersCount.toString(),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    color = CyberPink
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Main Completed Matrix chart card
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = ElectricViolet
        ) {
            Text(
                text = "SYNAPSE STRATEGY TASKS",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = ElectricViolet,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Circular canvas chart progress
                val percent = if (tasksCount > 0) (completedCount.toFloat() / tasksCount.toFloat()) else 0f
                Box(
                    modifier = Modifier.size(80.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawCircle(
                            color = CardBorder,
                            style = Stroke(width = 8.dp.toPx())
                        )
                        drawArc(
                            brush = Brush.sweepGradient(listOf(NeonBlue, ElectricViolet, NeonBlue)),
                            startAngle = -90f,
                            sweepAngle = 360f * percent,
                            useCenter = false,
                            style = Stroke(width = 8.dp.toPx())
                        )
                    }
                    Text(
                        text = "${(percent * 100).toInt()}%",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.width(20.dp))

                Column {
                    Text(
                        text = "$completedCount OF $tasksCount RESOLVED",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = if (percent >= 1f) "Optimal directive throughput logged." else "Synthesizing remaining daily planner tasks.",
                        fontSize = 11.sp,
                        color = TextSecondary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Custom Bar graph drawn using canvas
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = CardBorder
        ) {
            Text(
                text = "WEEKLY CHRONO BANDWIDTH USAGE",
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                color = Color.White,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(20.dp))

            val values = listOf(0.4f, 0.7f, 0.9f, 0.6f, 0.8f, 0.5f, 0.3f)
            val days = listOf("M", "T", "W", "T", "F", "S", "S")

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            ) {
                val graphHeight = size.height
                val graphWidth = size.width
                val barCount = values.size
                val spaceBetween = 24.dp.toPx()
                val barWidth = (graphWidth - (spaceBetween * (barCount + 1))) / barCount

                for (i in 0 until barCount) {
                    val value = values[i]
                    val left = spaceBetween + i * (barWidth + spaceBetween)
                    val top = graphHeight - (graphHeight * value)
                    val right = left + barWidth
                    val bottom = graphHeight

                    // Draw custom retro cyber gradient bar
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(NeonBlue, ElectricViolet)
                        ),
                        topLeft = Offset(left, top),
                        size = Size(barWidth, graphHeight * value)
                    )
                }
            }
            
            // Days Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                days.forEach { day ->
                    Text(
                        text = day,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextSecondary,
                        modifier = Modifier.width(32.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun LinguisticMatrixComponent(
    inputValue: String,
    outputValue: String,
    isLoading: Boolean,
    onTranslate: (String, String, String) -> Unit
) {
    var sourceText by remember { mutableStateOf("") }
    var sourceLanguage by remember { mutableStateOf("English") }
    var targetLanguage by remember { mutableStateOf("Spanish") }

    Column {
        SectionHeader(
            title = "LINGUISTIC MATRIX",
            subtitle = "Translate linguistic synapses instantly"
        )

        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = CardBorder
        ) {
            // Source Language Pickers
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("SYNAPSE SOURCE", fontSize = 10.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(VoidBackground, RoundedCornerShape(8.dp))
                            .border(1.dp, CardBorder, RoundedCornerShape(8.dp))
                            .clickable { }
                            .padding(10.dp)
                    ) {
                        Text(sourceLanguage, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("SYNAPSE TARGET", fontSize = 10.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(VoidBackground, RoundedCornerShape(8.dp))
                            .border(1.dp, CardBorder, RoundedCornerShape(8.dp))
                            .clickable { }
                            .padding(10.dp)
                    ) {
                        Text(targetLanguage, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = sourceText,
                onValueChange = { sourceText = it },
                placeholder = { Text("Log phrase to translate...", color = TextSecondary) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = NeonBlue,
                    unfocusedBorderColor = CardBorder,
                    focusedContainerColor = VoidBackground,
                    unfocusedContainerColor = VoidBackground
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .testTag("translator_input_field")
            )

            Spacer(modifier = Modifier.height(12.dp))

            CyberButton(
                text = if (isLoading) "ALIGNING SYNAPSES..." else "EXECUTE TRANSLATION SEQUENCE",
                onClick = {
                    if (sourceText.isNotBlank()) {
                        onTranslate(sourceText, sourceLanguage, targetLanguage)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                glowColor = GlowBlue,
                testTag = "translator_trigger_button"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading || outputValue.isNotBlank()) {
            GlassCard(
                borderColor = NeonBlue,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "TRANSLATION TRANSMISSION",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    color = NeonBlue,
                    letterSpacing = 1.5.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                if (isLoading) {
                    LinearProgressIndicator(modifier = Modifier.fillMaxWidth(), color = NeonBlue)
                } else {
                    Text(
                        text = outputValue,
                        fontSize = 14.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 20.sp
                    )
                }
            }
        }
    }
}

@Composable
fun MeteorologyAtmosComponent(
    location: String,
    summary: String,
    isLoading: Boolean,
    onFetch: (String) -> Unit
) {
    var locationInput by remember { mutableStateOf("") }

    Column {
        SectionHeader(
            title = "METEOROLOGICAL TELEMETRY",
            subtitle = "Capture live planetary atmosphere summary"
        )

        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = CardBorder
        ) {
            Text("TARGET GEOLOCATION", fontSize = 10.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = locationInput,
                    onValueChange = { locationInput = it },
                    placeholder = { Text("e.g. San Francisco, Tokyo...", color = TextSecondary) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = NeonBlue,
                        unfocusedBorderColor = CardBorder,
                        focusedContainerColor = VoidBackground,
                        unfocusedContainerColor = VoidBackground
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("weather_city_input")
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        if (locationInput.isNotBlank()) {
                            onFetch(locationInput)
                        }
                    },
                    modifier = Modifier
                        .size(52.dp)
                        .background(SolidSurface, RoundedCornerShape(12.dp))
                        .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                        .testTag("weather_query_button")
                ) {
                    Icon(Icons.Default.CloudSync, contentDescription = "Query Atmosphere", tint = NeonBlue)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading || summary.isNotBlank()) {
            GlassCard(
                borderColor = CyberPink,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.CloudQueue,
                        contentDescription = "Simulated weather reading",
                        tint = CyberPink,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "ATMOSPHERE READING: ${location.uppercase()}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = CyberPink,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        if (isLoading) {
                            LinearProgressIndicator(modifier = Modifier.fillMaxWidth(), color = CyberPink)
                        } else {
                            Text(
                                text = summary,
                                fontSize = 13.sp,
                                color = TextPrimary,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun QuantumDeepSearchComponent(
    query: String,
    result: String,
    isLoading: Boolean,
    onSearch: (String) -> Unit
) {
    var searchInput by remember { mutableStateOf("") }

    Column {
        SectionHeader(
            title = "QUANTUM DEEP WEB SEARCH",
            subtitle = "Scan active internet dimensions"
        )

        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = CardBorder
        ) {
            Text("TARGET QUERY SYNAPSE", fontSize = 10.sp, color = TextSecondary, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = searchInput,
                    onValueChange = { searchInput = it },
                    placeholder = { Text("Search quantum cosmos details...", color = TextSecondary) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = NeonBlue,
                        unfocusedBorderColor = CardBorder,
                        focusedContainerColor = VoidBackground,
                        unfocusedContainerColor = VoidBackground
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("deep_search_input_field")
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        if (searchInput.isNotBlank()) {
                            onSearch(searchInput)
                        }
                    },
                    modifier = Modifier
                        .size(52.dp)
                        .background(SolidSurface, RoundedCornerShape(12.dp))
                        .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                        .testTag("deep_search_trigger_button")
                ) {
                    Icon(Icons.Default.ManageSearch, contentDescription = "Deep Search Scan", tint = NeonBlue)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading || result.isNotBlank()) {
            GlassCard(
                borderColor = NeonBlue,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.Top,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Troubleshoot,
                        contentDescription = "Search details",
                        tint = NeonBlue,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "SEARCH EXPANSION: ${query.uppercase()}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            color = NeonBlue,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        if (isLoading) {
                            LinearProgressIndicator(modifier = Modifier.fillMaxWidth(), color = NeonBlue)
                        } else {
                            Text(
                                text = result,
                                fontSize = 13.sp,
                                color = TextPrimary,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
