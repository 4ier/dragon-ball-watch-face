package com.dragonball.radar.watchface

import android.graphics.*
import android.os.Handler
import android.os.Message
import android.support.wearable.watchface.CanvasWatchFaceService
import android.support.wearable.watchface.WatchFaceStyle
import android.view.SurfaceHolder
import java.lang.ref.WeakReference
import java.util.*
import kotlin.math.*

class DragonBallRadarWatchFaceService : CanvasWatchFaceService() {

    companion object {
        private const val INTERACTIVE_UPDATE_RATE_MS = 1000
        private const val MSG_UPDATE_TIME = 0
    }

    override fun onCreateEngine(): Engine {
        return Engine()
    }

    private class EngineHandler(reference: DragonBallRadarWatchFaceService.Engine) : Handler() {
        private val mWeakReference: WeakReference<DragonBallRadarWatchFaceService.Engine> = WeakReference(reference)

        override fun handleMessage(msg: Message) {
            val engine = mWeakReference.get()
            if (engine != null) {
                when (msg.what) {
                    MSG_UPDATE_TIME -> engine.handleUpdateTimeMessage()
                }
            }
        }
    }

    inner class Engine : CanvasWatchFaceService.Engine() {

        private lateinit var mUpdateTimeHandler: Handler

        private var mCalendar: Calendar = Calendar.getInstance()
        private var mAmbient: Boolean = false
        private var mLowBitAmbient: Boolean = false

        // Dragon Ball Radar Graphics
        private lateinit var mBackgroundPaint: Paint
        private lateinit var mRadarGridPaint: Paint
        private lateinit var mRadarSweepPaint: Paint
        private lateinit var mDragonBallPaint: Paint
        private lateinit var mTimePaint: Paint
        private lateinit var mDatePaint: Paint

        private var mCenterX: Float = 0f
        private var mCenterY: Float = 0f
        private var mRadarRadius: Float = 0f

        // Animation
        private var mSweepAngle: Float = 0f
        
        // Dragon Ball positions (7 balls)
        private val mDragonBalls = mutableListOf<DragonBall>()

        data class DragonBall(
            val x: Float,
            val y: Float,
            val stars: Int, // 1-7 stars
            var visible: Boolean = false
        )

        override fun onCreate(holder: SurfaceHolder) {
            super.onCreate(holder)

            setWatchFaceStyle(WatchFaceStyle.Builder(this@DragonBallRadarWatchFaceService)
                .setAcceptsTapEvents(true)
                .setStatusBarGravity(Gravity.TOP or Gravity.CENTER_HORIZONTAL)
                .setHotwordIndicatorGravity(Gravity.TOP or Gravity.LEFT)
                .setViewProtectionMode(WatchFaceStyle.PROTECT_STATUS_BAR or WatchFaceStyle.PROTECT_HOTWORD_INDICATOR)
                .build())

            initializePaints()
            mUpdateTimeHandler = EngineHandler(this)
        }

        private fun initializePaints() {
            // Radar background (dark green/black)
            mBackgroundPaint = Paint().apply {
                color = Color.parseColor("#001100")
                isAntiAlias = true
            }

            // Radar grid lines (bright green)
            mRadarGridPaint = Paint().apply {
                color = Color.parseColor("#00FF00")
                strokeWidth = 2f
                style = Paint.Style.STROKE
                isAntiAlias = true
                alpha = 180
            }

            // Radar sweep line (bright green with gradient)
            mRadarSweepPaint = Paint().apply {
                color = Color.parseColor("#00FF00")
                strokeWidth = 3f
                style = Paint.Style.STROKE
                isAntiAlias = true
            }

            // Dragon Ball paint (orange with glow effect)
            mDragonBallPaint = Paint().apply {
                color = Color.parseColor("#FF7F00")
                isAntiAlias = true
                setShadowLayer(10f, 0f, 0f, Color.parseColor("#FFFF00"))
            }

            // Time display (green digital style)
            mTimePaint = Paint().apply {
                color = Color.parseColor("#00FF00")
                textSize = 32f
                typeface = Typeface.MONOSPACE
                isAntiAlias = true
                textAlign = Paint.Align.CENTER
            }

            // Date display 
            mDatePaint = Paint().apply {
                color = Color.parseColor("#00CC00")
                textSize = 16f
                typeface = Typeface.MONOSPACE
                isAntiAlias = true
                textAlign = Paint.Align.CENTER
            }
        }

        override fun onDestroy() {
            mUpdateTimeHandler.removeMessages(MSG_UPDATE_TIME)
            super.onDestroy()
        }

        override fun onVisibilityChanged(visible: Boolean) {
            super.onVisibilityChanged(visible)
            if (visible) {
                registerReceiver()
                mCalendar.timeZone = TimeZone.getDefault()
                invalidate()
            } else {
                unregisterReceiver()
            }
            updateTimer()
        }

        override fun onSurfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
            super.onSurfaceChanged(holder, format, width, height)
            
            // Optimize for OPPO Watch rectangular display
            mCenterX = width / 2f
            mCenterY = height / 2f
            mRadarRadius = minOf(width, height) / 2.5f

            // Initialize Dragon Ball positions in circular pattern
            initializeDragonBalls()
        }

