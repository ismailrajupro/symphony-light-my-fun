package com.lenzetech.colorful.room;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/* JADX INFO: loaded from: classes.dex */
public abstract class AppDatabase extends RoomDatabase {
    private static final String DATABASE_NAME = "BleDataROOM.db";
    private static volatile AppDatabase instance;

    public abstract BleDao bleDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = create(context);
        }
        return instance;
    }

    public static AppDatabase create(Context context) {
        return (AppDatabase) Room.databaseBuilder(context, AppDatabase.class, DATABASE_NAME).allowMainThreadQueries().build();
    }
}
