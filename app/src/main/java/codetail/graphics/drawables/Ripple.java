package codetail.graphics.drawables;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
class Ripple {
    private static final float GLOBAL_SPEED = 1.0f;
    private static final long RIPPLE_ENTER_DELAY = 80;
    private static final float WAVE_OPACITY_DECAY_VELOCITY = 3.0f;
    private static final float WAVE_TOUCH_DOWN_ACCELERATION = 1024.0f;
    private static final float WAVE_TOUCH_UP_ACCELERATION = 3400.0f;
    private ObjectAnimator mAnimOpacity;
    private ObjectAnimator mAnimRadius;
    private ObjectAnimator mAnimX;
    private ObjectAnimator mAnimY;
    private final Rect mBounds;
    private boolean mCanceled;
    private float mClampedStartingX;
    private float mClampedStartingY;
    private float mDensity;
    private boolean mHasMaxRadius;
    private float mOuterRadius;
    private float mOuterX;
    private float mOuterY;
    private final RippleDrawable mOwner;
    private float mStartingX;
    private float mStartingY;
    private Paint mTempPaint;
    private static final TimeInterpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    private static final TimeInterpolator DECEL_INTERPOLATOR = new LogInterpolator();
    private float mOpacity = 1.0f;
    private float mTweenRadius = 0.0f;
    private float mTweenX = 0.0f;
    private float mTweenY = 0.0f;
    private final AnimatorListenerAdapter mAnimationListener = new AnimatorListenerAdapter() { // from class: codetail.graphics.drawables.Ripple.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Ripple.this.removeSelf();
        }
    };

    public Ripple(RippleDrawable rippleDrawable, Rect rect, float f, float f2) {
        this.mOwner = rippleDrawable;
        this.mBounds = rect;
        this.mStartingX = f;
        this.mStartingY = f2;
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
        clampStartingPosition();
    }

    private void clampStartingPosition() {
        float fExactCenterX = this.mBounds.exactCenterX();
        float fExactCenterY = this.mBounds.exactCenterY();
        float f = this.mStartingX;
        float f2 = f - fExactCenterX;
        float f3 = this.mStartingY;
        float f4 = f3 - fExactCenterY;
        float f5 = this.mOuterRadius;
        if ((f2 * f2) + (f4 * f4) > f5 * f5) {
            double dAtan2 = Math.atan2(f4, f2);
            double dCos = Math.cos(dAtan2);
            double d = f5;
            Double.isNaN(d);
            this.mClampedStartingX = fExactCenterX + ((float) (dCos * d));
            double dSin = Math.sin(dAtan2);
            Double.isNaN(d);
            this.mClampedStartingY = fExactCenterY + ((float) (dSin * d));
            return;
        }
        this.mClampedStartingX = f;
        this.mClampedStartingY = f3;
    }

    public void onHotspotBoundsChanged() {
        if (this.mHasMaxRadius) {
            return;
        }
        float fWidth = this.mBounds.width() / 2.0f;
        float fHeight = this.mBounds.height() / 2.0f;
        this.mOuterRadius = (float) Math.sqrt((fWidth * fWidth) + (fHeight * fHeight));
        clampStartingPosition();
    }

    public void setOpacity(float f) {
        this.mOpacity = f;
        invalidateSelf();
    }

    public float getOpacity() {
        return this.mOpacity;
    }

    public void setRadiusGravity(float f) {
        this.mTweenRadius = f;
        invalidateSelf();
    }

    public float getRadiusGravity() {
        return this.mTweenRadius;
    }

    public void setXGravity(float f) {
        this.mTweenX = f;
        invalidateSelf();
    }

    public float getXGravity() {
        return this.mTweenX;
    }

    public void setYGravity(float f) {
        this.mTweenY = f;
        invalidateSelf();
    }

    public float getYGravity() {
        return this.mTweenY;
    }

    public boolean draw(Canvas canvas, Paint paint) {
        int alpha = paint.getAlpha();
        int i = (int) ((alpha * this.mOpacity) + 0.5f);
        float fLerp = MathUtils.lerp(0.0f, this.mOuterRadius, this.mTweenRadius);
        if (i <= 0 || fLerp <= 0.0f) {
            return false;
        }
        float fLerp2 = MathUtils.lerp(this.mClampedStartingX - this.mBounds.exactCenterX(), this.mOuterX, this.mTweenX);
        float fLerp3 = MathUtils.lerp(this.mClampedStartingY - this.mBounds.exactCenterY(), this.mOuterY, this.mTweenY);
        paint.setAlpha(i);
        canvas.drawCircle(fLerp2, fLerp3, fLerp, paint);
        paint.setAlpha(alpha);
        return true;
    }

    public void getBounds(Rect rect) {
        int i = (int) this.mOuterX;
        int i2 = (int) this.mOuterY;
        int i3 = ((int) this.mOuterRadius) + 1;
        rect.set(i - i3, i2 - i3, i + i3, i2 + i3);
    }

    public void move(float f, float f2) {
        this.mStartingX = f;
        this.mStartingY = f2;
        clampStartingPosition();
    }

    public void enter() {
        cancel();
        int iSqrt = (int) ((Math.sqrt((this.mOuterRadius / WAVE_TOUCH_DOWN_ACCELERATION) * this.mDensity) * 1000.0d) + 0.5d);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "radiusGravity", 1.0f);
        long j = iSqrt;
        objectAnimatorOfFloat.setDuration(j);
        TimeInterpolator timeInterpolator = LINEAR_INTERPOLATOR;
        objectAnimatorOfFloat.setInterpolator(timeInterpolator);
        objectAnimatorOfFloat.setStartDelay(RIPPLE_ENTER_DELAY);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "xGravity", 1.0f);
        objectAnimatorOfFloat2.setDuration(j);
        objectAnimatorOfFloat2.setInterpolator(timeInterpolator);
        objectAnimatorOfFloat2.setStartDelay(RIPPLE_ENTER_DELAY);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "yGravity", 1.0f);
        objectAnimatorOfFloat3.setDuration(j);
        objectAnimatorOfFloat3.setInterpolator(timeInterpolator);
        objectAnimatorOfFloat3.setStartDelay(RIPPLE_ENTER_DELAY);
        this.mAnimRadius = objectAnimatorOfFloat;
        this.mAnimX = objectAnimatorOfFloat2;
        this.mAnimY = objectAnimatorOfFloat3;
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
        objectAnimatorOfFloat3.start();
        AnimatorsCompat.startWithAutoCancel(objectAnimatorOfFloat);
        AnimatorsCompat.startWithAutoCancel(objectAnimatorOfFloat2);
        AnimatorsCompat.startWithAutoCancel(objectAnimatorOfFloat3);
    }

    public void exit() {
        float f;
        float fLerp = MathUtils.lerp(0.0f, this.mOuterRadius, this.mTweenRadius);
        ObjectAnimator objectAnimator = this.mAnimRadius;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            f = this.mOuterRadius - fLerp;
        } else {
            f = this.mOuterRadius;
        }
        cancel();
        exitSoftware((int) ((Math.sqrt((f / 4424.0f) * this.mDensity) * 1000.0d) + 0.5d), (int) (((this.mOpacity * 1000.0f) / WAVE_OPACITY_DECAY_VELOCITY) + 0.5f));
    }

    public void jump() {
        this.mCanceled = true;
        endSoftwareAnimations();
        this.mCanceled = false;
    }

    private void endSoftwareAnimations() {
        ObjectAnimator objectAnimator = this.mAnimRadius;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.mAnimRadius = null;
        }
        ObjectAnimator objectAnimator2 = this.mAnimOpacity;
        if (objectAnimator2 != null) {
            objectAnimator2.end();
            this.mAnimOpacity = null;
        }
        ObjectAnimator objectAnimator3 = this.mAnimX;
        if (objectAnimator3 != null) {
            objectAnimator3.end();
            this.mAnimX = null;
        }
        ObjectAnimator objectAnimator4 = this.mAnimY;
        if (objectAnimator4 != null) {
            objectAnimator4.end();
            this.mAnimY = null;
        }
    }

    private Paint getTempPaint(Paint paint) {
        if (this.mTempPaint == null) {
            this.mTempPaint = new Paint();
        }
        this.mTempPaint.set(paint);
        return this.mTempPaint;
    }

    private void exitSoftware(int i, int i2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "radiusGravity", 1.0f);
        long j = i;
        objectAnimatorOfFloat.setDuration(j);
        TimeInterpolator timeInterpolator = DECEL_INTERPOLATOR;
        objectAnimatorOfFloat.setInterpolator(timeInterpolator);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "xGravity", 1.0f);
        objectAnimatorOfFloat2.setDuration(j);
        objectAnimatorOfFloat2.setInterpolator(timeInterpolator);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "yGravity", 1.0f);
        objectAnimatorOfFloat3.setDuration(j);
        objectAnimatorOfFloat3.setInterpolator(timeInterpolator);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this, "opacity", 0.0f);
        objectAnimatorOfFloat4.setDuration(i2);
        objectAnimatorOfFloat4.setInterpolator(LINEAR_INTERPOLATOR);
        objectAnimatorOfFloat4.addListener(this.mAnimationListener);
        this.mAnimRadius = objectAnimatorOfFloat;
        this.mAnimOpacity = objectAnimatorOfFloat4;
        this.mAnimX = objectAnimatorOfFloat2;
        this.mAnimY = objectAnimatorOfFloat3;
        AnimatorsCompat.startWithAutoCancel(objectAnimatorOfFloat);
        AnimatorsCompat.startWithAutoCancel(objectAnimatorOfFloat4);
        AnimatorsCompat.startWithAutoCancel(objectAnimatorOfFloat2);
        AnimatorsCompat.startWithAutoCancel(objectAnimatorOfFloat3);
    }

    public void cancel() {
        this.mCanceled = true;
        cancelSoftwareAnimations();
        this.mCanceled = false;
    }

    private void cancelSoftwareAnimations() {
        ObjectAnimator objectAnimator = this.mAnimRadius;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.mAnimRadius = null;
        }
        ObjectAnimator objectAnimator2 = this.mAnimOpacity;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
            this.mAnimOpacity = null;
        }
        ObjectAnimator objectAnimator3 = this.mAnimX;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
            this.mAnimX = null;
        }
        ObjectAnimator objectAnimator4 = this.mAnimY;
        if (objectAnimator4 != null) {
            objectAnimator4.cancel();
            this.mAnimY = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSelf() {
        if (this.mCanceled) {
            return;
        }
        this.mOwner.removeRipple(this);
    }

    private void invalidateSelf() {
        this.mOwner.invalidateSelf();
    }

    private static final class LogInterpolator implements TimeInterpolator {
        private LogInterpolator() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            double d = -f;
            Double.isNaN(d);
            return 1.0f - ((float) Math.pow(400.0d, d * 1.4d));
        }
    }
}
