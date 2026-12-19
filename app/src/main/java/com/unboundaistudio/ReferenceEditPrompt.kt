package com.unboundaistudio

private val outfitReferenceIntent = Regex(
    """\b(wear(?:ing)?|outfit|clothes|clothing|garment|dress|skirt|shirt|top|pants|shorts|jacket|coat|sweater|uniform|costume|bikini|swimsuit|swimwear|nightgown|robe)\b""",
    RegexOption.IGNORE_CASE
)

/** Route explicit clothing-transfer requests through the subject/reference edit flow. */
internal fun shouldRouteToReferenceEdit(description: String, editToolSelected: Boolean): Boolean =
    editToolSelected || outfitReferenceIntent.containsMatchIn(description)

/** Build clear guidance for an edit that uses a subject photo and a visual reference. */
internal fun referenceEditPrompt(description: String, expandDownward: Boolean = false): String {
    require(description.isNotBlank()) { "Describe the edit." }
    return buildString {
        append("The input is a two-panel reference sheet. The LEFT panel is the only photo to edit. ")
        append("The RIGHT panel is a visual guide for the requested outfit, pose, or style. ")
        append("If the right panel is a screenshot or product listing, focus on the clothing itself and ignore browser bars, text, icons, arrows, cookie banners, borders, and other interface elements. ")
        append("Copy the clothing design shown in the right panel as faithfully as possible onto the person in the left panel. Preserve its exact garment type, cut, neckline, straps, coverage, length, silhouette, fabric, lace or pattern, colors, trim, seams, closures, and layering. Do not redesign, simplify, embellish, substitute, or add clothing details that are not visible in the reference. Replace the original garments only where needed to apply the referenced design. ")
        append("Reconstruct the outfit as naturally worn, with realistic fit and folds. If the left photo contains multiple people and the request refers to the group, apply the outfit consistently to each person. ")
        append("Do not retain, layer over, or substitute the original clothing when a different outfit is requested. ")
        append("Create one coherent final photograph using only the left panel's people and scene. Do not include the reference panel or make a split-screen. Keep the left photo's orientation, framing, number of people, background, and lighting unless the request asks to change them. ")
        append("Keep the original person or people from the left panel. Preserve each person's identity, face, hair, age appearance, skin tone, body shape, and natural proportions. Do not replace, duplicate, merge, or redesign any person, and never copy the right-panel person's identity, face, hair, body, or background. ")
        if (expandDownward) append("The left panel has extra blank canvas below the original waist-up photo. If the right panel shows a matching garment or outfit piece worn below the waist, extend the original scene naturally into that blank area and generate the missing lower body wearing the matching piece. Keep all existing visible pixels and the subject identity consistent, and return the entire taller left-panel image without cropping it back to the original waist-up frame. ")
        append("Requested edit: ")
        append(description.trim())
    }
}
