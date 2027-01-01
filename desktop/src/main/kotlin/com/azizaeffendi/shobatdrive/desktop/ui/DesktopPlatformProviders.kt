package com.azizaeffendi.shobatdrive.desktop.ui

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.azizaeffendi.shobatdrive.desktop.BuildInfo
import com.azizaeffendi.shobatdrive.desktop.files.DesktopFileRevealer
import com.azizaeffendi.shobatdrive.desktop.files.DesktopStandardFolderPaths
import com.azizaeffendi.shobatdrive.presentation.platform.DeleteConsentLauncher
import com.azizaeffendi.shobatdrive.presentation.platform.DeviceOwnerGate
import com.azizaeffendi.shobatdrive.presentation.platform.FilePicker
import com.azizaeffendi.shobatdrive.presentation.platform.FileSharer
import com.azizaeffendi.shobatdrive.presentation.platform.FolderPicker
import com.azizaeffendi.shobatdrive.presentation.platform.ImagePicker
import com.azizaeffendi.shobatdrive.presentation.platform.LocalAppIcon
import com.azizaeffendi.shobatdrive.presentation.platform.LocalAppVersion
import com.azizaeffendi.shobatdrive.presentation.platform.LocalDeleteConsentLauncher
import com.azizaeffendi.shobatdrive.presentation.platform.LocalDeviceOwnerGate
import com.azizaeffendi.shobatdrive.presentation.platform.LocalDownloadLocationConfigurable
import com.azizaeffendi.shobatdrive.presentation.platform.LocalFilePicker
import com.azizaeffendi.shobatdrive.presentation.platform.LocalFileRevealer
import com.azizaeffendi.shobatdrive.presentation.platform.LocalFileSharer
import com.azizaeffendi.shobatdrive.presentation.platform.LocalImageClipboard
import com.azizaeffendi.shobatdrive.presentation.platform.LocalFolderPicker
import com.azizaeffendi.shobatdrive.presentation.platform.LocalImagePicker
import com.azizaeffendi.shobatdrive.presentation.platform.LocalLauncherIconOptions
import com.azizaeffendi.shobatdrive.presentation.platform.LocalMultiFilePicker
import com.azizaeffendi.shobatdrive.presentation.platform.LocalPermissionRequester
import com.azizaeffendi.shobatdrive.presentation.platform.LocalPlatformCapabilities
import com.azizaeffendi.shobatdrive.presentation.platform.LocalPlatformScreens
import com.azizaeffendi.shobatdrive.presentation.platform.LocalStandardFolders
import com.azizaeffendi.shobatdrive.presentation.platform.LocalSystemScreens
import com.azizaeffendi.shobatdrive.presentation.platform.LocalTelegramLinkOpener
import com.azizaeffendi.shobatdrive.presentation.platform.LocalUrlOpener
import com.azizaeffendi.shobatdrive.presentation.platform.MultiFilePicker
import com.azizaeffendi.shobatdrive.presentation.platform.PermissionRequester
import com.azizaeffendi.shobatdrive.presentation.platform.PickResult
import com.azizaeffendi.shobatdrive.presentation.platform.PlatformCapabilities
import com.azizaeffendi.shobatdrive.presentation.platform.StandardFolderOption
import com.azizaeffendi.shobatdrive.presentation.platform.SystemScreens
import com.azizaeffendi.shobatdrive.presentation.platform.UrlOpener
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.backup_folder_documents
import com.azizaeffendi.shobatdrive.resources.backup_folder_downloads
import com.azizaeffendi.shobatdrive.resources.backup_folder_pictures
import com.azizaeffendi.shobatdrive.resources.common_category_videos
import com.azizaeffendi.shobatdrive.resources.ic_launcher
import java.awt.Desktop
import java.awt.FileDialog
import java.awt.Frame
import java.io.File
import java.net.URI
import javax.swing.JFileChooser
import kotlin.concurrent.thread
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject

