package com.azizaeffendi.shobatdrive.presentation.components

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.window.DialogProperties
import com.azizaeffendi.shobatdrive.presentation.components.glass.GlassAlertDialog
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.session_broken_action
import com.azizaeffendi.shobatdrive.resources.session_broken_message
import com.azizaeffendi.shobatdrive.resources.session_broken_title
import com.azizaeffendi.shobatdrive.resources.session_revoked_message
import com.azizaeffendi.shobatdrive.resources.session_revoked_title
import org.jetbrains.compose.resources.stringResource

/** No way out but signing in again, since the app cannot reach Telegram at all. */
@Composable
fun SessionBrokenDialog(revoked: Boolean, onSignInAgain: () -> Unit) {
    GlassAlertDialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        ),
        title = {
            Text(
                stringResource(
                    if (revoked) {
                        Res.string.session_revoked_title
                    } else {
                        Res.string.session_broken_title
                    }
                )
            )
        },
        text = {
            FocusRingHost {
                Text(
                    stringResource(
                        if (revoked) {
                            Res.string.session_revoked_message
                        } else {
                            Res.string.session_broken_message
                        }
                    )
                )
            }
        },
        confirmButton = {
            FocusRingHost {
                Button(onClick = onSignInAgain, shapes = ButtonDefaults.shapes()) {
                    Text(stringResource(Res.string.session_broken_action))
                }
            }
        }
    )
}
