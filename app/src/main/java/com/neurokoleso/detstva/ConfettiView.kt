package com.neurokoleso.detstva

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Context
import android.graphics.drawable.GradientDrawable
import android.util.AttributeSet
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

class ConfettiView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val confettiColors = intArrayOf(
        R.color.category_creativity,
        R.color.category_movement,
        R.color.category_riddles,
        R.color.category_fun,
        R.color.category_kindness,
        R.color.category_learning,
        R.color.category_robot,
        R.color.category_surprise,
        R.color.yellow_bright,
        R.color.sky_blue,
        R.color.purple_primary,
        R.color.pink_bright
    )

    private val celebrationEmojis = arrayOf("🎉", "✨", "⭐", "🌟", "💫", "🎊", "🎈", "💖")

    init {
        clipChildren = false
        clipToPadding = false
        elevation = 32f
        visibility = INVISIBLE
    }

    fun burst() {
        launchBurst(width / 2f, height * 0.4f, PARTICLE_COUNT, useEmojis = false)
    }

    fun burstCelebration() {
        launchBurst(width / 2f, height * 0.7f, CELEBRATION_PARTICLE_COUNT, useEmojis = true)
    }

    private fun launchBurst(centerX: Float, centerY: Float, count: Int, useEmojis: Boolean) {
        if (width == 0 || height == 0) {
            post { launchBurst(centerX, centerY, count, useEmojis) }
            return
        }

        removeAllViews()
        bringToFront()
        visibility = VISIBLE

        val cx = if (centerX > 0f) centerX else width / 2f
        val cy = if (centerY > 0f) centerY else height * 0.4f

        repeat(count) { index ->
            val angle = Random.nextFloat() * 360f
            val distance = Random.nextFloat() * 280f + 120f
            val rad = Math.toRadians(angle.toDouble())
            val endX = cos(rad).toFloat() * distance
            val endY = sin(rad).toFloat() * distance + Random.nextFloat() * 180f

            val piece = if (useEmojis && index % 2 == 0) {
                createEmojiPiece()
            } else {
                createColorPiece()
            }

            val size = piece.layoutParams.width
            piece.x = cx - size / 2f
            piece.y = cy - size / 2f
            piece.alpha = 1f
            piece.rotation = Random.nextFloat() * 360f

            addView(piece)

            val duration = (Random.nextInt(1400) + 1800).toLong()
            val animatorSet = AnimatorSet().apply {
                playTogether(
                    ObjectAnimator.ofFloat(piece, TRANSLATION_X, endX),
                    ObjectAnimator.ofFloat(piece, TRANSLATION_Y, endY),
                    ObjectAnimator.ofFloat(piece, ROTATION, piece.rotation + Random.nextFloat() * 720f - 360f),
                    ObjectAnimator.ofFloat(piece, ALPHA, 1f, 0f)
                )
                this.duration = duration
                startDelay = Random.nextInt(200).toLong()
            }
            animatorSet.start()
        }

        postDelayed({
            removeAllViews()
            visibility = INVISIBLE
        }, 3500)
    }

    private fun createEmojiPiece(): TextView {
        val size = dp(Random.nextInt(6) + 22)
        return TextView(context).apply {
            layoutParams = LayoutParams(size, size)
            text = celebrationEmojis.random()
            gravity = Gravity.CENTER
            setTextSize(TypedValue.COMPLEX_UNIT_SP, Random.nextInt(4) + 18f)
        }
    }

    private fun createColorPiece(): View {
        val size = dp(Random.nextInt(8) + 10)
        val color = ContextCompat.getColor(context, confettiColors.random())
        return View(context).apply {
            layoutParams = LayoutParams(size, size)
            background = GradientDrawable().apply {
                shape = if (Random.nextBoolean()) GradientDrawable.OVAL else GradientDrawable.RECTANGLE
                setColor(color)
                cornerRadius = if (shape == GradientDrawable.RECTANGLE) dp(2).toFloat() else 0f
            }
        }
    }

    private fun dp(value: Int): Int =
        TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            value.toFloat(),
            resources.displayMetrics
        ).toInt()

    companion object {
        private const val PARTICLE_COUNT = 40
        private const val CELEBRATION_PARTICLE_COUNT = 55
    }
}
