package com.assignment.pelecard_assignment

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.util.Log
import android.view.MotionEvent
import android.view.View

class SignatureView : View {
    var bitmap: Bitmap? = null
    constructor(context: Context?) : super(context)
    constructor(context: Context?, attrs: AttributeSet?) : super(context, attrs)
    constructor(context: Context?, attrs: AttributeSet?, defStyleAttr: Int) : super(
        context,
        attrs,
        defStyleAttr
    )

    constructor(
        context: Context?,
        attrs: AttributeSet?,
        defStyleAttr: Int,
        defStyleRes: Int
    ) : super(context, attrs, defStyleAttr, defStyleRes)

    private val paint = Paint().apply {
        color = Color.BLUE
        isAntiAlias = true
        style = Paint.Style.STROKE
        strokeJoin = Paint.Join.ROUND
        strokeCap = Paint.Cap.ROUND
        strokeWidth = 12f
    }
    private var path = Path()

    override fun onDraw(canvas: Canvas) {
        canvas.drawPath(path, paint)

    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        Log.i("Tag","${event}")

        event?.let {
            var localX = event.x
            var localY = event.y

            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    path = Path()
                    path.moveTo(localX,localY)
                }
                MotionEvent.ACTION_MOVE -> {
                    path.lineTo( localX,localY)
                    invalidate()
                }
                MotionEvent.ACTION_UP -> {
                    bitmap = createBitmap()
                }
            }
        }
        return true

    }
    private fun createBitmap(): Bitmap{
        val b = Bitmap.createBitmap(
            this.getMeasuredWidth(), this.getMeasuredWidth(),
            Bitmap.Config.ARGB_8888
        )
        var canvas = Canvas()
        canvas.setBitmap(b)
        this.draw(canvas)
        return b
    }

}