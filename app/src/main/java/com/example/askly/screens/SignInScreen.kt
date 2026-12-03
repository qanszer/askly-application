package com.example.askly.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalMinimumInteractiveComponentEnforcement
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.askly.data.viewmodel.AuthViewModel
import com.example.askly.ui.theme.AsklyDimensions
import com.example.askly.ui.theme.EmailAccountSheet
import com.example.askly.ui.theme.InfoRow
import com.example.askly.ui.theme.LocalAsklyTypography
import com.example.askly.ui.theme.QuestionMarkIcon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignInScreen (
    navController: NavController,
    authViewModel: AuthViewModel
) {
    val dimensions = AsklyDimensions.current
    var showSheet by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .blur(if (showSheet) 4.dp else 0.dp)
    ) {
        // Custom top bar
        Row(
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CompositionLocalProvider(
                LocalMinimumInteractiveComponentEnforcement provides false) {
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBackIosNew,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        Column(
            modifier = Modifier.padding(horizontal = dimensions.screenPadding)
        ) {
            // Content area
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.Center,
            ) {
                QuestionMarkIcon(
                    modifier = Modifier.size(80.dp),
                    fontSize = 55.sp
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Sign in to create a classroom",
                    style = LocalAsklyTypography.current.signInTitle,
                    letterSpacing = (-0.8).sp,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Only professors need an account. It ties each classroom " +
                            "and its join code to you, so nobody else can moderate your " +
                            "questions.",
                    style = LocalAsklyTypography.current.body,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(30.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.1f)
                    ),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 1.dp
                ) {
                    Column {
                        InfoRow(Icons.Outlined.VisibilityOff, "Students stay fully anonymous")
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                        InfoRow(Icons.Outlined.Person, "We only read your name and email")
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                        InfoRow(Icons.Outlined.Groups, "Joining a class never needs login")
                    }
                }
            }

            // Bottom area
            Button(
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                ),
                onClick = { navController.navigate("professorDashboard") }
            ) {
                Text(
                    text = "Continue with Google",
                    style = LocalAsklyTypography.current.bodyMedium,
                    modifier = Modifier.padding(6.dp)
                )
            }
            Spacer( modifier = Modifier.height(8.dp))
            Button(
                modifier = Modifier.fillMaxWidth(),
                border = BorderStroke(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 1.dp,
                    pressedElevation = 2.dp
                ),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ),
                onClick = { showSheet = true }
            ) {
                Text(
                    text = "Continue with email",
                    style = LocalAsklyTypography.current.bodyMedium,
                    modifier = Modifier.padding(6.dp)
                )
            }
            Spacer( modifier = Modifier.height(20.dp))
        }
    }
    if (showSheet) {
        EmailAccountSheet(
            viewModel = authViewModel,
            onDismiss = { showSheet = false },
            onSuccess = {
                showSheet = false
                navController.navigate("professorDashboard")
            }
        )
    }
}