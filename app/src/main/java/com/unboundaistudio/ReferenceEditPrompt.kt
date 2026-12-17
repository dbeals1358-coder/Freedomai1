package com.unboundaistudio

/** Build clear guidance for an edit that uses a subject photo and a visual reference. */
internal fun referenceEditPrompt(description: String): String {
    require(description.isNotBlank()) { "Describe the edit." }
    return buildString {
        append("The input contains two photos side by side. ")
        append("Use the LEFT photo as the subject image to edit. Use the RIGHT photo only as a reference for the requested outfit, pose, or visual style. ")
        append("Create one coherent final photograph, not a split-screen or reference sheet. ")
        append("Preserve the left subject's identity, face, hair, skin tone, and natural body proportions. ")
        append("Match the garment's cut, fabric, opacity, color, and trim to the right photo. ")
        append("Do not copy the right person's face, identity, hair, or background. ")
        append("Keep the left photo's background, lighting, and framing unless the user's instruction asks to change them. ")
        append("Requested edit: ")
        append(description.trim())
    }
}
