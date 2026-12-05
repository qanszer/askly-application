package com.example.askly.screens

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
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.NearMe
import androidx.compose.material.icons.outlined.Settings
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
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.askly.data.viewmodel.AsklyViewModel
import com.example.askly.ui.theme.AsklyDimensions
import com.example.askly.ui.theme.ConfirmSheet
import com.example.askly.ui.theme.CustomChoiceSwitch1
import com.example.askly.ui.theme.LocalAsklyTypography
import com.example.askly.ui.theme.QUESTION_SORTS
import com.example.askly.ui.theme.SortButton
import com.example.askly.ui.theme.sortQuestions
import com.example.askly.ui.theme.timeAgo
import kotlinx.coroutines.delay


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentClassScreen (
    navController: NavController,
    asklyViewModel: AsklyViewModel
) {
    val context = LocalContext.current;
    val dimensions = AsklyDimensions.current

    var selectedIndex by remember { mutableStateOf(0) }

    var questionText by remember { mutableStateOf("") }
    val maxCharacters = 250

    val remaining = maxCharacters - questionText.length
    val progress = questionText.length / maxCharacters.toFloat()

    var showSheet by remember { mutableStateOf(false) }
    var pendingDeleteId by remember { mutableStateOf<String?>(null) }
    val blurRadius = if (showSheet || pendingDeleteId != null) 4.dp else 0.dp

    val settings = asklyViewModel.settings.value
    var selectedSort by remember { mutableStateOf(settings.defaultSort) }

    val showOwnOnly = selectedIndex == 1
    val currentUid = asklyViewModel.currentUid.value

    val questions = asklyViewModel.questions.value
    val filtered = questions
        .filter { !it.isDeleted && it.classroomId == asklyViewModel.selectedClassroomId }
        .filter { question -> !showOwnOnly || question.authorId == currentUid }
        .sortQuestions(selectedSort)

    val classroom = asklyViewModel.joinedClassrooms.find {
        it.classroomId == asklyViewModel.selectedClassroomId
    }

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
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                CompositionLocalProvider(
                    LocalMinimumInteractiveComponentEnforcement provides false
                ) {
                    IconButton(
                        onClick = { navController.navigate("studentDashboard") },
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
                        onClick = { navController.navigate("studentArchive") },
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

        Column(
            modifier = Modifier.padding(horizontal = dimensions.screenPadding)
        ) {
            // Content area
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "${classroom?.classroomName ?: ""}  •  " +
                            (classroom?.joinCode ?: ""),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = LocalAsklyTypography.current.footnote,
                )
                Text(
                    text = "Ask anonymously",
                    style = LocalAsklyTypography.current.pageTitle,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.Top,
            ) {
                Spacer(modifier = Modifier.height(20.dp))

                // typing card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.1f)
                    ),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Row (
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(start = 10.dp, top = 8.dp)
                        ) {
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
                        TextField(
                            value = questionText,
                            onValueChange = { newValue ->
                                if (newValue.length <= maxCharacters) { questionText = newValue }
                            },
                            textStyle = LocalAsklyTypography.current.label,
                            placeholder = {
                                Text (
                                    "Type your question...",
                                    style = LocalAsklyTypography.current.label,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(
                                        alpha = 0.6f
                                    )
                                )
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
                                .heightIn(min = 80.dp),
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CircularProgressIndicator(
                                    progress = { progress },
                                    modifier = Modifier
                                        .padding(start = 8.dp)
                                        .size(16.dp),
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
                            Button(
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (questionText.isNotBlank())
                                            MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.primary.copy(
                                            alpha = 0.3f
                                        ),
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                onClick = {
                                    if (questionText.isNotBlank()) {
                                        asklyViewModel.addQuestion(questionText)
                                        questionText = ""
                                    }
                                },
                                contentPadding = PaddingValues(vertical = 0.dp, horizontal = 20.dp),
                            ) {
                                Text(
                                    text = "Send",
                                    style = LocalAsklyTypography.current.chip,
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.Outlined.NearMe,
                                    contentDescription = "Send",
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    CustomChoiceSwitch1(
                        items = listOf("All", "Own"),
                        selectedIndex = selectedIndex,
                        onItemSelected = { index ->
                            selectedIndex = index
                            when (index) {
                                0 -> {  }
                                1 -> {  }
                            }
                        }
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        // sort button
                        SortButton(
                            options = QUESTION_SORTS,
                            selected = selectedSort,
                            onSelect = { selectedSort = it },
                            showSheet = showSheet,
                            onShowSheetChange = { showSheet = it }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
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

                        var isEditing by remember(questionList.questionId) {
                            mutableStateOf(false)
                        }
                        var editedText by remember(questionList.questionId) {
                            mutableStateOf(questionList.questionText)
                        }

                        val hasUpvoted = asklyViewModel.permissionsOf(questionList).hasUpvoted
                        val isMine = asklyViewModel.permissionsOf(questionList).isAuthor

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
                                    onClick = {
                                        asklyViewModel.toggleUpvote(questionList.questionId)
                                    },
                                    modifier = Modifier.defaultMinSize(
                                        minWidth = 1.dp, minHeight = 1.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    contentPadding = PaddingValues(
                                        vertical = 12.dp, horizontal = 14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (hasUpvoted)
                                             MaterialTheme.colorScheme.primary
                                            else MaterialTheme.colorScheme.surfaceVariant,
                                        contentColor = if (hasUpvoted)
                                            MaterialTheme.colorScheme.onPrimary
                                        else MaterialTheme.colorScheme.onSurface,
                                    ),
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ArrowUpward,
                                            contentDescription = "Upvote",
//                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.height(2.dp))
                                        Text(
                                            text = "${questionList.upvoteCount}",
                                            style = LocalAsklyTypography.current.count,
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
                                            .padding(start =  16.dp, bottom = 16.dp),
                                        style = LocalAsklyTypography.current.secondary,
                                    )
                                    Row(
                                        modifier = Modifier
                                            .padding(start = 16.dp)
                                            .fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.Bottom
                                    ) {
                                        Row (
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Surface(
                                                shape = RoundedCornerShape(50),
                                                color = if (isMine)
                                                    MaterialTheme.colorScheme.primary
                                                    else MaterialTheme.colorScheme.surfaceVariant,
                                                contentColor = if (isMine)
                                                        MaterialTheme.colorScheme.onPrimary
                                                    else MaterialTheme.colorScheme.onSurfaceVariant,
                                            ) {
                                                Text(
                                                    text = if (isMine) "You" else "Others",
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
                                        if (isMine) {
                                            Row {
                                                CompositionLocalProvider(
                                                    LocalMinimumInteractiveComponentEnforcement
                                                            provides false
                                                ) {
                                                    IconButton(
                                                        onClick = {
                                                            navController.navigate(
                                                                "studentEdit/${questionList
                                                                    .questionId}"
                                                            )
                                                        },
                                                        modifier = Modifier.size(24.dp)
                                                    ) {
                                                        Icon(
                                                            imageVector = Icons.Outlined.Edit,
                                                            contentDescription = "Edit",
                                                            tint = MaterialTheme.colorScheme
                                                                .onSurfaceVariant,
                                                            modifier = Modifier.size(20.dp)
                                                        )
                                                    }
                                                }
                                                Spacer(Modifier.width(20.dp))
                                                CompositionLocalProvider(
                                                    LocalMinimumInteractiveComponentEnforcement
                                                            provides false
                                                ) {
                                                    IconButton(
                                                        onClick = {
                                                            if (settings.confirmSingle) {
                                                                pendingDeleteId =
                                                                    questionList.questionId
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
                }
            }
            Spacer(modifier = Modifier.height(30.dp))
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

