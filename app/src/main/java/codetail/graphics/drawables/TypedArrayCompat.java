package codetail.graphics.drawables;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
class TypedArrayCompat {
    private static final ITypedArray IMPL;
    private static final int[] TEMP_ARRAY = new int[1];

    interface ITypedArray {
        int getChangingConfigurations(TypedArray typedArray);
    }

    TypedArrayCompat() {
    }

    static {
        if (Android.isLollipop()) {
            IMPL = new TypedArrayLollipop();
        } else {
            IMPL = new BaseTypedArray();
        }
    }

    static ColorStateList getColorStateList(Resources.Theme theme, TypedArray typedArray, TypedValue[] typedValueArr, int i) {
        if (typedValueArr != null && theme != null) {
            TypedValue typedValue = typedValueArr[i];
            if (typedValue.type == 2) {
                int[] iArr = TEMP_ARRAY;
                iArr[0] = typedValue.data;
                TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(null, iArr, 0, 0);
                try {
                    return typedArrayObtainStyledAttributes.getColorStateList(0);
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
            }
        }
        if (typedArray != null) {
            return typedArray.getColorStateList(i);
        }
        return null;
    }

    static int getChangingConfigurations(TypedArray typedArray) {
        return IMPL.getChangingConfigurations(typedArray);
    }

    static Drawable getDrawable(Resources.Theme theme, TypedArray typedArray, TypedValue[] typedValueArr, int i) {
        if (typedValueArr != null && theme != null) {
            TypedValue typedValue = typedValueArr[i];
            if (typedValue.type == 2) {
                int[] iArr = TEMP_ARRAY;
                iArr[0] = typedValue.data;
                TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(null, iArr, 0, 0);
                try {
                    return typedArrayObtainStyledAttributes.getDrawable(0);
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
            }
        }
        if (typedArray != null) {
            return LollipopDrawablesCompat.getDrawable(typedArray, i, theme);
        }
        return null;
    }

    static int getResourceId(Resources.Theme theme, TypedArray typedArray, TypedValue[] typedValueArr, int i, int i2) {
        if (typedValueArr != null && theme != null) {
            TypedValue typedValue = typedValueArr[i];
            if (typedValue.type == 2) {
                int[] iArr = TEMP_ARRAY;
                iArr[0] = typedValue.data;
                TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(null, iArr, 0, 0);
                try {
                    return typedArrayObtainStyledAttributes.getResourceId(0, i2);
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
            }
        }
        return typedArray != null ? typedArray.getResourceId(i, i2) : i2;
    }

    static int getDimensionPixelOffset(Resources.Theme theme, TypedArray typedArray, TypedValue[] typedValueArr, int i, int i2) {
        if (typedValueArr != null && theme != null) {
            TypedValue typedValue = typedValueArr[i];
            if (typedValue.type == 2) {
                int[] iArr = TEMP_ARRAY;
                iArr[0] = typedValue.data;
                TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(null, iArr, 0, 0);
                try {
                    return typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, i2);
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
            }
        }
        return typedArray != null ? typedArray.getDimensionPixelOffset(i, i2) : i2;
    }

    static TypedValue[] extractThemeAttrs(TypedArray typedArray) {
        int length = typedArray.length();
        TypedValue[] typedValueArr = null;
        for (int i = 0; i < length; i++) {
            TypedValue typedValuePeekValue = typedArray.peekValue(i);
            if (typedValuePeekValue != null && typedValuePeekValue.type == 2 && typedValuePeekValue.data != 0) {
                if (typedValueArr == null) {
                    typedValueArr = new TypedValue[length];
                }
                typedValueArr[i] = typedValuePeekValue;
            }
        }
        return typedValueArr;
    }

    static class BaseTypedArray implements ITypedArray {
        @Override // codetail.graphics.drawables.TypedArrayCompat.ITypedArray
        public int getChangingConfigurations(TypedArray typedArray) {
            return 0;
        }

        BaseTypedArray() {
        }
    }

    static class TypedArrayLollipop extends BaseTypedArray {
        TypedArrayLollipop() {
        }

        @Override // codetail.graphics.drawables.TypedArrayCompat.BaseTypedArray, codetail.graphics.drawables.TypedArrayCompat.ITypedArray
        public int getChangingConfigurations(TypedArray typedArray) {
            return typedArray.getChangingConfigurations();
        }
    }
}
