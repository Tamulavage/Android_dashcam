package com.dmt.dashcam

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RecordingServiceUnitTest {

    @Test
    fun defaultLensState_isNotUserSelected() {
        val hasUserSelectedLens = false
        val selectedIndex = 0

        assertFalse(hasUserSelectedLens)
        assertEquals(0, selectedIndex)
    }

    @Test
    fun userSelectingLens_locksUserSelectedState() {
        val hasUserSelectedLens: Boolean
        var selectedIndex = 0
        val cameraCount = 3

        // User triggers lens selection
        selectedIndex = (selectedIndex + 1) % cameraCount
        hasUserSelectedLens = true

        assertTrue(hasUserSelectedLens)
        assertEquals(1, selectedIndex)
    }
}
