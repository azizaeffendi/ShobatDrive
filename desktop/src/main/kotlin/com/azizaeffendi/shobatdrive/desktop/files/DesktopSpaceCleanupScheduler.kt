package com.azizaeffendi.shobatdrive.desktop.files

import com.azizaeffendi.shobatdrive.core.common.AppResult
import com.azizaeffendi.shobatdrive.core.dispatchers.DispatcherProvider
import com.azizaeffendi.shobatdrive.core.files.SpaceCleanupScheduler
import com.azizaeffendi.shobatdrive.domain.repository.FileRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class DesktopSpaceCleanupScheduler(
    private val fileRepository: FileRepository,
    dispatchers: DispatcherProvider
) : SpaceCleanupScheduler {

    private val scope = CoroutineScope(SupervisorJob() + dispatchers.io)
    private var running: Job? = null

    @Synchronized
    override fun freeUpSpace() {
        if (running?.isActive == true) return

        running = scope.launch {
            while (isActive) {
                val result = fileRepository.freeUpSpace()
                if (result !is AppResult.Success) return@launch
                if (result.value.deletedCount == 0) return@launch
            }
        }
    }
}
