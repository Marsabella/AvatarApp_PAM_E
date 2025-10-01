package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class Avatar : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AvatarAppTheme {
                AvatarScreen()
            }
        }
    }
}

@Composable
fun AvatarAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFFE91E63),
            background = Color(0xFFFFC0CB)
        ),
        content = content
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarScreen() {
    var showBrow by remember { mutableStateOf(true) }
    var showEye by remember { mutableStateOf(true) }
    var showNose by remember { mutableStateOf(true) }
    var showMouth by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "AvatarApp",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE91E63)
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFFC0CB))
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Avatar Container - Full Width
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .aspectRatio(0.75f)
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                AvatarComposite(
                    showBrow = showBrow,
                    showEye = showEye,
                    showNose = showNose,
                    showMouth = showMouth
                )
            }

            // Control Panel - Horizontal Layout
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AvatarCheckbox(
                    label = "Brow",
                    checked = showBrow,
                    onCheckedChange = { showBrow = it }
                )

                AvatarCheckbox(
                    label = "Eye",
                    checked = showEye,
                    onCheckedChange = { showEye = it }
                )

                AvatarCheckbox(
                    label = "Nose",
                    checked = showNose,
                    onCheckedChange = { showNose = it }
                )

                AvatarCheckbox(
                    label = "Mouth",
                    checked = showMouth,
                    onCheckedChange = { showMouth = it }
                )
            }
        }
    }
}

@Composable
fun AvatarComposite(
    showBrow: Boolean,
    showEye: Boolean,
    showNose: Boolean,
    showMouth: Boolean
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Base face (always visible)
        Image(
            painter = painterResource(id = R.drawable.face_0004),
            contentDescription = "Face Base",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Fit
        )

        // Eyebrows
        if (showBrow) {
            Image(
                painter = painterResource(id = R.drawable.face_0001),
                contentDescription = "Eyebrows",
                modifier = Modifier
                    .fillMaxWidth(0.62f)
                    .offset(y = (-38).dp),
                contentScale = ContentScale.Fit
            )
        }

        // Eyes
        if (showEye) {
            Image(
                painter = painterResource(id = R.drawable.face_0003),
                contentDescription = "Eyes",
                modifier = Modifier
                    .fillMaxWidth(0.58f)
                    .offset(y = (-7).dp),
                contentScale = ContentScale.Fit
            )
        }

        // Nose
        if (showNose) {
            Image(
                painter = painterResource(id = R.drawable.face_0002),
                contentDescription = "Nose",
                modifier = Modifier
                    .size(50.dp)
                    .offset(y = 35.dp),
                contentScale = ContentScale.Fit
            )
        }

        // Mouth
        if (showMouth) {
            Image(
                painter = painterResource(id = R.drawable.face_0000),
                contentDescription = "Mouth",
                modifier = Modifier
                    .size(90.dp)
                    .offset(y = 80.dp),
                contentScale = ContentScale.Fit
            )
        }
    }
}

@Composable
fun AvatarCheckbox(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.offset(y = (-35).dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.size(40.dp),
            colors = CheckboxDefaults.colors(
                checkedColor = Color(0xFFFF9800),
                uncheckedColor = Color.Gray
            )
        )

        Text(
            text = label,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
    }
}

// ===== PREVIEW FUNCTIONS =====

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AvatarScreenPreview() {
    AvatarAppTheme {
        AvatarScreen()
    }
}