package com.neurokoleso.detstva

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import android.view.animation.OvershootInterpolator
import androidx.core.content.ContextCompat
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin
import kotlin.random.Random

class WheelView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val categories = TaskCategory.all
    private val sectorPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val highlightPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 14f
        color = Color.WHITE
    }
    private val glowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 28f
        color = Color.argb(80, 255, 255, 255)
    }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        color = ContextCompat.getColor(context, R.color.white)
        isFakeBoldText = true
    }
    private val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 8f
        color = ContextCompat.getColor(context, R.color.white)
    }
    private val shadowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.wheel_shadow)
        alpha = 100
    }
    private val arcBounds = RectF()

    private var currentRotation = 0f
    private var spinAnimator: ValueAnimator? = null
    private var highlightAnimator: ValueAnimator? = null
    private var highlightedIndex: Int = -1
    private var highlightPulse = 0f

    var onSpinFinished: ((TaskCategory) -> Unit)? = null

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (width <= 0 || height <= 0) return

        val size = min(width, height).toFloat()
        val padding = 20f
        if (size <= padding) return
        val radius = size / 2f - padding
        val cx = width / 2f
        val cy = height / 2f

        arcBounds.set(cx - radius, cy - radius, cx + radius, cy + radius)

        canvas.drawCircle(cx, cy + 6f, radius + 4f, shadowPaint)

        canvas.save()
        canvas.rotate(currentRotation, cx, cy)

        val sweepAngle = 360f / categories.size
        categories.forEachIndexed { index, category ->
            val isHighlighted = index == highlightedIndex
            val baseColor = ContextCompat.getColor(context, category.colorResId)
            sectorPaint.color = if (isHighlighted) {
                lightenColor(baseColor, 0.15f + highlightPulse * 0.2f)
            } else {
                baseColor
            }

            val startAngle = index * sweepAngle - 90f
            canvas.drawArc(arcBounds, startAngle, sweepAngle, true, sectorPaint)

            if (isHighlighted) {
                canvas.drawArc(arcBounds, startAngle + 2f, sweepAngle - 4f, false, glowPaint)
                highlightPaint.alpha = (180 + highlightPulse * 75).toInt()
                canvas.drawArc(arcBounds, startAngle + 4f, sweepAngle - 8f, false, highlightPaint)
            }

            val midAngle = Math.toRadians((startAngle + sweepAngle / 2).toDouble())
            val emojiRadius = radius * 0.62f
            val emojiX = cx + cos(midAngle).toFloat() * emojiRadius
            val emojiY = cy + sin(midAngle).toFloat() * emojiRadius

            textPaint.textSize = radius * (if (isHighlighted) 0.26f else 0.22f)
            canvas.drawText(category.emoji, emojiX, emojiY + textPaint.textSize * 0.35f, textPaint)
        }

        canvas.drawCircle(cx, cy, radius, borderPaint)
        canvas.restore()

        sectorPaint.color = ContextCompat.getColor(context, R.color.wheel_center)
        canvas.drawCircle(cx, cy, radius * 0.2f, sectorPaint)
        canvas.drawCircle(cx, cy, radius * 0.2f, borderPaint)
    }

    fun spinToCategory(category: TaskCategory, onFinished: () -> Unit) {
        if (spinAnimator?.isRunning == true) return

        clearHighlight()

        val categoryIndex = TaskRepository.getCategoryIndex(category)
        val sectorAngle = 360f / categories.size
        val targetSectorCenter = categoryIndex * sectorAngle + sectorAngle / 2f

        val extraSpins = (5..7).random() * 360f
        val normalizedCurrent = currentRotation % 360f
        var delta = (360f - targetSectorCenter) - normalizedCurrent
        if (delta < 0f) delta += 360f
        val targetRotation = currentRotation + extraSpins + delta

        spinAnimator = ValueAnimator.ofFloat(currentRotation, targetRotation).apply {
            duration = 4200L
            interpolator = WheelSpinInterpolator()
            addUpdateListener { animator ->
                currentRotation = animator.animatedValue as Float
                invalidate()
            }
            addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    currentRotation %= 360f
                    playStopBounce(categoryIndex) {
                        onSpinFinished?.invoke(category)
                        onFinished()
                    }
                }
            })
            start()
        }
    }

    private fun playStopBounce(categoryIndex: Int, onComplete: () -> Unit) {
        val bounceStart = currentRotation
        ValueAnimator.ofFloat(0f, 1f).apply {
            duration = 450L
            interpolator = OvershootInterpolator(1.8f)
            addUpdateListener { animator ->
                val t = animator.animatedValue as Float
                currentRotation = bounceStart + t * 8f
                invalidate()
            }
            addListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    currentRotation = bounceStart
                    startHighlightPulse(categoryIndex)
                    onComplete()
                }
            })
            start()
        }
    }

    private fun startHighlightPulse(categoryIndex: Int) {
        highlightedIndex = categoryIndex
        highlightAnimator = ValueAnimator.ofFloat(0f, 1f).apply {
            duration = 900L
            repeatCount = 2
            repeatMode = ValueAnimator.REVERSE
            addUpdateListener { animator ->
                highlightPulse = animator.animatedValue as Float
                invalidate()
            }
            start()
        }
    }

    fun clearHighlight() {
        highlightAnimator?.cancel()
        highlightedIndex = -1
        highlightPulse = 0f
        invalidate()
    }

    fun isSpinning(): Boolean = spinAnimator?.isRunning == true

    private fun lightenColor(color: Int, amount: Float): Int {
        val r = Color.red(color)
        val g = Color.green(color)
        val b = Color.blue(color)
        return Color.rgb(
            (r + (255 - r) * amount).toInt().coerceIn(0, 255),
            (g + (255 - g) * amount).toInt().coerceIn(0, 255),
            (b + (255 - b) * amount).toInt().coerceIn(0, 255)
        )
    }

    override fun onDetachedFromWindow() {
        spinAnimator?.cancel()
        highlightAnimator?.cancel()
        super.onDetachedFromWindow()
    }
}
