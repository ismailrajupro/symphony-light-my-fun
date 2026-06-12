package codetail.graphics.drawables;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
class RippleBackground {
    private static final int ENTER_DURATION = 667;
    private static final int ENTER_DURATION_FAST = 100;
    private static final float GLOBAL_SPEED = 1.0f;
    private static final TimeInterpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    private static final float WAVE_OPACITY_DECAY_VELOCITY = 3.0f;
    private static final float WAVE_OUTER_OPACITY_EXIT_VELOCITY_MAX = 4.5f;
    private static final float WAVE_OUTER_OPACITY_EXIT_VELOCITY_MIN = 1.5f;
    private static final float WAVE_OUTER_SIZE_INFLUENCE_MAX = 200.0f;
    private static final float WAVE_OUTER_SIZE_INFLUENCE_MIN = 40.0f;
    private ObjectAnimator mAnimOuterOpacity;
    private final Rect mBounds;
    private int mColor;
    private float mDensity;
    private boolean mHasMaxRadius;
    private float mOuterOpacity = 0.0f;
    private float mOuterRadius;
    private float mOuterX;
    private float mOuterY;
    private final RippleDrawable mOwner;
    private Paint mTempPaint;

    public RippleBackground(RippleDrawable rippleDrawable, Rect rect) {
        this.mOwner = rippleDrawable;
        this.mBounds = rect;
    }

    public void setup(int i, float f) {
        if (i != -1) {
            this.mHasMaxRadius = true;
            this.mOuterRadius = i;
        } else {
            float fWidth = this.mBounds.width() / 2.0f;
            float fHeight = this.mBounds.height() / 2.0f;
            this.mOuterRadius = (float) Math.sqrt((fWidth * fWidth) + (fHeight * fHeight));
        }
        this.mOuterX = 0.0f;
        this.mOuterY = 0.0f;
        this.mDensity = f;
    }

    public void onHotspotBoundsChanged() {
        if (this.mHasMaxRadius) {
            return;
        }
        float fWidth = this.mBounds.width() / 2.0f;
        float fHeight = this.mBounds.height() / 2.0f;
        this.mOuterRadius = (float) Math.sqrt((fWidth * fWidth) + (fHeight * fHeight));
    }

    public void setOuterOpacity(float f) {
        this.mOuterOpacity = f;
        invalidateSelf();
    }

    public float getOuterOpacity() {
        return this.mOuterOpacity;
    }

    public boolean draw(Canvas canvas, Paint paint) {
        this.mColor = paint.getColor();
        return drawSoftware(canvas, paint);
    }

    public boolean shouldDraw() {
        return this.mOuterOpacity > 0.0f && this.mOuterRadius > 0.0f;
    }

    private boolean drawSoftware(Canvas canvas, Paint paint) {
        int alpha = paint.getAlpha();
        int i = (int) ((alpha * this.mOuterOpacity) + 0.5f);
        float f = this.mOuterRadius;
        if (i <= 0 || f <= 0.0f) {
            return false;
        }
        paint.setAlpha(i);
        canvas.drawCircle(this.mOuterX, this.mOuterY, f, paint);
        paint.setAlpha(alpha);
        return true;
    }

    public void getBounds(Rect rect) {
        int i = (int) this.mOuterX;
        int i2 = (int) this.mOuterY;
        int i3 = ((int) this.mOuterRadius) + 1;
        rect.set(i - i3, i2 - i3, i + i3, i2 + i3);
    }

    public void enter(boolean z) {
        cancel();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "outerOpacity", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(z ? 100L : 667L);
        objectAnimatorOfFloat.setInterpolator(LINEAR_INTERPOLATOR);
        this.mAnimOuterOpacity = objectAnimatorOfFloat;
        AnimatorsCompat.startWithAutoCancel(objectAnimatorOfFloat);
    }

    public void exit() {
        cancel();
        float f = this.mOuterRadius;
        float f2 = this.mDensity;
        float fConstrain = MathUtils.constrain((f - (WAVE_OUTER_SIZE_INFLUENCE_MIN * f2)) / (f2 * WAVE_OUTER_SIZE_INFLUENCE_MAX), 0.0f, 1.0f);
        float fLerp = MathUtils.lerp(WAVE_OUTER_OPACITY_EXIT_VELOCITY_MIN, WAVE_OUTER_OPACITY_EXIT_VELOCITY_MAX, fConstrain);
        int iMax = Math.max(0, (int) ((((1.0f - this.mOuterOpacity) * 1000.0f) / (WAVE_OPACITY_DECAY_VELOCITY + fLerp)) + 0.5f));
        exitSoftware(333, iMax, (int) ((Color.alpha(this.mColor) * (this.mOuterOpacity + (((iMax * fLerp) * fConstrain) / 1000.0f))) + 0.5f));
    }

    public void jump() {
        endSoftwareAnimations();
    }

    private void endSoftwareAnimations() {
        ObjectAnimator objectAnimator = this.mAnimOuterOpacity;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.mAnimOuterOpacity = null;
        }
    }

    private Paint getTempPaint(Paint paint) {
        if (this.mTempPaint == null) {
            this.mTempPaint = new Paint();
        }
        this.mTempPaint.set(paint);
        return this.mTempPaint;
    }

    private void exitSoftware(int i, int i2, int i3) {
        ObjectAnimator objectAnimatorOfFloat;
        if (i2 > 0) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "outerOpacity", i3 / 255.0f);
            objectAnimatorOfFloat.setDuration(i2);
            objectAnimatorOfFloat.setInterpolator(LINEAR_INTERPOLATOR);
            final int i4 = i - i2;
            if (i4 > 0) {
                objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: codetail.graphics.drawables.RippleBackground.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(RippleBackground.this, "outerOpacity", 0.0f);
                        objectAnimatorOfFloat2.setDuration(i4);
                        objectAnimatorOfFloat2.setInterpolator(RippleBackground.LINEAR_INTERPOLATOR);
                        RippleBackground.this.mAnimOuterOpacity = objectAnimatorOfFloat2;
                        AnimatorsCompat.startWithAutoCancel(objectAnimatorOfFloat2);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        animator.removeListener(this);
                    }
                });
            }
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "outerOpacity", 0.0f);
            objectAnimatorOfFloat.setDuration(i);
        }
        this.mAnimOuterOpacity = objectAnimatorOfFloat;
        AnimatorsCompat.startWithAutoCancel(objectAnimatorOfFloat);
    }

    public void cancel() {
        cancelSoftwareAnimations();
    }

    private void cancelSoftwareAnimations() {
        ObjectAnimator objectAnimator = this.mAnimOuterOpacity;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.mAnimOuterOpacity = null;
        }
    }

    private void invalidateSelf() {
        this.mOwner.invalidateSelf();
    }
}
