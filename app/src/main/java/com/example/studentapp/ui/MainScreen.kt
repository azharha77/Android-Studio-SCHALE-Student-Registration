package com.example.studentapp.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.studentapp.R
import com.example.studentapp.data.Siswa
import com.example.studentapp.ui.theme.ShittimBackgroundBottom
import com.example.studentapp.ui.theme.ShittimBackgroundTop
import com.example.studentapp.ui.theme.ShittimPrimary
import com.example.studentapp.viewmodel.StudentViewModel

@Composable
fun MainScreen(viewModel: StudentViewModel) {
    var currentScreen by remember { mutableStateOf("home") }
    var selectedSiswa by remember { mutableStateOf<Siswa?>(null) }

    Scaffold(
        containerColor = Color.Transparent,
        floatingActionButton = {
            if (currentScreen == "home") {
                FloatingActionButton(
                    onClick = { currentScreen = "register" },
                    containerColor = ShittimPrimary,
                    contentColor = Color.White,
                    shape = RoundedCornerShape(18.dp),
                    elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 8.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.person_add_24px),
                        contentDescription = "Register Student"
                    )
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            ShittimBackgroundTop,
                            Color(0xFFDFF5FF),
                            ShittimBackgroundBottom
                        )
                    )
                )
                .padding(padding)
        ) {
            Surface(modifier = Modifier.fillMaxSize(), color = Color.Transparent) {
                AnimatedContent(
                    targetState = currentScreen,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "ScreenTransition"
                ) { screen ->
                    when (screen) {
                        "home" -> HomeScreen(
                            viewModel = viewModel,
                            onEdit = { siswa ->
                                selectedSiswa = siswa
                                currentScreen = "edit"
                            }
                        )
                        "register" -> RegisterScreen(
                            viewModel = viewModel,
                            onBack = { currentScreen = "home" }
                        )
                        "edit" -> selectedSiswa?.let {
                            EditScreen(
                                viewModel = viewModel,
                                siswa = it,
                                onBack = {
                                    currentScreen = "home"
                                    selectedSiswa = null
                                }
                            )
                        } ?: run { currentScreen = "home" }
                    }
                }
            }
        }
    }
}
