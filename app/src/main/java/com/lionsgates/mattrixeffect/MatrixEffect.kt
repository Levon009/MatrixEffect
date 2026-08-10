package com.lionsgates.mattrixeffect

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import androidx.core.graphics.createBitmap
import kotlin.random.Random

class MatrixEffect : View {
    private val random = Random
    private val paintInitBG = Paint()
    private val paintBG = Paint()
    private val paintBitmap = Paint()
    private val paintText = Paint()
    private var mCanvas: Canvas? = null
    private var mBitmap: Bitmap? = null
    private var mWidth: Int = 0
    private var mHeight: Int = 0
    private var columns: Int = 0
    private val fontSize: Int = 15
    private val chars = "!@#@$%^&*()_+".toCharArray()
    private lateinit var textPositionByColumn: IntArray

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    init {
        paintInitBG.apply {
            isAntiAlias = true
            color = Color.BLACK
            style = Paint.Style.FILL
            strokeCap = Paint.Cap.ROUND
            alpha = 255
        }

        paintBG.apply {
            isAntiAlias = true
            color = Color.BLACK
            style = Paint.Style.FILL
            strokeCap = Paint.Cap.ROUND
            alpha = 5
        }

        paintBitmap.apply {
            isAntiAlias = true
            color = Color.BLACK
        }

        paintText.apply {
            isAntiAlias = true
            color = Color.argb(255, 0, 255, 0)
            style = Paint.Style.FILL
            strokeCap = Paint.Cap.ROUND
        }
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        mWidth = w
        mHeight = h
        mBitmap = createBitmap(mWidth, mHeight)
        mCanvas = Canvas(mBitmap!!)
        mCanvas?.drawRect(0f, 0f, mWidth.toFloat(), mHeight.toFloat(), paintInitBG)

        columns = mWidth / fontSize
        textPositionByColumn = IntArray(columns + 1)
        textPositionByColumn.forEachIndexed { index, _ ->
            textPositionByColumn[index] = random.nextInt(mHeight / 2)
        }
    }

    private fun drawText() {
        for (i in textPositionByColumn.indices) {
            mCanvas?.drawText(
                "${chars[random.nextInt(chars.size)]}",
                (i * fontSize).toFloat(),
                (textPositionByColumn[i] * fontSize).toFloat(),
                paintText
            )

            if (textPositionByColumn[i] * fontSize > mHeight && Math.random() > 0.95) {
                textPositionByColumn[i] = 0
            }
            textPositionByColumn[i]++
        }
    }

    private fun drawCanvas() {
        mCanvas?.drawRect(0f, 0f, mWidth.toFloat(), mHeight.toFloat(), paintBG)
        drawText()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawBitmap(mBitmap!!, 0f, 0f, paintBitmap)
        drawCanvas()
        invalidate()
    }
}