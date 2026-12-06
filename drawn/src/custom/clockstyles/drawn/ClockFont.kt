// SPDX-FileCopyrightText: The halogenOS Project
// SPDX-License-Identifier: Apache-2.0

package custom.clockstyles.drawn

import android.graphics.Paint
import android.graphics.Typeface

/**
 * The paints that write in the font picked for the lock screen clock. The font selection of the
 * system applies that font to the family name [FAMILY]. Without a pick the name falls back to the
 * system font.
 */
internal class ClockFontPaints {
    private class WeightedPaint(val paint: Paint, val weight: Int)

    private val paints = mutableListOf<WeightedPaint>()

    /** Writes [paint] in the clock font at [weight] from now on. */
    fun add(paint: Paint, weight: Int) {
        paints += WeightedPaint(paint, weight)
        paint.typeface = clockTypeface(weight)
    }

    /** Reads the clock font again, as after the user picked another one. */
    fun reload() = paints.forEach { it.paint.typeface = clockTypeface(it.weight) }

    private fun clockTypeface(weight: Int) =
        Typeface.create(Typeface.create(FAMILY, Typeface.NORMAL), weight, /* italic= */ false)

    private companion object {
        const val FAMILY = "google-sans-clock"
    }
}
