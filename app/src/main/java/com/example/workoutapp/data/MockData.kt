package com.example.workoutapp.data

import com.example.workoutapp.R

// Einzelne Übungen werden erstellt
val sampleExercises = listOf(
    Exercise(
        id = "1",
        name = "Bankdrücken",
        description = "Leg dich auf die Bank und drücke die Langhantel nach oben.",
        targetMuscle = MuscleGroup.CHEST,
        imageResId = R.drawable.bankdruecken
    ),
    Exercise(
        id = "2",
        name = "Klimmzug",
        description = "Greif mit beiden Hände die Stange ein wenig breiter als Schulterbreit und zieh dich hoch.",
        targetMuscle = MuscleGroup.BACK,
        imageResId = R.drawable.klimmzuege
    ),
    Exercise(
        id = "3",
        name = "Seitheben",
        description = "nimm die zwei kurzhanteln in die Hände und bewege sie mit gestreckten armen seitlich vom Körper weg nach oben.",
        targetMuscle = MuscleGroup.SHOULDER,
        imageResId = R.drawable.seitenheben
    ),
    Exercise(
        id = "4",
        name = "Kniebeuge",
        description = "Lege die Langhantel auf deinem Nackemuskel ab und mach eine Kniebeuge mit geradem Rücken.",
        targetMuscle = MuscleGroup.LEG,
        imageResId = R.drawable.kniebeugen
    ),
    Exercise(
        id = "5",
        name = "Kurzhantel Curls",
        description = "nimm die zwei Kurzhanteln in die Hand und bewege die Hantel zur Schulter.",
        targetMuscle = MuscleGroup.ARMS,
        imageResId = R.drawable.bizepscurls
    ),
    Exercise(
        id = "6",
        name = "Tricep Pushdown",
        description = "nimm den Griff vom Kabelturm, stell dich nah an ihn ran und drücke das Seil runter, bis dein Arm ausgestreckt ist.",
        targetMuscle = MuscleGroup.ARMS,
        imageResId = R.drawable.trizepsdruecken
    ),
    Exercise(
        id = "7",
        name = "T-Bar Row",
        description = "Lege dich mit deiner Brust auf das Polster und ziehe die T-Bar an den Brsut ran.",
        targetMuscle = MuscleGroup.BACK,
        imageResId = R.drawable.tbar
    ),Exercise(
        id = "8",
        name = "French-Press",
        description = "Nimm eine Kurzhantel und drück sie hinter dem Kopf nach oben.",
        targetMuscle = MuscleGroup.ARMS,
        imageResId = R.drawable.frenchpress
    ),
    Exercise(
        id = "9",
        name = "Dips",
        description = "Drücke dich mit deiner Brust und deinen Armen nach oben.",
        targetMuscle = MuscleGroup.CHEST,
        imageResId = R.drawable.dips
    ),
    Exercise(
        id = "10",
        name = "Butterfly",
        description = "Führe die Arme vor der Brust zueinander.",
        targetMuscle = MuscleGroup.CHEST,
        imageResId = R.drawable.butterflys
    ),
    Exercise(
        id = "11",
        name = "Latziehen",
        description = "Ziehe die Stange vertikal zum Brustbein, halte deinen Rücken gerade",
        targetMuscle = MuscleGroup.BACK,
        imageResId = R.drawable.latzug
    ),
    Exercise(
        id = "12",
        name = "Reverse Flys",
        description = "Bewege deine Arme von vorne nach hinten",
        targetMuscle = MuscleGroup.BACK,
        imageResId = R.drawable.reversefly
    ),
    Exercise(
        id = "13",
        name = "Romainian Deadlifts",
        description = "Ziehe die Stange in einer linie und an deinen Beinen entlang hoch.",
        targetMuscle = MuscleGroup.LEG,
        imageResId = R.drawable.deadlift
    ),
    Exercise(
        id = "14",
        name = "Beinstrecker",
        description = "Strecke deine Knie durch.",
        targetMuscle = MuscleGroup.LEG,
        imageResId = R.drawable.beinstrecker
    ),
    Exercise(
        id = "15",
        name = "Beinbeuger (liegend)",
        description = "Ziehe deine Fersen zum Po.",
        targetMuscle = MuscleGroup.LEG,
        imageResId = R.drawable.beinbeugen
    ),
    Exercise(
        id = "16",
        name = "Wadenheben",
        description = "Strecke deine Waden aus der gedehnten Position durch.",
        targetMuscle = MuscleGroup.LEG,
        imageResId = R.drawable.wadenhebenstehend
    ),
)

