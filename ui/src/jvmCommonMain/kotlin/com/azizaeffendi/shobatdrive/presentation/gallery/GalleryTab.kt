package com.azizaeffendi.shobatdrive.presentation.gallery

import org.jetbrains.compose.resources.StringResource
import com.azizaeffendi.shobatdrive.resources.Res
import com.azizaeffendi.shobatdrive.resources.gallery_tab_albums
import com.azizaeffendi.shobatdrive.resources.gallery_tab_all
import com.azizaeffendi.shobatdrive.resources.gallery_tab_photos
import com.azizaeffendi.shobatdrive.resources.gallery_tab_videos

enum class GalleryTab(val labelRes: StringResource) {
    ALL(Res.string.gallery_tab_all),
    PHOTOS(Res.string.gallery_tab_photos),
    VIDEOS(Res.string.gallery_tab_videos),
    ALBUMS(Res.string.gallery_tab_albums)
}
