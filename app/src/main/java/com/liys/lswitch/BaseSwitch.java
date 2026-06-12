package com.liys.lswitch;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseSwitch extends View implements View.OnClickListener {
    protected long animatorDuration;
    protected float animatorValue;
    protected Context context;
    protected boolean isChecked;
    protected boolean isShowText;
    protected int mHeight;
    protected int mWidth;
    protected OnCheckedListener onCheckedListener;
    protected Paint paintText;
    protected Paint paintThumb;
    protected Paint paintTrack;
    protected int textColorOff;
    protected int textColorOn;
    protected String textOff;
    protected String textOn;
    protected float textSizeOff;
    protected float textSizeOn;
    protected int thumbColorOff;
    protected int thumbColorOn;
    protected int trackColorOff;
    protected int trackColorOn;

    public interface OnCheckedListener {
        void onChecked(boolean z);
    }

    protected void animatorEnd() {
    }

    protected void checked() {
    }

    protected abstract float getAnimatorValueOff();

    protected abstract float getAnimatorValueOn();

    protected abstract void postInit();

    protected void unChecked() {
    }

    public BaseSwitch(Context context) {
        this(context, null);
    }

    public BaseSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseSwitch(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mWidth = 0;
        this.mHeight = 0;
        this.paintTrack = new Paint();
        this.paintThumb = new Paint();
        this.paintText = new Paint();
        this.textOff = "";
        this.textOn = "";
        this.textColorOff = -1;
        this.textColorOn = -1;
        this.animatorValue = 0.0f;
        this.animatorDuration = 0L;
        this.context = context;
        initAttr(attributeSet);
        initBase();
    }

    private void initAttr(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = this.context.obtainStyledAttributes(attributeSet, R.styleable.BaseSwitch);
        this.trackColorOff = typedArrayObtainStyledAttributes.getColor(R.styleable.BaseSwitch_track_color_off, Color.parseColor("#F8933B"));
        this.thumbColorOff = typedArrayObtainStyledAttributes.getColor(R.styleable.BaseSwitch_thumb_color_off, -1);
        this.textColorOff = typedArrayObtainStyledAttributes.getColor(R.styleable.BaseSwitch_text_color_off, -1);
        this.textSizeOff = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.BaseSwitch_text_size_off, 10);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.BaseSwitch_text_off);
        this.textOff = string;
        if (string == null) {
            this.textOff = "开";
        }
        this.trackColorOn = typedArrayObtainStyledAttributes.getColor(R.styleable.BaseSwitch_track_color_on, Color.parseColor("#BECBE4"));
        this.thumbColorOn = typedArrayObtainStyledAttributes.getColor(R.styleable.BaseSwitch_thumb_color_on, -1);
        this.textColorOn = typedArrayObtainStyledAttributes.getColor(R.styleable.BaseSwitch_text_color_on, -1);
        this.textSizeOn = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.BaseSwitch_text_size_off, 10);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.BaseSwitch_text_on);
        this.textOn = string2;
        if (string2 == null) {
            this.textOn = "关";
        }
        this.isShowText = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BaseSwitch_text_show, false);
        this.isChecked = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BaseSwitch_checked, true);
        this.animatorDuration = typedArrayObtainStyledAttributes.getInteger(R.styleable.BaseSwitch_animator_duration, 300);
    }

    private void initBase() {
        initPaint();
        setOnClickListener(this);
        post(new Runnable() { // from class: com.liys.lswitch.BaseSwitch.1
            @Override // java.lang.Runnable
            public void run() {
                BaseSwitch baseSwitch = BaseSwitch.this;
                baseSwitch.mWidth = baseSwitch.getMeasuredWidth();
                BaseSwitch baseSwitch2 = BaseSwitch.this;
                baseSwitch2.mHeight = baseSwitch2.getMeasuredHeight();
                BaseSwitch.this.postInit();
                BaseSwitch baseSwitch3 = BaseSwitch.this;
                baseSwitch3.animatorValue = baseSwitch3.isChecked ? BaseSwitch.this.getAnimatorValueOff() : BaseSwitch.this.getAnimatorValueOn();
                BaseSwitch.this.invalidate();
            }
        });
    }

    private void initPaint() {
        this.paintTrack.setAntiAlias(true);
        this.paintThumb.setAntiAlias(true);
        this.paintText.setAntiAlias(true);
        if (this.isChecked) {
            setPaintOff();
        } else {
            setPaintOn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPaintOff() {
        this.paintTrack.setColor(this.trackColorOff);
        this.paintThumb.setColor(this.thumbColorOff);
        this.paintText.setColor(this.textColorOff);
        this.paintText.setTextSize(this.textSizeOff);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPaintOn() {
        this.paintTrack.setColor(this.trackColorOn);
        this.paintThumb.setColor(this.thumbColorOn);
        this.paintText.setColor(this.textColorOn);
        this.paintText.setTextSize(this.textSizeOn);
    }

    public void setOnCheckedListener(OnCheckedListener onCheckedListener) {
        this.onCheckedListener = onCheckedListener;
    }

    public void setShowText(boolean z) {
        this.isShowText = z;
    }

    public void setChecked(boolean z) {
        if (this.isChecked == z) {
            return;
        }
        this.isChecked = z;
        if (z) {
            startAnimator(getAnimatorValueOn(), getAnimatorValueOff());
            checked();
        } else {
            startAnimator(getAnimatorValueOff(), getAnimatorValueOn());
            unChecked();
        }
        OnCheckedListener onCheckedListener = this.onCheckedListener;
        if (onCheckedListener != null) {
            onCheckedListener.onChecked(z);
        }
    }

    protected int getBaseline(Paint paint) {
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        int i = fontMetricsInt.bottom - fontMetricsInt.top;
        return ((getMeasuredHeight() + i) / 2) - ((i / 2) - fontMetricsInt.bottom);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        setChecked(!this.isChecked);
    }

    protected void startAnimator(final float f, final float f2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.liys.lswitch.BaseSwitch.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseSwitch.this.animatorValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (Math.abs(f - BaseSwitch.this.animatorValue) > Math.abs(f2 - BaseSwitch.this.animatorValue)) {
                    if (BaseSwitch.this.isChecked) {
                        BaseSwitch.this.setPaintOff();
                    } else {
                        BaseSwitch.this.setPaintOn();
                    }
                }
                if (BaseSwitch.this.animatorValue == f2) {
                    BaseSwitch.this.animatorEnd();
                }
                BaseSwitch.this.invalidate();
            }
        });
        valueAnimatorOfFloat.setDuration(this.animatorDuration);
        valueAnimatorOfFloat.start();
    }

    protected int getTextWidth(Paint paint, String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    protected float sp2px(float f) {
        return TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
    }

    protected int dp2px(float f) {
        return (int) TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    public void setTrackColorOff(int i) {
        this.trackColorOff = i;
    }

    public void setTrackColorOn(int i) {
        this.trackColorOn = i;
    }

    public void setThumbColorOff(int i) {
        this.thumbColorOff = i;
    }

    public void setThumbColorOn(int i) {
        this.thumbColorOn = i;
    }

    public void setTextOff(String str) {
        this.textOff = str;
    }

    public void setTextOn(String str) {
        this.textOn = str;
    }

    public void setTextSizeOff(float f) {
        this.textSizeOff = sp2px(f);
    }

    public void setTextSizeOn(float f) {
        this.textSizeOn = sp2px(f);
    }

    public void setTextColorOff(int i) {
        this.textColorOff = i;
    }

    public void setTextColorOn(int i) {
        this.textColorOn = i;
    }

    public void setAnimatorDuration(long j) {
        this.animatorDuration = j;
    }
}
