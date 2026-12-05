package com.example.askly.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalMinimumInteractiveComponentEnforcement
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.askly.data.viewmodel.AsklyViewModel
import com.example.askly.ui.theme.AsklyDimensions
import com.example.askly.ui.theme.ConfirmSheet
import com.example.askly.ui.theme.LocalAsklyTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentEditScreen(
    id: String,
    navController: NavController,
    asklyViewModel: AsklyViewModel
) {
    val dimensions = AsklyDimensions.current
    val context = LocalContext.current;

    val questions = asklyViewModel.questions.value

    val questionData = questions.find { it.questionId == id }

    var question by remember { mutableStateOf("") }
    var isLoaded by remember { mutableStateOf(false) }
    LaunchedEffect(questionData) {
        if (!isLoaded && questionData != null) {
            question = questionData.questionText
            isLoaded = true
        }
    }
    val maxCharacters = 250

    // circle for letters left
    val remaining = maxCharacters - question.length
    val progress = question.length / maxCharacters.toFloat()

    val originalText = questionData?.questionText ?: ""

    val settings = asklyViewModel.settings.value
    var showDeleteSheet by remember { mutableStateOf(false) }
    var showSaveSheet by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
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
        }

        Column(
            modifier = Modifier.padding(horizontal = dimensions.screenPadding)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Mobile Development",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = LocalAsklyTypography.current.label,
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Edit question",
                    color = MaterialTheme.colorScheme.onBackground,
                    style = LocalAsklyTypography.current.pageTitle,
                )
            }

            // Content area
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(top = 32.dp),
                verticalArrangement = Arrangement.Top,
            ) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f)
                    ),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Column(
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Row (
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 10.dp, top = 8.dp, end = 10.dp)
                        ) {
                            Row{
                                Icon(
                                    imageVector = Icons.Outlined.VisibilityOff,
                                    contentDescription = "Anonymous",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text (
                                    "Posting anonymously",
                                    style = LocalAsklyTypography.current.caption,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Row {
                                Icon(
                                    imageVector = Icons.Default.ArrowUpward,
                                    contentDescription = "Upvote",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "0 upvotes",
                                    style = LocalAsklyTypography.current.caption,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        TextField(
                            value = question,
                            { newValue ->
                                if (newValue.length <= maxCharacters) { question = newValue }
                            },
                            maxLines = 4,
                            singleLine = false,
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                disabledContainerColor = Color.Transparent,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 150.dp),
                            textStyle = LocalAsklyTypography.current.inputLarge,
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp)
                                .padding(bottom = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                CircularProgressIndicator(
                                    progress = { progress },
                                    modifier = Modifier.size(16.dp),
                                    strokeWidth = 2.dp,
                                    color = if (remaining <= 20) MaterialTheme.colorScheme.error
                                    else MaterialTheme.colorScheme.onSurfaceVariant,
                                    trackColor = MaterialTheme.colorScheme.primary.copy(
                                        alpha = 0.2f),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = remaining.toString() + " letters left",
                                    style = LocalAsklyTypography.current.caption,
                                    color = if (remaining <= 20) MaterialTheme.colorScheme.error
                                    else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Row {
                                CompositionLocalProvider(
                                    LocalMinimumInteractiveComponentEnforcement
                                            provides false
                                ) {
                                    IconButton(
                                        onClick = {
                                            if (settings.confirmSingle) {
                                                showDeleteSheet = true
                                            } else {
                                                asklyViewModel.deleteQuestion(id)
                                                navController.popBackStack()
                                            }
                                        },
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.Delete,
                                            contentDescription = "Delete",
                                            tint = MaterialTheme.colorScheme
                                                .onSurfaceVariant,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(18.dp))
                AnimatedVisibility(visible = isLoaded && question != originalText) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(bottom = 6.dp)
                                .padding(horizontal = 18.dp, vertical = 14.dp),
                        ) {
                            Text(
                                text = "ORIGINAL",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = LocalAsklyTypography.current.caption,
                                letterSpacing = 1.5.sp,
                                fontWeight = FontWeight.Medium,
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = originalText,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = LocalAsklyTypography.current.footnote,
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.Top,
                    modifier = Modifier.padding(vertical = 14.dp, horizontal = 14.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = "Guideline",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "You can edit at anytime. Edits stay anonymous " +
                                "and keep their upvotes.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = LocalAsklyTypography.current.caption,
                    )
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
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(
                            alpha = 0.4f
                        )
                    ),
                    modifier = Modifier.weight(0.9f),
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
                        containerColor = if (isLoaded && question != originalText)
                                MaterialTheme.colorScheme.secondary
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSecondary
                    ),
                    modifier = Modifier.weight(1.6f),
                    onClick = {
                        if (settings.confirmSingle) {
                            showSaveSheet = true
                        } else {
                            asklyViewModel.updateQuestion(
                                id,
                                question
                            )
                            navController.popBackStack()
                        }
                    }
                ) {
                    Text(
                        text = "Save changes",
                        style = LocalAsklyTypography.current.label,
                        modifier = Modifier.padding(6.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }

    if (showDeleteSheet) {
        ConfirmSheet(
            title = "Delete this question?",
            message = "It moves to the archive, where you can restore it if needed.",
            confirmLabel = "Delete",
            onConfirm = {
                asklyViewModel.deleteQuestion(id)
                navController.popBackStack()
            },
            onDismiss = { showDeleteSheet = false }
        )
    }

    if (showSaveSheet) {
        ConfirmSheet(
            title = "Save changes?",
            message = "Your question will be updated for everyone in the class.",
            confirmLabel = "Save",
            onConfirm = {
                asklyViewModel.updateQuestion(
                    id,
                    question
                )
                navController.popBackStack()
            },
            onDismiss = { showSaveSheet = false }
        )
    }
}