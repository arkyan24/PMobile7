package com.ridho.prak7_345

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Book(
    val title: String?,
    val originalTitle: String?,
    val releaseDate: String?,
    val pages: Int?,
    val cover: String?,
    val description: String?
) : Parcelable