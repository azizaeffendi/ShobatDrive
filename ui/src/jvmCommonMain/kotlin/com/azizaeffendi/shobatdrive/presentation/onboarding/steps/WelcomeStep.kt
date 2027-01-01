package com.azizaeffendi.shobatdrive.presentation.onboarding.steps

import androidx.compose.runtime.Composable
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.app_name
import com.azizaeffendi.shobatdrive.resources.ic_launcher_monochrome
import com.azizaeffendi.shobatdrive.resources.onboarding_files_live_own_private
import com.azizaeffendi.shobatdrive.resources.onboarding_get_started
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import com.azizaeffendi.shobatdrive.presentation.onboarding.components.OnboardingPage
import com.azizaeffendi.shobatdrive.presentation.onboarding.components.BigButton

@Composable
internal fun WelcomeStep(onContinue: () -> Unit) {
    OnboardingPage(
        iconPainter = painterResource(Res.drawable.ic_launcher_monochrome),
        title = stringResource(Res.string.app_name),
        description = stringResource(Res.string.onboarding_files_live_own_private)
    ) {
        BigButton(label = stringResource(Res.string.onboarding_get_started), onClick = onContinue)
    }
}
