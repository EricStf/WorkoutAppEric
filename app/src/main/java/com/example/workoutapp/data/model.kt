package com.example.workoutapp.data

import androidx.annotation.DrawableRes

// Enum class
enum class MuscleGroup {
    CHEST,
    BACK,
    SHOULDER,
    LEG,
    ARMS,
    CORE
}

//Übung class wird definiert
data class Exercise (
    val id: String,
    val name: String,
    val description: String,
    val targetMuscle: MuscleGroup,
    @DrawableRes val imageResId: Int
)

data class ExerciseSet (
    var weight: Double,
    var reps: Int,
    val isCompleted: Boolean = false
)

data class WorkoutExercise (
    val exercise: Exercise,
    val sets: List<ExerciseSet>
)

data class Workout (
    val id: String,
    val name: String,
    val exercises: List<WorkoutExercise>
)

