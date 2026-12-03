package com.example.askly.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ScreenSearchDesktop
import androidx.compose.material.icons.outlined.Title
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.askly.data.viewmodel.AsklyViewModel
import com.example.askly.data.viewmodel.AuthViewModel
import com.example.askly.ui.theme.AsklyDimensions
import com.example.askly.ui.theme.CustomChoiceSwitch2
import com.example.askly.ui.theme.CustomChoiceSwitch3
import com.example.askly.ui.theme.LocalAsklyTypography
import com.example.askly.ui.theme.SettingsIcon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen (
    navController: NavController,
    asklyViewModel: AsklyViewModel,
    authViewModel: AuthViewModel
) {
    val context = LocalContext.current
    val dimensions = AsklyDimensions.current

    var selectedIndexTheme by remember { mutableStateOf(0) }
    var selectedIndexText by remember { mutableStateOf(1) }
    var selectedIndexSort by remember { mutableStateOf(1) }

    var selectedIndexSingle by remember { mutableStateOf(false) }
    var selectedIndexMultiple by remember { mutableStateOf(true) }
    var selectedIndexClassrooms by remember { mutableStateOf(true) }

    var count by remember { mutableIntStateOf(10) }

    var isLoggedIn by remember { mutableStateOf(authViewModel.isLogin()) }
    var userEmail by remember { mutableStateOf(authViewModel.getLoginUser()) }
    var userDisplayName by remember { mutableStateOf(authViewModel.getLoginUsername()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
    )  {
        // Custom top bar
        Row(
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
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

        Column(
            modifier = Modifier
                .padding(horizontal = dimensions.screenPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Preferences",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = LocalAsklyTypography.current.footnote,
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Settings",
                    color = MaterialTheme.colorScheme.onBackground,
                    style = LocalAsklyTypography.current.pageTitle,
                )
            }

            // Content area
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(top = 20.dp),
                verticalArrangement = Arrangement.Top,
            ) {
                // Appearance section
                Text(
                    text = "APPEARANCE",
                    style = LocalAsklyTypography.current.micro,
                    letterSpacing = 2.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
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
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .padding(18.dp)
                            .fillMaxWidth(),
                    ) {
                        Row (
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            SettingsIcon(icon = Icons.Outlined.WbSunny, description = "Theme")
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "Theme",
                                style = LocalAsklyTypography.current.footnote,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        CustomChoiceSwitch2(
                            items = listOf("System", "Light", "Dark"),
                            selectedIndex = selectedIndexTheme,
                            onItemSelected = { selectedIndexTheme = it },
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        Row (
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                SettingsIcon(icon = Icons.Outlined.Title,
                                    description = "Text size")
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = "Text size",
                                    style = LocalAsklyTypography.current.footnote,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.Bottom,
                            ) {
                                Text(
                                    text = "A",
                                    style = LocalAsklyTypography.current.caption,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "A",
                                    style = LocalAsklyTypography.current.body,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "A",
                                    style = LocalAsklyTypography.current.fontPreview,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        CustomChoiceSwitch2(
                            items = listOf("Small", "Default", "Large"),
                            selectedIndex = selectedIndexText,
                            onItemSelected = { selectedIndexText = it },
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Card (
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            ),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp,
                                MaterialTheme.colorScheme.outline.copy(
                                    alpha = 0.2f
                                )),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 1.dp
                            ),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp)
                            ) {
                                Text(
                                    text = "This is a preview for the text size of the class" +
                                            " questions to use for reference.",
                                    style = LocalAsklyTypography.current.secondary,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))

                // Questions section
                Text(
                    text = "QUESTIONS",
                    style = LocalAsklyTypography.current.micro,
                    letterSpacing = 2.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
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
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .padding(18.dp)
                            .fillMaxWidth(),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            SettingsIcon(icon = Icons.Outlined.FilterList, description = "Sort")
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Default sort",
                                    style = LocalAsklyTypography.current.footnote,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Applied when you open a classroom",
                                    style = LocalAsklyTypography.current.caption,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        CustomChoiceSwitch2(
                            items = listOf("Top", "Newest", "Oldest"),
                            selectedIndex = selectedIndexSort,
                            onItemSelected = { selectedIndexSort = it },
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                SettingsIcon(icon = Icons.Outlined.VerifiedUser, description = "Spam")
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = "Spam threshold",
                                        style = LocalAsklyTypography.current.footnote,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Max per student every 10min",
                                        style = LocalAsklyTypography.current.caption,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 16.dp,
                                        vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    Text(
                                        text = "−",
                                        style = LocalAsklyTypography.current.label,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.clickable(
                                            enabled = count > 0,
                                            interactionSource = remember {
                                                MutableInteractionSource()
                                            },
                                            indication = null
                                        ) { count-- }
                                    )
                                    Text(
                                        text = count.toString(),
                                        style = LocalAsklyTypography.current.label,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "+",
                                        style = LocalAsklyTypography.current.label,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.clickable(
                                            interactionSource = remember {
                                                MutableInteractionSource()
                                            },
                                            indication = null
                                        ) { count++ }
                                    )
                                }
                            }
                        }
                    }
                }
                Spacer( modifier = Modifier.height(32.dp))

                // Are you sure prompts section
                Text(
                    text = "\"ARE YOU SURE?\" PROMPTS",
                    style = LocalAsklyTypography.current.micro,
                    letterSpacing = 2.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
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
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .padding(18.dp)
                            .fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                SettingsIcon(icon = Icons.Outlined.ChatBubbleOutline,
                                    description = "Chat Bubble")
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = "Single question",
                                        style = LocalAsklyTypography.current.footnote,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Delete, edit, or remove one",
                                        style = LocalAsklyTypography.current.caption,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            CustomChoiceSwitch3(
                                checked = selectedIndexSingle,
                                onCheckedChange = { selectedIndexSingle = it }
                            )
                        }
                        Spacer(modifier = Modifier.height(18.dp))
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                SettingsIcon(icon = Icons.Outlined.ContentCopy,
                                    description = "Multiple")
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = "Multiple questions",
                                        style = LocalAsklyTypography.current.footnote,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Multiselect and remove all",
                                        style = LocalAsklyTypography.current.caption,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            CustomChoiceSwitch3(
                                checked = selectedIndexMultiple,
                                onCheckedChange = { selectedIndexMultiple = it }
                            )
                        }
                        Spacer(modifier = Modifier.height(18.dp))
                        HorizontalDivider(
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outline
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                SettingsIcon(icon = Icons.Outlined.ScreenSearchDesktop,
                                    description = "Classrooms")
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = "Classrooms",
                                        style = LocalAsklyTypography.current.footnote,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Leaving or deleting classrooms",
                                        style = LocalAsklyTypography.current.caption,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            CustomChoiceSwitch3(
                                checked = selectedIndexClassrooms,
                                onCheckedChange = { selectedIndexClassrooms = it }
                            )
                        }
                    }
                }
                Spacer( modifier = Modifier.height(32.dp))

                // Account section
                Text(
                    text = "ACCOUNT",
                    style = LocalAsklyTypography.current.micro,
                    letterSpacing = 2.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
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
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .padding(18.dp)
                            .fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                SettingsIcon(
                                    icon = Icons.Outlined.Person,
                                    description = "Account",
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = if (isLoggedIn) (userDisplayName ?: "Signed in")
                                            else "Not signed in",
                                        style = LocalAsklyTypography.current.footnote,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        overflow = TextOverflow.Ellipsis,
                                        maxLines = 1
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = if (isLoggedIn) (userEmail ?:
                                                "Only needed to create classrooms")
                                            else "Only needed to create classrooms",
                                        style = LocalAsklyTypography.current.caption,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        overflow = TextOverflow.Ellipsis,
                                        maxLines = 1
                                    )
                                }
                            }
                            Button(
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                onClick = {
                                    if (isLoggedIn) {
                                        navController.navigate("menu") {
                                            popUpTo(0) { inclusive = true }
                                        }
                                        authViewModel.logout()
                                        isLoggedIn = false
                                        userEmail = null
                                    } else {
                                        navController.navigate("signIn")
                                    }
                                },
                                contentPadding = PaddingValues(horizontal = 16.dp),
                                modifier = Modifier
                                    .height(36.dp)
//                                    .align(Alignment.CenterHorizontally)
                            ) {
                                Text(
                                    text = if (isLoggedIn) "Log out" else "Sign in",
                                    style = LocalAsklyTypography.current.statLabel,
                                )
                            }
                        }
//                        Spacer(modifier = Modifier.height(16.dp))

                    }
                }
                Spacer( modifier = Modifier.height(52.dp))
            }
            Spacer( modifier = Modifier.height(20.dp))
        }
    }
}