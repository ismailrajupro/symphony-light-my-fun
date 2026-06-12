package com.lenzetech.colorful.utils;

import android.os.Environment;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class FileUtil {
    public static final String LOCAL = "Test";
    public static final String LOCAL_PATH;
    public static final String REC_PATH;
    private static final String TAG = "FileUtil";

    static {
        String str = Environment.getExternalStorageDirectory().getPath() + File.separator;
        LOCAL_PATH = str;
        String str2 = str + LOCAL + File.separator;
        REC_PATH = str2;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str2);
        if (file2.exists()) {
            return;
        }
        file2.mkdirs();
    }

    public static boolean isExitSDCard() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    private static boolean hasFile(String str) {
        File fileCreateFile = createFile(str);
        return fileCreateFile != null && fileCreateFile.exists();
    }

    public static File createFile(String str) {
        File file = new File(REC_PATH + str);
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file;
    }
}
