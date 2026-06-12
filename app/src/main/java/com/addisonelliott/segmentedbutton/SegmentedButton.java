package com.addisonelliott.segmentedbutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import codetail.graphics.drawables.DrawableHotspotTouch;
import codetail.graphics.drawables.RippleDrawable;

/* JADX INFO: loaded from: classes.dex */
public class SegmentedButton extends View {
    private static final Bitmap.Config BITMAP_CONFIG = Bitmap.Config.ARGB_8888;
    private static final int COLORDRAWABLE_SIZE = 2;
    private static final String TAG = "SegmentedButton";
    private Path backgroundClipPath;
    private Drawable backgroundDrawable;
    private Paint backgroundPaint;
    private int backgroundRadius;
    private Drawable drawable;
    private PorterDuffColorFilter drawableColorFilter;
    private int drawableGravity;
    private int drawableHeight;
    private int drawablePadding;
    private PointF drawablePosition;
    private int drawableTint;
    private int drawableWidth;
    private TextUtils.TruncateAt ellipsize;
    private boolean hasDrawableHeight;
    private boolean hasDrawableTint;
    private boolean hasDrawableWidth;
    private boolean hasSelectedDrawableTint;
    private boolean hasSelectedTextColor;
    private boolean hasText;
    private boolean isClippingLeft;
    private SegmentedButton leftButton;
    private int linesCount;
    private OnVisibilityChangedListener onVisibilityChangedListener;
    private Path path;
    private RectF rectF;
    private float relativeClipPosition;
    private SegmentedButton rightButton;
    private int rippleColor;
    private RippleDrawable rippleDrawable;
    private android.graphics.drawable.RippleDrawable rippleDrawableLollipop;
    private boolean rounded;
    private Drawable selectedBackgroundDrawable;
    private Paint selectedBackgroundPaint;
    private Paint selectedButtonBorderPaint;
    private float[] selectedButtonRadii;
    private int selectedButtonRadius;
    private PorterDuffColorFilter selectedDrawableColorFilter;
    private int selectedDrawableTint;
    private int selectedTextColor;
    private Typeface selectedTextTypeface;
    private String text;
    private int textColor;
    private int textMaxWidth;
    private TextPaint textPaint;
    private PointF textPosition;
    private float textSize;
    private StaticLayout textStaticLayout;
    private Typeface textTypeface;

    public interface OnVisibilityChangedListener {
        void onVisibilityChanged(SegmentedButton segmentedButton, int i);
    }

    public SegmentedButton(Context context) {
        super(context);
        init(context, null);
    }

