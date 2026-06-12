package nl.invissvenska.pulsatingripple;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class PulsatingLayout extends RelativeLayout {
    private static final int DEFAULT_DURATION_TIME = 3000;
    private static final int DEFAULT_FILL_TYPE = 0;
    private static final int DEFAULT_RIPPLE_COUNT = 6;
    private static final float DEFAULT_SCALE = 6.0f;
    private boolean animationRunning;
    private AnimatorSet animatorSet;
    private Paint paint;
    private float rippleStrokeWidth;
    private ArrayList<RippleView> rippleViewList;

    public PulsatingLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.animationRunning = false;
        this.rippleViewList = new ArrayList<>();
        init(context, attributeSet);
    }

    public PulsatingLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.animationRunning = false;
        this.rippleViewList = new ArrayList<>();
        init(context, attributeSet);
    }

    public PulsatingLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.animationRunning = false;
        this.rippleViewList = new ArrayList<>();
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (isInEditMode()) {
            return;
        }
        if (attributeSet == null) {
            throw new IllegalArgumentException("Attributes should be provided to this view,");
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PulsatingLayout);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.PulsatingLayout_pr_color, getResources().getColor(R.color.rippleColor));
        this.rippleStrokeWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.PulsatingLayout_pr_strokeWidth, getResources().getDimension(R.dimen.rippleStrokeWidth));
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.PulsatingLayout_pr_radius, getResources().getDimension(R.dimen.rippleRadius));
        int i = typedArrayObtainStyledAttributes.getInt(R.styleable.PulsatingLayout_pr_duration, 3000);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.PulsatingLayout_pr_rippleAmount, 6);
        float f = typedArrayObtainStyledAttributes.getFloat(R.styleable.PulsatingLayout_pr_scale, DEFAULT_SCALE);
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.PulsatingLayout_pr_type, 0);
        typedArrayObtainStyledAttributes.recycle();
        initializePaint(color, i3);
        initializeAnimators(initializeView(dimension), i2, f, i / i2, i);
    }

    private void initializePaint(int i, int i2) {
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        if (i2 == 0) {
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setStrokeWidth(0.0f);
        } else {
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(this.rippleStrokeWidth);
        }
        this.paint.setColor(i);
    }

    private RelativeLayout.LayoutParams initializeView(float f) {
        float f2 = this.rippleStrokeWidth;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) ((f + f2) * 2.0f), (int) ((f + f2) * 2.0f));
        layoutParams.addRule(13, -1);
        return layoutParams;
    }

    private void initializeAnimators(RelativeLayout.LayoutParams layoutParams, int i, float f, int i2, int i3) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.animatorSet = animatorSet;
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < i; i4++) {
            RippleView rippleView = new RippleView(getContext());
            addView(rippleView, layoutParams);
            this.rippleViewList.add(rippleView);
            int i5 = i4;
            arrayList.add(animateScaleX(rippleView, f, i2, i3, i5));
            arrayList.add(animateScaleY(rippleView, f, i2, i3, i5));
            arrayList.add(animateAlpha(rippleView, i2, i3, i4));
        }
        this.animatorSet.playTogether(arrayList);
    }

    private ObjectAnimator animateScaleX(RippleView rippleView, float f, int i, int i2, int i3) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(rippleView, "ScaleX", 1.0f, f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.setStartDelay(i3 * i);
        objectAnimatorOfFloat.setDuration(i2);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator animateScaleY(RippleView rippleView, float f, int i, int i2, int i3) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(rippleView, "ScaleY", 1.0f, f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.setStartDelay(i3 * i);
        objectAnimatorOfFloat.setDuration(i2);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator animateAlpha(RippleView rippleView, int i, int i2, int i3) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(rippleView, "Alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.setStartDelay(i3 * i);
        objectAnimatorOfFloat.setDuration(i2);
        return objectAnimatorOfFloat;
    }

    private class RippleView extends View {
        public RippleView(Context context) {
            super(context);
            setVisibility(4);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            float fMin = Math.min(getWidth(), getHeight()) / 2;
            canvas.drawCircle(fMin, fMin, fMin - PulsatingLayout.this.rippleStrokeWidth, PulsatingLayout.this.paint);
        }
    }

    public void startAnimation() {
        if (isRippleAnimationRunning()) {
            return;
        }
        Iterator<RippleView> it = this.rippleViewList.iterator();
        while (it.hasNext()) {
            it.next().setVisibility(0);
        }
        this.animatorSet.start();
        this.animationRunning = true;
    }

    public void stopAnimation() {
        if (isRippleAnimationRunning()) {
            Iterator<RippleView> it = this.rippleViewList.iterator();
            while (it.hasNext()) {
                it.next().setVisibility(4);
            }
            this.animatorSet.end();
            this.animationRunning = false;
        }
    }

    public boolean isRippleAnimationRunning() {
        return this.animationRunning;
    }
}
