package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import kotlin.math.sin

@Composable
fun CreativeScreen(
    prompt: String,
    refinedDetails: String,
    isLoading: Boolean,
    onGenerate: (String) -> Unit
) {
    var promptState by remember { mutableStateOf("") }
    val keyboardController = LocalSoftwareKeyboardController.current
    val scrollState = rememberScrollState()

    // Interactive canvas rendering parameters
    val infiniteTransition = rememberInfiniteTransition(label = "ImageGenRender")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "RotAnim"
    )

    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "PulseScale"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SectionHeader(
            title = "AI IMAGE GENERATOR",
            subtitle = "Translate linguistic synapses into visual art structures"
        )

        // Description/Input
        GlassCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = CardBorder
        ) {
            Text(
                text = "SYNAPSE PROMPT",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = CyberPink,
                letterSpacing = 1.5.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = promptState,
                onValueChange = { promptState = it },
                placeholder = { Text("e.g. Glowing neon cyberpunk city with flying cars...", color = TextSecondary) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = CyberPink,
                    unfocusedBorderColor = CardBorder,
                    focusedContainerColor = VoidBackground,
                    unfocusedContainerColor = VoidBackground
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("creative_prompt_field"),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = {
                    if (promptState.isNotBlank()) {
                        onGenerate(promptState)
                        keyboardController?.hide()
                    }
                })
            )
            Spacer(modifier = Modifier.height(16.dp))
            CyberButton(
                text = if (isLoading) "EXPANDING GRAPHICS CORE..." else "EXECUTE RENDERING SYNAPSE",
                onClick = {
                    if (promptState.isNotBlank()) {
                        onGenerate(promptState)
                        keyboardController?.hide()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                glowColor = GlowPurple,
                testTag = "generate_image_trigger_button"
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Advanced AI Terminal Logs & Generative Render Canvas
        if (refinedDetails.isNotBlank() || isLoading) {
            SectionHeader(
                title = "GEN GRAPHICS RENDERING MATRIX",
                subtitle = "Active layer synthesis feed"
            )

            // High Tech Hologram Render Canvas View
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(VoidBackground)
                    .border(1.dp, if (isLoading) CyberPink else CardBorder, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                // Generative Cyber Drawing Canvas
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val centerPt = center
                    val radiusBase = 100.dp.toPx()

                    if (isLoading) {
                        // Drawing futuristic loading wave circles
                        for (i in 1..4) {
                            val r = radiusBase * 0.25f * i * pulseScale
                            drawCircle(
                                brush = Brush.linearGradient(
                                    colors = listOf(CyberPink.copy(alpha = 0.5f), NeonBlue.copy(alpha = 0.2f))
                                ),
                                radius = r,
                                center = centerPt,
                                style = Stroke(width = 2.dp.toPx())
                            )
                        }
                    } else {
                        // Drawing creative concentric geometric structures rotated
                        rotate(rotation, pivot = centerPt) {
                            // Circular orbital rings
                            drawCircle(
                                brush = Brush.sweepGradient(
                                    colors = listOf(NeonBlue, ElectricViolet, CyberPink, NeonBlue)
                                ),
                                radius = radiusBase * pulseScale,
                                center = centerPt,
                                style = Stroke(width = 3.dp.toPx())
                            )

                            // Inner Star/Polygon geometry representation
                            val lineCount = 12
                            val stepAngle = 360f / lineCount
                            for (i in 0 until lineCount) {
                                val currentAngle = Math.toRadians((i * stepAngle).toDouble())
                                val endX = centerPt.x + radiusBase * sin(currentAngle).toFloat() * 0.9f
                                val endY = centerPt.y + radiusBase * Math.cos(currentAngle).toFloat() * 0.9f
                                drawLine(
                                    brush = Brush.linearGradient(listOf(NeonBlue, CyberPink)),
                                    start = centerPt,
                                    end = Offset(endX, endY),
                                    strokeWidth = 1.5.dp.toPx()
                                )
                            }
                        }

                        // Superimposed glowing center core orb
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(CyberPink.copy(alpha = 0.7f), Color.Transparent)
                            ),
                            radius = 35.dp.toPx() * pulseScale,
                            center = centerPt
                        )
                    }
                }

                // Foreground labels
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Box(
                            modifier = Modifier
                                .background(CyberPink.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (isLoading) "RENDERING" else "RENDERED 1080P",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Black,
                                color = CyberPink,
                                letterSpacing = 1.sp
                            )
                        }

                        if (!isLoading) {
                            IconButton(onClick = {}) {
                                Icon(Icons.Default.Download, contentDescription = "Download Mockup", tint = NeonBlue)
                            }
                        }
                    }

                    Text(
                        text = "SYNAPSE-GRAPH-CHIP-V2: ACTIVE",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = NeonBlue.copy(alpha = 0.7f),
                        letterSpacing = 1.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Text Terminal Details
            GlassCard(
                modifier = Modifier.fillMaxWidth(),
                borderColor = CardBorder
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = "Refinement",
                        tint = NeonBlue,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "QUANTUM DESCRIPTIVE EXPANSION",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        letterSpacing = 1.sp
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                if (isLoading) {
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth(),
                        color = CyberPink,
                        trackColor = CardBorder
                    )
                } else {
                    Text(
                        text = refinedDetails,
                        fontSize = 13.sp,
                        color = TextPrimary,
                        lineHeight = 18.sp
                    )
                }
            }
        } else {
            // Empty / instructions state
            Spacer(modifier = Modifier.height(24.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .border(1.dp, CardBorder, RoundedCornerShape(16.dp)),
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Image,
                        contentDescription = "Creator Empty State",
                        tint = TextSecondary,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Awaiting Synaptic prompt",
                        color = TextSecondary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Input prompt and unleash the quantum render core.",
                        color = TextSecondary,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(40.dp))
    }
}
