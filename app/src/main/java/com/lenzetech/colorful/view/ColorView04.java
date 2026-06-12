package com.lenzetech.colorful.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.SweepGradient;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class ColorView04 extends View {
    private static final String TAG = "ColorPickerView";
    public static final int TYPE_FILL = 1;
    public static final int TYPE_MAGNIFY = 0;
    Paint bgPaint;
    private float circleRadius;
    private float circleX;
    private float circleY;
    private int cornorCircleType;
    private int curRGBColor;
    private boolean drawMagnifyBounds;
    private boolean drawMagnifyCircle;
    private int height;
    private Bitmap mBitmap;
    private Canvas mCanvas;
    private Bitmap magnifyBitmap;
    private Paint magnifyBoundsPaint;
    private int magnifyCircleBottom;
    private int magnifyCircleLeft;
    private float magnifyCircleRadius;
    private int magnifyCircleRight;
    private int magnifyCircleTop;
    private float magnifyCircleX;
    private float magnifyCircleY;
    private Paint magnifyPaint;
    private int padding;
    private Paint paint;
    private Paint pointPaint;
    private float pointRadius;
    private float pointX;
    private float pointY;
    private int[] rgb;
    private float scaleMultiple;
    private ShapeDrawable shapeDrawable;
    private int width;

    public ColorView04(Context context) {
        super(context);
        this.height = 0;
        this.width = 0;
        this.padding = 30;
        this.circleX = 0.0f;
        this.circleY = 0.0f;
        this.circleRadius = 0.0f;
        this.pointX = 0.0f;
        this.pointY = 0.0f;
        this.pointRadius = 0.0f;
        this.paint = new Paint();
        this.pointPaint = new Paint();
        this.magnifyPaint = new Paint();
        this.magnifyBoundsPaint = new Paint();
        this.scaleMultiple = 2.0f;
        this.mBitmap = null;
        this.magnifyBitmap = null;
        this.shapeDrawable = null;
        this.magnifyCircleX = 0.0f;
        this.magnifyCircleY = 0.0f;
        this.magnifyCircleRadius = 0.0f;
        this.magnifyCircleTop = 0;
        this.magnifyCircleLeft = 0;
        this.magnifyCircleRight = 0;
        this.magnifyCircleBottom = 0;
        this.curRGBColor = -16711936;
        this.rgb = new int[3];
        this.drawMagnifyCircle = true;
        this.drawMagnifyBounds = false;
        this.cornorCircleType = 0;
        this.bgPaint = new Paint();
    }

    public ColorView04(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.height = 0;
        this.width = 0;
        this.padding = 30;
        this.circleX = 0.0f;
        this.circleY = 0.0f;
        this.circleRadius = 0.0f;
        this.pointX = 0.0f;
        this.pointY = 0.0f;
        this.pointRadius = 0.0f;
        this.paint = new Paint();
        this.pointPaint = new Paint();
        this.magnifyPaint = new Paint();
        this.magnifyBoundsPaint = new Paint();
        this.scaleMultiple = 2.0f;
        this.mBitmap = null;
        this.magnifyBitmap = null;
        this.shapeDrawable = null;
        this.magnifyCircleX = 0.0f;
        this.magnifyCircleY = 0.0f;
        this.magnifyCircleRadius = 0.0f;
        this.magnifyCircleTop = 0;
        this.magnifyCircleLeft = 0;
        this.magnifyCircleRight = 0;
        this.magnifyCircleBottom = 0;
        this.curRGBColor = -16711936;
        this.rgb = new int[3];
        this.drawMagnifyCircle = true;
        this.drawMagnifyBounds = false;
        this.cornorCircleType = 0;
        this.bgPaint = new Paint();
    }

    public ColorView04(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.height = 0;
        this.width = 0;
        this.padding = 30;
        this.circleX = 0.0f;
        this.circleY = 0.0f;
        this.circleRadius = 0.0f;
        this.pointX = 0.0f;
        this.pointY = 0.0f;
        this.pointRadius = 0.0f;
        this.paint = new Paint();
        this.pointPaint = new Paint();
        this.magnifyPaint = new Paint();
        this.magnifyBoundsPaint = new Paint();
        this.scaleMultiple = 2.0f;
        this.mBitmap = null;
        this.magnifyBitmap = null;
        this.shapeDrawable = null;
        this.magnifyCircleX = 0.0f;
        this.magnifyCircleY = 0.0f;
        this.magnifyCircleRadius = 0.0f;
        this.magnifyCircleTop = 0;
        this.magnifyCircleLeft = 0;
        this.magnifyCircleRight = 0;
        this.magnifyCircleBottom = 0;
        this.curRGBColor = -16711936;
        this.rgb = new int[3];
        this.drawMagnifyCircle = true;
        this.drawMagnifyBounds = false;
        this.cornorCircleType = 0;
        this.bgPaint = new Paint();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Log.d(TAG, "onSizeChanged: ");
        this.height = i2;
        this.width = i;
        Log.d(TAG, "onSizeChanged: view height:" + i2 + " width:" + i);
        if (i == i2) {
            this.circleX = i / 2;
            this.circleY = i2 / 2;
            this.circleRadius = r3 - this.padding;
        } else if (i > i2) {
            this.circleX = i / 2;
            this.circleY = i2 / 2;
            this.circleRadius = r3 - this.padding;
        } else if (i < i2) {
            this.circleX = i / 2;
            this.circleY = i2 / 2;
            this.circleRadius = r3 - this.padding;
        }
        float f = this.circleRadius;
        float f2 = f / 25.0f;
        this.pointRadius = f2;
        int i5 = this.width;
        this.pointX = i5 / 2;
        this.pointY = ((f2 - (this.padding / 2)) + (i2 / 2)) - f;
        this.mBitmap = Bitmap.createBitmap(i5, this.height, Bitmap.Config.ARGB_8888);
        this.mCanvas = new Canvas(this.mBitmap);
        Log.d(TAG, "onSizeChanged: circle X:" + this.circleX + " Y:" + this.circleY + " radius:" + this.circleRadius + " pointRadius:" + this.pointRadius);
        calculateTopLeftCornerCircle();
        this.scaleMultiple = this.magnifyCircleRadius / this.pointRadius;
        StringBuilder sb = new StringBuilder();
        sb.append("onSizeChanged: scaleMultiple:");
        sb.append(this.scaleMultiple);
        Log.d(TAG, sb.toString());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public void init() {
        Log.d(TAG, "init: ");
        this.pointPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.pointPaint.setStyle(Paint.Style.STROKE);
        this.pointPaint.setStrokeWidth(10.0f);
        this.pointPaint.setAntiAlias(true);
        this.magnifyPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.magnifyPaint.setStyle(Paint.Style.STROKE);
        this.magnifyPaint.setStrokeWidth(20.0f);
        this.magnifyPaint.setAntiAlias(true);
        this.magnifyBoundsPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.magnifyBoundsPaint.setStyle(Paint.Style.STROKE);
        this.magnifyBoundsPaint.setStrokeWidth(30.0f);
        this.magnifyBoundsPaint.setAntiAlias(true);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Log.d(TAG, "onMeasure: ");
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Log.d(TAG, "onLayout: ");
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        init();
        Log.d(TAG, "onDraw: ");
        drawSweepGradinent(canvas);
        drawSweepGradinentBg(canvas);
        drawPoint(canvas);
    }

    private void drawSweepGradinentBg(Canvas canvas) {
        double d = this.circleRadius;
        Double.isNaN(d);
        this.bgPaint.setColor(this.curRGBColor);
        this.bgPaint.setStyle(Paint.Style.FILL);
        this.bgPaint.setAntiAlias(true);
        canvas.drawCircle(this.circleX, this.circleY, (float) (d * 0.3d), this.bgPaint);
    }

    private void drawSweepGradinent(Canvas canvas) {
        this.paint.setShader(new SweepGradient(this.circleX, this.circleY, new int[]{-16711936, -16711681, -16776961, -65281, SupportMenu.CATEGORY_MASK, InputDeviceCompat.SOURCE_ANY, -16711936}, (float[]) null));
        this.paint.setAntiAlias(true);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth((this.circleRadius * 2.0f) / 5.0f);
        canvas.drawCircle(this.circleX, this.circleY, (this.circleRadius * 5.0f) / 6.0f, this.paint);
        this.mCanvas.drawCircle(this.circleX, this.circleY, this.circleRadius, this.paint);
    }

    private void drawPoint(Canvas canvas) {
        canvas.drawCircle(this.pointX, this.pointY, this.pointRadius, this.pointPaint);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean isInside(float f, float f2) {
        float fSqrt;
        float f3 = this.circleX;
        if (f == f3) {
            float f4 = this.circleY;
            if (f2 != f4) {
                fSqrt = Math.abs(f2 - f4);
            } else if (f != f3 && f2 == this.circleY) {
                fSqrt = Math.abs(f2 - f3);
            } else if ((f == f3 && f2 == this.circleY) || f == f3 || f2 == this.circleY) {
                fSqrt = 0.0f;
            } else {
                float fAbs = Math.abs(f - f3);
                float fAbs2 = Math.abs(f2 - this.circleY);
                fSqrt = (float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2));
            }
        }
        Log.d(TAG, "isInside: p2pLength " + fSqrt);
        float f5 = this.circleRadius;
        int i = (fSqrt > f5 ? 1 : (fSqrt == f5 ? 0 : -1));
        double d = (double) fSqrt;
        double d2 = f5;
        Double.isNaN(d2);
        int i2 = (d > (d2 * 0.5d) ? 1 : (d == (d2 * 0.5d) ? 0 : -1));
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.curRGBColor = getPointColor();
        int action = motionEvent.getAction();
        if (action == 0) {
            Log.d(TAG, "onTouchEvent DOWN: x:" + motionEvent.getX() + " Y:" + motionEvent.getY() + " rawX:" + motionEvent.getRawX() + " rawY:" + motionEvent.getRawY());
            if (isInside(motionEvent.getX(), motionEvent.getY())) {
                this.pointX = motionEvent.getX();
                this.pointY = motionEvent.getY();
                Log.d(TAG, "onTouchEvent DOWN: 触摸点在圆的里面");
            } else {
                Log.d(TAG, "onTouchEvent DOWN: 触摸点在圆的外面");
                calculateNearestCoordinate(motionEvent.getX(), motionEvent.getY());
            }
            if (this.cornorCircleType != 0) {
                this.curRGBColor = getPointColor();
            }
            invalidate();
            return true;
        }
        if (action == 1) {
            Log.d(TAG, "onTouchEvent UP: x:" + motionEvent.getX() + " Y:" + motionEvent.getY() + " rawX:" + motionEvent.getRawX() + " rawY:" + motionEvent.getRawY());
            this.curRGBColor = getPointColor();
        } else if (action == 2) {
            Log.d(TAG, "onTouchEvent MOVE: x:" + motionEvent.getX() + " Y:" + motionEvent.getY() + " rawX:" + motionEvent.getRawX() + " rawY:" + motionEvent.getRawY());
            if (isInside(motionEvent.getX(), motionEvent.getY())) {
                this.pointX = motionEvent.getX();
                this.pointY = motionEvent.getY();
                Log.d(TAG, "onTouchEvent MOVE: 触摸点在圆的里面");
            } else {
                Log.d(TAG, "onTouchEvent MOVE: 触摸点在圆的外面");
                calculateNearestCoordinate(motionEvent.getX(), motionEvent.getY());
            }
            if (this.cornorCircleType != 0) {
                this.curRGBColor = getPointColor();
            }
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }

    private void calculateTopLeftCornerCircle() {
        double dSqrt = 3.0d - (Math.sqrt(2.0d) * 2.0d);
        float f = this.circleRadius;
        double d = f;
        Double.isNaN(d);
        float f2 = (float) (dSqrt * d);
        this.magnifyCircleRadius = f2;
        double d2 = f + f2;
        double dSqrt2 = Math.sqrt(2.0d);
        Double.isNaN(d2);
        float f3 = (float) (d2 / dSqrt2);
        float f4 = this.circleX - f3;
        this.magnifyCircleX = f4;
        float f5 = this.circleY - f3;
        this.magnifyCircleY = f5;
        float f6 = this.magnifyCircleRadius - this.pointRadius;
        this.magnifyCircleRadius = f6;
        this.magnifyCircleLeft = (int) (f4 - f6);
        this.magnifyCircleTop = (int) (f5 - f6);
        this.magnifyCircleRight = (int) (f4 + f6);
        this.magnifyCircleBottom = (int) (f5 + f6);
    }

    public void calculateNearestCoordinate(float f, float f2) {
        float fAbs = Math.abs(f - this.circleX);
        float fAbs2 = Math.abs(f2 - this.circleY);
        float fSqrt = (float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2));
        float f3 = (this.circleRadius / 7.0f) * 6.0f;
        float f4 = f3 / fSqrt;
        float f5 = fAbs * f4;
        float f6 = f4 * fAbs2;
        float f7 = this.circleX;
        if (f == f7) {
            if (f2 > f7 + f3) {
                this.pointX = f7;
                this.pointY = this.circleY + f3;
                return;
            } else {
                this.pointX = f7;
                this.pointY = this.circleY - f3;
                return;
            }
        }
        float f8 = this.circleY;
        if (f2 == f8) {
            if (f > f8 + f3) {
                this.pointY = f8;
                this.pointX = f7 + f3;
                return;
            } else {
                this.pointY = f8;
                this.pointX = f7 - f3;
                return;
            }
        }
        if (f < f7 && f2 < f8) {
            this.pointX = f7 - f5;
            this.pointY = f8 - f6;
            return;
        }
        if (f < f7 && f2 > f8) {
            this.pointX = f7 - f5;
            this.pointY = f8 + f6;
        } else if (f > f7 && f2 > f8) {
            this.pointX = f7 + f5;
            this.pointY = f8 + f6;
        } else {
            if (f <= f7 || f2 >= f8) {
                return;
            }
            this.pointX = f7 + f5;
            this.pointY = f8 - f6;
        }
    }

    private int getPointColor() {
        Log.d(TAG, "getColor: ");
        return this.mBitmap.getPixel((int) this.pointX, (int) this.pointY);
    }

    public int[] getRGBArray() {
        this.rgb[0] = Color.red(this.curRGBColor);
        this.rgb[1] = Color.green(this.curRGBColor);
        this.rgb[2] = Color.blue(this.curRGBColor);
        return this.rgb;
    }
}