// Workouts werden erstellt mit einer listOf() Übungen, jede Übung bekommt Sätze
val exampleWorkouts = listOf(
    Workout(
        id = "w1",
        name = "Pushday 1",
        exercises = listOf(
            WorkoutExercise(
                exercise = sampleExercises[0],
                sets = listOf(
                    ExerciseSet(weight = 60.0, reps = 7),
                    ExerciseSet(weight = 60.0, reps = 6)
                )
            ),
            WorkoutExercise(
                exercise = sampleExercises[2],
                sets = listOf(
                    ExerciseSet(weight = 15.0, reps = 8),
                    ExerciseSet(weight = 15.0, reps = 6),
                    ExerciseSet(weight = 12.5, reps = 8)
                    )
            ),
            WorkoutExercise(
                exercise = sampleExercises[8],
                sets = listOf(
                    ExerciseSet(weight = 10.0, reps = 8),
                    ExerciseSet(weight = 10.0, reps = 5),
                )
            ),
            WorkoutExercise(
                exercise = sampleExercises[5],
                sets = listOf(
                    ExerciseSet(weight = 20.0, reps = 9),
                    ExerciseSet(weight = 20.0, reps = 8),
                )
            ),
            WorkoutExercise(
                exercise = sampleExercises[9],
                sets = listOf(
                    ExerciseSet(weight = 50.0, reps = 8),
                    ExerciseSet(weight = 45.0, reps = 8)
                )
            )
        )
    ),
    Workout(
        id = "w2",
        name = "Pullday 1",
        exercises = listOf(
            WorkoutExercise(
                exercise = sampleExercises[1],
                sets = listOf(
                    ExerciseSet(weight = 10.0, reps = 10),
                    ExerciseSet(weight = 10.0, reps = 8)
                )
            ),
            WorkoutExercise(
                exercise = sampleExercises[4],
                sets = listOf(
                    ExerciseSet(weight = 18.0, reps = 8),
                    ExerciseSet(weight = 18.0, reps = 6)
                )
            ),
            WorkoutExercise(
                exercise = sampleExercises[6],
                sets = listOf(
                    ExerciseSet(weight = 50.0, reps = 6),
                    ExerciseSet(weight = 45.0, reps = 6)
                )
            ),
            WorkoutExercise(
                exercise = sampleExercises[11],
                sets = listOf(
                    ExerciseSet(weight = 30.0, reps = 8),
                    ExerciseSet(weight = 30.0, reps = 6)
                )
            )
        )
    ),
    Workout(
        id = "w3",
        name = "Legday 1",
        exercises = listOf(
            WorkoutExercise(
                exercise = sampleExercises[3],
                sets = listOf(
                    ExerciseSet(weight = 70.0, reps = 10),
                    ExerciseSet(weight = 70.0, reps = 8)
                )
            ),
            WorkoutExercise(
                exercise = sampleExercises[12],
                sets = listOf(
                    ExerciseSet(weight = 80.0, reps = 7),
                    ExerciseSet(weight = 70.0, reps = 9)
                )
            ),
            WorkoutExercise(
                exercise = sampleExercises[13],
                sets = listOf(
                    ExerciseSet(weight = 75.0, reps = 8),
                    ExerciseSet(weight = 70.0, reps = 7),
                    ExerciseSet(weight = 70.0, reps = 7)
                )
            ),
            WorkoutExercise(
                exercise = sampleExercises[14],
                sets = listOf(
                    ExerciseSet(weight = 45.0, reps = 8),
                    ExerciseSet(weight = 40.0, reps = 7),
                    ExerciseSet(weight = 40.0, reps = 7)
                )
            ),
            WorkoutExercise(
                exercise = sampleExercises[15],
                sets = listOf(
                    ExerciseSet(weight = 75.0, reps = 8),
                    ExerciseSet(weight = 70.0, reps = 7),
                    ExerciseSet(weight = 70.0, reps = 7)
                )
            )
        )
    )
)