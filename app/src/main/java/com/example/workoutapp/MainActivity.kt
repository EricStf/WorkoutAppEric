package com.example.workoutapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.workoutapp.data.Workout
import com.example.workoutapp.data.WorkoutExercise
import com.example.workoutapp.ui.screens.WorkoutListScreen
import com.example.workoutapp.ui.screens.WorkoutScreen
import com.example.workoutapp.ui.screens.ExerciseScreen
import com.example.workoutapp.ui.theme.WorkoutAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WorkoutAppTheme {
                var currentWorkout by remember { mutableStateOf<Workout?>(null) }

                var activeExerciseForInfo by remember { mutableStateOf<WorkoutExercise?>(null) }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val screenModifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)

                    when {
                        // FALL A: Eine Übung wurde für die Info ausgewählt -> Zeige den ExerciseScreen
                        activeExerciseForInfo != null -> {
                            ExerciseScreen(
                                workoutExercise = activeExerciseForInfo!!, // 2. Die konkrete Übung übergeben!
                                modifier = screenModifier,
                                onBackClick = { activeExerciseForInfo = null } // Schließen durch Zurücksetzen auf null
                            )
                        }

                        // FALL B: Kein Workout ausgewählt -> Liste zeigen
                        currentWorkout == null -> {
                            WorkoutListScreen(
                                modifier = screenModifier,
                                onWorkoutStart = { selectedWorkout ->
                                    currentWorkout = selectedWorkout
                                }
                            )
                        }

                        // FALL C: Workout läuft
                        else -> {
                            WorkoutScreen(
                                workout = currentWorkout!!,
                                modifier = screenModifier,
                                onBackClick = { currentWorkout = null },
                                // 3. Beim Klick geben wir die Übung aus der Liste nach oben weiter
                                onInfoClick = { clickedExercise ->
                                    activeExerciseForInfo = clickedExercise
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}