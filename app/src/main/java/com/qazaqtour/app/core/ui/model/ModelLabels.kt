package com.qazaqtour.app.core.ui.model

import androidx.annotation.StringRes
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.Region

val Region.labelRes: Int
    @StringRes get() = when (this) {
        Region.ALMATY -> R.string.region_almaty
        Region.KOLSAY -> R.string.region_kolsay
        Region.BURABAY -> R.string.region_burabay
        Region.MANGYSTAU -> R.string.region_mangystau
        Region.EAST_KZ -> R.string.region_east_kz
        Region.SOUTH_KZ -> R.string.region_south_kz
    }

val Difficulty.labelRes: Int
    @StringRes get() = when (this) {
        Difficulty.EASY -> R.string.difficulty_easy
        Difficulty.MODERATE -> R.string.difficulty_moderate
        Difficulty.HARD -> R.string.difficulty_hard
    }
