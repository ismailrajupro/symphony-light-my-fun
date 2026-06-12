package codetail.graphics.drawables;

/* JADX INFO: loaded from: classes.dex */
final class MathUtils {
    static float constrain(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    static float lerp(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    MathUtils() {
    }
}
