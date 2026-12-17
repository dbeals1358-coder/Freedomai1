package com.unboundaistudio

import org.junit.Assert.assertEquals
import org.junit.Test

class ReferenceEditGeometryTest {
    @Test fun portraitSubjectUsesLeftPanelAndRemovesSideLetterbox() {
        assertEquals(
            ReferenceEditGeometry.Crop(left = 250, top = 0, width = 500, height = 1000),
            ReferenceEditGeometry.subjectCrop(
                outputWidth = 2000,
                outputHeight = 1000,
                subjectWidth = 600,
                subjectHeight = 1200
            )
        )
    }

    @Test fun landscapeSubjectRemovesTopAndBottomLetterbox() {
        assertEquals(
            ReferenceEditGeometry.Crop(left = 0, top = 219, width = 1000, height = 562),
            ReferenceEditGeometry.subjectCrop(
                outputWidth = 2000,
                outputHeight = 1000,
                subjectWidth = 1600,
                subjectHeight = 900
            )
        )
    }
}
