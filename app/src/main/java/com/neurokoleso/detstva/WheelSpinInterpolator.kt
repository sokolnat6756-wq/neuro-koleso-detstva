package com.neurokoleso.detstva

import android.animation.TimeInterpolator
import kotlin.math.pow

/**
 * Ускорение в начале и плавное замедление к концу — как настоящее колесо фортуны.
 */
class WheelSpinInterpolator : TimeInterpolator {

    override fun getInterpolation(input: Float): Float {
        if (input <= 0f) return 0f
        if (input >= 1f) return 1f

        return when {
            input < ACCEL_PHASE -> {
                val t = input / ACCEL_PHASE
                ACCEL_WEIGHT * t.pow(2)
            }
            else -> {
                val t = (input - ACCEL_PHASE) / (1f - ACCEL_PHASE)
                ACCEL_WEIGHT + (1f - ACCEL_WEIGHT) * (1f - (1f - t).pow(3))
            }
        }
    }

    companion object {
        private const val ACCEL_PHASE = 0.25f
        private const val ACCEL_WEIGHT = 0.15f
    }
}
