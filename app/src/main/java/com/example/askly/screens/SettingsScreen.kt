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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.outlined.Title
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.askly.data.viewmodel.AsklyViewModel
import com.example.askly.ui.theme.AsklyDimensions
import com.example.askly.ui.theme.CustomChoiceSwitch2
import com.example.askly.ui.theme.LocalAsklyTypography
import com.example.askly.ui.theme.SettingsIcon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen (
    navController: NavController,
    asklyViewModel: AsklyViewModel
) {
    val context = LocalContext.current
    val dimensions = AsklyDimensions.current

    var selectedIndexTheme by remember { mutableStateOf(0) }
    var selectedIndexText by remember { mutableStateOf(1) }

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

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp),
                verticalArrangement = Arrangement.Top,
            ) {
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
                                SettingsIcon(icon = Icons.Outlined.Title, description = "Text size")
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
            }
        }
    }
}