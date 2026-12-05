package com.example.askly.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Cached
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalMinimumInteractiveComponentEnforcement
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.askly.data.viewmodel.AsklyViewModel
import com.example.askly.data.viewmodel.AuthViewModel
import com.example.askly.ui.theme.AsklyDimensions
import com.example.askly.ui.theme.ClassroomIcon
import com.example.askly.ui.theme.LetterIcon
import com.example.askly.ui.theme.LocalAsklyTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateClassroomScreen (
    navController: NavController,
    asklyViewModel: AsklyViewModel,
    authViewModel: AuthViewModel
) {
    val context = LocalContext.current
    val dimensions = AsklyDimensions.current

    var classroomName by remember { mutableStateOf("") }
    var professorName by remember {
        mutableStateOf(authViewModel.getLoginUsername() ?: "")
    }
    var joinCode by remember { mutableStateOf(asklyViewModel.generateJoinCode()) }

    val maxCharacters = 40

    val remainingCharactersClassroom = maxCharacters - classroomName.length
    val progressCharactersClassroom = classroomName.length / maxCharacters.toFloat()

    val remainingCharactersProfessor = maxCharacters - professorName.length
    val progressCharactersProfessor = professorName.length / maxCharacters.toFloat()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
    ) {
        // Custom top bar
        Row(
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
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
                IconButton(
                    onClick = { navController.navigate("settings") },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Settings,
                        contentDescription = "Settings",
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }

        // Content area
        Column(
            modifier = Modifier.padding(horizontal = dimensions.screenPadding)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Professor",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = LocalAsklyTypography.current.footnote,
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "New Classroom",
                    color = MaterialTheme.colorScheme.onBackground,
                    style = LocalAsklyTypography.current.pageTitle,
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(top = 20.dp),
                verticalArrangement = Arrangement.Top,
            ) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary,
                    ),
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    border = BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.outlineVariant.copy(
                            alpha = 0.2f
                        )
                    ),
                ) {
                    Column(
                        modifier = Modifier
                            .padding(22.dp)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "JOIN CODE",
                            style = LocalAsklyTypography.current.micro,
                            letterSpacing = 3.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        Row {
                            LetterIcon(text = joinCode[0].toString(), modifier = Modifier.width(60.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            LetterIcon(text = joinCode[1].toString(), modifier = Modifier.width(60.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            LetterIcon(text = joinCode[2].toString(), modifier = Modifier.width(60.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            LetterIcon(text = joinCode[3].toString(), modifier = Modifier.width(60.dp))
                        }
                        Spacer(modifier = Modifier.height(18.dp))
                        Button(
                            onClick = {
                                joinCode = asklyViewModel.generateJoinCode()
                            },
                            modifier = Modifier.defaultMinSize(minWidth = 1.dp, minHeight = 1.dp),
                            shape = RoundedCornerShape(32.dp),
                            contentPadding = PaddingValues(vertical = 10.dp, horizontal = 16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.surfaceDim,
                                contentColor = MaterialTheme.colorScheme.surface
                            ),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ){
                                Icon(
                                    imageVector = Icons.Default.Cached,
                                    contentDescription = "Generate",
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Generate another",
                                    style = LocalAsklyTypography.current.captionMedium,
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Subject / class name",
                    style = LocalAsklyTypography.current.label,
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = classroomName,
                    onValueChange = { if (it.length <= maxCharacters) classroomName = it },
                    placeholder = { Text(
                        text = "e.g. Mobile Development",
                        style = LocalAsklyTypography.current.secondary,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(
                            alpha = 0.6f
                        )
                    ) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    textStyle = LocalAsklyTypography.current.label,
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    )
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Shorten long class names with an acronym.",
                        style = LocalAsklyTypography.current.caption,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = remainingCharactersClassroom.toString() + "/40",
                        style = LocalAsklyTypography.current.caption,
                        color = if (remainingCharactersClassroom <= 5)
                                MaterialTheme.colorScheme.error
                            else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Display name",
                    style = LocalAsklyTypography.current.label,
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = professorName,
                    onValueChange = { if (it.length <= maxCharacters) professorName = it },
                    placeholder = { Text(
                        text = "e.g. Best Prof. Amado Sapit",
                        style = LocalAsklyTypography.current.secondary,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(
                            alpha = 0.6f
                        )
                    )},
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    textStyle = LocalAsklyTypography.current.label,
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    )
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Shown to students so they know whose room they joined.",
                        style = LocalAsklyTypography.current.caption,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(30.dp))
                Text(
                    text = "STUDENT PREVIEW",
                    style = LocalAsklyTypography.current.micro,
                    letterSpacing = 2.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Card (
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurface,
                    ),
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.dp,
                        MaterialTheme.colorScheme.outline.copy(
                            alpha = 0.2f
                        )),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 1.dp
                    ),
                ) {
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 18.dp, vertical = 16.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            ClassroomIcon()
                            Spacer( modifier = Modifier.width(18.dp))
                            Column ( verticalArrangement = Arrangement.spacedBy(4.dp) ) {
                                Text(
                                    text = classroomName.ifEmpty { "Class name" },
                                    style = LocalAsklyTypography.current.cardTitle,
                                    color = if (classroomName.isEmpty()) {
                                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    }
                                )
                                Text(
                                    text = professorName.ifEmpty { "Professor name" },
                                    color = if (professorName.isEmpty()) {
                                        MaterialTheme.colorScheme.onSurfaceVariant.copy(
                                            alpha = 0.4f)
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    style = LocalAsklyTypography.current.footnote,
                                )
                            }
                        }
                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = "Sort",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // Bottom area
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    border = BorderStroke(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.outline
                    ),
                    modifier = Modifier.weight(0.8f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    ),
                    onClick = { navController.popBackStack() }
                ) {
                    Text(
                        text = "Cancel",
                        style = LocalAsklyTypography.current.label,
                        modifier = Modifier.padding(6.dp)
                    )
                }
                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (classroomName.isNotEmpty() &&
                                professorName.isNotEmpty())
                            MaterialTheme.colorScheme.secondary
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSecondary
                    ),
                    modifier = Modifier.weight(1.7f),
                    onClick = {
                        if (classroomName.isNotEmpty() && professorName.isNotEmpty()) {
                            asklyViewModel.createClassroom(
                                classroomName,
                                professorName,
                                joinCode
                            ) { navController.popBackStack() }
                        }
                    }
                ) {
                    Text(
                        text = "Create classroom",
                        style = LocalAsklyTypography.current.label,
                        modifier = Modifier.padding(6.dp)
                    )
                }
            }
            Spacer( modifier = Modifier.height(20.dp))
        }
    }
}