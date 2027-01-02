package com.azizaeffendi.shobatdrive.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.azizaeffendi.shobatdrive.presentation.theme.Accent
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.nav_files
import com.azizaeffendi.shobatdrive.resources.nav_gallery
import com.azizaeffendi.shobatdrive.resources.nav_home
import com.azizaeffendi.shobatdrive.resources.nav_settings
import org.jetbrains.compose.resources.StringResource

enum class TopLevelDestination(
    val route: Route,
    val labelRes: StringResource,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
    val accent: Accent
) {
    HOME(
        Route.Home,
        Res.string.nav_home,
        Icons.Outlined.Home,
        Icons.Filled.Home,
        Accent.ROSE
    ),
    FILES(
        Route.Files(),
        Res.string.nav_files,
        Icons.Outlined.Folder,
        Icons.Filled.Folder,
        Accent.SKY
    ),
    GALLERY(
        Route.Gallery,
        Res.string.nav_gallery,
        Icons.Outlined.PhotoLibrary,
        Icons.Filled.PhotoLibrary,
        Accent.MINT
    ),
    SETTINGS(
        Route.Settings,
        Res.string.nav_settings,
        Icons.Outlined.Settings,
        Icons.Filled.Settings,
        Accent.ORCHID
    )
}
