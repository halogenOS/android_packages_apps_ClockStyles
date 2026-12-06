// SPDX-FileCopyrightText: The halogenOS Project
// SPDX-License-Identifier: Apache-2.0

package custom.clockstyles.symmetra

import android.content.Context
import com.android.internal.annotations.Keep
import com.android.systemui.plugins.annotations.Requires
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProviderPlugin
import custom.clockstyles.drawn.ClockColors
import custom.clockstyles.drawn.DrawnClockProvider
import custom.clockstyles.drawn.DrawnClockStyle
import custom.clockstyles.drawn.FaceSize

/** The time in the middle of the screen, with the day, the date and the next alarm below it. */
object SymmetraClock : DrawnClockStyle {
    override val clockId = "SYMMETRA"
    override val nameRes = R.string.symmetra_clock_name
    override val descriptionRes = R.string.symmetra_clock_description
    override val thumbnailRes = R.drawable.symmetra_clock_thumbnail

    override fun createFace(context: Context, size: FaceSize, colors: ClockColors) =
        SymmetraFaceView(context, size, colors)
}

@Keep
@Requires(target = ClockProviderPlugin::class, version = ClockProviderPlugin.VERSION)
class SymmetraClockProvider : DrawnClockProvider(SymmetraClock)
