package com.example.ui.viewmodel

import android.app.Application
import android.speech.tts.TextToSpeech
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.api.GeminiClient
import com.example.data.database.JoyaDatabase
import com.example.data.model.Note
import com.example.data.model.PlannerTask
import com.example.data.model.Reminder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Locale

class JoyaViewModel(application: Application) : AndroidViewModel(application) {

    private val db = JoyaDatabase.getDatabase(application)
    private val dao = db.joyaDao()

    // Database flows
    val notes: StateFlow<List<Note>> = dao.getAllNotes().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val tasks: StateFlow<List<PlannerTask>> = dao.getAllTasks().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val reminders: StateFlow<List<Reminder>> = dao.getAllReminders().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Chat States
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage("Hello! I am JOYA, your next-generation quantum AI core. How can I assist you today?", isUser = false)
        )
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _isChatLoading = MutableStateFlow(false)
    val isChatLoading: StateFlow<Boolean> = _isChatLoading.asStateFlow()

    // Translator States
    private val _translationInput = MutableStateFlow("")
    val translationInput = _translationInput.asStateFlow()

    private val _translationOutput = MutableStateFlow("")
    val translationOutput = _translationOutput.asStateFlow()

    private val _isTranslationLoading = MutableStateFlow(false)
    val isTranslationLoading = _isTranslationLoading.asStateFlow()

    // Image Generator States
    private val _generatedImagePrompt = MutableStateFlow("")
    val generatedImagePrompt = _generatedImagePrompt.asStateFlow()

    private val _refinedPromptDetails = MutableStateFlow("")
    val refinedPromptDetails = _refinedPromptDetails.asStateFlow()

    private val _isGeneratingImage = MutableStateFlow(false)
    val isGeneratingImage = _isGeneratingImage.asStateFlow()

    // Weather States
    private val _weatherLocation = MutableStateFlow("New York")
    val weatherLocation = _weatherLocation.asStateFlow()

    private val _weatherSummary = MutableStateFlow("Clear Sky, 72°F / 22°C. Dynamic quantum atmospheric reading stable.")
    val weatherSummary = _weatherSummary.asStateFlow()

    private val _isWeatherLoading = MutableStateFlow(false)
    val isWeatherLoading = _isWeatherLoading.asStateFlow()

    // Search query states
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _searchResult = MutableStateFlow("")
    val searchResult = _searchResult.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching = _isSearching.asStateFlow()

    // Voice assistant / Speech properties
    private var textToSpeech: TextToSpeech? = null
    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking = _isSpeaking.asStateFlow()

    init {
        // Initialize TextToSpeech
        textToSpeech = TextToSpeech(application) { status ->
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech?.language = Locale.US
            }
        }
    }

    // --- Database Operations ---
    fun addNote(title: String, content: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val systemSystem = "You are JOYA. Summarize the following note content into a clean 1-sentence quantum summary."
            val summary = if (content.length > 20) {
                GeminiClient.generateContent("Content: $content", systemSystem)
            } else {
                "Smart Note logged successfully."
            }
            dao.insertNote(Note(title = title, content = content, summary = summary))
        }
    }

    fun deleteNote(id: Int) {
        viewModelScope.launch {
            dao.deleteNoteById(id)
        }
    }

    fun addTask(title: String, time: String, priority: String, date: String) {
        viewModelScope.launch {
            dao.insertTask(PlannerTask(title = title, time = time, priority = priority, date = date))
        }
    }

    fun toggleTask(id: Int, isCompleted: Boolean) {
        viewModelScope.launch {
            dao.updateTaskStatus(id, isCompleted)
        }
    }

    fun deleteTask(id: Int) {
        viewModelScope.launch {
            dao.deleteTaskById(id)
        }
    }

    fun addReminder(title: String, time: String) {
        viewModelScope.launch {
            dao.insertReminder(Reminder(title = title, time = time))
        }
    }

    fun toggleReminder(id: Int, isActive: Boolean) {
        viewModelScope.launch {
            dao.updateReminderStatus(id, isActive)
        }
    }

    fun deleteReminder(id: Int) {
        viewModelScope.launch {
            dao.deleteReminderById(id)
        }
    }

    // --- Chat Operations ---
    fun sendChatMessage(message: String) {
        if (message.isBlank()) return

        val userMsg = ChatMessage(message, isUser = true)
        _chatMessages.value = _chatMessages.value + userMsg

        _isChatLoading.value = true
        viewModelScope.launch {
            val systemInstruction = "You are JOYA, an extremely advanced, helpful, and polite futuristic quantum AI Core assistant. Keep responses helpful, sophisticated, and relatively concise. Refuse any illegal activities beautifully."
            val responseText = GeminiClient.generateContent(message, systemInstruction)
            
            _chatMessages.value = _chatMessages.value + ChatMessage(responseText, isUser = false)
            _isChatLoading.value = false
            
            // Auto speak reply if JOYA is in voice assistant mode or requested
            speak(responseText)
        }
    }

    fun clearChat() {
        _chatMessages.value = listOf(
            ChatMessage("Hello! JOYA core backup rebooted successfully.", isUser = false)
        )
    }

    // --- Translation ---
    fun translateText(text: String, sourceLang: String, targetLang: String) {
        if (text.isBlank()) return
        _translationInput.value = text
        _isTranslationLoading.value = true
        viewModelScope.launch {
            val prompt = "Translate the following text from $sourceLang to $targetLang. Output ONLY the translation, no extra details or quotes: '$text'"
            val systemInstruction = "You are a professional quantum translation matrix. Output translation text raw and clean."
            val translationResult = GeminiClient.generateContent(prompt, systemInstruction)
            _translationOutput.value = translationResult
            _isTranslationLoading.value = false
        }
    }

    // --- Image Generator ---
    fun generateCreativeImage(prompt: String) {
        if (prompt.isBlank()) return
        _generatedImagePrompt.value = prompt
        _isGeneratingImage.value = true
        _refinedPromptDetails.value = ""
        viewModelScope.launch {
            val refinePrompt = "Refine the description '$prompt' into a highly advanced 3D cybernetic creative description with neon lights, geometric particles, and depth tags for rendering. Keep it under 2 paragraphs."
            val sophisticatedPromptResult = GeminiClient.generateContent(refinePrompt, "You are JOYA's creative rendering core. Help describe stunning visual layers.")
            _refinedPromptDetails.value = sophisticatedPromptResult
            _isGeneratingImage.value = false
        }
    }

    // --- Atmospheric/Weather Matrix ---
    fun fetchWeather(city: String) {
        _weatherLocation.value = city
        _isWeatherLoading.value = true
        viewModelScope.launch {
            val prompt = "Generate a short, creative weather reading for the city: '$city'. Include current temperature, status, and a hilarious futuristic touch like 'quantum windspeed normal' or 'partly neon cloudy'."
            val summaryResult = GeminiClient.generateContent(prompt, "You are JOYA's meteorological telemetry module. Generate creative values.")
            _weatherSummary.value = summaryResult
            _isWeatherLoading.value = false
        }
    }

    // --- Web Query ---
    fun performSearch(query: String) {
        if (query.isBlank()) return
        _searchQuery.value = query
        _isSearching.value = true
        viewModelScope.launch {
            val prompt = "Perform a futuristic web query search synthesis for details regarding: '$query'. Provide 3 main bullet points of summarized news/insight."
            val searchResultText = GeminiClient.generateContent(prompt, "You are JOYA's deep-space web scanner. Output elegant bulletins.")
            _searchResult.value = searchResultText
            _isSearching.value = false
        }
    }

    // --- Voice control TTS ---
    fun speak(text: String) {
        textToSpeech?.stop()
        _isSpeaking.value = true
        textToSpeech?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "JOYA_VOICE")
        // Stop wave effect after completion (estimated based on word length)
        viewModelScope.launch {
            val speakDuration = (text.split(" ").size * 400L).coerceIn(2000L, 8000L)
            kotlinx.coroutines.delay(speakDuration)
            _isSpeaking.value = false
        }
    }

    fun stopSpeaking() {
        textToSpeech?.stop()
        _isSpeaking.value = false
    }

    override fun onCleared() {
        super.onCleared()
        textToSpeech?.shutdown()
    }
}

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
