package com.lenzetech.colorful.application;

import android.bluetooth.BluetoothGatt;
import androidx.multidex.MultiDexApplication;
import android.util.Log;
import com.clj.fastble.BleManager;
import com.clj.fastble.callback.BleGattCallback;
import com.clj.fastble.callback.BleNotifyCallback;
import com.clj.fastble.callback.BleReadCallback;
import com.clj.fastble.callback.BleScanCallback;
import com.clj.fastble.callback.BleWriteCallback;
import com.clj.fastble.data.BleDevice;
import com.clj.fastble.exception.BleException;
import com.clj.fastble.scan.BleScanRuleConfig;
import com.inuker.bluetooth.library.utils.ByteUtils;
import com.lenzetech.colorful.entity.BleListItem;
import com.lenzetech.colorful.eventbus.EventType;
import com.lenzetech.colorful.eventbus.MessageEvent;
import com.lenzetech.colorful.room.AppDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class MyApplication extends MultiDexApplication {
    public static final String CharacterUuid = "0000FFF3-0000-1000-8000-00805f9b34fb";
    public static final String CharacterUuidNotify = "0000FFF4-0000-1000-8000-00805f9b34fb";
    public static final String ServiceUuid = "0000FFF0-0000-1000-8000-00805f9b34fb";
    public static int micSeekbarValue = 100;
    private static MyApplication myApplication;
    public BleManager bleManager = BleManager.getInstance();
    public Map<BleListItem, BleDevice> bleDeviceHashMap = new LinkedHashMap();
    public Map<BleListItem, BleDevice> bindBleDeviceHashMap = new LinkedHashMap();
    public List<BleDevice> disReConnectBles = new ArrayList();
    private byte colorByte1 = 34;
    private byte colorByte2 = 32;
    public boolean isAutoConnect = true;
    public int mingDu = 1000;
    public int speed = 100;
    public boolean direction = true;
    public int chooseColorfulTab = 0;
    public int chooseWheel = 0;

    public static MyApplication getInstance() {
        return myApplication;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        myApplication = this;
        this.bleManager.init(this);
        this.bleManager.enableLog(true).setReConnectCount(3, 4000L).setOperateTimeout(5000);
        setScanRule();
    }

    private void setScanRule() {
        this.bleManager.initScanRule(new BleScanRuleConfig.Builder().setAutoConnect(false).setScanTimeOut(8000L).build());
    }

    public void stopScan() {
        Log.d("停止扫描", "");
        this.bleManager.cancelScan();
    }

    public void startScan(boolean z) {
        this.isAutoConnect = z;
        this.bleManager.scan(new BleScanCallback() { // from class: com.lenzetech.colorful.application.MyApplication.1
            @Override // com.clj.fastble.callback.BleScanPresenterImp
            public void onScanStarted(boolean z2) {
                Log.d("扫描状态监听", "扫描开始");
                MyApplication.this.bleDeviceHashMap.clear();
                MyApplication.this.bindBleDeviceHashMap.clear();
                EventBus.getDefault().post(new MessageEvent(EventType.BT_START_SCAN, null));
            }

            @Override // com.clj.fastble.callback.BleScanCallback
            public void onLeScan(BleDevice bleDevice) {
                super.onLeScan(bleDevice);
            }

            @Override // com.clj.fastble.callback.BleScanPresenterImp
            public void onScanning(BleDevice bleDevice) {
                Log.d("扫描状态监听", "设备名:" + bleDevice.getName() + ",MAC地址:" + bleDevice.getMac());
                if (bleDevice.getName() == "" || bleDevice.getName() == null || bleDevice.getName().equals(null)) {
                    return;
                }
                byte b = bleDevice.getScanRecord()[0];
                if (bleDevice.getScanRecord()[b + 3] == MyApplication.this.colorByte1 && bleDevice.getScanRecord()[b + 4] == MyApplication.this.colorByte2) {
                    MyApplication.this.filterDevice(bleDevice);
                }
            }

            @Override // com.clj.fastble.callback.BleScanCallback
            public void onScanFinished(List<BleDevice> list) {
                Log.d("扫描状态监听", "扫描结束");
                EventBus.getDefault().post(new MessageEvent(EventType.BT_END_SCAN, null));
            }
        });
    }

    public void filterDevice(BleDevice bleDevice) {
        Log.d("扫描状态监听(过滤后)", "设备名:" + bleDevice.getName() + ",MAC地址:" + bleDevice.getMac());
        BleListItem bleListItem = new BleListItem(bleDevice.getName(), bleDevice.getMac(), bleDevice.getRssi(), 1);
        if (AppDatabase.getInstance(getApplicationContext()).bleDao().selectBindBleMac(bleDevice.getMac()) != null) {
            this.bindBleDeviceHashMap.put(bleListItem, bleDevice);
            if (this.isAutoConnect) {
                connect(bleDevice);
                return;
            }
            return;
        }
        if (this.bleDeviceHashMap.containsValue(bleDevice)) {
            return;
        }
        removeByIterator(bleListItem);
        this.bleDeviceHashMap.put(bleListItem, bleDevice);
        EventBus.getDefault().post(new MessageEvent(EventType.BT_UPDATE_SCAN, null));
    }

    public void connectBindDevice(String str) {
        for (Map.Entry<BleListItem, BleDevice> entry : this.bindBleDeviceHashMap.entrySet()) {
            if (entry.getKey().getMac().equals(str)) {
                Log.d("ble连接", "开始连接已绑定设备");
                connect(entry.getValue());
            }
        }
    }

    public void disConnectBindDevice(String str) {
        for (BleDevice bleDevice : this.bleManager.getAllConnectedDevice()) {
            if (bleDevice.getMac().equals(str)) {
                Log.d("ble连接", "断开已绑定设备");
                this.bleManager.disconnect(bleDevice);
            }
        }
    }

    public BleDevice selectDeviceByMac(String str) {
        for (BleDevice bleDevice : this.bleManager.getAllConnectedDevice()) {
            if (bleDevice.getMac().equals(str)) {
                return bleDevice;
            }
        }
        for (BleDevice bleDevice2 : this.bleManager.getAllConnectedDevice()) {
            if (bleDevice2.getMac().equals(str)) {
                return bleDevice2;
            }
        }
        return null;
    }

    public void connect(final BleDevice bleDevice) {
        this.bleManager.connect(bleDevice, new BleGattCallback() { // from class: com.lenzetech.colorful.application.MyApplication.2
            @Override // com.clj.fastble.callback.BleGattCallback
            public void onStartConnect() {
                Log.d("连接状态监听", "设备名:" + bleDevice.getName() + "开始连接");
                MyApplication.this.setBleStatus(bleDevice, 2);
                EventBus.getDefault().post(new MessageEvent(EventType.BT_CONNECTING, null));
            }

            @Override // com.clj.fastble.callback.BleGattCallback
            public void onConnectFail(BleDevice bleDevice2, BleException bleException) {
                Log.d("连接状态监听", "设备名:" + bleDevice2.getName() + "连接失败");
                MyApplication.this.setBleStatus(bleDevice2, 1);
                EventBus.getDefault().post(new MessageEvent(EventType.BT_DISCONNECTED, null));
            }

            @Override // com.clj.fastble.callback.BleGattCallback
            public void onConnectSuccess(BleDevice bleDevice2, BluetoothGatt bluetoothGatt, int i) {
                Log.d("连接状态监听", "设备名:" + bleDevice2.getName() + "连接成功");
                MyApplication.this.setBleStatus(bleDevice2, 0);
                MyApplication.this.write(new byte[]{-68, 80, 1, 1, 85});
                MyApplication.getInstance().notify(bleDevice2);
                EventBus.getDefault().post(new MessageEvent(EventType.BT_CONNECTED, null));
            }

            @Override // com.clj.fastble.callback.BleGattCallback
            public void onDisConnected(boolean z, BleDevice bleDevice2, BluetoothGatt bluetoothGatt, int i) {
                Log.d("连接状态监听", "设备名:" + bleDevice2.getName() + "连接断开");
                MyApplication.this.setBleStatus(bleDevice2, 1);
                EventBus.getDefault().post(new MessageEvent(EventType.BT_DISCONNECTED, null));
            }
        });
    }

    public void removeByIterator(BleListItem bleListItem) {
        Iterator<Map.Entry<BleListItem, BleDevice>> it = this.bleDeviceHashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().getMac().equals(bleListItem.getMac())) {
                it.remove();
            }
        }
    }

    public void setBleStatus(BleDevice bleDevice, int i) {
        AppDatabase.getInstance(getApplicationContext()).bleDao().updateBindBleStatus(bleDevice.getMac(), i);
    }

    public boolean isBleReConnect(BleDevice bleDevice) {
        Iterator<BleDevice> it = this.disReConnectBles.iterator();
        boolean z = true;
        while (it.hasNext()) {
            if (bleDevice.getMac().equals(it.next().getMac())) {
                z = false;
            }
        }
        return z;
    }

    public void write(final byte[] bArr) {
        Log.d("BLE-WRITE", ByteUtils.byteToString(bArr));
        Iterator<BleDevice> it = this.bleManager.getAllConnectedDevice().iterator();
        while (it.hasNext()) {
            this.bleManager.write(it.next(), ServiceUuid, CharacterUuid, bArr, true, true, 200L, new BleWriteCallback() { // from class: com.lenzetech.colorful.application.MyApplication.3
                @Override // com.clj.fastble.callback.BleWriteCallback
                public void onWriteSuccess(int i, int i2, byte[] bArr2) {
                }

                @Override // com.clj.fastble.callback.BleWriteCallback
                public void onWriteFailure(BleException bleException) {
                    Log.d("BLE-WRITE", "WriteFailure" + ByteUtils.byteToString(bArr));
                    byte[] bArr2 = bArr;
                    if (bArr2[1] == 11 || bArr2[1] == 12 || bArr2[1] == 80) {
                        MyApplication.this.write(bArr2);
                    }
                }
            });
        }
    }

    public void read(BleDevice bleDevice) {
        this.bleManager.read(bleDevice, ServiceUuid, CharacterUuid, new BleReadCallback() { // from class: com.lenzetech.colorful.application.MyApplication.4
            @Override // com.clj.fastble.callback.BleReadCallback
            public void onReadSuccess(byte[] bArr) {
                Log.d("设备通知消息", "read成功，内容:" + ByteUtils.byteToString(bArr));
            }

            @Override // com.clj.fastble.callback.BleReadCallback
            public void onReadFailure(BleException bleException) {
                Log.d("设备通知消息", "read失败");
            }
        });
    }

    public void notify(BleDevice bleDevice) {
        this.bleManager.notify(bleDevice, ServiceUuid, CharacterUuidNotify, new BleNotifyCallback() { // from class: com.lenzetech.colorful.application.MyApplication.5
            @Override // com.clj.fastble.callback.BleNotifyCallback
            public void onNotifySuccess() {
                Log.d("设备通知消息", "打开通知操作成功");
            }

            @Override // com.clj.fastble.callback.BleNotifyCallback
            public void onNotifyFailure(BleException bleException) {
                Log.d("设备通知消息", "打开通知操作失败");
            }

            @Override // com.clj.fastble.callback.BleNotifyCallback
            public void onCharacteristicChanged(byte[] bArr) {
                Log.d("设备通知消息", "长度:" + bArr.length + ",内容:" + ByteUtils.byteToString(bArr));
                EventBus.getDefault().post(new MessageEvent(EventType.BT_NOTIFY_MESSAGE, bArr));
            }
        });
    }
}
