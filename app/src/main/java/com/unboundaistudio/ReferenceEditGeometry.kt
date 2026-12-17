package com.unboundaistudio

import kotlin.math.roundToInt

/** Geometry for extracting the edited subject panel from a two-panel reference edit. */
internal object ReferenceEditGeometry {
    data class Crop(val left: Int, val top: Int, val width: Int, val height: Int)

    /**
     * The input reference sheet has two square panels side by side. Keep the left
     * panel, then remove its letterboxing to restore the subject photo's aspect ratio.
     */
    fun subjectCrop(
        outputWidth: Int,
        outputHeight: Int,
        subjectWidth: Int,
        subjectHeight: Int
    ): Crop {
        require(outputWidth >= 2 && outputHeight > 0) { "Invalid reference edit dimensions." }
        require(subjectWidth > 0 && subjectHeight > 0) { "Invalid subject dimensions." }
        val panelWidth = outputWidth / 2
        val panelHeight = outputHeight
        val targetAspect = subjectWidth.toDouble() / subjectHeight
        val panelAspect = panelWidth.toDouble() / panelHeight

        return if (panelAspect > targetAspect) {
            val cropWidth = (panelHeight * targetAspect).roundToInt().coerceIn(1, panelWidth)
            Crop((panelWidth - cropWidth) / 2, 0, cropWidth, panelHeight)
        } else {
            val cropHeight = (panelWidth / targetAspect).roundToInt().coerceIn(1, panelHeight)
            Crop(0, (panelHeight - cropHeight) / 2, panelWidth, cropHeight)
        }
    }
}
