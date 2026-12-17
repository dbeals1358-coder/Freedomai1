package com.unboundaistudio

import org.junit.Assert.assertTrue
import org.junit.Test

class ReferenceEditPromptTest {
    @Test fun assignsSubjectAndReferenceRoles() {
        val prompt = referenceEditPrompt("Use the outfit and pose from the right photo")
        assertTrue(prompt.contains("LEFT photo as the subject image to edit"))
        assertTrue(prompt.contains("RIGHT photo only as a reference"))
        assertTrue(prompt.contains("one coherent final photograph"))
        assertTrue(prompt.contains("Preserve the left subject's identity"))
        assertTrue(prompt.contains("cut, fabric, opacity, color, and trim"))
        assertTrue(!prompt.contains("fully opaque"))
        assertTrue(prompt.endsWith("Use the outfit and pose from the right photo"))
    }

    @Test(expected = IllegalArgumentException::class)
    fun blankDescriptionRejected() {
        referenceEditPrompt("  ")
    }
}
