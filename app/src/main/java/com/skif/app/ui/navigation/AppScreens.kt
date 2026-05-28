package com.skif.app.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
data class Details(val id: String)
