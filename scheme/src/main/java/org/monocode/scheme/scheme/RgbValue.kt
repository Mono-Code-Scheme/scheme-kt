package org.monocode.scheme.scheme

import kotlinx.serialization.Serializable

@Serializable
data class RgbValue(
    val display: String,
    val r: Int,
    val g: Int,
    val b: Int
)
