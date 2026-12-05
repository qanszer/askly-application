package com.example.askly.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Inventory2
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.askly.data.viewmodel.AsklyViewModel
import com.example.askly.ui.theme.AsklyDimensions
import com.example.askly.ui.theme.ClearAllButton
import com.example.askly.ui.theme.ConfirmSheet
import com.example.askly.ui.theme.LetterIcon
import com.example.askly.ui.theme.LocalAsklyTypography
import com.example.askly.ui.theme.QUESTION_SORTS
import com.example.askly.ui.theme.SortButton
import com.example.askly.ui.theme.sortQuestions
import com.example.askly.ui.theme.timeAgo
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfessorClassScreen (
    navController: NavController,
    asklyViewModel: AsklyViewModel
) {
    val context = LocalContext.current
    val dimensions = AsklyDimensions.current

    var selectedIndex by remember { mutableStateOf(0) }

    var questionText by remember { mutableStateOf("") }
    val maxCharacters = 250

    var showSortSheet by remember { mutableStateOf(false) }
    var showClearSheet by remember { mutableStateOf(false) }
    var pendingDeleteId by remember { mutableStateOf<String?>(null) }
    val blurRadius = if (showSortSheet || showClearSheet || pendingDeleteId != null) 4.dp
    else 0.dp

    val settings = asklyViewModel.settings.value
    var selectedSort by remember { mutableStateOf(settings.defaultSort) }

    val questions = asklyViewModel.questions.value
    val filtered = questions.filter {
        !it.isDeleted && it.classroomId == asklyViewModel.selectedClassroomId
    }.sortQuestions(selectedSort)
    val pendingCount = filtered.size ?: 0

    val classroom = asklyViewModel.ownedClassrooms.find {
        it.classroomId == asklyViewModel.selectedClassroomId
    }
    val joinCode = classroom?.joinCode ?: ""

    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(60_000)
            now = System.currentTimeMillis()
        }
    }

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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    IconButton(
                        onClick = { navController.navigate("professorArchive") },
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Inventory2,
                            contentDescription = "Archive",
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
                        text = classroom?.classroomName ?: "",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = LocalAsklyTypography.current.footnote,
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Questions",
                    color = MaterialTheme.colorScheme.onBackground,
                    style = LocalAsklyTypography.current.pageTitle,
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(top = 30.dp),
                verticalArrangement = Arrangement.Top,
            ) {
                Card (
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary,
                    ),
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    border = BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.outlineVariant.copy(
                            alpha = 0.2f)
                    ),
                ) {
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 20.dp, vertical = 18.dp)
                            .padding(bottom = 8.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Column (
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "JOIN CODE",
                                style = LocalAsklyTypography.current.micro,
                                letterSpacing = 3.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Row {
                                LetterIcon(text = joinCode.getOrNull(0)?.toString() ?: "")
                                Spacer(modifier = Modifier.width(6.dp))
                                LetterIcon(text = joinCode.getOrNull(1)?.toString() ?: "")
                                Spacer(modifier = Modifier.width(6.dp))
                                LetterIcon(text = joinCode.getOrNull(2)?.toString() ?: "")
                                Spacer(modifier = Modifier.width(6.dp))
                                LetterIcon(text = joinCode.getOrNull(3)?.toString() ?: "")
                            }
                        }
                        Button (
                            onClick = {
                                val clipboard = context.getSystemService(
                                    Context.CLIPBOARD_SERVICE) as ClipboardManager
                                clipboard.setPrimaryClip(ClipData.newPlainText(
                                    "Join code",
                                    joinCode)
                                )
                                Toast.makeText(
                                    context,
                                    "Code copied",
                                    Toast.LENGTH_SHORT
                                ).show()
                            },
                            modifier = Modifier.defaultMinSize(minWidth = 1.dp, minHeight = 1.dp),
                            shape = RoundedCornerShape(32.dp),
                            contentPadding = PaddingValues(vertical = 12.dp, horizontal = 16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.surfaceDim,
                                contentColor = MaterialTheme.colorScheme.surface
                            ),
                        ) {
                            Row {
                                Icon(
                                    imageVector = Icons.Default.ContentCopy,
                                    contentDescription = "Copy",
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Copy",
                                    style = LocalAsklyTypography.current.captionMedium,
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(30.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Pending",
                            style = LocalAsklyTypography.current.sectionTitle,
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "${pendingCount}",
                            style = LocalAsklyTypography.current.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Row{
                        // sort button
                        SortButton(
                            options = QUESTION_SORTS,
                            selected = selectedSort,
                            onSelect = { selectedSort = it },
                            showSheet = showSortSheet,
                            onShowSheetChange = { showSortSheet = it }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        // clear all questions button
                        Button(
                            border = BorderStroke(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.outline.copy(
                                    alpha = 0.2f
                                )
                            ),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.surface,
                                contentColor = MaterialTheme.colorScheme.onSurface
                            ),
                            onClick = { },
                            contentPadding = PaddingValues(horizontal = 20.dp),
                            elevation = ButtonDefaults.buttonElevation(
                                defaultElevation = 2.dp
                            )
                        ) {
                            Text(
                                text = "Select",
                                style = LocalAsklyTypography.current.captionMedium,
                            )
                        }
                    }
                }
                LazyColumn(
                    modifier = Modifier
                        .padding(top = 16.dp)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(filtered) { questionList ->

                        // question cards
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(24.dp),
                            border = BorderStroke(
                                1.dp,
                                MaterialTheme.colorScheme.outline.copy(
                                    alpha = 0.2f)
                            ),
                            color = MaterialTheme.colorScheme.surface,
                            shadowElevation = 1.dp
                        ) {
                            Row(
                                Modifier
                                    .height(IntrinsicSize.Min)
                                    .padding(18.dp),
                            ) {
                                // upvote button
                                Button (
                                    onClick = { },
                                    enabled = false,
                                    modifier = Modifier.defaultMinSize(
                                        minWidth = 1.dp, minHeight = 1.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    contentPadding = PaddingValues(
                                        vertical = 12.dp, horizontal = 14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                    ),
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ArrowUpward,
                                            contentDescription = "Upvote",
                                            tint = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.height(2.dp))
                                        Text(
                                            text = "${questionList.upvoteCount}",
                                            style = LocalAsklyTypography.current.count,
                                            color  = MaterialTheme.colorScheme.onSurface,
                                        )
                                    }
                                }
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight(),
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = questionList.questionText,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(start = 16.dp, bottom = 16.dp),
                                        style = LocalAsklyTypography.current.secondary,
                                    )
                                    Row(
                                        modifier = Modifier
                                            .padding(start = 16.dp)
                                            .fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.Bottom
                                    ) {
                                        Row {
                                            Surface(
                                                shape = RoundedCornerShape(50),
                                                color = MaterialTheme.colorScheme.surfaceVariant,
                                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                            ) {
                                                Text(
                                                    text = "Question",
                                                    style = LocalAsklyTypography.current.caption,
                                                    modifier = Modifier.padding(
                                                        horizontal = 8.dp, vertical = 2.dp
                                                    ),
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = timeAgo(
                                                    questionList.submittedAt, now
                                                ),
                                                style = LocalAsklyTypography.current.caption,
                                                color  = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                        CompositionLocalProvider(
                                            LocalMinimumInteractiveComponentEnforcement
                                                    provides false
                                        ) {
                                            IconButton(
                                                onClick = {
                                                    if (settings.confirmSingle) {
                                                        pendingDeleteId = questionList.questionId
                                                    } else {
                                                        asklyViewModel.deleteQuestion(
                                                            questionList.questionId
                                                        )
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
                    }
                }
            }

            // Bottom area
            Row(
                modifier = Modifier.padding(top = 20.dp, bottom = 10.dp)
            ) {
                ClearAllButton(
                    showSheet = showClearSheet,
                    onShowSheetChange = { showClearSheet = it },
                    onConfirm = {
                        filtered.toList().forEach {
                            asklyViewModel.deleteQuestion(it.questionId)
                        }
                    }
                )
            }
        }
    }

    pendingDeleteId?.let { id ->
        ConfirmSheet(
            title = "Delete this question?",
            message = "It moves to the archive, where you can restore it if needed.",
            confirmLabel = "Delete",
            onConfirm = { asklyViewModel.deleteQuestion(id) },
            onDismiss = { pendingDeleteId = null }
        )
    }
}