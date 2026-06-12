package com.lenzetech.colorful.room;

import com.lenzetech.colorful.entity.BleListItem;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface BleDao {
    void deleteBindBle(String str);

    void insertBindBle(BleListItem bleListItem);

    List<BleListItem> selectBindBle();

    BleListItem selectBindBleMac(String str);

    void updateAllBindBleStatus();

    void updateBindBleStatus(String str, int i);
}
