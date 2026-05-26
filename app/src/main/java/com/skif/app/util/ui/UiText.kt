package com.skif.app.util.ui

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.skif.app.R
import com.skif.app.util.network.AppError

sealed class UiText {
    data class DynamicString(val value: String) : UiText()
    class StringResource(
        @param:StringRes val resId: Int,
        vararg val args: Any
    ) : UiText()

    @Composable
    fun asString(): String {
        return when (this) {
            is DynamicString -> value
            is StringResource -> stringResource(resId, *args)
        }
    }
}

fun AppError.asUiText(): UiText {
    return when (this) {
        is AppError.Network.NoInternet -> UiText.StringResource(R.string.error_no_internet)
        is AppError.Network.Timeout -> UiText.StringResource(R.string.error_timeout)
        is AppError.Network.ServerUnavailable -> UiText.StringResource(R.string.error_server_unavailable)
        is AppError.Http -> UiText.StringResource(R.string.error_http, code)
        is AppError.Serialization -> UiText.StringResource(R.string.error_serialization)
        is AppError.Unexpected -> UiText.StringResource(R.string.error_unexpected)
    }
}
