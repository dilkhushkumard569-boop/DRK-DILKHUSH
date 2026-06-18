package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Note
import com.example.data.model.PlannerTask
import com.example.data.model.Reminder
import com.example.ui.theme.*

@Composable
fun PlannerScreen(
    notes: List<Note>,
    tasks: List<PlannerTask>,
    reminders: List<Reminder>,
    onAddNote: (String, String) -> Unit,
    onDeleteNote: (Int) -> Unit,
    onAddTask: (String, String, String, String) -> Unit,
    onToggleTask: (Int, Boolean) -> Unit,
    onDeleteTask: (Int) -> Unit,
    onAddReminder: (String, String) -> Unit,
    onToggleReminder: (Int, Boolean) -> Unit,
    onDeleteReminder: (Int) -> Unit
) {
    var selectedSubTab by remember { mutableStateOf(0) } // 0: Tasks, 1: Notes, 2: Reminders

    // Dialog states
    var showAddTaskDialog by remember { mutableStateOf(false) }
    var showAddNoteDialog by remember { mutableStateOf(false) }
    var showAddReminderDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Futuristic Sub Tab Matrix Navigation
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SolidSurface, RoundedCornerShape(24.dp))
                .border(1.dp, CardBorder, RoundedCornerShape(24.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            val tabsList = listOf("DAILY TASKS", "SMART NOTES", "ALERTS")
            tabsList.forEachIndexed { index, label ->
                val isSelected = selectedSubTab == index
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(20.dp))
                        .then(
                            if (isSelected) {
                                Modifier.background(Brush.linearGradient(listOf(NeonBlue, ElectricViolet)))
                            } else {
                                Modifier
                            }
                        )
                        .clickable { selectedSubTab = index }
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = if (isSelected) Color.White else TextSecondary,
                        letterSpacing = 1.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Content Area with Animated Layout shifts
        Box(modifier = Modifier.weight(1f)) {
            when (selectedSubTab) {
                0 -> {
                    TasksListComponent(
                        tasks = tasks,
                        onAddTaskClick = { showAddTaskDialog = true },
                        onToggleTask = onToggleTask,
                        onDeleteTask = onDeleteTask
                    )
                }
                1 -> {
                    NotesListComponent(
                        notes = notes,
                        onAddNoteClick = { showAddNoteDialog = true },
                        onDeleteNote = onDeleteNote
                    )
                }
                2 -> {
                    RemindersListComponent(
                        reminders = reminders,
                        onAddReminderClick = { showAddReminderDialog = true },
                        onToggleReminder = onToggleReminder,
                        onDeleteReminder = onDeleteReminder
                    )
                }
            }
        }
    }

    // --- Task Dialog ---
    if (showAddTaskDialog) {
        var taskTitle by remember { mutableStateOf("") }
        var taskTime by remember { mutableStateOf("09:00 AM") }
        var taskPriority by remember { mutableStateOf("Medium") }
        var taskDate by remember { mutableStateOf("Today") }

        AlertDialog(
            onDismissRequest = { showAddTaskDialog = false },
            title = { Text("INITIALIZE PLANNER SYSTASE", color = Color.White, fontWeight = FontWeight.Bold) },
            containerColor = SolidSurface,
            textContentColor = TextPrimary,
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = taskTitle,
                        onValueChange = { taskTitle = it },
                        label = { Text("Task Directive", color = TextSecondary) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = CardBorder
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("dialog_task_title")
                    )
                    OutlinedTextField(
                        value = taskTime,
                        onValueChange = { taskTime = it },
                        label = { Text("Scheduled Chrono (Time)", color = TextSecondary) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = CardBorder
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                    
                    // Priority Row Selection
                    Column {
                        Text("Task Weight / Priority", fontSize = 12.sp, color = TextSecondary)
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            listOf("High", "Medium", "Low").forEach { p ->
                                val selected = taskPriority == p
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .border(
                                            1.dp,
                                            if (selected) NeonBlue else CardBorder,
                                            RoundedCornerShape(8.dp)
                                        )
                                        .background(
                                            if (selected) NeonBlue.copy(alpha = 0.2f) else Color.Transparent,
                                            RoundedCornerShape(8.dp)
                                        )
                                        .clickable { taskPriority = p }
                                        .padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = p,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (selected) NeonBlue else Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (taskTitle.isNotBlank()) {
                            onAddTask(taskTitle, taskTime, taskPriority, taskDate)
                            showAddTaskDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NeonBlue)
                ) {
                    Text("LOCK IN DIRECTIVE", color = VoidBackground, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddTaskDialog = false }) {
                    Text("ABORT", color = CyberPink)
                }
            },
            modifier = Modifier.border(1.dp, CardBorder, RoundedCornerShape(28.dp))
        )
    }

    // --- Note Dialog ---
    if (showAddNoteDialog) {
        var noteTitle by remember { mutableStateOf("") }
        var noteContent by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { showAddNoteDialog = false },
            title = { Text("LOG QUANTUM SYNPSE NOTE", color = Color.White, fontWeight = FontWeight.Bold) },
            containerColor = SolidSurface,
            textContentColor = TextPrimary,
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = noteTitle,
                        onValueChange = { noteTitle = it },
                        label = { Text("Conceptual Title", color = TextSecondary) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = CardBorder
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("dialog_note_title")
                    )
                    OutlinedTextField(
                        value = noteContent,
                        onValueChange = { noteContent = it },
                        label = { Text("Cognitive Stream Contents", color = TextSecondary) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = CardBorder
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp),
                        maxLines = 10
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (noteTitle.isNotBlank() && noteContent.isNotBlank()) {
                            onAddNote(noteTitle, noteContent)
                            showAddNoteDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NeonBlue)
                ) {
                    Text("COMMIT SYNAPSE", color = VoidBackground, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddNoteDialog = false }) {
                    Text("ABORT", color = CyberPink)
                }
            },
            modifier = Modifier.border(1.dp, CardBorder, RoundedCornerShape(28.dp))
        )
    }

    // --- Reminder Dialog ---
    if (showAddReminderDialog) {
        var reminderTitle by remember { mutableStateOf("") }
        var reminderTime by remember { mutableStateOf("07:00 AM") }

        AlertDialog(
            onDismissRequest = { showAddReminderDialog = false },
            title = { Text("SET ALERT TRANSCEIVER", color = Color.White, fontWeight = FontWeight.Bold) },
            containerColor = SolidSurface,
            textContentColor = TextPrimary,
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = reminderTitle,
                        onValueChange = { reminderTitle = it },
                        label = { Text("Alert Directive", color = TextSecondary) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = CardBorder
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("dialog_reminder_title")
                    )
                    OutlinedTextField(
                        value = reminderTime,
                        onValueChange = { reminderTime = it },
                        label = { Text("Alert Chrono (Time)", color = TextSecondary) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            focusedBorderColor = NeonBlue,
                            unfocusedBorderColor = CardBorder
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (reminderTitle.isNotBlank()) {
                            onAddReminder(reminderTitle, reminderTime)
                            showAddReminderDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NeonBlue)
                ) {
                    Text("DEPLOY TRANSCEIVER", color = VoidBackground, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddReminderDialog = false }) {
                    Text("ABORT", color = CyberPink)
                }
            },
            modifier = Modifier.border(1.dp, CardBorder, RoundedCornerShape(28.dp))
        )
    }
}