    public SegmentedButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public SegmentedButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        getAttributes(context, attributeSet);
        initText();
        initDrawable();
        this.relativeClipPosition = 0.0f;
        this.isClippingLeft = true;
        this.backgroundRadius = 0;
        this.leftButton = null;
        this.rightButton = null;
        this.rectF = new RectF();
        this.path = new Path();
        setClickable(true);
    }

    private void getAttributes(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SegmentedButton);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButton_android_background)) {
            this.backgroundDrawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.SegmentedButton_android_background);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButton_selectedBackground)) {
            this.selectedBackgroundDrawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.SegmentedButton_selectedBackground);
        }
        this.rounded = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SegmentedButton_rounded, false);
        setRipple(typedArrayObtainStyledAttributes.getColor(R.styleable.SegmentedButton_rippleColor, -7829368));
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButton_drawable)) {
            this.drawable = readCompatDrawable(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.SegmentedButton_drawable, -1));
        }
        this.drawablePadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButton_drawablePadding, 0);
        this.hasDrawableTint = typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButton_drawableTint);
        this.drawableTint = typedArrayObtainStyledAttributes.getColor(R.styleable.SegmentedButton_drawableTint, -1);
        this.hasSelectedDrawableTint = typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButton_selectedDrawableTint);
        this.selectedDrawableTint = typedArrayObtainStyledAttributes.getColor(R.styleable.SegmentedButton_selectedDrawableTint, -1);
        this.hasDrawableWidth = typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButton_drawableWidth);
        this.hasDrawableHeight = typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButton_drawableHeight);
        this.drawableWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButton_drawableWidth, -1);
        this.drawableHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButton_drawableHeight, -1);
        this.drawableGravity = typedArrayObtainStyledAttributes.getInteger(R.styleable.SegmentedButton_drawableGravity, 3);
        this.hasText = typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButton_text);
        this.text = typedArrayObtainStyledAttributes.getString(R.styleable.SegmentedButton_text);
        this.textColor = typedArrayObtainStyledAttributes.getColor(R.styleable.SegmentedButton_textColor, -7829368);
        this.hasSelectedTextColor = typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButton_selectedTextColor);
        this.selectedTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.SegmentedButton_selectedTextColor, -1);
        this.linesCount = typedArrayObtainStyledAttributes.getInt(R.styleable.SegmentedButton_linesCount, Integer.MAX_VALUE);
        this.ellipsize = resolveEllipsizeType(typedArrayObtainStyledAttributes.getInt(R.styleable.SegmentedButton_android_ellipsize, 0));
        this.textSize = typedArrayObtainStyledAttributes.getDimension(R.styleable.SegmentedButton_textSize, TypedValue.applyDimension(2, 14.0f, context.getResources().getDisplayMetrics()));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButton_android_fontFamily);
        int i = typedArrayObtainStyledAttributes.getInt(R.styleable.SegmentedButton_textStyle, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.SegmentedButton_selectedTextStyle, i);
        if (zHasValue) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.textTypeface = Typeface.create(typedArrayObtainStyledAttributes.getFont(R.styleable.SegmentedButton_android_fontFamily), i);
                this.selectedTextTypeface = Typeface.create(typedArrayObtainStyledAttributes.getFont(R.styleable.SegmentedButton_android_fontFamily), i2);
            } else {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SegmentedButton_android_fontFamily, 0);
                if (resourceId > 0) {
                    this.textTypeface = Typeface.create(ResourcesCompat.getFont(context, resourceId), i);
                    this.selectedTextTypeface = Typeface.create(ResourcesCompat.getFont(context, resourceId), i2);
                } else {
                    this.textTypeface = Typeface.create(typedArrayObtainStyledAttributes.getString(R.styleable.SegmentedButton_android_fontFamily), i);
                    this.selectedTextTypeface = Typeface.create(typedArrayObtainStyledAttributes.getString(R.styleable.SegmentedButton_android_fontFamily), i2);
                }
            }
        } else {
            Typeface typeface = (Typeface) null;
            this.textTypeface = Typeface.create(typeface, i);
            this.selectedTextTypeface = Typeface.create(typeface, i2);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void initText() {
        this.textPosition = new PointF();
        if (!this.hasText) {
            this.textStaticLayout = null;
            return;
        }
        TextPaint textPaint = new TextPaint();
        this.textPaint = textPaint;
        textPaint.setAntiAlias(true);
        this.textPaint.setTextSize(this.textSize);
        this.textPaint.setColor(this.textColor);
        this.textPaint.setTypeface(this.textTypeface);
        this.textMaxWidth = (int) this.textPaint.measureText(this.text);
        if (Build.VERSION.SDK_INT >= 23) {
            String str = this.text;
            this.textStaticLayout = StaticLayout.Builder.obtain(str, 0, str.length(), this.textPaint, this.textMaxWidth).setMaxLines(this.linesCount).setEllipsize(this.ellipsize).build();
        } else {
            this.textStaticLayout = new StaticLayout(this.text, this.textPaint, this.textMaxWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
    }

    private Drawable readCompatDrawable(Context context, int i) {
        Drawable drawable = AppCompatResources.getDrawable(context, i);
        if ((Build.VERSION.SDK_INT < 21 || !(drawable instanceof VectorDrawable)) && !(drawable instanceof VectorDrawableCompat)) {
            return drawable;
        }
        return new BitmapDrawable(context.getResources(), getBitmapFromVectorDrawable(drawable));
    }

    private void initDrawable() {
        this.drawablePosition = new PointF();
        if (this.drawable == null) {
            return;
        }
        if (this.hasDrawableTint) {
            this.drawableColorFilter = new PorterDuffColorFilter(this.drawableTint, PorterDuff.Mode.SRC_IN);
        }
        if (this.hasSelectedDrawableTint) {
            this.selectedDrawableColorFilter = new PorterDuffColorFilter(this.selectedDrawableTint, PorterDuff.Mode.SRC_IN);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int iMax;
        int intrinsicHeight;
        int iMax2;
        Drawable drawable = this.drawable;
        if (drawable != null) {
            intrinsicWidth = this.hasDrawableWidth ? this.drawableWidth : drawable.getIntrinsicWidth();
        } else {
            intrinsicWidth = 0;
        }
        int i3 = this.hasText ? this.textMaxWidth : 0;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        if (Gravity.isHorizontal(this.drawableGravity)) {
            iMax = i3 + this.drawablePadding + intrinsicWidth;
        } else {
            iMax = Math.max(i3, intrinsicWidth);
        }
        int iResolveSize = resolveSize(paddingLeft + iMax, i);
        measureTextWidth(iResolveSize, intrinsicWidth);
        Drawable drawable2 = this.drawable;
        if (drawable2 != null) {
            intrinsicHeight = this.hasDrawableHeight ? this.drawableHeight : drawable2.getIntrinsicHeight();
        } else {
            intrinsicHeight = 0;
        }
        int height = this.hasText ? this.textStaticLayout.getHeight() : 0;
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (Gravity.isHorizontal(this.drawableGravity)) {
            iMax2 = paddingTop + Math.max(height, intrinsicHeight);
        } else {
            iMax2 = paddingTop + height + this.drawablePadding + intrinsicHeight;
        }
        setMeasuredDimension(iResolveSize, resolveSize(iMax2, i2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        updateSize();
        setupBackgroundClipPath();
    }

    private void measureTextWidth(int i, int i2) {
        if (this.hasText) {
            if (!Gravity.isHorizontal(this.drawableGravity)) {
                i2 = 0;
            }
            int iMin = Math.min(((i - getPaddingLeft()) - getPaddingRight()) - i2, this.textMaxWidth);
            if (iMin < 0) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                String str = this.text;
                this.textStaticLayout = StaticLayout.Builder.obtain(str, 0, str.length(), this.textPaint, iMin).setMaxLines(this.linesCount).setEllipsize(this.ellipsize).build();
            } else {
                this.textStaticLayout = new StaticLayout(this.text, this.textPaint, iMin, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
        }
    }

    private void updateSize() {
        int intrinsicWidth;
        int intrinsicHeight;
        int width = getWidth();
        int height = getHeight();
        int width2 = this.hasText ? this.textStaticLayout.getWidth() : 0;
        int height2 = this.hasText ? this.textStaticLayout.getHeight() : 0;
        Drawable drawable = this.drawable;
        if (drawable != null) {
            intrinsicWidth = this.hasDrawableWidth ? this.drawableWidth : drawable.getIntrinsicWidth();
        } else {
            intrinsicWidth = 0;
        }
        Drawable drawable2 = this.drawable;
        if (drawable2 != null) {
            intrinsicHeight = this.hasDrawableHeight ? this.drawableHeight : drawable2.getIntrinsicHeight();
        } else {
            intrinsicHeight = 0;
        }
        if (Gravity.isHorizontal(this.drawableGravity)) {
            this.textPosition.y = getPaddingTop() + ((((height - getPaddingTop()) - getPaddingBottom()) - height2) / 2.0f);
            this.drawablePosition.y = getPaddingTop() + ((((height - getPaddingTop()) - getPaddingBottom()) - intrinsicHeight) / 2.0f);
            int i = this.drawablePadding;
            float f = (((width - width2) - intrinsicWidth) - i) / 2.0f;
            int i2 = this.drawableGravity;
            if (i2 == 3) {
                this.textPosition.x = intrinsicWidth + f + i;
                this.drawablePosition.x = f;
            } else if (i2 == 5) {
                this.textPosition.x = f;
                this.drawablePosition.x = f + width2 + this.drawablePadding;
            }
        } else {
            this.textPosition.x = getPaddingLeft() + ((((width - getPaddingLeft()) - getPaddingRight()) - width2) / 2.0f);
            this.drawablePosition.x = getPaddingLeft() + ((((width - getPaddingLeft()) - getPaddingRight()) - intrinsicWidth) / 2.0f);
            int i3 = this.drawablePadding;
            float f2 = (((height - height2) - intrinsicHeight) - i3) / 2.0f;
            int i4 = this.drawableGravity;
            if (i4 == 48) {
                this.textPosition.y = intrinsicHeight + f2 + i3;
                this.drawablePosition.y = f2;
            } else if (i4 == 80) {
                this.textPosition.y = f2;
                this.drawablePosition.y = f2 + height2 + this.drawablePadding;
            }
        }
        Drawable drawable3 = this.drawable;
        if (drawable3 != null) {
            drawable3.setBounds((int) this.drawablePosition.x, (int) this.drawablePosition.y, ((int) this.drawablePosition.x) + intrinsicWidth, ((int) this.drawablePosition.y) + intrinsicHeight);
        }
        Drawable drawable4 = this.backgroundDrawable;
        if (drawable4 != null) {
            drawable4.setBounds(0, 0, width, height);
        }
        Drawable drawable5 = this.selectedBackgroundDrawable;
        if (drawable5 != null) {
            drawable5.setBounds(0, 0, width, height);
        }
        android.graphics.drawable.RippleDrawable rippleDrawable = this.rippleDrawableLollipop;
        if (rippleDrawable != null) {
            rippleDrawable.setBounds(0, 0, width, height);
        }
        RippleDrawable rippleDrawable2 = this.rippleDrawable;
        if (rippleDrawable2 != null) {
            rippleDrawable2.setBounds(0, 0, width, height);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Paint paint;
        Paint paint2;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        Drawable drawable = this.backgroundDrawable;
        if (drawable != null) {
            Path path = this.backgroundClipPath;
            if (path != null && (paint2 = this.backgroundPaint) != null) {
                canvas.drawPath(path, paint2);
            } else {
                drawable.draw(canvas);
            }
        }
        if (this.hasText) {
            canvas.save();
            canvas.translate(this.textPosition.x, this.textPosition.y);
            this.textPaint.setColor(this.textColor);
            this.textPaint.setTypeface(this.textTypeface);
            this.textStaticLayout.draw(canvas);
            canvas.restore();
        }
        Drawable drawable2 = this.drawable;
        if (drawable2 != null) {
            drawable2.setColorFilter(this.drawableColorFilter);
            this.drawable.draw(canvas);
        }
        canvas.save();
        if (this.isClippingLeft) {
            float width2 = isLeftButton() ? width : this.leftButton.getWidth();
            RectF rectF = this.rectF;
            float f = this.relativeClipPosition;
            rectF.set((f - 1.0f) * width2, 0.0f, f * width, height);
        } else {
            float width3 = isRightButton() ? width : this.rightButton.getWidth();
            RectF rectF2 = this.rectF;
            float f2 = this.relativeClipPosition;
            float f3 = width;
            rectF2.set(f2 * f3, 0.0f, f3 + (f2 * width3), height);
        }
        canvas.clipRect(this.rectF);
        if (this.selectedButtonRadius > 0 && this.selectedBackgroundPaint != null) {
            this.path.reset();
            this.path.addRoundRect(this.rectF, this.selectedButtonRadii, Path.Direction.CW);
            canvas.drawPath(this.path, this.selectedBackgroundPaint);
        } else {
            Path path2 = this.backgroundClipPath;
            if (path2 != null && (paint = this.selectedBackgroundPaint) != null) {
                canvas.drawPath(path2, paint);
            } else {
                Drawable drawable3 = this.selectedBackgroundDrawable;
                if (drawable3 != null) {
                    drawable3.draw(canvas);
                }
            }
        }
        if (this.hasText) {
            canvas.save();
            canvas.translate(this.textPosition.x, this.textPosition.y);
            this.textPaint.setColor(this.hasSelectedTextColor ? this.selectedTextColor : this.textColor);
            this.textPaint.setTypeface(this.selectedTextTypeface);
            this.textStaticLayout.draw(canvas);
            canvas.restore();
        }
        Drawable drawable4 = this.drawable;
        if (drawable4 != null) {
            drawable4.setColorFilter(this.hasSelectedDrawableTint ? this.selectedDrawableColorFilter : this.drawableColorFilter);
            this.drawable.draw(canvas);
        }
        Paint paint3 = this.selectedButtonBorderPaint;
        if (paint3 != null) {
            float strokeWidth = (paint3.getStrokeWidth() / 2.0f) - 0.5f;
            this.rectF.inset(strokeWidth, strokeWidth);
            this.path.reset();
            this.path.addRoundRect(this.rectF, this.selectedButtonRadii, Path.Direction.CW);
            canvas.drawPath(this.path, this.selectedButtonBorderPaint);
        }
        canvas.restore();
        canvas.save();
        Path path3 = this.backgroundClipPath;
        if (path3 != null) {
            canvas.clipPath(path3);
        }
        android.graphics.drawable.RippleDrawable rippleDrawable = this.rippleDrawableLollipop;
        if (rippleDrawable != null) {
            rippleDrawable.draw(canvas);
        }
        RippleDrawable rippleDrawable2 = this.rippleDrawable;
        if (rippleDrawable2 != null) {
            rippleDrawable2.draw(canvas);
        }
        canvas.restore();
    }

    void clipLeft(float f) {
        this.isClippingLeft = true;
        this.relativeClipPosition = f;
        invalidate();
    }

    void clipRight(float f) {
        this.isClippingLeft = false;
        this.relativeClipPosition = f;
        invalidate();
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        android.graphics.drawable.RippleDrawable rippleDrawable = this.rippleDrawableLollipop;
        if (rippleDrawable != null) {
            rippleDrawable.setHotspot(f, f2);
        }
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        android.graphics.drawable.RippleDrawable rippleDrawable = this.rippleDrawableLollipop;
        if (rippleDrawable != null) {
            rippleDrawable.setState(getDrawableState());
        }
        RippleDrawable rippleDrawable2 = this.rippleDrawable;
        if (rippleDrawable2 != null) {
            rippleDrawable2.setState(getDrawableState());
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return drawable == this.rippleDrawableLollipop || drawable == this.rippleDrawable || super.verifyDrawable(drawable);
    }

    void setBackgroundRadius(int i) {
        this.backgroundRadius = i;
    }

    public boolean isLeftButton() {
        return this.leftButton == null;
    }

    public boolean isRightButton() {
        return this.rightButton == null;
    }

    void setLeftButton(SegmentedButton segmentedButton) {
        this.leftButton = segmentedButton;
    }

    void setRightButton(SegmentedButton segmentedButton) {
        this.rightButton = segmentedButton;
    }

    public boolean isRounded() {
        return this.rounded;
    }

    public void setRounded(boolean z) {
        this.rounded = z;
    }

    void setSelectedButtonRadius(int i) {
        this.selectedButtonRadius = i;
    }

    void setupBackgroundClipPath() {
        if (this.backgroundRadius == 0) {
            this.backgroundClipPath = null;
            setupBackgroundBitmaps();
            return;
        }
        this.rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        float f = this.backgroundRadius;
        if (isRounded() || (isLeftButton() && isRightButton())) {
            Path path = new Path();
            this.backgroundClipPath = path;
            path.addRoundRect(this.rectF, new float[]{f, f, f, f, f, f, f, f}, Path.Direction.CW);
        } else if (isLeftButton()) {
            Path path2 = new Path();
            this.backgroundClipPath = path2;
            path2.addRoundRect(this.rectF, new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f}, Path.Direction.CW);
        } else if (isRightButton()) {
            Path path3 = new Path();
            this.backgroundClipPath = path3;
            path3.addRoundRect(this.rectF, new float[]{0.0f, 0.0f, f, f, f, f, 0.0f, 0.0f}, Path.Direction.CW);
        } else {
            this.backgroundClipPath = null;
        }
        if (this.backgroundClipPath != null && Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
        setupBackgroundBitmaps();
    }

    void setupBackgroundBitmaps() {
        Drawable drawable;
        Bitmap bitmapFromDrawable;
        Drawable drawable2;
        Bitmap bitmapFromDrawable2;
        if (this.backgroundClipPath != null && (drawable2 = this.backgroundDrawable) != null && (bitmapFromDrawable2 = getBitmapFromDrawable(drawable2)) != null) {
            BitmapShader bitmapShader = new BitmapShader(bitmapFromDrawable2, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            Paint paint = new Paint(1);
            this.backgroundPaint = paint;
            paint.setShader(bitmapShader);
        } else {
            this.backgroundPaint = null;
        }
        if ((this.backgroundClipPath != null || this.selectedButtonRadius > 0) && (drawable = this.selectedBackgroundDrawable) != null && (bitmapFromDrawable = getBitmapFromDrawable(drawable)) != null) {
            BitmapShader bitmapShader2 = new BitmapShader(bitmapFromDrawable, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            Paint paint2 = new Paint(1);
            this.selectedBackgroundPaint = paint2;
            paint2.setShader(bitmapShader2);
            return;
        }
        this.selectedBackgroundPaint = null;
    }

    void setupSelectedButtonClipPath() {
        int i = this.selectedButtonRadius;
        this.selectedButtonRadii = new float[]{i, i, i, i, i, i, i, i};
        if (i > 0 && Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
        setupBackgroundBitmaps();
        invalidate();
    }

    void setSelectedButtonBorder(int i, int i2, int i3, int i4) {
        if (i > 0) {
            Paint paint = new Paint(1);
            this.selectedButtonBorderPaint = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.selectedButtonBorderPaint.setStrokeWidth(i);
            this.selectedButtonBorderPaint.setColor(i2);
            float f = i3;
            if (f > 0.0f) {
                this.selectedButtonBorderPaint.setPathEffect(new DashPathEffect(new float[]{f, i4}, 0.0f));
            }
        } else {
            this.selectedButtonBorderPaint = null;
        }
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        OnVisibilityChangedListener onVisibilityChangedListener = this.onVisibilityChangedListener;
        if (onVisibilityChangedListener != null) {
            onVisibilityChangedListener.onVisibilityChanged(this, i);
        }
    }

    void setDefaultBackground(Drawable drawable) {
        if (this.backgroundDrawable != null || drawable == null) {
            return;
        }
        this.backgroundDrawable = drawable.getConstantState().newDrawable();
    }

    void setDefaultSelectedBackground(Drawable drawable) {
        if (this.selectedBackgroundDrawable != null || drawable == null) {
            return;
        }
        this.selectedBackgroundDrawable = drawable.getConstantState().newDrawable();
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.backgroundDrawable;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.backgroundDrawable = drawable;
        drawable.setBounds(0, 0, getWidth(), getHeight());
        setupBackgroundBitmaps();
        invalidate();
    }

    public void setBackground(int i) {
        Drawable drawable = this.backgroundDrawable;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable.mutate()).setColor(i);
        } else {
            ColorDrawable colorDrawable = new ColorDrawable(i);
            this.backgroundDrawable = colorDrawable;
            colorDrawable.setBounds(0, 0, getWidth(), getHeight());
        }
        setupBackgroundBitmaps();
        invalidate();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        setBackground(i);
    }

    public Drawable getSelectedBackground() {
        return this.selectedBackgroundDrawable;
    }

    public void setSelectedBackground(Drawable drawable) {
        this.selectedBackgroundDrawable = drawable;
        drawable.setBounds(0, 0, getWidth(), getHeight());
        setupBackgroundBitmaps();
        invalidate();
    }

    public void setSelectedBackground(int i) {
        Drawable drawable = this.selectedBackgroundDrawable;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable.mutate()).setColor(i);
        } else {
            ColorDrawable colorDrawable = new ColorDrawable(i);
            this.selectedBackgroundDrawable = colorDrawable;
            colorDrawable.setBounds(0, 0, getWidth(), getHeight());
        }
        setupBackgroundBitmaps();
        invalidate();
    }

    public void setSelectedBackgroundColor(int i) {
        setSelectedBackground(i);
    }

    public int getRippleColor() {
        return this.rippleColor;
    }

    void setRipple(boolean z) {
        if (z) {
            setRipple(this.rippleColor);
        } else {
            this.rippleDrawableLollipop = null;
            this.rippleDrawable = null;
        }
    }

    public void setRipple(int i) {
        this.rippleColor = i;
        if (Build.VERSION.SDK_INT >= 21) {
            android.graphics.drawable.RippleDrawable rippleDrawable = new android.graphics.drawable.RippleDrawable(ColorStateList.valueOf(this.rippleColor), null, null);
            this.rippleDrawableLollipop = rippleDrawable;
            rippleDrawable.setCallback(this);
            this.rippleDrawableLollipop.setBounds(0, 0, getWidth(), getHeight());
            this.rippleDrawable = null;
        } else {
            RippleDrawable rippleDrawable2 = new RippleDrawable(ColorStateList.valueOf(this.rippleColor), (Drawable) null, (Drawable) null);
            this.rippleDrawable = rippleDrawable2;
            rippleDrawable2.setCallback(this);
            this.rippleDrawable.setBounds(0, 0, getWidth(), getHeight());
            setOnTouchListener(new DrawableHotspotTouch(this.rippleDrawable));
            this.rippleDrawableLollipop = null;
        }
        invalidate();
    }

    public Drawable getDrawable() {
        return this.drawable;
    }

    public void setDrawable(Drawable drawable) {
        this.drawable = drawable;
        requestLayout();
        updateSize();
    }

    public int getDrawablePadding() {
        return this.drawablePadding;
    }

    public void setDrawablePadding(int i) {
        this.drawablePadding = i;
        requestLayout();
        updateSize();
    }

    public boolean hasDrawableTint() {
        return this.hasDrawableTint;
    }

    public int getDrawableTint() {
        return this.drawableTint;
    }

    public void setDrawableTint(int i) {
        this.hasDrawableTint = true;
        this.drawableTint = i;
        this.drawableColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        invalidate();
    }

    public void removeDrawableTint() {
        this.hasDrawableTint = false;
        this.drawableColorFilter = null;
        invalidate();
    }

    public boolean hasSelectedDrawableTint() {
        return this.hasSelectedDrawableTint;
    }

    public int getSelectedDrawableTint() {
        return this.selectedDrawableTint;
    }

    public void setSelectedDrawableTint(int i) {
        this.hasSelectedDrawableTint = true;
        this.selectedDrawableTint = i;
        this.selectedDrawableColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        invalidate();
    }

    public void removeSelectedDrawableTint() {
        this.hasSelectedDrawableTint = false;
        this.selectedDrawableColorFilter = null;
        invalidate();
    }

    public boolean hasDrawableWidth() {
        return this.hasDrawableWidth;
    }

    public int getDrawableWidth() {
        return this.drawableWidth;
    }

    public void setDrawableWidth(int i) {
        this.hasDrawableWidth = i != -1;
        this.drawableWidth = i;
        requestLayout();
        updateSize();
    }

    public boolean hasDrawableHeight() {
        return this.hasDrawableHeight;
    }

    public int getDrawableHeight() {
        return this.drawableHeight;
    }

    public void setDrawableHeight(int i) {
        this.hasDrawableHeight = i != -1;
        this.drawableHeight = i;
        requestLayout();
        updateSize();
    }

    public int getDrawableGravity() {
        return this.drawableGravity;
    }

    public void setDrawableGravity(int i) {
        this.drawableGravity = i;
        requestLayout();
        updateSize();
    }

    public String getText() {
        return this.text;
    }

    public void setText(String str) {
        this.hasText = (str == null || str.isEmpty()) ? false : true;
        this.text = str;
        initText();
        requestLayout();
        updateSize();
    }

    public int getTextColor() {
        return this.textColor;
    }

    public void setTextColor(int i) {
        this.textColor = i;
        invalidate();
    }

    public boolean hasSelectedTextColor() {
        return this.hasSelectedTextColor;
    }

    public int getSelectedTextColor() {
        return this.selectedTextColor;
    }

    public void setSelectedTextColor(int i) {
        this.hasSelectedTextColor = true;
        this.selectedTextColor = i;
        invalidate();
    }

    public void removeSelectedTextColor() {
        this.hasSelectedTextColor = false;
        invalidate();
    }

    public float getTextSize() {
        return this.textSize;
    }

    public void setTextSize(float f) {
        this.textSize = f;
        if (this.hasText) {
            this.textPaint.setTextSize(f);
            initText();
            requestLayout();
            updateSize();
        }
    }

    public Typeface getTextTypeface() {
        return this.textTypeface;
    }

    public void setTextTypeface(Typeface typeface) {
        this.textTypeface = typeface;
        refreshTypeface();
    }

    public Typeface getSelectedTextTypeface() {
        return this.selectedTextTypeface;
    }

    public void setSelectedTextTypeface(Typeface typeface) {
        this.selectedTextTypeface = typeface;
        refreshTypeface();
    }

    private void refreshTypeface() {
        initText();
        requestLayout();
        updateSize();
    }

    void _setOnVisibilityChangedListener(OnVisibilityChangedListener onVisibilityChangedListener) {
        this.onVisibilityChangedListener = onVisibilityChangedListener;
    }

    public static Bitmap getBitmapFromVectorDrawable(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 21) {
            drawable = DrawableCompat.wrap(drawable).mutate();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private static Bitmap getBitmapFromDrawable(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            if (drawable instanceof ColorDrawable) {
                bitmapCreateBitmap = Bitmap.createBitmap(2, 2, BITMAP_CONFIG);
            } else if (drawable instanceof GradientDrawable) {
                Rect bounds = drawable.getBounds();
                if (bounds.width() <= 0 || bounds.height() <= 0) {
                    return null;
                }
                bitmapCreateBitmap = Bitmap.createBitmap(bounds.width(), bounds.height(), BITMAP_CONFIG);
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), BITMAP_CONFIG);
            }
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Rect rect = new Rect(drawable.getBounds());
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            drawable.setBounds(rect);
            return bitmapCreateBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private TextUtils.TruncateAt resolveEllipsizeType(int i) {
        if (i == 1) {
            return TextUtils.TruncateAt.START;
        }
        if (i == 2) {
            return TextUtils.TruncateAt.MIDDLE;
        }
        if (i == 3) {
            return TextUtils.TruncateAt.END;
        }
        if (i != 4) {
            return null;
        }
        return TextUtils.TruncateAt.MARQUEE;
    }
}
