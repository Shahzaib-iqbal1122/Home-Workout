package com.example.homeworkout.uiComposable.AllExercise.DayExerciseData

import androidx.compose.runtime.Composable

import com.example.homeworkout.R
import com.example.homeworkout.uiComposable.AllExercise.ExerciseItem.Exercise

@Composable
fun getExercisesForDay(day: Int): List<Exercise> {
    val dayExercises = mapOf(
        1 to listOf(
            Exercise(R.raw.burpee_and_jump, "Burpee And Jump", "x15", day = 1, nextExerciseId = 2),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15", day = 1, nextExerciseId = 3),
            Exercise(R.raw.jumping_squats, "Jumping Squats", "x10", day = 1, nextExerciseId = 4),
            Exercise(R.raw.plank_exercise, "Plank Exercise", "x10", day = 1, nextExerciseId = 5),
            Exercise(R.raw.push_ups, "Push Ups", "x12", day = 1, nextExerciseId = 6),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10", day = 1, nextExerciseId = 7),
            Exercise(R.raw.split_jump, "Split Jump", "x8", day = 1, nextExerciseId = 8),
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10", day = 1, nextExerciseId = 9),
            Exercise(R.raw.burpee_and_jump, "Burpee And Jump", "x15", day = 1, nextExerciseId = 10),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15", day = 1, nextExerciseId = 11),
            Exercise(R.raw.jumping_squats, "Jumping Squats", "x10", day = 1, nextExerciseId = 12),
            Exercise(R.raw.plank_exercise, "Plank Exercise", "x10", day = 1, nextExerciseId = 13),
            Exercise(R.raw.push_ups, "Push Ups", "x12", day = 1, nextExerciseId = 14),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10", day = 1, nextExerciseId = 15),
            Exercise(R.raw.split_jump, "Split Jump", "x8", day = 1, nextExerciseId = 16),
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10", day = 1, nextExerciseId = null)


        ),
        2 to listOf(
            Exercise(R.raw.squatreach, "Squat Reach", "x12", day = 2, nextExerciseId = 2),
            Exercise(R.raw.wide_arm_push_up, "Wide Arm Push Up", "x12", day = 2, nextExerciseId = 3),
            Exercise(R.raw.split_jump, "Split Jump", "x8", day = 2, nextExerciseId = 4),
            Exercise(R.raw.plank_exercise, "Plank Exercise", "x10", day = 2, nextExerciseId = 5),
            Exercise(R.raw.jumping_squats, "Jumping Squats", "x10", day = 2, nextExerciseId = 6),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15", day = 2, nextExerciseId = null)
        ),
        3 to listOf(
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10", day = 3, nextExerciseId = 2),
            Exercise(R.raw.split_jump, "Split Jump", "x8", day = 3, nextExerciseId = 3),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10", day = 3, nextExerciseId = 4),
            Exercise(R.raw.push_ups, "Push Ups", "x12", day = 3, nextExerciseId = 5),
            Exercise(R.raw.plank_exercise, "Plank Exercise", "x10", day = 3, nextExerciseId = 6),
            Exercise(R.raw.jumping_squats, "Jumping Squats", "x10", day = 3, nextExerciseId = null)
        ),
        4 to listOf(
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
        ),
        5 to listOf(
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
        ),
        6 to listOf(
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
        ),
        7 to listOf(
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
        ),
        8 to listOf(
            Exercise(R.raw.squatreach, "Squat Reach", "x12"),
            Exercise(R.raw.wide_arm_push_up, "Wide Arm Push Up", "12"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.plank_exercise, "Plank Exercise", "x10"),
            Exercise(R.raw.jumping_squats, "Jumping Squats", "x10"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
        ),
        9 to listOf(
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
        ),
        10 to listOf(
            Exercise(R.raw.plank_exercise, "Plank Exercise", "x10"),
            Exercise(R.raw.jumping_squats, "Jumping Squats", "x10"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),

        ),
        11 to listOf(
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
        ),
        12 to listOf(
            Exercise(R.raw.burpee_and_jump, "Burpee And Jump", "x15"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
            Exercise(R.raw.jumping_squats, "Jumping Squats", "x10"),
            Exercise(R.raw.plank_exercise, "Plank Exercise", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10"),

            ),
        13 to listOf(
            Exercise(R.raw.squatreach, "Squat Reach", "x12"),
            Exercise(R.raw.wide_arm_push_up, "Wide Arm Push Up", "12"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.plank_exercise, "Plank Exercise", "x10"),
            Exercise(R.raw.jumping_squats, "Jumping Squats", "x10"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
        ),
        14 to listOf(
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
            Exercise(R.raw.plank_exercise, "Plank Exercise", "x10"),
            Exercise(R.raw.jumping_squats, "Jumping Squats", "x10")
        ),
        15 to listOf(
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
        ),
        16 to listOf(
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
        ),
        17 to listOf(
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
        ),
        18 to listOf(
            Exercise(R.raw.squatreach, "Squat Reach", "x12"),
            Exercise(R.raw.wide_arm_push_up, "Wide Arm Push Up", "12"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.plank_exercise, "Plank Exercise", "x10"),
            Exercise(R.raw.jumping_squats, "Jumping Squats", "x10"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
        ),
        19 to listOf(
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
        ),
        20 to listOf(
            Exercise(R.raw.plank_exercise, "Plank Exercise", "x10"),
            Exercise(R.raw.jumping_squats, "Jumping Squats", "x10"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),

            ),
        21 to listOf(
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
        ),
        22 to listOf(
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
        ),
        23 to listOf(
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
        ),
        24 to listOf(
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
        ),
        25 to listOf(
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
        ),
        26 to listOf(
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
        ),
        27 to listOf(
            Exercise(R.raw.squat_kicks, "Squat Kicks", "x10"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
            Exercise(R.raw.reverse_crunches, "Reverse Crunches", "x10"),
            Exercise(R.raw.push_ups, "Push Ups", "x12"),
            Exercise(R.raw.jumping_jack, "Jumping Jack", "x15"),
            Exercise(R.raw.split_jump, "Split Jump", "x8"),
        )



    )

    return dayExercises[day] ?: emptyList()
}