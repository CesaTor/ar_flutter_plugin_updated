package com.uhg0.ar_flutter_plugin_2

import android.view.View
import android.view.animation.Animation
import android.view.animation.Transformation
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Animation de la main pour guider l'utilisateur dans la détection des plans
 */
class HandMotionAnimation(
    private val containerView: View,
    private val handImageView: View
) : Animation() {

    companion object {
        private const val TWO_PI = PI.toFloat() * 2.0f
        private const val HALF_PI = PI.toFloat() / 2.0f
        private const val RADIUS_FACTOR = 20.0f
        private const val MARGIN_FACTOR = 1.2f
        private const val ANIMATION_FRAME_DELAY = 50L // 20 FPS instead of continuous
    }

    override fun applyTransformation(interpolatedTime: Float, transformation: Transformation) {
        val startAngle = HALF_PI
        val progressAngle = TWO_PI * interpolatedTime
        val currentAngle = startAngle + progressAngle

        val handWidth = handImageView.width
        val handHeight = handImageView.height

        val radius = (Math.min(containerView.width, containerView.height) / RADIUS_FACTOR) * MARGIN_FACTOR

        val newXPos = radius * cos(currentAngle) + (containerView.width - handWidth) / 2.0f
        val newYPos = radius * sin(currentAngle) + (containerView.height - handHeight) / 2.0f

        // Only invalidate if position changed significantly (reduce frequency)
        val deltaX = Math.abs(handImageView.x - newXPos)
        val deltaY = Math.abs(handImageView.y - newYPos)

        if (deltaX > 1f || deltaY > 1f) {
            handImageView.x = newXPos
            handImageView.y = newYPos
            handImageView.invalidate()
        }
    }
}
