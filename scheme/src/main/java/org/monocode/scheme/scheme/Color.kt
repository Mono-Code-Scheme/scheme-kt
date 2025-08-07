package org.monocode.scheme.scheme

import kotlinx.serialization.Serializable

@Serializable
data class Color(
    val name: String,
    val hex: String,
    val rgb: RgbValue
)

fun getPantherColor(colorId: ColorId): Color{
    val palette = getPantherPalette()

    return when(colorId){
        ColorId.N0 -> palette[0]
        ColorId.N1 -> palette[1]
        ColorId.N2 -> palette[2]
        ColorId.N3 -> palette[3]
        ColorId.N4 -> palette[4]
        ColorId.T0 -> palette[5]
        ColorId.T1 -> palette[6]
        ColorId.T2 -> palette[7]
        ColorId.T3 -> palette[8]
        ColorId.Red -> palette[9]
        ColorId.Orange -> palette[10]
        ColorId.Yellow -> palette[11]
        ColorId.Green -> palette[12]
        ColorId.NeonGreen -> palette[13]
        ColorId.Cyan -> palette[14]
        ColorId.Blue -> palette[15]
        ColorId.Purple -> palette[16]
        ColorId.Pink -> palette[17]
    }
}

fun getLynxColor(colorId: ColorId): Color{
    val palette = getLynxPalette()

    return when(colorId){
        ColorId.N0 -> palette[0]
        ColorId.N1 -> palette[1]
        ColorId.N2 -> palette[2]
        ColorId.N3 -> palette[3]
        ColorId.N4 -> palette[4]
        ColorId.T0 -> palette[5]
        ColorId.T1 -> palette[6]
        ColorId.T2 -> palette[7]
        ColorId.T3 -> palette[8]
        ColorId.Red -> palette[9]
        ColorId.Orange -> palette[10]
        ColorId.Yellow -> palette[11]
        ColorId.Green -> palette[12]
        ColorId.NeonGreen -> palette[13]
        ColorId.Cyan -> palette[14]
        ColorId.Blue -> palette[15]
        ColorId.Purple -> palette[16]
        ColorId.Pink -> palette[17]
    }
}