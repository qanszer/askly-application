package com.example.askly.navigations

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.askly.data.AsklyFactory
import com.example.askly.data.repository.AsklyRepository
import com.example.askly.data.repository.AuthRepository
import com.example.askly.data.viewmodel.AsklyViewModel
import com.example.askly.data.viewmodel.AuthViewModel
import com.example.askly.screens.CreateClassroomScreen
import com.example.askly.screens.JoinClassroomScreen
import com.example.askly.screens.MenuScreen
import com.example.askly.screens.ProfessorArchiveScreen
import com.example.askly.screens.ProfessorClassScreen
import com.example.askly.screens.ProfessorDashboardScreen
import com.example.askly.screens.SettingsScreen
import com.example.askly.screens.SignInScreen
import com.example.askly.screens.SplashScreen
import com.example.askly.screens.StudentArchiveScreen
import com.example.askly.screens.StudentClassScreen
import com.example.askly.screens.StudentDashboardScreen
import com.example.askly.screens.StudentEditScreen
import com.example.askly.ui.theme.AsklyTheme
import com.example.askly.ui.theme.FontSizeSetting
import com.example.askly.ui.theme.ThemeSetting

@Composable
fun AppNavigation () {
    val navrouting = rememberNavController()
    val repository = AsklyRepository(LocalContext.current)
    val authrepo = AuthRepository()

    val asklyViewModel : AsklyViewModel = viewModel(
        factory = AsklyFactory(repository, authrepo)
    )

    val authViewModel : AuthViewModel = viewModel(
        factory = AsklyFactory(repository, authrepo)
    )

    val settings = asklyViewModel.settings.value

    AsklyTheme(
        themeSetting = ThemeSetting.values()[settings.themeIndex],
        fontSize = FontSizeSetting.values()[settings.textSizeIndex]
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            NavHost(
                navController = navrouting,
                startDestination = "splash",
                enterTransition = { fadeIn(animationSpec = tween(0)) },
                exitTransition = { fadeOut(animationSpec = tween(0)) },
                popEnterTransition = { fadeIn(animationSpec = tween(0)) },
                popExitTransition = { fadeOut(animationSpec = tween(0)) },
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
            ) {
                composable("splash") {
                    SplashScreen(navrouting, authViewModel)
                }
                composable("menu") {
                    MenuScreen(navrouting, authViewModel)
                }

                composable("settings") {
                    SettingsScreen(navrouting, asklyViewModel, authViewModel)
                }

//              Student Screens
                composable("studentDashboard") {
                    StudentDashboardScreen(navrouting, asklyViewModel, authViewModel)
                }
                composable("studentJoin") {
                    JoinClassroomScreen(navrouting, asklyViewModel)
                }
                composable("studentClass") {
                    StudentClassScreen(navrouting, asklyViewModel)
                }
                composable("studentEdit/{questionId}") {
                        backStackEntry ->
                    val id = backStackEntry.arguments
                        ?.getString("questionId") ?: ""
                    StudentEditScreen(id, navrouting, asklyViewModel)
                }
                composable("studentArchive") {
                    StudentArchiveScreen(navrouting, asklyViewModel)
                }

//              Professor Screens
                composable("signIn") {
                    SignInScreen(navrouting, authViewModel)
                }
                composable("professorDashboard") {
                    ProfessorDashboardScreen(navrouting, asklyViewModel, authViewModel)
                }
                composable("professorCreate") {
                    CreateClassroomScreen(navrouting, asklyViewModel, authViewModel)
                }
                composable("professorClass") {
                    ProfessorClassScreen(navrouting, asklyViewModel)
                }
                composable("professorArchive") {
                    ProfessorArchiveScreen(navrouting, asklyViewModel)
                }
            }
        }
    }
}