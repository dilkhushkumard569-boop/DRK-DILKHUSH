package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.border
import androidx.compose.ui.draw.shadow
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    onNavigateToTab: (Int) -> Unit,
    onSpeakGreeting: () -> Unit,
    isSpeaking: Boolean
) {
    val scrollState = rememberScrollState()

    // Breathing avatar scale animation
    val infiniteTransition = rememberInfiniteTransition(label = "AvatarBreathing")
    val avatarScale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "ScaleAnimation"
    )

    // Glowing circle wave animation
    val wave1Progress by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.8f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "Wave1"
    )
    val wave2Progress by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 2.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "Wave2"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Brand Banner or Status indicator
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = CardBorder
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(
                        text = "QUANTUM CORE",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeonBlue,
                        letterSpacing = 2.sp
                    )
                    Text(
                        text = "JOYA AI • ONLINE",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                }
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(NeonBlue, Color.Transparent)
                            ),
                            shape = CircleShape
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Central Holographic Glowing Avatar with Wave Ring Effect
        Box(
            modifier = Modifier
                .size(240.dp)
                .testTag("joya_avatar_zone"),
            contentAlignment = Alignment.Center
        ) {
            // Animated wave rings using canvas
            Canvas(modifier = Modifier.fillMaxSize()) {
                val center = center
                val radiusBase = 90.dp.toPx()

                // Wave 1
                val r1 = radiusBase * wave1Progress
                val alpha1 = (1f - (wave1Progress - 0.8f) / 1.0f).coerceIn(0f, 1f)
                drawCircle(
                    brush = Brush.linearGradient(
                        colors = listOf(NeonBlue.copy(alpha = alpha1), Color.Transparent)
                    ),
                    radius = r1,
                    center = center,
                    style = Stroke(width = 4.dp.toPx())
                )

                // Wave 2
                val r2 = radiusBase * wave2Progress
                val alpha2 = (1f - (wave2Progress - 0.8f) / 1.4f).coerceIn(0f, 1f)
                drawCircle(
                    brush = Brush.linearGradient(
                        colors = listOf(ElectricViolet.copy(alpha = alpha2), Color.Transparent)
                    ),
                    radius = r2,
                    center = center,
                    style = Stroke(width = 3.dp.toPx())
                )
            }

            // Central Pulsing Avatar Sphere
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .scale(avatarScale)
                    .shadow(16.dp, CircleShape, spotColor = NeonBlue)
                    .clip(CircleShape)
                    .background(VoidBackground)
                    .clickable { onSpeakGreeting() },
                contentAlignment = Alignment.Center
            ) {
                // Background core tint
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    if (isSpeaking) CyberPink.copy(alpha = 0.4f) else NeonBlue.copy(
                                        alpha = 0.3f
                                    ),
                                    Color.Transparent
                                )
                            )
                        )
                )

                // Image Core
                Image(
                    painter = painterResource(id = R.drawable.img_joya_avatar),
                    contentDescription = "JOYA AI Holographic Avatar Core",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                
                // Overlay border
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                        .border(
                            2.dp,
                            Brush.linearGradient(listOf(NeonBlue, ElectricViolet)),
                            CircleShape
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Core status label
        Text(
            text = if (isSpeaking) "JOYA IS TRANSMITTING..." else "TAP TO ENGAGE JOYA",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp,
            color = if (isSpeaking) CyberPink else TextSecondary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Quick Action Cards Label
        SectionHeader(
            title = "Quantum Channels",
            subtitle = "Access quantum subsystems directly"
        )

        // Horizontal Scrolling Quick Actions
        val quickActions = remember {
            listOf(
                QuickActionItem("AI Chat", Icons.Default.Chat, NeonBlue, 1),
                QuickActionItem("Planner", Icons.Default.CalendarMonth, ElectricViolet, 2),
                QuickActionItem("Creator", Icons.Default.Palette, CyberPink, 3),
                QuickActionItem("Assistant Grid", Icons.Default.Grid4x4, NeonBlue, 4)
            )
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(quickActions) { action ->
                GlassCard(
                    modifier = Modifier
                        .width(130.dp)
                        .height(130.dp),
                    borderColor = action.color.copy(alpha = 0.5f),
                    onClick = { onNavigateToTab(action.targetTab) }
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = action.icon,
                            contentDescription = action.title,
                            tint = action.color,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = action.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Personalized Quantum Recommendation (Synthesized with futuristic flavor)
        SectionHeader(
            title = "Personalized Insights",
            subtitle = "Core telemetry summaries for cycle"
        )

        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = CardBorder
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.Bolt,
                    contentDescription = "Energy Status",
                    tint = CyberPink,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "SYSTEM BIO-EFFICIENCY: 98.4%",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "All systems green. Mental bandwidth is optimized. Recommended action: log strategic goals in Smart Notes.",
                        fontSize = 12.sp,
                        color = TextSecondary,
                        lineHeight = 16.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Second Recommendation Card
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = CardBorder
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.Language,
                    contentDescription = "Language Core",
                    tint = NeonBlue,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "GLOBAL INTERACTION TIP",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "Global communication matrix is operational. Use the Translator Module to instantly bridge linguistic synapses elegantly.",
                        fontSize = 12.sp,
                        color = TextSecondary,
                        lineHeight = 16.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

data class QuickActionItem(
    val title: String,
    val icon: ImageVector,
    val color: Color,
    val targetTab: Int
)
