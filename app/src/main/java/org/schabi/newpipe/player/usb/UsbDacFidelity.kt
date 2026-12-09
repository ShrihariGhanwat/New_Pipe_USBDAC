/*
 * SPDX-FileCopyrightText: 2026 NewPipe contributors <https://newpipe.net>
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package org.schabi.newpipe.player.usb

internal object UsbDacFidelity {
    fun sourceProblem(
        channels: Int,
        sampleRate: Int,
        supportedRates: List<Int>,
        speed: Float,
        pitch: Float,
        gain: Float
    ): String? = when {
        channels != 2 -> "Strict mode requires stereo PCM; mono expansion changes the channel layout"

        supportedRates.isNotEmpty() && sampleRate !in supportedRates ->
            "Strict mode: the DAC does not support $sampleRate Hz"

        speed != 1f || pitch != 1f -> "Strict mode requires normal speed and pitch"

        gain != 1f -> "Strict mode requires unmodified software volume; use the DAC hardware volume"

        else -> null
    }

    fun formatPreservesSamples(
        sourceRate: Int,
        sourceBits: Int,
        wireRate: Int,
        wireBits: Int,
        wireChannels: Int
    ): Boolean = sourceRate == wireRate && wireBits >= sourceBits && wireChannels == 2
}
