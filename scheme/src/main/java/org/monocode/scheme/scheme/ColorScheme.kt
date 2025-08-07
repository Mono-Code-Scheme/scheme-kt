package org.monocode.scheme.scheme

import kotlinx.serialization.Serializable

@Serializable
data class ColorScheme (
    val panther: List<Color>,
    val lynx: List<Color>
)

fun getMonoCodeScheme(): ColorScheme{
    return ColorScheme(
        panther = getPantherPalette(),
        lynx = getLynxPalette()
    )
}