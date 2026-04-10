package com.example.signify.HandSignModel

import androidx.camera.core.ImageProxy

class MockHandSignModel {
    // Mock classify function that returns random hand signs
    fun classify(imageProxy: ImageProxy): String {
        // Simulate processing time
        Thread.sleep(500)

        // Return a random hand sign (e.g., "Thumbs Up", "Peace Sign", etc.)
        val mockHandSigns = listOf("Thumbs Up", "Peace Sign", "Okay", "Unknown")
        return mockHandSigns.random() // Randomly pick a hand sign
    }
}
