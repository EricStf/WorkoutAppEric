package com.example.workoutapp.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.workoutapp.data.sampleExercises
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.workoutapp.ui.theme.*



@Composable
fun ExerciseListScreen(modifier: Modifier) {

    LazyColumn(modifier = modifier) {
        item { Text(
            text = "Übungen",
            style = MaterialTheme.typography.headlineLarge,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
        )
        }

        items(sampleExercises) { exercise ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Glaucous
                )
            ) {
                Box(modifier = Modifier
                    .padding(16.dp)) {
                    Column(modifier = Modifier
                        .padding(end = 50.dp)
                        .align(Alignment.CenterStart)
                    ) {
                        Text(
                            text = exercise.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = exercise.description
                        )
                    }
                    Card(
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = DustyOlive
                        ),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                    ) {
                        Text(
                            text = exercise.targetMuscle.name, // .name holt den reinen Text aus dem Enum (z.B. "Chest")
                            style = MaterialTheme.typography.labelMedium,
                            color = TeaGreen, // Heller Text auf dunklerem Grund für guten Kontrast
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp) // Innenabstand im Badge
                        )
                    }
                }
            }
        }
    }
}