package com.example.workoutapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.workoutapp.data.Workout
import com.example.workoutapp.data.exampleWorkouts
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import com.example.workoutapp.ui.theme.BabyBlueIce
import com.example.workoutapp.ui.theme.Charcoal
import com.example.workoutapp.ui.theme.Glaucous
import com.example.workoutapp.ui.theme.PaleSky

@Composable
fun WorkoutListScreen(
    modifier: Modifier,
    onWorkoutStart: (Workout) -> Unit // <-- Ein Callback, der das ausgewählte Workout übergibt
    ) {

    LazyColumn(modifier = modifier) {
        // item ist die Überschrift, hier wird der Name des Workouts angezeigt
        item {
            Text(
                text = "Workouts",
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            )
        }
        // items sind die Übungen die zum Workout gehören
        items(exampleWorkouts) { workout ->
            Card(
                modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BabyBlueIce
                )
            ){
                // mit der Box kann man die Liste der Übungen und den start Button anordnen
                Box(modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()) {
                    Column(modifier = Modifier
                        .padding(end = 50.dp)
                        .align(Alignment.CenterStart)
                    ) {
                        Text(
                            text = workout.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = Bold,
                            modifier = Modifier.padding(bottom = 8.dp),
                            color = Charcoal
                        )
                        workout.exercises.forEach { workoutExercise ->
                            Text(
                                text = "${workoutExercise.exercise.name} – ${workoutExercise.sets.size} Sätze",
                                style = MaterialTheme.typography.bodyMedium,
                                fontSize = 18.sp,
                                fontWeight = Bold,
                                modifier = Modifier
                                    .padding(vertical = 2.dp)
                            )
                        }
                    }
                    // Start Button
                    Card(
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = PaleSky
                        ),
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            // hier wird der Klick abgefangen
                            .clickable { onWorkoutStart(workout) }

                    ) {
                        Text(
                            text = "start",
                            modifier = Modifier
                                .padding(8.dp),
                            fontSize = 24.sp,
                            fontWeight = Bold,
                            color = Charcoal
                         )
                        // Beispielsweise PlayButton
//                        Icon(
//                            imageVector = Icons.Filled.PlayArrow,
//                            contentDescription = "Start Workout",
//                            modifier = Modifier
//                                .size(50.dp)
//                                .padding(4.dp),
//                            tint = Charcoal
//                        )
                    }
                }
            }
        }
    }
}
