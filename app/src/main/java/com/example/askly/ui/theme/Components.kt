package com.example.askly.ui.theme

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.askly.data.model.ClassroomModel
import com.example.askly.data.model.QuestionModel
import com.example.askly.data.viewmodel.AuthViewModel
import kotlinx.coroutines.launch

@Composable
fun QuestionMarkIcon(modifier: Modifier = Modifier, fontSize: TextUnit = 18.sp) {
    Box(
        modifier = modifier
            .size(30.dp)
            .background(
                color = MaterialTheme.colorScheme.secondary,
                shape = RoundedCornerShape(8.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "?",
            color = MaterialTheme.colorScheme.onSecondary,
            fontSize = fontSize,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ClassroomIcon(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(50.dp)
            .background(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(10.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Outlined.Book,
            contentDescription = "Class",
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(28.dp)
        )
    }
}

@Composable
fun SettingsIcon(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    description: String? = null
) {
    Box(
        modifier = modifier
            .size(34.dp)
            .background(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(10.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = description,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
fun LetterIcon(modifier: Modifier = Modifier, text: String) {
    Box(
        modifier = modifier
            .width(50.dp)
            .height(65.dp)
            .background(
                color = MaterialTheme.colorScheme.surfaceDim,
                shape = RoundedCornerShape(14.dp)
            ),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = text,
            color = MaterialTheme.colorScheme.onPrimary,
            style = LocalAsklyTypography.current.pageTitle,
        )
    }
}

// Fit content width version
@Composable
fun CustomChoiceSwitch1(
    modifier: Modifier = Modifier,
    items: List<String>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit
) {
    Box(
        modifier = modifier
            .height(48.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(6.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, text ->
                val isSelected = selectedIndex == index

                Box(
                    modifier = Modifier
                        .wrapContentWidth()
                        .fillMaxHeight()
                        .clip(CircleShape)
                        .background(
                            if (isSelected) MaterialTheme.colorScheme.surface
                            else Color.Transparent
                        )
                        .padding(horizontal = 18.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onItemSelected(index) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = text,
                        color = if (isSelected) MaterialTheme.colorScheme.onSurface
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                        style = LocalAsklyTypography.current.captionMedium
                    )
                }
            }
        }
    }
}

// Max width version
@Composable
fun CustomChoiceSwitch2(
    modifier: Modifier = Modifier,
    items: List<String>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit
) {
    Row(
        modifier = modifier
            .height(48.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEachIndexed { index, text ->
            val isSelected = selectedIndex == index

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.surface
                        else Color.Transparent
                    )
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { onItemSelected(index) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = text,
                    color = if (isSelected) MaterialTheme.colorScheme.onSurface
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                    style = LocalAsklyTypography.current.captionMedium
                )
            }
        }
    }
}

// No label version
@Composable
fun CustomChoiceSwitch3(
    modifier: Modifier = Modifier,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    val trackWidth = 52.dp
    val trackHeight = 30.dp
    val gap = 4.dp
    val thumbSize = trackHeight - gap * 2

    val thumbOffset = if (checked) trackWidth - thumbSize - gap * 2 else 0.dp
    val trackColor = if (checked) MaterialTheme.colorScheme.primary
    else MaterialTheme.colorScheme.surfaceVariant

    Box(
        modifier = modifier
            .width(trackWidth)
            .height(trackHeight)
            .clip(CircleShape)
            .background(trackColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { onCheckedChange(!checked) }
            .padding(gap)
    ) {
        Box(
            modifier = Modifier
                .offset(x = thumbOffset)
                .size(thumbSize)
                .shadow(1.dp, CircleShape)
                .background(MaterialTheme.colorScheme.surface, CircleShape)
        )
    }
}

@Composable
fun InfoRow(icon: ImageVector, text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(Modifier.width(16.dp))
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onSurface,
            style = LocalAsklyTypography.current.footnote
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SortButton(
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit,
    showSheet: Boolean,
    onShowSheetChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    val scope = rememberCoroutineScope()

    Button(
        modifier = modifier,
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
        ),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        onClick = { onShowSheetChange(true) },
        contentPadding = PaddingValues(horizontal = 20.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
    ) {
        Icon(
            imageVector = Icons.Default.FilterList,
            contentDescription = "Sort",
            tint = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = selected,
            style = LocalAsklyTypography.current.captionMedium,
        )
    }

    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = { onShowSheetChange(false) },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
            dragHandle = { BottomSheetDefaults.DragHandle() }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 24.dp),
            ) {
                Text(
                    text = "Sort by",
                    style = LocalAsklyTypography.current.sectionTitle,
                )
                Spacer(Modifier.height(16.dp))
                options.forEach { option ->
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RectangleShape,
                        onClick = {
                            onSelect(option)
                            scope.launch { sheetState.hide() }.invokeOnCompletion {
                                onShowSheetChange(false)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        ),
                    ) {
                        Text(
                            text = option,
                            style = LocalAsklyTypography.current.secondary,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

val QUESTION_SORTS = listOf("Top", "Lowest", "Newest", "Oldest")
val CLASSROOM_SORTS = listOf("Newest", "Oldest", "A - Z", "Z - A")

fun List<QuestionModel>.sortQuestions(option: String): List<QuestionModel> = when (option) {
    "Top" -> sortedByDescending { it.upvoteCount }
    "Lowest" -> sortedBy { it.upvoteCount }
    "Newest" -> sortedByDescending { it.submittedAt }
    "Oldest" -> sortedBy { it.submittedAt }
    else -> this
}

fun List<ClassroomModel>.sortClassrooms(option: String): List<ClassroomModel> = when (option) {
    "Newest" -> sortedByDescending { it.createdAt }
    "Oldest" -> sortedBy { it.createdAt }
    "A - Z" -> sortedBy { it.classroomName.lowercase() }
    "Z - A" -> sortedByDescending { it.classroomName.lowercase() }
    else -> this
}

@Composable
private fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false,
) {
    var visible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        textStyle = LocalAsklyTypography.current.secondary,
        placeholder = {
            Text(
                text = placeholder,
                style = LocalAsklyTypography.current.secondary,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        },
        visualTransformation =
            if (isPassword && !visible) PasswordVisualTransformation()
                else VisualTransformation.None,
        trailingIcon = if (isPassword) {
            {
                IconButton(onClick = { visible = !visible }) {
                    Icon(
                        imageVector = if (visible) Icons.Outlined.VisibilityOff
                            else Icons.Outlined.Visibility,
                        contentDescription = if (visible) "Hide password"
                            else "Show password",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        } else null,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmailAccountSheet(
    viewModel: AuthViewModel,
    onDismiss: () -> Unit,
    onSuccess: () -> Unit,
) {
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)

    var selectedIndex by remember { mutableStateOf(0) }
    val isCreate = selectedIndex == 1

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val canSubmit = !isLoading && email.isNotBlank() && (
            if (isCreate) name.isNotBlank() && password.length >= 8
                else password.isNotBlank()
            )

    fun toast(message: String) {
        Toast.makeText(
            context,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }

    fun submit() {
        isLoading = true
        if (isCreate) {
            viewModel.registration(name.trim(), email.trim(), password) { success, result ->
                isLoading = false
                if (success) onSuccess()
                    else toast(result)
            }
        } else {
            viewModel.login(email.trim(), password) { success, _ ->
                isLoading = false
                if (success) onSuccess()
                    else toast("Invalid email or password")
            }
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        dragHandle = { BottomSheetDefaults.DragHandle() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 16.dp),
        ) {
            Text(
                text = "Email account",
                style = LocalAsklyTypography.current.sectionTitle,
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Use an email and password, no Google needed.",
                style = LocalAsklyTypography.current.footnote,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(16.dp))

            CustomChoiceSwitch2(
                modifier = Modifier.fillMaxWidth(),
                items = listOf("Sign in", "Create account"),
                selectedIndex = selectedIndex,
                onItemSelected = { selectedIndex = it }
            )
            Spacer(Modifier.height(16.dp))

            if (isCreate) {
                AuthTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = "Display name",
                )
                Spacer(Modifier.height(12.dp))
            }
            AuthTextField(
                value = email,
                onValueChange = { email = it },
                placeholder = "Email",
            )
            Spacer(Modifier.height(12.dp))
            AuthTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = "Password",
                isPassword = true,
            )
            if (isCreate) {
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "At least 8 characters.",
                    style = LocalAsklyTypography.current.caption,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
            Spacer(Modifier.height(16.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                enabled = canSubmit,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary,
                    disabledContainerColor = MaterialTheme.colorScheme.onSurfaceVariant
                        .copy(alpha = 0.55f),
                    disabledContentColor = MaterialTheme.colorScheme.surface
                ),
                onClick = { submit() }
            ) {
                Text(
                    text = if (isCreate) "Create account"
                        else "Sign in",
                    style = LocalAsklyTypography.current.bodyMedium,
                    modifier = Modifier.padding(6.dp)
                )
            }
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Accounts are stored securely with Firebase.",
                style = LocalAsklyTypography.current.caption,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmSheet(
    title: String,
    message: String,
    confirmLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        dragHandle = { BottomSheetDefaults.DragHandle() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
        ) {
            Text(
                text = title,
                style = LocalAsklyTypography.current.sectionTitle,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = message,
                style = LocalAsklyTypography.current.footnote,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(16.dp))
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
                    onClick = {
                        onDismiss()
                    }
                ) {
                    Text(
                        text = "Cancel",
                        style = LocalAsklyTypography.current.label,
                        modifier = Modifier.padding(6.dp)
                    )
                }
                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier.weight(1.6f),
                    onClick = {
                        onConfirm()
                        onDismiss()
                    }
                ) {
                    Text(
                        text = confirmLabel,
                        style = LocalAsklyTypography.current.label,
                        modifier = Modifier.padding(6.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ClearAllButton(
    showSheet: Boolean,
    onShowSheetChange: (Boolean) -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
    askConfirmation: Boolean = true,
) {
    Button(
        modifier = Modifier
            .fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        onClick = {
            if (askConfirmation) onShowSheetChange(true)
            else onConfirm()
        },
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 1.dp
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Outlined.Inventory2,
                contentDescription = "Clear",
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "Clear all questions",
                style = LocalAsklyTypography.current.label,
                modifier = Modifier.padding(8.dp)
            )
        }
    }

    if (showSheet) {
        ConfirmSheet(
            title = "Clear all questions?",
            message = "They move to the archive, where you can restore them if needed.",
            confirmLabel = "Clear",
            onConfirm = onConfirm,
            onDismiss = { onShowSheetChange(false) }
        )
    }
}

fun timeAgo(
    timestamp: Long,
    now: Long = System.currentTimeMillis()
): String {
    val diff = (now - timestamp).coerceAtLeast(0)
    val minutes = diff / 60_000
    val hours = minutes / 60
    val days = hours / 24

    return when {
        minutes < 1 -> "just now"
        minutes < 60 -> "${minutes}m ago"
        hours < 24 -> "${hours}h ago"
        days == 1L -> "a day ago"
        else -> "$days days ago"
    }
}