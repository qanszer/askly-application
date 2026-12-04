package com.example.askly.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.PersonPin
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Settings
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
import androidx.compose.material3.VerticalDivider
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.askly.data.viewmodel.AsklyViewModel
import com.example.askly.ui.theme.AsklyDimensions
import com.example.askly.ui.theme.CustomChoiceSwitch2
import com.example.askly.ui.theme.LocalAsklyTypography
import com.example.askly.ui.theme.QUESTION_SORTS
import com.example.askly.ui.theme.SortButton
import com.example.askly.ui.theme.sortQuestions
import com.example.askly.ui.theme.timeAgo
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentArchiveScreen (
    navController: NavController,
    asklyViewModel: AsklyViewModel
) {
    val context = LocalContext.current
    val dimensions = AsklyDimensions.current

    var selectedIndex by remember { mutableStateOf(0) }

    var showSheet by remember { mutableStateOf(false) }
    var selectedSort by remember { mutableStateOf("Newest") }

    val currentUid = asklyViewModel.currentUid.value

    val questions = asklyViewModel.questions.value
    val filtered = questions
        .filter {
            asklyViewModel.permissionsOf(it).canViewInArchive &&
                it.classroomId == asklyViewModel.selectedClassroomId
        }
        .filter { question ->
            when (selectedIndex) {
                1 -> question.deletedBy == currentUid
                2 -> question.deletedBy != currentUid
                else -> true
            }
        }
        .sortQuestions(selectedSort)
    var questionText by remember { mutableStateOf("") }

    val questionSize = filtered.size ?: 0
    val questionAmountLabel = "$questionSize ${
        if (questionSize == 1) "item"
        else "items"
    }"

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

        Column(
            modifier = Modifier
                .padding(horizontal = dimensions.screenPadding)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Mobile Development",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = LocalAsklyTypography.current.footnote,
                    )
                }
                Text(
                    text = "Archive",
                    color = MaterialTheme.colorScheme.onBackground,
                    style = LocalAsklyTypography.current.pageTitle,
                )
            }

            // Content area
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 18.dp),
                verticalArrangement = Arrangement.Top,
            ) {
                CustomChoiceSwitch2(
                    items = listOf("All", "Deleted by me", "By professor"),
                    selectedIndex = selectedIndex,
                    onItemSelected = { selectedIndex = it },
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    SortButton(
                        options = QUESTION_SORTS,
                        selected = selectedSort,
                        onSelect = { selectedSort = it },
                        showSheet = showSheet,
                        onShowSheetChange = { showSheet = it }
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = questionAmountLabel,
                            style = LocalAsklyTypography.current.footnote,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        VerticalDivider(
                            modifier = Modifier
                                .padding(horizontal = 12.dp)
                                .height(16.dp),
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                        Text(
                            text = "Empty",
                            style = LocalAsklyTypography.current.chip,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.clickable(
                                interactionSource = remember { MutableInteractionSource() },
                            ) {

                            }
                        )
                    }
                }
                LazyColumn(
                    modifier = Modifier
                        .padding(top = 36.dp)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(filtered) { questionList ->

                        val upvoteCountLabel = "${questionList.upvoteCount} ${
                            if (questionList.upvoteCount == 1) "upvote" else "upvotes"
                        }"
                        val deletedByMe =
                            questionList.deletedBy == asklyViewModel.currentUid.value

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
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxHeight(),
                                    verticalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row (
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(50),
                                            color = MaterialTheme.colorScheme.surfaceVariant,
                                            contentColor = MaterialTheme.colorScheme.onSurface,
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier.padding(
                                                    horizontal = 8.dp, vertical = 3.dp
                                                ),
                                            ) {
                                                Icon(
                                                    imageVector =
                                                        if (deletedByMe) Icons.Outlined.Person
                                                        else Icons.Outlined.PersonPin,
                                                    contentDescription = "You",
                                                    tint = MaterialTheme.colorScheme
                                                        .onSurface,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                                Spacer(modifier = Modifier.width(2.dp))
                                                Text(
                                                    text = if (deletedByMe) "Deleted by you"
                                                        else "Deleted by professor",
                                                    style = LocalAsklyTypography.current.
                                                    statLabel,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = timeAgo(
                                                questionList.submittedAt, now
                                            ),
                                            style = LocalAsklyTypography.current.statLabel,
                                            color  = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = questionList.questionText,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(bottom = 16.dp),
                                        style = LocalAsklyTypography.current.secondary,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                    HorizontalDivider(
                                        thickness = 1.dp,
                                        color = MaterialTheme.colorScheme.outline
                                    )
                                    Spacer(modifier = Modifier.height(14.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row {
                                            Icon(
                                                imageVector = Icons.Default.ArrowUpward,
                                                contentDescription = "Upvote",
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = upvoteCountLabel,
                                                style = LocalAsklyTypography.current.caption,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            if (deletedByMe) {
                                                Button(
                                                    colors = ButtonDefaults.buttonColors(
                                                        containerColor =
                                                            MaterialTheme.colorScheme.surfaceVariant,
                                                        contentColor =
                                                            MaterialTheme.colorScheme.onSurface
                                                    ),
                                                    onClick = {
                                                        asklyViewModel.restoreQuestion(
                                                            questionList.questionId
                                                        )
                                                    },
                                                    modifier = Modifier.height(36.dp),
                                                    contentPadding = PaddingValues(horizontal = 14.dp),
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Outlined.RestartAlt,
                                                        contentDescription = "Restore",
                                                        tint = MaterialTheme.colorScheme
                                                            .onSurface,
                                                        modifier = Modifier.size(20.dp)
                                                    )
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Text(
                                                        text = "Restore",
                                                        style = LocalAsklyTypography.current.
                                                        captionMedium,
                                                    )
                                                }
                                                Spacer(Modifier.width(10.dp))
                                            }
                                            CompositionLocalProvider(
                                                LocalMinimumInteractiveComponentEnforcement
                                                        provides false
                                            ) {
                                                IconButton(
                                                    onClick = {
                                                        asklyViewModel.deleteQuestion(
                                                            questionList.questionId
                                                        )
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
            Spacer( modifier = Modifier.height(30.dp))
        }
    }
}