package com.game.engine.input

import android.view.MotionEvent

object InputSystem {
    const val BIT_NONE  = 0
    const val BIT_UP    = 1 shl 0
    const val BIT_DOWN  = 1 shl 1
    const val BIT_LEFT  = 1 shl 2
    const val BIT_RIGHT = 1 shl 3

    @Volatile
    var activeInputMask = BIT_NONE

    // Bounding metrics configured dynamically in the display change loop
    private var virtualPadX = 0f
    private var virtualPadY = 0f
    private var virtualPadRadius = 0f

    fun configureVirtualPad(centerX: Float, centerY: Float, radius: Float) {
        virtualPadX = centerX
        virtualPadY = centerY
        virtualPadRadius = radius
    }

    fun handleMotionEvent(event: MotionEvent, srcWidth: Int, srcHeight: Int): Boolean {
        val action = event.actionMasked
        if (action == MotionEvent.ACTION_DOWN || action == MotionEvent.ACTION_MOVE) {
            val tx = event.x
            val ty = event.y

            // Compute distance from the D-Pad's physical touch center
            val dx = tx - virtualPadX
            val dy = ty - virtualPadY
            val distance = Math.sqrt((dx * dx + dy * dy).toDouble()).toFloat()

            if (distance <= virtualPadRadius * 1.6f) {
                // Assign a bitmask depending on which directional vector is dominant
                if (Math.abs(dx) > Math.abs(dy)) {
                    activeInputMask = if (dx > 0) BIT_RIGHT else BIT_LEFT
                } else {
                    activeInputMask = if (dy > 0) BIT_DOWN else BIT_UP
                }
                return true
            }
        }

        if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
            activeInputMask = BIT_NONE
            return true
        }
        return false
    }
}