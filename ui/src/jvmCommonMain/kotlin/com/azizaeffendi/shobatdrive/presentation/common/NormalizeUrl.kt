package com.azizaeffendi.shobatdrive.presentation.common

import com.azizaeffendi.shobatdrive.core.files.Urls

fun normalizeUrl(url: String): String = Urls.normalize(url)
