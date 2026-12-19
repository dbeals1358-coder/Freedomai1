package com.unboundaistudio

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReferenceEditPromptTest {
    @Test fun outfitWordingUsesReferenceEditEvenFromGenerateTool() {
        assertTrue(shouldRouteToReferenceEdit("left picture wearing right picture", editToolSelected = false))
        assertTrue(shouldRouteToReferenceEdit("transfer the red skirt from the reference", editToolSelected = false))
    }

    @Test fun editToolUsesReferenceEditForPoseAndStyleRequests() {
        assertTrue(shouldRouteToReferenceEdit("use the pose from the right photo", editToolSelected = true))
    }

    @Test fun unrelatedGenerationDoesNotUseReferenceEdit() {
        assertFalse(shouldRouteToReferenceEdit("create a sunset over a lake", editToolSelected = false))
    }

    @Test fun assignsSubjectAndReferenceRoles() {
        val prompt = referenceEditPrompt("Use the outfit and pose from the right photo")
        assertTrue(prompt.contains("LEFT panel is the only photo to edit"))
        assertTrue(prompt.contains("RIGHT panel is a visual guide"))
        assertTrue(prompt.contains("one coherent final photograph"))
        assertTrue(prompt.contains("Preserve each subject's identity"))
        assertTrue(prompt.contains("type, cut, length, silhouette, fabric, opacity, pattern, colors, and trim"))
        assertTrue(prompt.contains("ignore browser bars, text, icons, arrows, cookie banners"))
        assertTrue(prompt.contains("Replace the existing garments completely"))
        assertTrue(prompt.contains("apply the outfit consistently to each person"))
        assertTrue(prompt.contains("Do not include the reference panel"))
        assertTrue(prompt.endsWith("Use the outfit and pose from the right photo"))
    }

    @Test(expected = IllegalArgumentException::class)
    fun blankDescriptionRejected() {
        referenceEditPrompt("  ")
    }
}
