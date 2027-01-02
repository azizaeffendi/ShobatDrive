package com.azizaeffendi.shobatdrive.presentation.onboarding.steps

import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.azizaeffendi.shobatdrive.presentation.components.sobat.Sobat
import com.azizaeffendi.shobatdrive.presentation.components.sobat.SobatMood
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.app_name
import com.azizaeffendi.shobatdrive.resources.onboarding_files_live_own_private
import com.azizaeffendi.shobatdrive.resources.onboarding_get_started
import org.jetbrains.compose.resources.stringResource
import com.azizaeffendi.shobatdrive.presentation.onboarding.components.OnboardingPage
import com.azizaeffendi.shobatdrive.presentation.onboarding.components.BigButton

@Composable
internal fun WelcomeStep(onContinue: () -> Unit) {
    OnboardingPage(
        title = stringResource(Res.string.app_name),
        description = stringResource(Res.string.onboarding_files_live_own_private),
        illustration = { Sobat(SobatMood.HAPPY, Modifier.width(SOBAT_WIDTH)) }
    ) {
        BigButton(label = stringResource(Res.string.onboarding_get_started), onClick = onContinue)
    }
}

private val SOBAT_WIDTH = 168.dp
