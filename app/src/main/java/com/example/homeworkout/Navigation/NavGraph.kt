package com.example.homeworkout.Navigation

import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.homeworkout.MenHomePage.MenHome
import com.example.homeworkout.UserPreferencesManager.UserPreferencesManager
import com.example.homeworkout.WomenHomePage.WomenHome
import com.example.homeworkout.startingScreen.SplashScreen.SplashScreen
import com.example.homeworkout.startingScreen.Start.Men.FullBodyScreen.FullBody
import com.example.homeworkout.startingScreen.Start.Men.FullPlanViewModel.PlanViewModel
import com.example.homeworkout.startingScreen.Start.Men.GeneratingPlanScreen.GeneratePlanScreen
import com.example.homeworkout.startingScreen.Start.Men.MenFinalScreen.MenFinalScreen
import com.example.homeworkout.startingScreen.Start.Men.PushUpScreen.PushUpScreen
import com.example.homeworkout.startingScreen.Start.Men.MenFocusScreen.menFocusArea
import com.example.homeworkout.startingScreen.Start.Men.WeightAndHeight.WeightAndHeight
import com.example.homeworkout.startingScreen.Start.StartScreen
import com.example.homeworkout.startingScreen.Start.Woman.FullBodyScreen.WomenFullBody
import com.example.homeworkout.startingScreen.Start.Woman.WomenFinalScreen.WomanFinalScreen
import com.example.homeworkout.startingScreen.Start.Woman.WomenFocusScreen.womenFocusArea
import com.example.homeworkout.startingScreen.Start.Woman.WomenGeneratingPlan.WomenGeneratePlan
import com.example.homeworkout.startingScreen.Start.Woman.WomenWorkOutScreen.WomenWorkout

@SuppressLint("ComposableDestinationInComposeScope")
@Composable
fun NavGraph(navController: NavHostController) {

    //progress bar state
    var progress by remember { mutableStateOf(0.1f) }
    //transition handle
    var transitionDirection by remember { mutableStateOf("none") }

    val viewModel: PlanViewModel = viewModel()


    NavHost(
        navController = navController, startDestination = "splash",
        modifier = Modifier.fillMaxSize().background(Color.White),
        enterTransition = {
            when (transitionDirection) {
                "right" -> slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(durationMillis = 700, easing = LinearOutSlowInEasing)
                ) + fadeIn(animationSpec = tween(100))

                "left" -> slideInHorizontally(
                    initialOffsetX = { -it },
                    animationSpec = tween(durationMillis = 700, easing = LinearOutSlowInEasing)
                ) + fadeIn(animationSpec = tween(100))

                else -> EnterTransition.None
            }
        },
        exitTransition = {
            when (transitionDirection) {
                "left" -> slideOutHorizontally(
                    targetOffsetX = { -it / 2 },
                    animationSpec = tween(durationMillis = 700, easing = LinearOutSlowInEasing)
                ) + fadeOut(animationSpec = tween(100))

                "right" -> slideOutHorizontally(
                    targetOffsetX = { it / 2 },
                    animationSpec = tween(durationMillis = 700, easing = LinearOutSlowInEasing)
                ) + fadeOut(animationSpec = tween(100))

                else -> ExitTransition.None
            }
        }
    )
    {

        composable("splash") {
            transitionDirection = "right"
            SplashScreen(navController)
        }

        //start screen
        composable("Start") {
            val context = LocalContext.current
            val prefsManager = remember { UserPreferencesManager(context) }
            StartScreen(
                currentProgress = 0.2f,
                onNextClick = { gender ->
                    prefsManager.saveUserGender(gender)
                    prefsManager.setOnboardingCompleted()
                    // jab "NEXT" dabaye to gender check karo
                    if (gender == "Male") {
                        progress = 0.4f
                        transitionDirection = "left"
                        navController.navigate("men_focus_area")
                    } else if (gender == "Female") {
                        progress = 0.4f
                        transitionDirection = "right"
                        navController.navigate("women_focus_area")
                    }
                }
            )
        }

        //Men
        composable("men_focus_area") {
            menFocusArea(
                currentProgress = 0.4f,
                viewModel = viewModel,
                onNextClick = { selectedPart ->
                        progress = 0.6f
                        transitionDirection = "left"
                        navController.navigate("full_body_screen")
                }
            )
        }

        composable("full_body_screen") {
            FullBody(currentProgress = 0.6f,
                viewModel = viewModel,
                onNextClick = { selectedPart ->
                    progress = 0.8f
                    transitionDirection = "left"
                    navController.navigate("PushUp_Screen")
                })
        }

        //5th screen for men
        composable("PushUp_Screen") {
            PushUpScreen(currentProgress = 0.8f,
                viewModel = viewModel,
                onNextClick = { selectedPart ->
                    progress = 1.0f
                    transitionDirection = "left"
                    navController.navigate("Weight_and_Height")
                })
        }

        composable("Weight_and_Height") {
            WeightAndHeight(currentProgress = 1.0f,
                viewModel = viewModel,
                onNextClick = {
                    transitionDirection = "left"
                    navController.navigate("generate_plan_screen")
                })
        }

        composable("generate_plan_screen") {
            GeneratePlanScreen(
                viewModel = viewModel,
                navController= navController
            )
        }

        composable("Men_Final_Screen") {
            MenFinalScreen()
        }

        composable("Men_home_page") {
            MenHome()
        }


        //Women
        composable("women_focus_area") {
            womenFocusArea(currentProgress = 0.4f,
                viewModel = viewModel,
                onNextClick = { selectedPart ->
                    progress = 0.6f
                    transitionDirection = "right"
                    navController.navigate("woman_full_body_screen")
                })
        }

        composable("woman_full_body_screen") {
            WomenFullBody(currentProgress = 0.6f,
                viewModel = viewModel,
                onNextClick = { selectedPart ->
                    progress = 0.8f
                    transitionDirection = "right"
                    navController.navigate("Woman_PushUp_Screen")
                })
        }

        composable("Woman_PushUp_Screen") {
            PushUpScreen(currentProgress = 0.8f,
                viewModel = viewModel,
                onNextClick = { selectedPart ->
                    progress = 1.0f
                    transitionDirection = "right"
                    navController.navigate("Women_Weight_and_Height")
                })
        }

        composable("Women_Weight_and_Height") {
            WeightAndHeight(currentProgress = 1.0f,
                viewModel = viewModel,
                onNextClick = {
                    transitionDirection = "right"
                    navController.navigate("Women_generate_plan_screen")
                })
        }

        composable("Women_generate_plan_screen") {
            WomenGeneratePlan(
                viewModel = viewModel,
                navController= navController
            )
        }

        composable("Women_Final_Screen") {
            WomanFinalScreen(
                onStartNowClick = {
                    // ✅ Set transition direction before navigation
                    transitionDirection = "right"
                    navController.navigate("women_workout")
                },
                onGoHomeClick = {
                    transitionDirection = "right"
                    navController.navigate("Women_home_page")
                }
            )
        }


        composable("women_workout") {  backStackEntry ->
            WomenWorkout(navController)
        }

        composable("Women_home_page") {
            WomenHome(
                navController = navController
            )
        }



    }
}