// ------ Inner Components ------

@Composable
fun TasksListComponent(
    tasks: List<PlannerTask>,
    onAddTaskClick: () -> Unit,
    onToggleTask: (Int, Boolean) -> Unit,
    onDeleteTask: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "ACTIVE DIRECTIVES",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            IconButton(
                onClick = onAddTaskClick,
                modifier = Modifier
                    .background(NeonBlue.copy(alpha = 0.15f), CircleShape)
                    .border(1.dp, NeonBlue.copy(alpha = 0.5f), CircleShape)
                    .testTag("add_task_button")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add task", tint = NeonBlue)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (tasks.isEmpty()) {
            EmptyListPlaceholder(
                title = "No Tasks Active",
                description = "Tap '+' to initialize a new quantum directive task."
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(tasks) { task ->
                    val colorAccent = when (task.priority) {
                        "High" -> CyberPink
                        "Medium" -> ElectricViolet
                        else -> NeonBlue
                    }
                    
                    GlassCard(
                        borderColor = colorAccent.copy(alpha = 0.4f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Checkbox(
                                checked = task.isCompleted,
                                onCheckedChange = { onToggleTask(task.id, it) },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = NeonBlue,
                                    uncheckedColor = CardBorder,
                                    checkmarkColor = VoidBackground
                                ),
                                modifier = Modifier.testTag("task_checkbox_checked_${task.id}")
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = task.title,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = if (task.isCompleted) TextSecondary else Color.White,
                                    style = if (task.isCompleted) MaterialTheme.typography.bodyMedium.copy(
                                        textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough
                                    ) else LocalTextStyle.current
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(top = 4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AccessTime,
                                        contentDescription = "Time",
                                        tint = TextSecondary,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = task.time,
                                        fontSize = 11.sp,
                                        color = TextSecondary
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Box(
                                        modifier = Modifier
                                            .background(colorAccent.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = task.priority.uppercase(),
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = colorAccent
                                        )
                                    }
                                }
                            }
                            IconButton(onClick = { onDeleteTask(task.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete directive", tint = CyberPink.copy(alpha = 0.7f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NotesListComponent(
    notes: List<Note>,
    onAddNoteClick: () -> Unit,
    onDeleteNote: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "COGNITIVE SYNAPSES",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            IconButton(
                onClick = onAddNoteClick,
                modifier = Modifier
                    .background(ElectricViolet.copy(alpha = 0.15f), CircleShape)
                    .border(1.dp, ElectricViolet.copy(alpha = 0.5f), CircleShape)
                    .testTag("add_note_button")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add note", tint = ElectricViolet)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (notes.isEmpty()) {
            EmptyListPlaceholder(
                title = "No Cognitive Notes",
                description = "Tap '+' to file ideas, study goals, or quick notes."
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(notes) { note ->
                    GlassCard(
                        borderColor = CardBorder,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Default.Description,
                                        contentDescription = "Doc",
                                        tint = ElectricViolet,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = note.title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = Color.White
                                    )
                                }
                                IconButton(onClick = { onDeleteNote(note.id) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Delete note", tint = CyberPink.copy(alpha = 0.7f))
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = note.content,
                                fontSize = 13.sp,
                                color = TextPrimary,
                                lineHeight = 18.sp
                            )
                            
                            // Quantum summaries powered by Gemini!
                            if (note.summary.isNotBlank()) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(VoidBackground.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                        .border(0.5.dp, NeonBlue.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                                        .padding(10.dp)
                                ) {
                                    Column {
                                        Text(
                                            text = "🔮 QUANTUM SUMMARIZER",
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Black,
                                            color = NeonBlue,
                                            letterSpacing = 1.sp
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = note.summary,
                                            fontSize = 11.sp,
                                            color = NeonBlue.copy(alpha = 0.9f),
                                            lineHeight = 14.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RemindersListComponent(
    reminders: List<Reminder>,
    onAddReminderClick: () -> Unit,
    onToggleReminder: (Int, Boolean) -> Unit,
    onDeleteReminder: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "TEMPORAL ALERTS",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            IconButton(
                onClick = onAddReminderClick,
                modifier = Modifier
                    .background(CyberPink.copy(alpha = 0.15f), CircleShape)
                    .border(1.dp, CyberPink.copy(alpha = 0.5f), CircleShape)
                    .testTag("add_reminder_button")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add alert", tint = CyberPink)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (reminders.isEmpty()) {
            EmptyListPlaceholder(
                title = "No Active Alerts",
                description = "Tap '+' to initialize real-time temporal alerts."
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(reminders) { alert ->
                    GlassCard(
                        borderColor = if (alert.isActive) CyberPink.copy(alpha = 0.4f) else CardBorder,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                Icons.Default.NotificationsActive,
                                contentDescription = "Alert logo",
                                tint = if (alert.isActive) CyberPink else TextSecondary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = alert.title,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = if (alert.isActive) Color.White else TextSecondary
                                )
                                Text(
                                    text = "Alert Synapse: ${alert.time}",
                                    fontSize = 11.sp,
                                    color = TextSecondary
                                )
                            }
                            Switch(
                                checked = alert.isActive,
                                onCheckedChange = { onToggleReminder(alert.id, it) },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = CyberPink,
                                    uncheckedThumbColor = TextSecondary,
                                    uncheckedTrackColor = SolidSurface
                                )
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            IconButton(onClick = { onDeleteReminder(alert.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = CyberPink.copy(alpha = 0.7f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyListPlaceholder(
    title: String,
    description: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(SolidSurface, CircleShape)
                .border(1.dp, CardBorder, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.HourglassEmpty,
                contentDescription = "Empty",
                tint = TextSecondary,
                modifier = Modifier.size(28.dp)
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = description,
            fontSize = 12.sp,
            color = TextSecondary,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}
