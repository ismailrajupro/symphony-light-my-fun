package com.lenzetech.colorful.room;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.lenzetech.colorful.entity.BleListItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BleDao_Impl implements BleDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter __insertionAdapterOfBleListItem;
    private final SharedSQLiteStatement __preparedStmtOfDeleteBindBle;
    private final SharedSQLiteStatement __preparedStmtOfUpdateAllBindBleStatus;
    private final SharedSQLiteStatement __preparedStmtOfUpdateBindBleStatus;

    public BleDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfBleListItem = new EntityInsertionAdapter<BleListItem>(roomDatabase) { // from class: com.lenzetech.colorful.room.BleDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `ble`(`id`,`name`,`mac`,`rssi`,`bleStatus`) VALUES (nullif(?, 0),?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, BleListItem bleListItem) {
                supportSQLiteStatement.bindLong(1, bleListItem.id);
                if (bleListItem.name == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, bleListItem.name);
                }
                if (bleListItem.mac == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, bleListItem.mac);
                }
                supportSQLiteStatement.bindLong(4, bleListItem.rssi);
                supportSQLiteStatement.bindLong(5, bleListItem.bleStatus);
            }
        };
        this.__preparedStmtOfDeleteBindBle = new SharedSQLiteStatement(roomDatabase) { // from class: com.lenzetech.colorful.room.BleDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM ble WHERE mac = ?";
            }
        };
        this.__preparedStmtOfUpdateBindBleStatus = new SharedSQLiteStatement(roomDatabase) { // from class: com.lenzetech.colorful.room.BleDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ble SET bleStatus = ? WHERE mac = ?";
            }
        };
        this.__preparedStmtOfUpdateAllBindBleStatus = new SharedSQLiteStatement(roomDatabase) { // from class: com.lenzetech.colorful.room.BleDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE ble SET bleStatus = 1 WHERE bleStatus != 1";
            }
        };
    }

    @Override // com.lenzetech.colorful.room.BleDao
    public void insertBindBle(BleListItem bleListItem) {
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfBleListItem.insert(bleListItem);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.lenzetech.colorful.room.BleDao
    public void deleteBindBle(String str) {
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteBindBle.acquire();
        this.__db.beginTransaction();
        try {
            if (str == null) {
                supportSQLiteStatementAcquire.bindNull(1);
            } else {
                supportSQLiteStatementAcquire.bindString(1, str);
            }
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteBindBle.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.lenzetech.colorful.room.BleDao
    public void updateBindBleStatus(String str, int i) {
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateBindBleStatus.acquire();
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementAcquire.bindLong(1, i);
            if (str == null) {
                supportSQLiteStatementAcquire.bindNull(2);
            } else {
                supportSQLiteStatementAcquire.bindString(2, str);
            }
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateBindBleStatus.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.lenzetech.colorful.room.BleDao
    public void updateAllBindBleStatus() {
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfUpdateAllBindBleStatus.acquire();
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAllBindBleStatus.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.lenzetech.colorful.room.BleDao
    public List<BleListItem> selectBindBle() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ble", 0);
        Cursor cursorQuery = this.__db.query(roomSQLiteQueryAcquire);
        try {
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("name");
            int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("mac");
            int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("rssi");
            int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow("bleStatus");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                BleListItem bleListItem = new BleListItem(cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getString(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5));
                bleListItem.id = cursorQuery.getInt(columnIndexOrThrow);
                arrayList.add(bleListItem);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.lenzetech.colorful.room.BleDao
    public BleListItem selectBindBleMac(String str) {
        BleListItem bleListItem;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM ble WHERE mac = ?", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        Cursor cursorQuery = this.__db.query(roomSQLiteQueryAcquire);
        try {
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("name");
            int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("mac");
            int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("rssi");
            int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow("bleStatus");
            if (cursorQuery.moveToFirst()) {
                bleListItem = new BleListItem(cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getString(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5));
                bleListItem.id = cursorQuery.getInt(columnIndexOrThrow);
            } else {
                bleListItem = null;
            }
            return bleListItem;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }
}
