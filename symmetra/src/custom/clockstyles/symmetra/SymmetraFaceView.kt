/*
 * SPDX-FileCopyrightText: The halogenOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package custom.clockstyles.symmetra

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.TypedValue
import custom.clockstyles.drawn.ClockColors
import custom.clockstyles.drawn.ClockReading
import custom.clockstyles.drawn.Dp
import custom.clockstyles.drawn.FaceArea
import custom.clockstyles.drawn.FaceDesign
import custom.clockstyles.drawn.FaceSize
import custom.clockstyles.drawn.FaceView
import custom.clockstyles.drawn.GlassStyle
import custom.clockstyles.drawn.baselineCentredOn
import custom.clockstyles.drawn.dp

/**
 * How a face of the Symmetra clock writes the time: [lineCount] lines of [textSize], each centred
 * in a band of [lineHeight]. A face that [centresTime] keeps room above the time as high as the
 * date row below it, so that the time is in the middle of the face.
 */
private enum class TimeLines(
    val textSize: Dp,
    val lineHeight: Dp,
    val lineCount: Int,
    val area: FaceArea,
    val centresTime: Boolean,
) {
    ONE_LINE(
        textSize = 72.dp,
        lineHeight = 88.dp,
        lineCount = 1,
        FaceArea.CENTRED_IN_WIDTH,
        centresTime = false,
    ) {
        override fun texts(reading: ClockReading) = listOf(reading.time)
    },
    HOURS_ABOVE_MINUTES(
        textSize = 150.dp,
        lineHeight = 150.dp,
        lineCount = 2,
        FaceArea.DESIGN,
        centresTime = true,
    ) {
        override fun texts(reading: ClockReading) = listOf(reading.hourText, reading.minuteText)
    };

    /** The lines of the time of [reading], from the top. */
    abstract fun texts(reading: ClockReading): List<String>
}

private val FaceSize.timeLines
    get() =
        when (this) {
            FaceSize.SMALL -> TimeLines.ONE_LINE
            FaceSize.LARGE -> TimeLines.HOURS_ABOVE_MINUTES
        }

/** A face of the Symmetra clock: the time centred, the date row centred below it. */
class SymmetraFaceView
private constructor(context: Context, private val lines: TimeLines, colors: ClockColors) :
    FaceView(context, design(context, lines), colors) {
    constructor(
        context: Context,
        size: FaceSize,
        colors: ClockColors,
    ) : this(context, size.timeLines, colors)

    private val time = clockTextPaint(lines.textSize, weight = 400, Paint.Align.CENTER)
    private val timeTop = roomAboveTime(context, lines)

    override fun draw(canvas: Canvas, reading: ClockReading, style: GlassStyle) {
        val centreX = WIDTH.px / 2
        time.color = style.inkBeside
        lines.texts(reading).forEachIndexed { line, text ->
            val middle = timeTop + lines.lineHeight * (line + 0.5f)
            canvas.drawUpright(text, centreX, time.baselineCentredOn(middle.px), time)
        }
        val dateRowTop = timeTop + lines.lineHeight * lines.lineCount.toFloat() + DATE_ROW_GAP
        canvas.drawDateRow(reading, style, centreX, dateRowTop.px)
    }

    private companion object {
        val WIDTH = 320.dp
        val DATE_ROW_GAP = 6.dp

        // The height of the date row, in sp so that it grows with the font size picked by the
        // user, as the row does.
        const val DATE_ROW_BAND_SP = 22f

        fun dateRowBand(context: Context): Dp {
            val metrics = context.resources.displayMetrics
            val band =
                TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, DATE_ROW_BAND_SP, metrics)
            return (band / metrics.density).dp
        }

        fun roomAboveTime(context: Context, lines: TimeLines) =
            if (lines.centresTime) DATE_ROW_GAP + dateRowBand(context) else 0.dp

        fun design(context: Context, lines: TimeLines) =
            FaceDesign(
                WIDTH,
                roomAboveTime(context, lines) +
                    lines.lineHeight * lines.lineCount.toFloat() +
                    DATE_ROW_GAP +
                    dateRowBand(context),
                lines.area,
                showsDate = true,
            )
    }
}
