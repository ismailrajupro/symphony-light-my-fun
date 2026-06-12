package com.lenzetech.colorful.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class ColorView02 extends View {
    private static final String TAG = "ColorPickerView";
    public static final int TYPE_FILL = 1;
    public static final int TYPE_MAGNIFY = 0;
    double angle;
    Paint bgPaint;
    private float circleRadius;
    private float circleX;
    private float circleY;
    private Context context;
    private int cornorCircleType;
    private int curRGBColor;
    private boolean drawMagnifyBounds;
    private boolean drawMagnifyCircle;
    private int height;
    int i;
    private Bitmap mBitmap;
    private Canvas mCanvas;
    private OnUpActionListener mUp;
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
    private Matrix matrix;
    Point p1;
    Point p2;
    private Paint paint;
    private Paint pointPaint;
    private float pointRadius;
    private float pointX;
    private float pointY;
    private int[] rgb;
    private float scaleMultiple;
    private ShapeDrawable shapeDrawable;
    private ShapeDrawable shapeDrawableBg;
    double theta;
    private int width;

    public interface OnUpActionListener {
        void OnUp(int i);
    }

    private void translate() {
    }

    public ColorView02(Context context) {
        super(context);
        this.height = 0;
        this.width = 0;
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
        this.shapeDrawableBg = null;
        this.matrix = new Matrix();
        this.magnifyCircleX = 0.0f;
        this.magnifyCircleY = 0.0f;
        this.magnifyCircleRadius = 0.0f;
        this.magnifyCircleTop = 0;
        this.magnifyCircleLeft = 0;
        this.magnifyCircleRight = 0;
        this.magnifyCircleBottom = 0;
        this.curRGBColor = InputDeviceCompat.SOURCE_ANY;
        this.rgb = new int[3];
        this.drawMagnifyCircle = true;
        this.drawMagnifyBounds = false;
        this.cornorCircleType = 0;
        this.bgPaint = new Paint();
        this.i = 0;
        this.mUp = null;
    }

    public ColorView02(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.height = 0;
        this.width = 0;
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
        this.shapeDrawableBg = null;
        this.matrix = new Matrix();
        this.magnifyCircleX = 0.0f;
        this.magnifyCircleY = 0.0f;
        this.magnifyCircleRadius = 0.0f;
        this.magnifyCircleTop = 0;
        this.magnifyCircleLeft = 0;
        this.magnifyCircleRight = 0;
        this.magnifyCircleBottom = 0;
        this.curRGBColor = InputDeviceCompat.SOURCE_ANY;
        this.rgb = new int[3];
        this.drawMagnifyCircle = true;
        this.drawMagnifyBounds = false;
        this.cornorCircleType = 0;
        this.bgPaint = new Paint();
        this.i = 0;
        this.mUp = null;
    }

    public ColorView02(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.height = 0;
        this.width = 0;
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
        this.shapeDrawableBg = null;
        this.matrix = new Matrix();
        this.magnifyCircleX = 0.0f;
        this.magnifyCircleY = 0.0f;
        this.magnifyCircleRadius = 0.0f;
        this.magnifyCircleTop = 0;
        this.magnifyCircleLeft = 0;
        this.magnifyCircleRight = 0;
        this.magnifyCircleBottom = 0;
        this.curRGBColor = InputDeviceCompat.SOURCE_ANY;
        this.rgb = new int[3];
        this.drawMagnifyCircle = true;
        this.drawMagnifyBounds = false;
        this.cornorCircleType = 0;
        this.bgPaint = new Paint();
        this.i = 0;
        this.mUp = null;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Log.d(TAG, "onSizeChanged: ");
        this.height = i2;
        this.width = i;
        Log.d(TAG, "onSizeChanged: view height:" + i2 + " width:" + i);
        if (i == i2) {
            float f = i / 2;
            this.circleX = f;
            this.circleY = i2 / 2;
            this.circleRadius = f;
        } else if (i > i2) {
            this.circleX = i / 2;
            float f2 = i2 / 2;
            this.circleY = f2;
            this.circleRadius = f2;
        } else if (i < i2) {
            float f3 = i / 2;
            this.circleX = f3;
            this.circleY = i2 / 2;
            this.circleRadius = f3;
        }
        this.pointX = this.circleX;
        this.pointY = this.circleY;
        float f4 = this.circleRadius;
        this.pointRadius = f4 / 25.0f;
        this.circleRadius = (f4 * 24.0f) / 25.0f;
        this.mBitmap = Bitmap.createBitmap(this.width, this.height, Bitmap.Config.ARGB_8888);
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
        this.bgPaint.setColor(this.curRGBColor);
        this.bgPaint.setStyle(Paint.Style.STROKE);
        this.bgPaint.setAntiAlias(true);
        Paint paint = this.bgPaint;
        double d = this.circleRadius;
        Double.isNaN(d);
        paint.setStrokeWidth((float) (d * 0.05d));
        canvas.drawCircle(this.circleX, this.circleY, this.circleRadius, this.bgPaint);
    }

    private void drawSweepGradinent(Canvas canvas) {
        this.paint.setShader(new SweepGradient(this.circleX, this.circleY, new int[]{-1, Color.parseColor("#ff37b9fe"), -1, Color.parseColor("#fffec463"), -1}, (float[]) null));
        this.paint.setAntiAlias(true);
        canvas.drawCircle(this.circleX, this.circleY, this.circleRadius, this.paint);
        this.mCanvas.drawCircle(this.circleX, this.circleY, this.circleRadius, this.paint);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(this.circleRadius / 2.0f);
        canvas.drawCircle(this.circleX, this.circleY, this.circleRadius / 2.0f, paint);
    }

    private void drawRadialGradient(Canvas canvas) {
        this.paint.setShader(new RadialGradient(this.circleX, this.circleY, this.circleRadius, new int[]{-1, 0}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawCircle(this.circleX, this.circleY, this.circleRadius, this.paint);
        this.mCanvas.drawCircle(this.circleX, this.circleY, this.circleRadius, this.paint);
    }

    private void drawPoint(Canvas canvas) {
        canvas.drawCircle(this.pointX, this.pointY, this.pointRadius, this.pointPaint);
    }

    private void drawMagnifyCircle(Canvas canvas) {
        int i = this.cornorCircleType;
        if (i == 0) {
            if (this.magnifyBitmap == null) {
                Bitmap bitmap = this.mBitmap;
                float f = this.width;
                float f2 = this.scaleMultiple;
                this.magnifyBitmap = Bitmap.createScaledBitmap(bitmap, (int) (f * f2), (int) (this.height * f2), true);
                BitmapShader bitmapShader = new BitmapShader(this.magnifyBitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                this.shapeDrawable = shapeDrawable;
                shapeDrawable.getPaint().setShader(bitmapShader);
                this.shapeDrawable.setBounds(this.magnifyCircleLeft, this.magnifyCircleTop, this.magnifyCircleRight, this.magnifyCircleBottom);
                translate();
            }
            this.shapeDrawable.draw(canvas);
        } else if (i == 1) {
            if (this.magnifyBitmap == null) {
                this.magnifyPaint.setColor(this.curRGBColor);
                this.magnifyPaint.setStyle(Paint.Style.FILL);
                this.magnifyPaint.setStrokeWidth(1.0f);
                this.magnifyPaint.setAntiAlias(true);
            }
            this.magnifyPaint.setColor(this.curRGBColor);
            canvas.drawCircle(this.magnifyCircleX, this.magnifyCircleY, this.magnifyCircleRadius, this.magnifyPaint);
        }
        if (this.drawMagnifyBounds) {
            canvas.drawCircle(this.magnifyCircleX, this.magnifyCircleY, this.magnifyCircleRadius + 1.0f, this.magnifyBoundsPaint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean isInside(float f, float f2) {
        float fSqrt = 0.0f;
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
        return fSqrt < this.circleRadius;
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
            this.p1 = new Point(Math.round(this.circleX), Math.round(this.circleY));
            Point point = new Point(Math.round(motionEvent.getX()), Math.round(motionEvent.getY()));
            this.p2 = point;
            double dAtan2 = Math.atan2((double) (point.x - this.p1.x), (double) (this.p1.y - this.p2.y));
            this.angle = dAtan2;
            this.theta = dAtan2 * 57.29577951308232d;
            int iIntValue = new Double(this.theta).intValue();
            this.i = iIntValue;
            this.i = iIntValue + 180;
            Log.d("View-ACTION_UP", "theta=" + this.i);
            this.mUp.OnUp(this.i);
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
            if (this.cornorCircleType == 0) {
                translate();
            } else {
                this.curRGBColor = getPointColor();
            }
            invalidate();
            this.p1 = new Point(Math.round(this.circleX), Math.round(this.circleY));
            this.p2 = new Point(Math.round(motionEvent.getX()), Math.round(motionEvent.getY()));
            double dAtan22 = Math.atan2(this.p2.x - this.p1.x, this.p1.y - this.p2.y);
            this.angle = dAtan22;
            this.theta = dAtan22 * 57.29577951308232d;
            int iIntValue2 = new Double(this.theta).intValue();
            this.i = iIntValue2;
            this.i = iIntValue2 + 180;
            Log.d("View-ACTION_MOVE", "theta=" + this.i);
            this.mUp.OnUp(this.i);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOnUpActionListener(OnUpActionListener onUpActionListener) {
        this.mUp = onUpActionListener;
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
        float f3 = this.circleRadius;
        float f4 = ((f3 / fSqrt) * fAbs) - 5.0f;
        float f5 = ((f3 / fSqrt) * fAbs2) - 5.0f;
        float f6 = this.circleX;
        if (f == f6) {
            if (f2 > f6 + f3) {
                this.pointX = f6;
                this.pointY = this.circleY + f3;
                return;
            } else {
                this.pointX = f6;
                this.pointY = this.circleY - f3;
                return;
            }
        }
        float f7 = this.circleY;
        if (f2 == f7) {
            if (f > f7 + f3) {
                this.pointY = f7;
                this.pointX = f6 + f3;
                return;
            } else {
                this.pointY = f7;
                this.pointX = f6 - f3;
                return;
            }
        }
        if (f < f6 && f2 < f7) {
            this.pointX = f6 - f4;
            this.pointY = f7 - f5;
            return;
        }
        if (f < f6 && f2 > f7) {
            this.pointX = f6 - f4;
            this.pointY = f7 + f5;
        } else if (f > f6 && f2 > f7) {
            this.pointX = f6 + f4;
            this.pointY = f7 + f5;
        } else {
            if (f <= f6 || f2 >= f7) {
                return;
            }
            this.pointX = f6 + f4;
            this.pointY = f7 - f5;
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

    public int getCurRGBColor() {
        return this.curRGBColor;
    }

    public boolean isDrawMagnifyCircle() {
        return this.drawMagnifyCircle;
    }

    public void setDrawMagnifyCircle(boolean z) {
        this.drawMagnifyCircle = z;
    }

    public boolean isDrawMagnifyBounds() {
        return this.drawMagnifyBounds;
    }

    public void setDrawMagnifyBounds(boolean z) {
        this.drawMagnifyBounds = z;
    }

    public void setCornorCircleType(int i) {
        this.cornorCircleType = i;
    }

    private void setScaleMultiple(float f) {
        this.scaleMultiple = f;
    }

    private void setPointRadius(float f) {
        this.pointRadius = f;
    }
}
