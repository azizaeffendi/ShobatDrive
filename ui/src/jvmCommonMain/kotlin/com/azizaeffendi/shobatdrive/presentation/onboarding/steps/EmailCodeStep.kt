package com.azizaeffendi.shobatdrive.presentation.onboarding.steps

import androidx.compose.material.icons.Icons
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import com.azizaeffendi.shobatdrive.core.telegram.CodeDeliveryChannel
import com.azizaeffendi.shobatdrive.presentation.common.UiText
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.onboarding_code
import com.azizaeffendi.shobatdrive.resources.onboarding_email_code_title
import com.azizaeffendi.shobatdrive.resources.onboarding_verify
import org.jetbrains.compose.resources.stringResource
import com.azizaeffendi.shobatdrive.presentation.onboarding.components.OnboardingPage
import com.azizaeffendi.shobatdrive.presentation.onboarding.components.OnboardingField
import com.azizaeffendi.shobatdrive.presentation.onboarding.components.ErrorAndAction
import androidx.compose.material.icons.filled.Email

@Composable
internal fun EmailCodeStep(
    working: Boolean,
    error: UiText?,
    emailPattern: String,
    codeLength: Int?,
    onSubmit: (String) -> Unit
) {
    var code by rememberSaveable { mutableStateOf("") }

    OnboardingPage(
        icon = Icons.Filled.Email,
        title = stringResource(Res.string.onboarding_email_code_title),
        description = codeDeliveryText(CodeDeliveryChannel.EMAIL, emailPattern)
    ) {
        OnboardingField(
            value = code,
            onChange = { input ->
                code = input.filter(Char::isDigit).let {
                    if (codeLength != null) it.take(codeLength) else it
                }
            },
            label = stringResource(Res.string.onboarding_code),
            keyboardType = KeyboardType.NumberPassword,
            enabled = !working
        )

        ErrorAndAction(
            working = working,
            error = error,
            actionLabel = stringResource(Res.string.onboarding_verify),
            enabled = code.isNotBlank(),
            onAction = { onSubmit(code) }
        )
    }
}
