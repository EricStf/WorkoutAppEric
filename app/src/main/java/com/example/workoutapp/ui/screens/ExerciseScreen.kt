package com.example.workoutapp.ui.screens

import com.example.workoutapp.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.sp
import com.example.workoutapp.data.WorkoutExercise
import com.example.workoutapp.ui.theme.BabyBlueIce
import com.example.workoutapp.ui.theme.Charcoal
import com.example.workoutapp.ui.theme.Glaucous

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseScreen(
    workoutExercise: WorkoutExercise,
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = workoutExercise.exercise.name,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Zurück zum Workout",
                            tint = Charcoal
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            item {
                // Zeigt jetzt exakt den Namen der Übung an, auf die du geklickt hast!
                Card(
                    modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = BabyBlueIce
                    )
                ) {

                    Text(
                        text = workoutExercise.exercise.targetMuscle.name,
                        modifier = Modifier
                            .padding(16.dp),
                        fontWeight = Bold,
                        fontSize = 25.sp,
                        color = Charcoal
                    )
                    Text(
                        text = workoutExercise.exercise.description,
                        modifier = Modifier
                            .padding(horizontal = 16.dp),
                        fontWeight = Bold,
                        fontSize = 20.sp
                    )
                    Image(
                        painter = painterResource(id = workoutExercise.exercise.imageResId), // Ersetze dein_bild_name durch den tatsächlichen Namen deiner Bilddatei im drawable-Ordner
                        contentDescription = "Beschreibung des Bildes für Barrierefreiheit",
                        modifier = Modifier.fillMaxWidth().padding(16.dp)
                    )
                    }
            }
        }
    }
}