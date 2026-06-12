package com.lenzetech.blelib.scan;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public interface IDeviceFilter {
    boolean test(BluetoothDevice bluetoothDevice, byte[] bArr, int i);
}
