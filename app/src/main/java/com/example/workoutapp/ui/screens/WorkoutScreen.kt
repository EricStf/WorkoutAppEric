package com.example.workoutapp.ui.screens

import android.R.attr.navigationIcon
import android.media.RingtoneManager
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.workoutapp.data.*
import com.example.workoutapp.ui.theme.BabyBlueIce
import com.example.workoutapp.ui.theme.Charcoal
import com.example.workoutapp.ui.theme.Glaucous
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkoutScreen(
    workout: Workout,
    modifier: Modifier,
    onBackClick: () -> Unit, // Callback Funktion, bringt User zurück auf Workout Liste
    onInfoClick: (WorkoutExercise) -> Unit // Bringt User auf den Übungs (Info) Screen
) {

    val context = androidx.compose.ui.platform.LocalContext.current

    // --- TIMER STATE LOGIK ---
    var timeLeft by remember { mutableIntStateOf(0) } // Verbleibende Sekunden (0 = Timer läuft nicht)
    var isTimerRunning by remember { mutableStateOf(false) }

    // LaunchedEffect lauscht auf Änderungen von `isTimerRunning` und `timeLeft`
    LaunchedEffect(key1 = isTimerRunning, key2 = timeLeft) {
        if (isTimerRunning && timeLeft > 0) {
            delay(1000L) // 1 Sekunde warten
            timeLeft -= 1

            // wenn die Pause vorbei ist
            if (timeLeft == 0) {
                isTimerRunning = false

                // Sound abspielen
                try {
                    // Holt den Pfad des Standard-Benachrichtigungstons
                    val notification: Uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
                    val r = RingtoneManager.getRingtone(context, notification)
                    r.play()
                } catch (e: Exception) {
                    e.printStackTrace() // Fängt Fehler ab, falls kein Ton verfügbar ist
                }
            }
        }
    }

    // Hilfsfunktion zur Formatierung von Sekunden in MM:SS
    val minutes = timeLeft / 60
    val seconds = timeLeft % 60
    val timerText = String.format("%02d:%02d", minutes, seconds)

    Scaffold(
        modifier = modifier,
        topBar = {
            // Topbar mit zurück Button, Überschrift und Pause Button
            TopAppBar(
                title = {
                    Text(
                        text = workout.name,
                        style = MaterialTheme.typography.headlineLarge,
                        textAlign = TextAlign.Start,
                        fontWeight = Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 30.dp)
                    )
                },
                // Zurück Button
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Zurück zur Liste",
                            tint = Charcoal
                        )
                    }
                },
                // Button rechts
                actions = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End,
                        modifier = Modifier.padding(end = 8.dp)
                    ) {
                        // Wenn der Timer läuft, zeigt er die verbleibende Zeit an
                        AnimatedVisibility(visible = timeLeft > 0) {
                            Text(
                                text = timerText,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = Bold,
                                color = Charcoal,
                                modifier = Modifier.padding(end = 8.dp)
                            )
                        }

                        // Der Timer-Button als reiner Text-Button
                        androidx.compose.material3.TextButton(
                            onClick = {
                                if (isTimerRunning) {
                                    // Falls er läuft: Stoppen und zurücksetzen
                                    isTimerRunning = false
                                    timeLeft = 0
                                } else {
                                    // Falls er aus ist: Auf 3 Minuten (180 Sek) stellen und starten
                                    timeLeft = 10
                                    isTimerRunning = true
                                }
                            }
                        ) {
                            Text(
                                text = if (isTimerRunning) "Reset" else "Pause", // Zeigt "Reset" wenn er läuft, sonst "Pause"
                                style = MaterialTheme.typography.bodyLarge,
                                fontSize = 25.sp,
                                fontWeight = Bold,
                                color = Charcoal
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        // hier sind die Cards mit den Übungen und Sätzen
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding) // Verhindert, dass die Liste unter die TopBar rutscht
        ) {
            items(workout.exercises) { workoutExercise ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = BabyBlueIce
                    )
                ) {
                    Box(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(end = 5.dp)
                                .align(Alignment.CenterStart)
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                // Name der Übung anzeigen

                                // Row mit Name der Übung und info Button
                                Row(modifier = Modifier
                                    .fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = workoutExercise.exercise.name,
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = Bold,
                                        modifier = Modifier.padding(bottom = 8.dp),
                                        color = Charcoal
                                    )
                                    // info Button, bringt User auf den ExerciseScreen
                                    IconButton(onClick = { onInfoClick(workoutExercise) }) { // <-- Die aktuelle Übung übergeben!
                                        Icon(
                                            imageVector = Icons.Default.Info,
                                            contentDescription = "Übungs-Informationen anzeigen",
                                            tint = Charcoal
                                        )
                                    }
                                }

                                // Schleife durch alle Sätze dieser Übung
                                workoutExercise.sets.forEachIndexed { index, exerciseSet ->
                                    var isChecked by remember(exerciseSet) { mutableStateOf(false) }
                                    var weightInput by remember(exerciseSet) { mutableStateOf(exerciseSet.weight.toString()) }
                                    var repsInput by remember(exerciseSet) { mutableStateOf(exerciseSet.reps.toString()) }

                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(start = 8.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        // Row für Satz mit Gewicht, Reps und der Checkbox
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = "Satz ${index + 1}: ",
                                                style = MaterialTheme.typography.bodyLarge,
                                                fontWeight = Bold
                                            )
                                            // Eingabefeld für das gewicht, Gewicht ist veränderbar
                                            TextField(
                                                value = weightInput,
                                                onValueChange = { newValue ->
                                                    weightInput = newValue
                                                    newValue.toDoubleOrNull()?.let { exerciseSet.weight = it }
                                                },
                                                modifier = Modifier.width(80.dp).padding(horizontal = 1.dp),
                                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                                singleLine = true,
                                                textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = Bold),
                                                colors = TextFieldDefaults.colors(
                                                    focusedContainerColor = Color.Transparent,
                                                    unfocusedContainerColor = Color.Transparent
                                                )
                                            )

                                            Text(
                                                text = "kg x ",
                                                style = MaterialTheme.typography.bodyLarge,
                                                fontWeight = Bold,
                                                color = Charcoal
                                            )

                                            // Eingabefeld für die Reps, auch veränderbar
                                            TextField(
                                                value = repsInput,
                                                onValueChange = { newValue ->
                                                    repsInput = newValue
                                                    newValue.toIntOrNull()?.let { exerciseSet.reps = it }
                                                },
                                                modifier = Modifier.width(50.dp).padding(horizontal = 4.dp),
                                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                                singleLine = true,
                                                textStyle = MaterialTheme.typography.bodyLarge.copy(fontWeight = Bold),
                                                colors = TextFieldDefaults.colors(
                                                    focusedContainerColor = Color.Transparent,
                                                    unfocusedContainerColor = Color.Transparent
                                                )
                                            )
                                        }

                                        // Die Checkbox
                                        Checkbox(
                                            checked = isChecked,
                                            onCheckedChange = { checked -> isChecked = checked },
                                            modifier = Modifier.minimumInteractiveComponentSize(),
                                            colors = CheckboxDefaults.colors(
                                                checkedColor = Charcoal,
                                                uncheckedColor = Charcoal
                                            )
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