        private fun initializeDragonBalls() {
            mDragonBalls.clear()
            for (i in 1..7) {
                val angle = (i - 1) * 2 * PI / 7
                val distance = mRadarRadius * 0.7f
                val x = mCenterX + (distance * cos(angle)).toFloat()
                val y = mCenterY + (distance * sin(angle)).toFloat()
                mDragonBalls.add(DragonBall(x, y, i, false))
            }
        }

        override fun onDraw(canvas: Canvas, bounds: Rect) {
            val now = System.currentTimeMillis()
            mCalendar.timeInMillis = now

            // Draw radar background
            canvas.drawRect(bounds, mBackgroundPaint)

            // Draw radar grid
            drawRadarGrid(canvas)

            // Draw radar sweep
            drawRadarSweep(canvas)

            // Draw Dragon Balls
            drawDragonBalls(canvas)

            // Draw time display
            drawTimeDisplay(canvas)

            // Update sweep animation
            mSweepAngle += 2f
            if (mSweepAngle >= 360f) mSweepAngle = 0f
        }

        private fun drawRadarGrid(canvas: Canvas) {
            // Draw concentric circles
            for (i in 1..4) {
                val radius = mRadarRadius * i / 4f
                canvas.drawCircle(mCenterX, mCenterY, radius, mRadarGridPaint)
            }

            // Draw cross lines
            canvas.drawLine(mCenterX - mRadarRadius, mCenterY, mCenterX + mRadarRadius, mCenterY, mRadarGridPaint)
            canvas.drawLine(mCenterX, mCenterY - mRadarRadius, mCenterX, mCenterY + mRadarRadius, mRadarGridPaint)

            // Draw diagonal lines
            val diagonal = mRadarRadius * 0.707f
            canvas.drawLine(mCenterX - diagonal, mCenterY - diagonal, mCenterX + diagonal, mCenterY + diagonal, mRadarGridPaint)
            canvas.drawLine(mCenterX - diagonal, mCenterY + diagonal, mCenterX + diagonal, mCenterY - diagonal, mRadarGridPaint)
        }

        private fun drawRadarSweep(canvas: Canvas) {
            if (mAmbient) return // Skip animation in ambient mode

            val sweepX = mCenterX + mRadarRadius * cos(Math.toRadians(mSweepAngle.toDouble())).toFloat()
            val sweepY = mCenterY + mRadarRadius * sin(Math.toRadians(mSweepAngle.toDouble())).toFloat()
            
            canvas.drawLine(mCenterX, mCenterY, sweepX, sweepY, mRadarSweepPaint)
            
            // Draw sweep arc for fade effect
            val sweepArc = RectF(mCenterX - mRadarRadius, mCenterY - mRadarRadius, 
                                mCenterX + mRadarRadius, mCenterY + mRadarRadius)
            
            mRadarSweepPaint.alpha = 100
            canvas.drawArc(sweepArc, mSweepAngle - 30f, 30f, true, mRadarSweepPaint)
            mRadarSweepPaint.alpha = 255
        }

