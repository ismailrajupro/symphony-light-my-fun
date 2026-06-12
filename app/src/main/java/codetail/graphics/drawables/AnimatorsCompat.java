package codetail.graphics.drawables;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class AnimatorsCompat {
    private static List<WeakReference<ObjectAnimator>> sRunningAnimators = new ArrayList();

    AnimatorsCompat() {
    }

    static void start(ObjectAnimator objectAnimator) {
        sRunningAnimators.add(new WeakReference<>(objectAnimator));
        objectAnimator.start();
    }

    static void startWithAutoCancel(ObjectAnimator objectAnimator) {
        Iterator<WeakReference<ObjectAnimator>> it = sRunningAnimators.iterator();
        while (it.hasNext()) {
            ObjectAnimator objectAnimator2 = it.next().get();
            if (objectAnimator2 != null && hasSameTargetAndProperties(objectAnimator, objectAnimator2)) {
                objectAnimator2.cancel();
            }
        }
        start(objectAnimator);
    }

    private static boolean hasSameTargetAndProperties(ObjectAnimator objectAnimator, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator2 = (ObjectAnimator) animator;
            PropertyValuesHolder[] values = objectAnimator2.getValues();
            PropertyValuesHolder[] values2 = objectAnimator.getValues();
            if (objectAnimator2.getTarget() == objectAnimator.getTarget() && values2.length == values.length) {
                int length = values2.length;
                for (int i = 0; i < length; i++) {
                    PropertyValuesHolder propertyValuesHolder = values2[i];
                    PropertyValuesHolder propertyValuesHolder2 = values[i];
                    if (propertyValuesHolder.getPropertyName() == null || !propertyValuesHolder.getPropertyName().equals(propertyValuesHolder2.getPropertyName())) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
