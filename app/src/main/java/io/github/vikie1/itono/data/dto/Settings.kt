package io.github.vikie1.itono.data.dto

import io.github.vikie1.itono.ui.theme.ItonoColourScheme
import io.github.vikie1.itono.ui.theme.ItonoColourSchemeContrast

data class ThemeSettings(
    val dynamicColor: Boolean = true,
    val colourScheme: ItonoColourScheme = ItonoColourScheme.SYSTEM_DEFAULT,
    val contrast: ItonoColourSchemeContrast = ItonoColourSchemeContrast.DEFAULT
)