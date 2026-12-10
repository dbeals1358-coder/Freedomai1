package com.unboundaistudio

import org.junit.Assert.assertTrue
import org.junit.Test

class CombinePeoplePromptTest {
    @Test fun distinctReferencesAndSingleScene() {
        val prompt = combinePeoplePrompt("Both standing in a garden", false)
        assertTrue(prompt.contains("left photo as person 1"))
        assertTrue(prompt.contains("right photo as person 2"))
        assertTrue(prompt.contains("ONE coherent photorealistic photograph"))
        assertTrue(prompt.contains("Do not swap or merge faces"))
        assertTrue(prompt.endsWith("Both standing in a garden"))
    }

    @Test fun clothingOptionIsConditional() {
        assertTrue(combinePeoplePrompt("Together on a bench", true).contains("original clothing"))
        assertTrue(!combinePeoplePrompt("Together on a bench", false).contains("original clothing"))
    }

    @Test(expected = IllegalArgumentException::class)
    fun blankDescriptionRejected() { combinePeoplePrompt("  ", false) }
}
