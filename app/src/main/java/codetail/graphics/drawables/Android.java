package codetail.graphics.drawables;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
class Android {
    private static int VERSION = Build.VERSION.SDK_INT;

    Android() {
    }

    static boolean isLollipop() {
        return VERSION >= 21;
    }
}
