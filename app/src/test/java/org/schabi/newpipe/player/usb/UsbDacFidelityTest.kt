/*
 * SPDX-FileCopyrightText: 2026 NewPipe contributors <https://newpipe.net>
 * SPDX-License-Identifier: GPL-3.0-or-later
 */

package org.schabi.newpipe.player.usb

import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class UsbDacFidelityTest {
    @Test
    fun `strict mode rejects processing and unsupported rates`() {
        assertNull(UsbDacFidelity.sourceProblem(2, 44100, listOf(44100), 1f, 1f, 1f))
        assertNull(UsbDacFidelity.sourceProblem(2, 44100, emptyList(), 1f, 1f, 1f))
        assertNotNull(UsbDacFidelity.sourceProblem(1, 44100, listOf(44100), 1f, 1f, 1f))
        assertNotNull(UsbDacFidelity.sourceProblem(2, 44100, listOf(48000), 1f, 1f, 1f))
        assertNotNull(UsbDacFidelity.sourceProblem(2, 44100, listOf(44100), 1.25f, 1f, 1f))
        assertNotNull(UsbDacFidelity.sourceProblem(2, 44100, listOf(44100), 1f, 1.1f, 1f))
        assertNotNull(UsbDacFidelity.sourceProblem(2, 44100, listOf(44100), 1f, 1f, 0.5f))
    }

    @Test
    fun `strict mode allows padding but not truncation or rate change`() {
        assertTrue(UsbDacFidelity.formatPreservesSamples(44100, 16, 44100, 24, 2))
        assertFalse(UsbDacFidelity.formatPreservesSamples(44100, 24, 44100, 16, 2))
        assertFalse(UsbDacFidelity.formatPreservesSamples(44100, 16, 48000, 16, 2))
        assertFalse(UsbDacFidelity.formatPreservesSamples(44100, 16, 44100, 16, 1))
    }
}