@Composable
fun ProvideDesktopPlatformActions(content: @Composable () -> Unit) {
    val capabilities = koinInject<PlatformCapabilities>()
    val folderPaths = koinInject<DesktopStandardFolderPaths>()

    val standardFolders = remember(folderPaths) {
        listOfNotNull(
            folderPaths.pictures?.let { StandardFolderOption(Res.string.backup_folder_pictures, it) },
            folderPaths.movies?.let { StandardFolderOption(Res.string.common_category_videos, it) },
            folderPaths.documents?.let {
                StandardFolderOption(Res.string.backup_folder_documents, it)
            },
            folderPaths.downloads?.let {
                StandardFolderOption(Res.string.backup_folder_downloads, it)
            }
        )
    }

    val urlOpener = remember {
        UrlOpener { url ->
            runCatching { Desktop.getDesktop().browse(URI(url)) }
        }
    }

    val folderPicker = remember {
        FolderPicker { onPicked ->
            thread {
                val chooser = JFileChooser().apply {
                    fileSelectionMode = JFileChooser.DIRECTORIES_ONLY
                }

                val result = if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                    PickResult.Picked(chooser.selectedFile.absolutePath)
                } else {
                    PickResult.Canceled
                }

                onPicked(result)
            }
        }
    }

    val filePicker = remember {
        FilePicker { onPicked ->
            thread {
                val dialog = FileDialog(null as Frame?, "", FileDialog.LOAD)
                dialog.isVisible = true

                val file = dialog.file
                val result = if (file == null) {
                    PickResult.Canceled
                } else {
                    PickResult.Picked(File(dialog.directory, file).absolutePath)
                }

                onPicked(result)
            }
        }
    }

    val imagePicker = remember {
        ImagePicker { onPicked ->
            thread {
                val dialog = FileDialog(null as Frame?, "", FileDialog.LOAD)
                dialog.file = IMAGE_EXTENSIONS.joinToString(";") { "*.$it" }
                dialog.setFilenameFilter { _, name ->
                    name.substringAfterLast('.', "").lowercase() in IMAGE_EXTENSIONS
                }
                dialog.isVisible = true

                val file = dialog.file
                val result = if (file == null) {
                    PickResult.Canceled
                } else {
                    PickResult.Picked(File(dialog.directory, file).absolutePath)
                }

                onPicked(result)
            }
        }
    }

    val multiFilePicker = remember {
        MultiFilePicker { onPicked ->
            thread {
                val dialog = FileDialog(null as Frame?, "", FileDialog.LOAD)
                dialog.isMultipleMode = true
                dialog.isVisible = true
                onPicked(dialog.files.orEmpty().map { it.absolutePath })
            }
        }
    }

    val fileSharer = remember {
        FileSharer { paths, _, _ ->
            paths.firstOrNull()?.let { path ->
                runCatching {
                    Desktop.getDesktop().open(File(path).parentFile)
                }
            }
        }
    }

    val imageClipboard = remember { DesktopImageClipboard() }

    val deleteConsentLauncher = remember {
        DeleteConsentLauncher { _, onResult -> onResult(true) }
    }

    val fileRevealer = remember { DesktopFileRevealer() }
    val telegramLinkOpener = remember { DesktopTelegramLinkOpener() }

    val permissionRequester = remember {
        PermissionRequester { _, onDone -> onDone() }
    }

    val systemScreens = remember {
        object : SystemScreens {
            override fun openAppSettings() = Unit

            override fun openAllFilesAccess() = Unit

            override fun openBatteryOptimization() = Unit
        }
    }

    val deviceOwnerGate = remember {
        DeviceOwnerGate { _, _, _, onConfirmed -> onConfirmed() }
    }

    val appIcon: @Composable (Modifier) -> Unit = { modifier ->
        Image(
            painter = painterResource(Res.drawable.ic_launcher),
            contentDescription = null,
            modifier = modifier
        )
    }

    CompositionLocalProvider(
        LocalAppIcon provides appIcon,
        LocalStandardFolders provides standardFolders,
        LocalUrlOpener provides urlOpener,
        LocalTelegramLinkOpener provides telegramLinkOpener,
        LocalFolderPicker provides folderPicker,
        LocalFilePicker provides filePicker,
        LocalImagePicker provides imagePicker,
        LocalMultiFilePicker provides multiFilePicker,
        LocalFileSharer provides fileSharer,
        LocalImageClipboard provides imageClipboard,
        LocalDeleteConsentLauncher provides deleteConsentLauncher,
        LocalPermissionRequester provides permissionRequester,
        LocalSystemScreens provides systemScreens,
        LocalDeviceOwnerGate provides deviceOwnerGate,
        LocalAppVersion provides BuildInfo.VERSION,
        LocalDownloadLocationConfigurable provides true,
        LocalPlatformScreens provides DesktopPlatformScreens,
        LocalFileRevealer provides fileRevealer,
        LocalPlatformCapabilities provides capabilities,
        LocalLauncherIconOptions provides DesktopLauncherIconOptions,
        content = content
    )
}

private val IMAGE_EXTENSIONS = listOf("jpg", "jpeg", "png", "gif", "bmp")
