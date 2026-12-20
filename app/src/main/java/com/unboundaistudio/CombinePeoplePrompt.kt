package com.unboundaistudio

/** The local FLUX editor sees one sheet: left photo = person 1, right = person 2. */
internal fun combinePeoplePrompt(description: String, keepClothing: Boolean): String {
    require(description.isNotBlank()) { "Describe the final photo." }
    return buildString {
        append("The input is a reference sheet containing two separate photographs, not the desired layout. ")
        append("Use the main person in the left photo as person 1 and the main person in the right photo as person 2. ")
        append("Create ONE coherent photorealistic photograph containing exactly these two people and no other people. ")
        append("Do not add partners, bystanders, background figures, extra adults, or duplicate versions of either person. ")
        append("Follow the requested pose, setting and composition while keeping both reference people clearly recognizable. ")
        append("Preserve each person's individual facial identity, hair, skin tone and recognizable features. Do not swap or merge faces. ")
        append("Remove the reference-sheet layout, divider, borders and separate backgrounds. Match perspective, scale, lighting and shadows. ")
        if (keepClothing) append("Preserve each person's original clothing unless the description explicitly requests otherwise. ")
        append("Requested scene: ")
        append(description.trim())
    }
}
