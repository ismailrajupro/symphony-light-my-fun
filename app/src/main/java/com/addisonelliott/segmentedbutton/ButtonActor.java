package com.addisonelliott.segmentedbutton;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class ButtonActor extends View {
    private SegmentedButton button;
    private int dividerWidth;

    public ButtonActor(Context context) {
        super(context);
        this.button = null;
        this.dividerWidth = 0;
    }

    public ButtonActor(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.button = null;
        this.dividerWidth = 0;
    }

    public ButtonActor(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.button = null;
        this.dividerWidth = 0;
    }

    public void setButton(SegmentedButton segmentedButton) {
        this.button = segmentedButton;
    }

    public void setDividerWidth(int i) {
        this.dividerWidth = i;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int iResolveSize;
        int iResolveSize2;
        int i3;
        SegmentedButton segmentedButton = this.button;
        if (segmentedButton != null) {
            if (segmentedButton.isLeftButton() && this.button.isRightButton()) {
                i3 = 0;
            } else if (this.button.isLeftButton() || this.button.isRightButton()) {
                i3 = this.dividerWidth / 2;
            } else {
                i3 = this.dividerWidth;
            }
            iResolveSize = resolveSize(this.button.getMeasuredWidth() - i3, i);
            iResolveSize2 = resolveSize(this.button.getMeasuredHeight(), i2);
        } else {
            iResolveSize = resolveSize(getSuggestedMinimumWidth(), i);
            iResolveSize2 = resolveSize(getSuggestedMinimumHeight(), i2);
        }
        setMeasuredDimension(iResolveSize, iResolveSize2);
    }
}
