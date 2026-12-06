// SPDX-FileCopyrightText: The halogenOS Project
// SPDX-License-Identifier: Apache-2.0

package custom.clockstyles.element

import android.content.Context
import com.android.internal.annotations.Keep
import com.android.systemui.plugins.annotations.Requires
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProviderPlugin
import custom.clockstyles.drawn.ClockColors
import custom.clockstyles.drawn.DrawnClockProvider
import custom.clockstyles.drawn.DrawnClockStyle
import custom.clockstyles.drawn.FaceSize
import custom.clockstyles.drawn.FaceView

/**
 * Hour and minute as the elements with those atomic numbers: two glass tiles on the large face, two
 * cells of one glass row on the small face.
 */
object ElementClock : DrawnClockStyle {
    override val clockId = "ELEMENT"
    override val nameRes = R.string.element_clock_name
    override val descriptionRes = R.string.element_clock_description
    override val thumbnailRes = R.drawable.element_clock_thumbnail

    override fun createFace(context: Context, size: FaceSize, colors: ClockColors): FaceView =
        when (size) {
            FaceSize.LARGE -> ElementTilesFaceView(context, colors)
            FaceSize.SMALL -> ElementRowFaceView(context, colors)
        }
}

@Keep
@Requires(target = ClockProviderPlugin::class, version = ClockProviderPlugin.VERSION)
class ElementClockProvider : DrawnClockProvider(ElementClock)
