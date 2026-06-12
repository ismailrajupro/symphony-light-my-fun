package com.lenzetech.colorful.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class ShareData {
    public static int[] getColorByIndex(Context context, int i) {
        int[] iArr = {0, 1, 2};
        SharedPreferences sharedPreferences = context.getSharedPreferences("data", 0);
        iArr[0] = sharedPreferences.getInt(i + "r", 0);
        iArr[1] = sharedPreferences.getInt(i + "g", 0);
        iArr[2] = sharedPreferences.getInt(i + "b", 0);
        return iArr;
    }

    public static void setColorByIndex(Context context, int i, int i2, int i3, int i4) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("data", 0).edit();
        editorEdit.putInt(i + "r", i2);
        editorEdit.putInt(i + "g", i3);
        editorEdit.putInt(i + "b", i4);
        editorEdit.commit();
    }

    public static int getColorTypeByIndex(Context context, int i) {
        return context.getSharedPreferences("data", 0).getInt(i + "result", 0);
    }

    public static void setColorTypeByIndex(Context context, int i, int i2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("data", 0).edit();
        editorEdit.putInt(i + "result", i2);
        editorEdit.commit();
    }

    public static void setDefaultActivity(Context context, int i) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("data", 0).edit();
        editorEdit.putInt("defaultActivity", i);
        editorEdit.commit();
    }

    public static boolean isFirstLoad(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("data", 0);
        boolean z = sharedPreferences.getBoolean("firstload", true);
        if (z) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean("firstload", false);
            editorEdit.commit();
        }
        return z;
    }
}
