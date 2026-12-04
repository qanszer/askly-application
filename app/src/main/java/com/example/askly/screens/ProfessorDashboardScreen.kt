package com.example.askly.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.outlined.CheckBox
import androidx.compose.material.icons.outlined.MarkChatUnread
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.askly.data.viewmodel.AsklyViewModel
import com.example.askly.data.viewmodel.AuthViewModel
import com.example.askly.ui.theme.AsklyDimensions
import com.example.askly.ui.theme.CLASSROOM_SORTS
import com.example.askly.ui.theme.ClassroomIcon
import com.example.askly.ui.theme.LocalAsklyTypography
import com.example.askly.ui.theme.SortButton
import com.example.askly.ui.theme.sortClassrooms

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfessorDashboardScreen (
    navController: NavController,
    asklyViewModel: AsklyViewModel,
    authViewModel: AuthViewModel
) {
    val dimensions = AsklyDimensions.current
    val context = LocalContext.current;

    var showSheet by remember { mutableStateOf(false) }
    val blurRadius = if (showSheet) 4.dp else 0.dp
    var selectedSort by remember { mutableStateOf("Newest") }
    val sortedClassrooms = asklyViewModel.ownedClassrooms.sortClassrooms(selectedSort)

    val classroomSize = asklyViewModel.ownedClassrooms.size ?: 0
    val classroomAmountLabel = "$classroomSize ${
        if (classroomSize == 1) "classroom" 
            else "classrooms"
    }"

    val questions = asklyViewModel.questions.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .blur(blurRadius)
    ) {
        // Custom top bar
        Column(
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                CompositionLocalProvider(
                    LocalMinimumInteractiveComponentEnforcement provides false
                ) {
                    IconButton(
                        onClick = { navController.navigate("menu") },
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    IconButton(
                        onClick = {

                        },
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.CheckBox,
                            contentDescription = "Select",
                            tint = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.size(22.dp)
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
                    Spacer(modifier = Modifier.width(4.dp))
                }
            }
        }

        Column(
            modifier = Modifier.padding(horizontal = dimensions.screenPadding)
        ) {
            Column(
                modifier = Modifier
                    .padding(top = 8.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Prof. ${authViewModel.getLoginUsername() ?: ""}",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = LocalAsklyTypography.current.label,
                )
                Text(
                    text = "Classrooms",
                    style = LocalAsklyTypography.current.pageTitle,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            // Content area
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.Top,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // sort button
                    SortButton(
                        options = CLASSROOM_SORTS,
                        selected = selectedSort,
                        onSelect = { selectedSort = it },
                        showSheet = showSheet,
                        onShowSheetChange = { showSheet = it }
                    )
                    Text(
                        text = classroomAmountLabel,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = LocalAsklyTypography.current.footnote,
                    )
                }
                Spacer(modifier = Modifier.height(32.dp))
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(sortedClassrooms) { classList ->

                        val questionSize = questions.count {
                            !it.isDeleted && it.classroomId == classList.classroomId
                        }
                        val questionAmountLabel = "$questionSize ${
                            if (questionSize == 1) "question" else "questions"
                        }"

                        Card (
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface,
                                contentColor = MaterialTheme.colorScheme.onSurface,
                            ),
                            modifier = Modifier.clickable (
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                asklyViewModel.selectedClassroomId = classList.classroomId
                                navController.navigate("professorClass")
                            },
                            shape = RoundedCornerShape(22.dp),
                            border = BorderStroke(1.dp,
                                MaterialTheme.colorScheme.outline.copy(
                                    alpha = 0.2f
                                )),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 2.dp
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
                                            text = classList.classroomName,
                                            style = LocalAsklyTypography.current.cardTitle,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Text(
                                            text = classList.professorName.ifBlank {
                                                "Unknown professor"
                                            },
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            style = LocalAsklyTypography.current.footnote,
                                        )
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Outlined.MarkChatUnread,
                                                contentDescription = "Questions",
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Spacer( modifier = Modifier.width(4.dp))
                                            Text(
                                                text = questionAmountLabel,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                style = LocalAsklyTypography.current.caption,
                                            )
                                        }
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
                }
            }
            Spacer( modifier = Modifier.height(20.dp))

            // Bottom area
            Button(
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                onClick = { navController.navigate("professorCreate") },
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 5.dp
                )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Sort",
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer( modifier = Modifier.height(6.dp))
                    Text(
                        text = "New classroom",
                        style = LocalAsklyTypography.current.label,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
            Spacer( modifier = Modifier.height(20.dp))
        }
    }
}