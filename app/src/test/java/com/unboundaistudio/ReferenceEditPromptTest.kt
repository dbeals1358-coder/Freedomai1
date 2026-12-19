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
        assertTrue(prompt.contains("Keep the original person or people from the left panel"))
        assertTrue(prompt.contains("Do not replace, duplicate, merge, or redesign any person"))
        assertTrue(prompt.contains("Preserve its exact garment type, cut, neckline, straps, coverage, length, silhouette, fabric, lace or pattern, colors, trim, seams, closures, and layering"))
        assertTrue(prompt.contains("Do not redesign, simplify, embellish, substitute"))
        assertTrue(prompt.contains("ignore browser bars, text, icons, arrows, cookie banners"))
        assertTrue(prompt.contains("Replace the original garments only where needed"))
        assertTrue(prompt.contains("apply the outfit consistently to each person"))
        assertTrue(prompt.contains("Do not include the reference panel"))
        assertTrue(prompt.endsWith("Use the outfit and pose from the right photo"))
    }

    @Test fun expandedWaistUpEditRequestsMatchingMissingLowerGarment() {
        val prompt = referenceEditPrompt("Use the exact outfit from the reference", expandDownward = true)
        assertTrue(prompt.contains("extra blank canvas below the original waist-up photo"))
        assertTrue(prompt.contains("generate the missing lower body wearing the matching piece"))
        assertTrue(prompt.contains("without cropping it back to the original waist-up frame"))
    }

    @Test(expected = IllegalArgumentException::class)
    fun blankDescriptionRejected() {
        referenceEditPrompt("  ")
    }
}
