package com.pe.authentication.screen.signin

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pe.common.ui.R
import com.pe.common.ui.components.ButtonType
import com.pe.common.ui.components.ComponentBasicTextField
import com.pe.common.ui.components.ComponentButton
import com.pe.common.ui.components.LogoLauncher
import com.pe.common.ui.enums.InputTypeEnum
import com.pe.common.ui.enums.SnackbarEnum
import com.pe.common.ui.theme.Dimens
import com.pe.common.ui.theme.YalaTheme
import com.pe.common.ui.uimodel.GlobalUiEvent
import com.pe.common.ui.uimodel.UiText

@Composable
fun SignInScreen(
    signInViewModel: SignInViewModel,
    onShowSnackBarMessage: (UiText, SnackbarEnum) -> Unit,
    onNavigateBack: () -> Unit,
    onGoToHome: () -> Unit
) {
    val email by signInViewModel.email.collectAsStateWithLifecycle()
    val password by signInViewModel.password.collectAsStateWithLifecycle()
    val rememberAccount by signInViewModel.rememberAccount.collectAsStateWithLifecycle()
    val isLoading by signInViewModel.isLoading.collectAsStateWithLifecycle()
    BackHandler {
        onNavigateBack()
    }
    LaunchedEffect(key1 = Unit) {
        signInViewModel.uiEvent.collect { event ->
            when (event) {
                is GlobalUiEvent.NavigateToHome -> onGoToHome()
                is GlobalUiEvent.ShowSnackbar -> onShowSnackBarMessage(event.message, event.type)
                else -> Unit
            }
        }
    }
    SignInContent(
        email = email,
        password = password,
        rememberAccount = rememberAccount,
        isLoading = isLoading,
        onEmailChange = {
            signInViewModel.email.value = it
        },
        onPasswordChange = {
            signInViewModel.password.value = it
        },
        onRememberAccountChange = {
            signInViewModel.rememberAccount.value = it
        },
        onSignIn = {
            signInViewModel.signIn()
        }
    )
}

@Composable
private fun SignInContent(
    email: String,
    password: String,
    rememberAccount: Boolean,
    isLoading: Boolean,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onRememberAccountChange: (Boolean) -> Unit,
    onSignIn: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(state = rememberScrollState())
                .padding(
                    horizontal = Dimens.Spacing.xl,
                    vertical = Dimens.Spacing.xxl
                ),
            verticalArrangement = Arrangement
                .spacedBy(space = Dimens.Spacing.md)
        ) {
            LogoLauncher(
                modifier = Modifier
                    .align(alignment = Alignment.CenterHorizontally)
                    .padding(bottom = Dimens.Spacing.xl)
            )
            ComponentBasicTextField(
                modifier = Modifier.fillMaxWidth(),
                textValue = email,
                textTitle = stringResource(id = R.string.txt_email),
                textPlaceHolder = stringResource(id = R.string.txt_enter_email),
                inputTypeEnum = InputTypeEnum.ALL,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                onValueChange = onEmailChange
            )
            ComponentBasicTextField(
                modifier = Modifier.fillMaxWidth(),
                textValue = password,
                textTitle = stringResource(id = R.string.txt_password),
                textPlaceHolder = stringResource(id = R.string.txt_enter_a_password_of_at_least_int_characters).format(8),
                inputTypeEnum = InputTypeEnum.PASSWORD,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        if (!isLoading) {
                            onSignIn()
                        }
                    }
                ),
                onValueChange = onPasswordChange
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = rememberAccount,
                    onCheckedChange = onRememberAccountChange
                )
                Text(
                    text = stringResource(id = R.string.txt_remember_my_account),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            ComponentButton(
                modifier = Modifier.fillMaxWidth(),
                textValue = stringResource(id = R.string.txt_sign_in),
                isEnabled = !isLoading,
                onClickBtn = onSignIn
            )
            ComponentButton(
                modifier = Modifier
                    .align(alignment = Alignment.CenterHorizontally),
                textValue = stringResource(id = R.string.txt_forgot_your_password),
                isEnabled = !isLoading,
                type = ButtonType.Tertiary,
                onClickBtn = {}
            )
        }
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .align(alignment = Alignment.Center)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SignInContentPreview() {
    YalaTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            SignInContent(
                email = "",
                password = "",
                rememberAccount = false,
                isLoading = false,
                onEmailChange = {},
                onPasswordChange = {},
                onRememberAccountChange = {},
                onSignIn = {}
            )
        }
    }
}
