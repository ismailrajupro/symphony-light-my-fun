package com.addisonelliott.segmentedbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import com.addisonelliott.segmentedbutton.SegmentedButton;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SegmentedButtonGroup extends LinearLayout {
    public static final int ANIM_INTERPOLATOR_ACCELERATE = 7;
    public static final int ANIM_INTERPOLATOR_ACCELERATE_DECELERATE = 6;
    public static final int ANIM_INTERPOLATOR_ANTICIPATE = 5;
    public static final int ANIM_INTERPOLATOR_ANTICIPATE_OVERSHOOT = 8;
    public static final int ANIM_INTERPOLATOR_BOUNCE = 1;
    public static final int ANIM_INTERPOLATOR_CYCLE = 4;
    public static final int ANIM_INTERPOLATOR_DECELERATE = 3;
    public static final int ANIM_INTERPOLATOR_FAST_OUT_LINEAR_IN = 9;
    public static final int ANIM_INTERPOLATOR_FAST_OUT_SLOW_IN = 0;
    public static final int ANIM_INTERPOLATOR_LINEAR = 2;
    public static final int ANIM_INTERPOLATOR_LINEAR_OUT_SLOW_IN = 10;
    public static final int ANIM_INTERPOLATOR_NONE = -1;
    public static final int ANIM_INTERPOLATOR_OVERSHOOT = 11;
    private static final String TAG = "SegmentedButtonGroup";
    private Drawable backgroundDrawable;
    private int borderColor;
    private int borderDashGap;
    private int borderDashWidth;
    private EmptyView borderView;
    private int borderWidth;
    ValueAnimator buttonAnimator;
    private LinearLayout buttonLayout;
    private ArrayList<SegmentedButton> buttons;
    private float currentPosition;
    private LinearLayout dividerLayout;
    private float dragOffsetX;
    private boolean draggable;
    private boolean hasRippleColor;
    private int lastPosition;
    private OnPositionChangedListener onPositionChangedListener;
    private int position;
    private int radius;
    private boolean ripple;
    private int rippleColor;
    private Drawable selectedBackgroundDrawable;
    private int selectedBorderColor;
    private int selectedBorderDashGap;
    private int selectedBorderDashWidth;
    private int selectedBorderWidth;
    private int selectedButtonRadius;
    private int selectionAnimationDuration;
    private Interpolator selectionAnimationInterpolator;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AnimationInterpolator {
    }

    public interface OnPositionChangedListener {
        void onPositionChanged(int i);
    }

    public SegmentedButtonGroup(Context context) {
        super(context);
        init(context, null);
    }

    public SegmentedButtonGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public SegmentedButtonGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    public SegmentedButtonGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new OutlineProvider());
        }
        this.buttons = new ArrayList<>();
        FrameLayout frameLayout = new FrameLayout(getContext());
        super.addView(frameLayout, -1, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.buttonLayout = linearLayout;
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        this.buttonLayout.setOrientation(0);
        frameLayout.addView(this.buttonLayout);
        EmptyView emptyView = new EmptyView(context);
        this.borderView = emptyView;
        emptyView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        frameLayout.addView(this.borderView);
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.dividerLayout = linearLayout2;
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.dividerLayout.setOrientation(0);
        this.dividerLayout.setClickable(false);
        this.dividerLayout.setFocusable(false);
        frameLayout.addView(this.dividerLayout);
        getAttributes(context, attributeSet);
    }

    private void getAttributes(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.SegmentedButtonGroup, 0, 0);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButtonGroup_android_background)) {
            this.backgroundDrawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.SegmentedButtonGroup_android_background);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButtonGroup_selectedBackground)) {
            this.selectedBackgroundDrawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.SegmentedButtonGroup_selectedBackground);
        }
        this.radius = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButtonGroup_radius, 0);
        this.selectedButtonRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButtonGroup_selectedButtonRadius, 0);
        this.borderWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButtonGroup_borderWidth, 0);
        this.borderColor = typedArrayObtainStyledAttributes.getColor(R.styleable.SegmentedButtonGroup_borderColor, ViewCompat.MEASURED_STATE_MASK);
        this.borderDashWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButtonGroup_borderDashWidth, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButtonGroup_borderDashGap, 0);
        this.borderDashGap = dimensionPixelSize;
        setBorder(this.borderWidth, this.borderColor, this.borderDashWidth, dimensionPixelSize);
        this.selectedBorderWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButtonGroup_selectedBorderWidth, 0);
        this.selectedBorderColor = typedArrayObtainStyledAttributes.getColor(R.styleable.SegmentedButtonGroup_selectedBorderColor, ViewCompat.MEASURED_STATE_MASK);
        this.selectedBorderDashWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButtonGroup_selectedBorderDashWidth, 0);
        this.selectedBorderDashGap = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButtonGroup_selectedBorderDashGap, 0);
        this.position = typedArrayObtainStyledAttributes.getInt(R.styleable.SegmentedButtonGroup_position, 0);
        this.draggable = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SegmentedButtonGroup_draggable, false);
        setClickable(typedArrayObtainStyledAttributes.getBoolean(R.styleable.SegmentedButtonGroup_android_clickable, true));
        this.ripple = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SegmentedButtonGroup_ripple, true);
        this.hasRippleColor = typedArrayObtainStyledAttributes.hasValue(R.styleable.SegmentedButtonGroup_rippleColor);
        this.rippleColor = typedArrayObtainStyledAttributes.getColor(R.styleable.SegmentedButtonGroup_rippleColor, -7829368);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButtonGroup_dividerWidth, 1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButtonGroup_dividerRadius, 0);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedButtonGroup_dividerPadding, 0);
        TypedValue typedValue = new TypedValue();
        if (typedArrayObtainStyledAttributes.getValue(R.styleable.SegmentedButtonGroup_divider, typedValue)) {
            if (typedValue.type == 1 || typedValue.type == 3) {
                if (isInEditMode()) {
                    setDivider(typedArrayObtainStyledAttributes.getDrawable(R.styleable.SegmentedButtonGroup_divider), dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
                } else {
                    setDivider(ContextCompat.getDrawable(context, typedValue.resourceId), dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
                }
            } else if (typedValue.type >= 28 && typedValue.type <= 31) {
                setDivider(typedValue.data, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
            } else {
                throw new IllegalArgumentException("Invalid type for SegmentedButtonGroup divider in layout XML resource. Must be a color or drawable");
            }
        }
        setSelectionAnimationInterpolator(typedArrayObtainStyledAttributes.getInt(R.styleable.SegmentedButtonGroup_selectionAnimationInterpolator, 0));
        this.selectionAnimationDuration = typedArrayObtainStyledAttributes.getInt(R.styleable.SegmentedButtonGroup_selectionAnimationDuration, 500);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        SegmentedButton segmentedButton;
        if (view instanceof SegmentedButton) {
            SegmentedButton segmentedButton2 = (SegmentedButton) view;
            int size = this.buttons.size();
            segmentedButton2.setBackgroundRadius(this.radius);
            segmentedButton2.setSelectedButtonRadius(this.selectedButtonRadius);
            segmentedButton2.setDefaultBackground(this.backgroundDrawable);
            segmentedButton2.setDefaultSelectedBackground(this.selectedBackgroundDrawable);
            segmentedButton2._setOnVisibilityChangedListener(new SegmentedButton.OnVisibilityChangedListener() { // from class: com.addisonelliott.segmentedbutton.-$$Lambda$SegmentedButtonGroup$UXFQbLMqdiPhwjq2UcNFuzt9b64
                @Override // com.addisonelliott.segmentedbutton.SegmentedButton.OnVisibilityChangedListener
                public final void onVisibilityChanged(SegmentedButton segmentedButton3, int i2) {
                    SegmentedButtonGroup.this.lambda$addView$0$SegmentedButtonGroup(segmentedButton3, i2);
                }
            });
            boolean z = this.ripple;
            if (z && this.hasRippleColor) {
                segmentedButton2.setRipple(this.rippleColor);
            } else if (!z) {
                segmentedButton2.setRipple(false);
            }
            if (size != 0) {
                int size2 = this.buttons.size();
                while (true) {
                    size2--;
                    if (size2 < 0) {
                        segmentedButton = null;
                        break;
                    } else {
                        segmentedButton = this.buttons.get(size2);
                        if (segmentedButton.getVisibility() != 8) {
                            break;
                        }
                    }
                }
                if (segmentedButton != null) {
                    segmentedButton.setRightButton(segmentedButton2.getVisibility() != 8 ? segmentedButton2 : null);
                    segmentedButton.setupBackgroundClipPath();
                }
                segmentedButton2.setLeftButton(segmentedButton);
            }
            segmentedButton2.setupBackgroundClipPath();
            segmentedButton2.setupSelectedButtonClipPath();
            segmentedButton2.setSelectedButtonBorder(this.selectedBorderWidth, this.selectedBorderColor, this.selectedBorderDashWidth, this.selectedBorderDashGap);
            this.buttonLayout.addView(segmentedButton2, layoutParams);
            this.buttons.add(segmentedButton2);
            if (this.position == size) {
                updateSelectedPosition(size);
            }
            ButtonActor buttonActor = new ButtonActor(getContext());
            buttonActor.setButton(segmentedButton2);
            buttonActor.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            buttonActor.setVisibility(segmentedButton2.getVisibility());
            Drawable dividerDrawable = this.dividerLayout.getDividerDrawable();
            if (dividerDrawable != null) {
                buttonActor.setDividerWidth(dividerDrawable.getIntrinsicWidth());
            }
            this.dividerLayout.addView(buttonActor);
            return;
        }
        throw new IllegalArgumentException("Invalid child view for SegmentedButtonGroup. Only SegmentedButton's are valid children of the group");
    }

    public /* synthetic */ void lambda$addView$0$SegmentedButtonGroup(SegmentedButton segmentedButton, int i) {
        SegmentedButton segmentedButton2;
        SegmentedButton segmentedButton3;
        int iIndexOfChild = this.buttonLayout.indexOfChild(segmentedButton);
        this.dividerLayout.getChildAt(iIndexOfChild).setVisibility(i);
        int i2 = iIndexOfChild - 1;
        while (true) {
            segmentedButton2 = null;
            if (i2 < 0) {
                segmentedButton3 = null;
                break;
            }
            segmentedButton3 = this.buttons.get(i2);
            if (segmentedButton3.getVisibility() != 8) {
                break;
            } else {
                i2--;
            }
        }
        while (true) {
            iIndexOfChild++;
            if (iIndexOfChild >= this.buttons.size()) {
                break;
            }
            SegmentedButton segmentedButton4 = this.buttons.get(iIndexOfChild);
            if (segmentedButton4.getVisibility() != 8) {
                segmentedButton2 = segmentedButton4;
                break;
            }
        }
        if (i == 8) {
            if (segmentedButton3 != null) {
                segmentedButton3.setRightButton(segmentedButton2);
                segmentedButton3.setupBackgroundClipPath();
            }
            if (segmentedButton2 != null) {
                segmentedButton2.setLeftButton(segmentedButton3);
                segmentedButton2.setupBackgroundClipPath();
                return;
            }
            return;
        }
        segmentedButton.setLeftButton(segmentedButton3);
        segmentedButton.setRightButton(segmentedButton2);
        segmentedButton.setupBackgroundClipPath();
        if (segmentedButton3 != null) {
            segmentedButton3.setRightButton(segmentedButton);
            segmentedButton3.setupBackgroundClipPath();
        }
        if (segmentedButton2 != null) {
            segmentedButton2.setLeftButton(segmentedButton);
            segmentedButton2.setupBackgroundClipPath();
        }
    }

    int getButtonPositionFromX(float f) {
        int i = 0;
        while (i < this.buttons.size()) {
            SegmentedButton sb = this.buttons.get(i);
            if (sb.getVisibility() != 8 && f <= sb.getRight()) {
                break;
            }
            i++;
        }
        return i;
    }

    float getButtonPositionFromXF(float f) {
        int i = 0;
        while (i < this.buttons.size()) {
            SegmentedButton sb = this.buttons.get(i);
            if (sb.getVisibility() != 8 && f < sb.getRight()) {
                return i + ((f - sb.getLeft()) / sb.getWidth());
            }
            i++;
        }
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ValueAnimator valueAnimator;
        if (!isEnabled() || !isClickable()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            int buttonPositionFromX = getButtonPositionFromX(motionEvent.getX());
            if (!this.draggable || this.position != buttonPositionFromX || ((valueAnimator = this.buttonAnimator) != null && valueAnimator.isRunning())) {
                this.dragOffsetX = Float.NaN;
            } else {
                requestDisallowInterceptTouchEvent(true);
                this.dragOffsetX = motionEvent.getX() - this.buttons.get(buttonPositionFromX).getLeft();
                return true;
            }
        } else if (action == 1) {
            setPosition(getButtonPositionFromX(motionEvent.getX()), true);
            requestDisallowInterceptTouchEvent(false);
        } else if (action == 2) {
            if (!Float.isNaN(this.dragOffsetX)) {
                moveSelectedButton(Math.min(Math.max(getButtonPositionFromXF(motionEvent.getX() - this.dragOffsetX), 0.0f), this.buttons.size() - 1));
            }
        } else if (action == 3 && !Float.isNaN(this.dragOffsetX)) {
            setPosition(Math.round(this.currentPosition), true);
            requestDisallowInterceptTouchEvent(false);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private void moveSelectedButton(float f) {
        this.currentPosition = f;
        int i = (int) f;
        float f2 = f - i;
        int i2 = i + 1;
        while (i2 < this.buttons.size() && this.buttons.get(i2).getVisibility() == 8) {
            i2++;
        }
        this.buttons.get(i).clipRight(f2);
        if (i2 >= 0 && i2 < this.buttons.size()) {
            this.buttons.get(i2).clipLeft(f2);
        }
        int i3 = this.lastPosition;
        if (i3 != i && i3 != i2) {
            this.buttons.get(i3).clipRight(1.0f);
        }
        int i4 = this.lastPosition;
        do {
            i4++;
            if (i4 >= this.buttons.size()) {
                break;
            }
        } while (this.buttons.get(i4).getVisibility() == 8);
        if (i4 != i2 && i4 != i && i4 < this.buttons.size()) {
            this.buttons.get(i4).clipRight(1.0f);
        }
        this.lastPosition = i;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSelectedPosition(int i) {
        this.position = i;
        this.currentPosition = i;
        this.lastPosition = i;
        for (int i2 = 0; i2 < this.buttons.size(); i2++) {
            SegmentedButton segmentedButton = this.buttons.get(i2);
            if (i2 == i) {
                segmentedButton.clipRight(0.0f);
            } else {
                segmentedButton.clipRight(1.0f);
            }
        }
        OnPositionChangedListener onPositionChangedListener = this.onPositionChangedListener;
        if (onPositionChangedListener != null) {
            onPositionChangedListener.onPositionChanged(i);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        bundle.putInt("position", this.position);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        setPosition(bundle.getInt("position"), false);
        super.onRestoreInstanceState(bundle.getParcelable("superState"));
    }

    public ArrayList<SegmentedButton> getButtons() {
        return this.buttons;
    }

    public SegmentedButton getButton(int i) {
        return this.buttons.get(i);
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.backgroundDrawable;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.backgroundDrawable = drawable;
        ArrayList<SegmentedButton> arrayList = this.buttons;
        if (arrayList != null) {
            Iterator<SegmentedButton> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setBackground(drawable);
            }
        }
    }

    public void setBackground(int i) {
        Drawable drawable = this.backgroundDrawable;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable.mutate()).setColor(i);
            setBackground(this.backgroundDrawable);
        } else {
            setBackground(new ColorDrawable(i));
        }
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
        Iterator<SegmentedButton> it = this.buttons.iterator();
        while (it.hasNext()) {
            it.next().setSelectedBackground(drawable);
        }
    }

    public void setSelectedBackground(int i) {
        Drawable drawable = this.selectedBackgroundDrawable;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable.mutate()).setColor(i);
            setSelectedBackground(this.selectedBackgroundDrawable);
        } else {
            setSelectedBackground(new ColorDrawable(i));
        }
    }

    public void setSelectedBackgroundColor(int i) {
        setSelectedBackground(i);
    }

    public int getBorderWidth() {
        return this.borderWidth;
    }

    public int getBorderColor() {
        return this.borderColor;
    }

    public int getBorderDashWidth() {
        return this.borderDashWidth;
    }

    public int getBorderDashGap() {
        return this.borderDashGap;
    }

    public void setBorder(int i, int i2, int i3, int i4) {
        this.borderWidth = i;
        this.borderColor = i2;
        this.borderDashWidth = i3;
        this.borderDashGap = i4;
        if (i > 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            gradientDrawable.setCornerRadius(this.radius - (i / 2.0f));
            gradientDrawable.setStroke(i, i2, i3, i4);
            this.borderView.setBackground(gradientDrawable);
            return;
        }
        this.borderView.setBackground(null);
    }

    public int getSelectedBorderWidth() {
        return this.selectedBorderWidth;
    }

    public int getSelectedBorderColor() {
        return this.selectedBorderColor;
    }

    public int getSelectedBorderDashWidth() {
        return this.selectedBorderDashWidth;
    }

    public int getSelectedBorderDashGap() {
        return this.selectedBorderDashGap;
    }

    public void setSelectedBorder(int i, int i2, int i3, int i4) {
        this.selectedBorderWidth = i;
        this.selectedBorderColor = i2;
        this.selectedBorderDashWidth = i3;
        this.selectedBorderDashGap = i4;
        Iterator<SegmentedButton> it = this.buttons.iterator();
        while (it.hasNext()) {
            it.next().setSelectedButtonBorder(i, i2, i3, i4);
        }
    }

    public int getRadius() {
        return this.radius;
    }

    public void setRadius(int i) {
        this.radius = i;
        for (SegmentedButton segmentedButton : this.buttons) {
            segmentedButton.setBackgroundRadius(i);
            segmentedButton.setupBackgroundClipPath();
            segmentedButton.invalidate();
        }
        GradientDrawable gradientDrawable = (GradientDrawable) this.borderView.getBackground();
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(i - (this.borderWidth / 2.0f));
        }
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public int getSelectedButtonRadius() {
        return this.selectedButtonRadius;
    }

    public void setSelectedButtonRadius(int i) {
        this.selectedButtonRadius = i;
        for (SegmentedButton segmentedButton : this.buttons) {
            segmentedButton.setSelectedButtonRadius(i);
            segmentedButton.setupSelectedButtonClipPath();
        }
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(final int i, boolean z) {
        ValueAnimator valueAnimator;
        if (i < 0 || i >= this.buttons.size()) {
            return;
        }
        if (i != this.position || (valueAnimator = this.buttonAnimator) == null || valueAnimator.isRunning() || !Float.isNaN(this.dragOffsetX)) {
            if (!z || this.selectionAnimationInterpolator == null) {
                updateSelectedPosition(i);
                return;
            }
            final ArrayList arrayList = new ArrayList();
            float f = this.currentPosition;
            final boolean z2 = f < ((float) i);
            if (z2) {
                for (int iCeil = (int) Math.ceil(f); iCeil < i; iCeil++) {
                    if (this.buttons.get(iCeil).getVisibility() == 8) {
                        arrayList.add(Integer.valueOf(iCeil));
                    }
                }
            } else {
                for (int iFloor = (int) Math.floor(f); iFloor > i; iFloor--) {
                    if (this.buttons.get(iFloor).getVisibility() == 8) {
                        arrayList.add(Integer.valueOf(iFloor + 1));
                    }
                }
            }
            float[] fArr = new float[2];
            fArr[0] = this.currentPosition;
            fArr[1] = z2 ? i - arrayList.size() : arrayList.size() + i;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
            this.buttonAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.addisonelliott.segmentedbutton.-$$Lambda$SegmentedButtonGroup$vUVfHv1nfFmZG1ESPUrIzcoCfmM
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    SegmentedButtonGroup.this.lambda$setPosition$1$SegmentedButtonGroup(arrayList, z2, valueAnimator2);
                }
            });
            this.buttonAnimator.setDuration(this.selectionAnimationDuration);
            this.buttonAnimator.setInterpolator(this.selectionAnimationInterpolator);
            this.buttonAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.addisonelliott.segmentedbutton.SegmentedButtonGroup.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    SegmentedButtonGroup.this.updateSelectedPosition(i);
                }
            });
            this.buttonAnimator.start();
        }
    }

    public /* synthetic */ void lambda$setPosition$1$SegmentedButtonGroup(List list, boolean z, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (z && fFloatValue >= iIntValue) {
                fFloatValue += 1.0f;
            } else if (!z && fFloatValue <= iIntValue) {
                fFloatValue -= 1.0f;
            }
        }
        moveSelectedButton(fFloatValue);
    }

    public boolean isDraggable() {
        return this.draggable;
    }

    public void setDraggable(boolean z) {
        this.draggable = z;
    }

    public boolean hasRipple() {
        return this.ripple;
    }

    public int getRippleColor() {
        return this.rippleColor;
    }

    public void setRipple(boolean z) {
        this.ripple = z;
        Iterator<SegmentedButton> it = this.buttons.iterator();
        while (it.hasNext()) {
            it.next().setRipple(z);
        }
    }

    public void setRipple(int i) {
        this.ripple = true;
        this.rippleColor = i;
        Iterator<SegmentedButton> it = this.buttons.iterator();
        while (it.hasNext()) {
            it.next().setRipple(i);
        }
    }

    public Drawable getDivider() {
        return this.dividerLayout.getDividerDrawable();
    }

    public void setDivider(Drawable drawable, int i, int i2, int i3) {
        if (drawable == null) {
            this.dividerLayout.setDividerDrawable(null);
            this.dividerLayout.setShowDividers(0);
            return;
        }
        if (drawable instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
            gradientDrawable.setSize(i, 0);
            gradientDrawable.setCornerRadius(i2);
            this.dividerLayout.setDividerDrawable(gradientDrawable);
        } else {
            this.dividerLayout.setDividerDrawable(drawable);
        }
        this.dividerLayout.setDividerPadding(i3);
        this.dividerLayout.setShowDividers(2);
        for (int i4 = 0; i4 < this.dividerLayout.getChildCount(); i4++) {
            ((ButtonActor) this.dividerLayout.getChildAt(i4)).setDividerWidth(i);
        }
        this.dividerLayout.requestLayout();
    }

    public void setDivider(int i, int i2, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{i, i});
        gradientDrawable.setCornerRadius(i3);
        gradientDrawable.setShape(0);
        gradientDrawable.setSize(i2, 0);
        this.dividerLayout.setDividerDrawable(gradientDrawable);
        this.dividerLayout.setDividerPadding(i4);
        this.dividerLayout.setShowDividers(2);
        for (int i5 = 0; i5 < this.dividerLayout.getChildCount(); i5++) {
            ((ButtonActor) this.dividerLayout.getChildAt(i5)).setDividerWidth(i2);
        }
        this.dividerLayout.requestLayout();
    }

    public Interpolator getSelectionAnimationInterpolator() {
        return this.selectionAnimationInterpolator;
    }

    public void setSelectionAnimationInterpolator(Interpolator interpolator) {
        this.selectionAnimationInterpolator = interpolator;
    }

    public void setSelectionAnimationInterpolator(int i) {
        switch (i) {
            case -1:
                this.selectionAnimationInterpolator = null;
                break;
            case 0:
                this.selectionAnimationInterpolator = new FastOutSlowInInterpolator();
                break;
            case 1:
                this.selectionAnimationInterpolator = new BounceInterpolator();
                break;
            case 2:
                this.selectionAnimationInterpolator = new LinearInterpolator();
                break;
            case 3:
                this.selectionAnimationInterpolator = new DecelerateInterpolator();
                break;
            case 4:
                this.selectionAnimationInterpolator = new CycleInterpolator(1.0f);
                break;
            case 5:
                this.selectionAnimationInterpolator = new AnticipateInterpolator();
                break;
            case 6:
                this.selectionAnimationInterpolator = new AccelerateDecelerateInterpolator();
                break;
            case 7:
                this.selectionAnimationInterpolator = new AccelerateInterpolator();
                break;
            case 8:
                this.selectionAnimationInterpolator = new AnticipateOvershootInterpolator();
                break;
            case 9:
                this.selectionAnimationInterpolator = new FastOutLinearInInterpolator();
                break;
            case 10:
                this.selectionAnimationInterpolator = new LinearOutSlowInInterpolator();
                break;
            case 11:
                this.selectionAnimationInterpolator = new OvershootInterpolator();
                break;
        }
    }

    public int getSelectionAnimationDuration() {
        return this.selectionAnimationDuration;
    }

    public void setSelectionAnimationDuration(int i) {
        this.selectionAnimationDuration = i;
    }

    public OnPositionChangedListener getOnPositionChangedListener() {
        return this.onPositionChangedListener;
    }

    public void setOnPositionChangedListener(OnPositionChangedListener onPositionChangedListener) {
        this.onPositionChangedListener = onPositionChangedListener;
    }

    private class OutlineProvider extends ViewOutlineProvider {
        private OutlineProvider() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), SegmentedButtonGroup.this.radius);
        }
    }
}
