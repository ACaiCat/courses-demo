package ink.terraria.courses.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Topic(
    @field:StringRes val nameResId: Int,
    val count: Int,
    @field:DrawableRes val imageResId: Int
)
