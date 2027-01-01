package com.azizaeffendi.shobatdrive.presentation.proxy.components

import androidx.compose.runtime.Composable
import com.azizaeffendi.shobatdrive.core.telegram.TelegramProxyType
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.proxy_type_http
import com.azizaeffendi.shobatdrive.resources.proxy_type_mtproto
import com.azizaeffendi.shobatdrive.resources.proxy_type_socks5
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun typeLabel(type: TelegramProxyType): String = stringResource(
    when (type) {
        TelegramProxyType.SOCKS5 -> Res.string.proxy_type_socks5
        TelegramProxyType.MTPROTO -> Res.string.proxy_type_mtproto
        TelegramProxyType.HTTP -> Res.string.proxy_type_http
    }
)