        private fun drawDragonBalls(canvas: Canvas) {
            // Make Dragon Balls appear when sweep passes over them
            mDragonBalls.forEach { ball ->
                val ballAngle = atan2(ball.y - mCenterY, ball.x - mCenterX) * 180 / PI
                val normalizedBallAngle = if (ballAngle < 0) ballAngle + 360 else ballAngle
                val normalizedSweepAngle = if (mSweepAngle < 0) mSweepAngle + 360 else mSweepAngle

                // Show ball if sweep has passed over it recently
                ball.visible = abs(normalizedSweepAngle - normalizedBallAngle) < 60 || 
                              abs(normalizedSweepAngle - normalizedBallAngle - 360) < 60 ||
                              abs(normalizedSweepAngle - normalizedBallAngle + 360) < 60

                if (ball.visible || mAmbient) {
                    // Draw Dragon Ball
                    canvas.drawCircle(ball.x, ball.y, 12f, mDragonBallPaint)
                    
                    // Draw stars on the ball
                    mTimePaint.textSize = 12f
                    mTimePaint.color = Color.RED
                    canvas.drawText(ball.stars.toString(), ball.x, ball.y + 4f, mTimePaint)
                }
            }
        }

        private fun drawTimeDisplay(canvas: Canvas) {
            val timeText = String.format("%02d:%02d", 
                mCalendar.get(Calendar.HOUR_OF_DAY),
                mCalendar.get(Calendar.MINUTE))
            
            val dateText = String.format("%02d/%02d", 
                mCalendar.get(Calendar.MONTH) + 1,
                mCalendar.get(Calendar.DAY_OF_MONTH))

            // Position time at bottom of radar
            mTimePaint.textSize = 32f
            mTimePaint.color = Color.parseColor("#00FF00")
            canvas.drawText(timeText, mCenterX, mCenterY + mRadarRadius + 50f, mTimePaint)
            
            canvas.drawText(dateText, mCenterX, mCenterY + mRadarRadius + 80f, mDatePaint)
        }

        override fun onAmbientModeChanged(inAmbientMode: Boolean) {
            super.onAmbientModeChanged(inAmbientMode)
            mAmbient = inAmbientMode

            if (mLowBitAmbient) {
                mRadarGridPaint.isAntiAlias = !inAmbientMode
                mDragonBallPaint.isAntiAlias = !inAmbientMode
                mTimePaint.isAntiAlias = !inAmbientMode
            }

            invalidate()
            updateTimer()
        }

        override fun onPropertiesChanged(properties: Bundle) {
            super.onPropertiesChanged(properties)
            mLowBitAmbient = properties.getBoolean(PROPERTY_LOW_BIT_AMBIENT, false)
        }

        override fun onTimeTick() {
            super.onTimeTick()
            invalidate()
        }

        fun handleUpdateTimeMessage() {
            invalidate()
            if (shouldTimerBeRunning()) {
                val timeMs = System.currentTimeMillis()
                val delayMs = INTERACTIVE_UPDATE_RATE_MS - timeMs % INTERACTIVE_UPDATE_RATE_MS
                mUpdateTimeHandler.sendEmptyMessageDelayed(MSG_UPDATE_TIME, delayMs)
            }
        }

        private fun updateTimer() {
            mUpdateTimeHandler.removeMessages(MSG_UPDATE_TIME)
            if (shouldTimerBeRunning()) {
                mUpdateTimeHandler.sendEmptyMessage(MSG_UPDATE_TIME)
            }
        }

        private fun shouldTimerBeRunning(): Boolean {
            return isVisible && !mAmbient
        }

        private fun registerReceiver() {
            // Implementation for time zone changes if needed
        }

        private fun unregisterReceiver() {
            // Implementation for time zone changes if needed
        }
    }
}