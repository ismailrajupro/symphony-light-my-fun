package com.liys.lswitch;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class LSwitch extends BaseSwitch {
    private int offTextX;
    private int thumbHeight;
    private int thumbRadius;
    private int thumbWidth;
    private int trackHeight;
    private int trackRadius;

    @Override // com.liys.lswitch.BaseSwitch
    protected float getAnimatorValueOn() {
        return 0.0f;
    }

    public LSwitch(Context context) {
        this(context, null);
    }

    public LSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LSwitch(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.offTextX = 3;
        initAttr(attributeSet);
    }

    private void initAttr(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = this.context.obtainStyledAttributes(attributeSet, R.styleable.LSwitch);
        this.trackRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.LSwitch_track_radius, -1);
        this.trackHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.LSwitch_track_height, -1);
        this.thumbRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.LSwitch_thumb_radius, -1);
        this.thumbHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.LSwitch_thumb_height, -1);
        this.thumbWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.LSwitch_thumb_width, -1);
    }

    @Override // com.liys.lswitch.BaseSwitch
    protected void postInit() {
        int i = this.trackRadius;
        if (i == -1) {
            i = this.mHeight / 2;
        }
        this.trackRadius = i;
        int i2 = this.trackHeight;
        if (i2 == -1) {
            i2 = this.mHeight;
        }
        this.trackHeight = i2;
        int i3 = this.thumbRadius;
        if (i3 == -1) {
            i3 = this.mHeight / 2;
        }
        this.thumbRadius = i3;
        int i4 = this.thumbHeight;
        if (i4 == -1) {
            i4 = this.mHeight;
        }
        this.thumbHeight = i4;
        int i5 = this.thumbWidth;
        if (i5 == -1) {
            i5 = this.mHeight;
        }
        this.thumbWidth = i5;
    }

    @Override // com.liys.lswitch.BaseSwitch
    protected float getAnimatorValueOff() {
        return getMeasuredWidth() - this.thumbWidth;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = new RectF(0.0f, (this.mHeight - this.trackHeight) / 2, this.mWidth, (this.mHeight + this.trackHeight) / 2.0f);
        int i = this.trackRadius;
        canvas.drawRoundRect(rectF, i, i, this.paintTrack);
        RectF rectF2 = new RectF(this.animatorValue, (this.mHeight - this.thumbHeight) / 2, this.animatorValue + this.thumbWidth, (this.mHeight + this.thumbHeight) / 2.0f);
        int i2 = this.thumbRadius;
        canvas.drawRoundRect(rectF2, i2, i2, this.paintThumb);
        drawText(canvas);
    }

    protected void drawText(Canvas canvas) {
        if (this.isShowText) {
            int baseline = getBaseline(this.paintText);
            if (this.isChecked) {
                canvas.drawText(this.textOff, (((this.mWidth - this.thumbWidth) / 2) - (getTextWidth(this.paintText, this.textOff) / 2)) + this.offTextX, baseline, this.paintText);
            } else {
                canvas.drawText(this.textOn, ((this.mWidth - ((this.mWidth - this.thumbWidth) / 2)) - (getTextWidth(this.paintText, this.textOn) / 2)) - this.offTextX, baseline, this.paintText);
            }
        }
    }

    public void setOffTextX(float f) {
        this.offTextX = dp2px(f);
    }

    public void setTrackRadius(int i) {
        this.trackRadius = dp2px(i);
    }

    public void setTrackHeight(float f) {
        this.trackHeight = dp2px(f);
    }

    public void setThumbRadius(float f) {
        this.thumbRadius = dp2px(f);
    }

    public void setThumbHeight(float f) {
        this.thumbHeight = dp2px(f);
    }

    public void setThumbWidth(float f) {
        this.thumbWidth = dp2px(f);
    }
}
