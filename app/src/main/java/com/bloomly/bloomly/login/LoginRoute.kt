package com.bloomly.bloomly.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bloomly.bloomly.MainApplication
import com.bloomly.bloomly.profile.ProfileScreen
import com.bloomly.bloomly.profile.ProfileViewModel

@Composable
fun LoginRoute(
    onSubmit: () -> Unit,
    onRegister: () -> Unit = {},
    onBack: () -> Unit = {}
) {
    val viewModel: ProfileViewModel = hiltViewModel()

    LoginScreen(
        onSubmit = onSubmit,
        onRegister = onRegister,
        onBack = onBack,
        onLogin = viewModel::onLogin
    )
}