package com.lenzetech.blelib.activity;

import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.content.DialogInterface;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.lenzetech.blelib.scan.BleWorkerError;
import com.lenzetech.blelib.scan.impl.BleWorkerVerifyImpl;
import com.lenzetech.ledcolorful.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class BleLibPermissionBtActivity extends AppCompatActivity {
    private BleWorkerVerifyImpl mBleWorkerVerify;

    protected abstract boolean isEnableWorkBleLibBluetoothActivity();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (isEnableWorkBleLibBluetoothActivity()) {
            this.mBleWorkerVerify = new BleWorkerVerifyImpl(this, BluetoothAdapter.getDefaultAdapter(), (LocationManager) getSystemService("location"));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (isEnableWorkBleLibBluetoothActivity()) {
            requestAppPermissionIfNeed();
        }
    }

    private void requestAppPermissionIfNeed() {
        if (this.mBleWorkerVerify.doVerify()) {
            return;
        }
        for (BleWorkerError bleWorkerError : this.mBleWorkerVerify.getBleWorkerErrors()) {
            int i = AnonymousClass3.$SwitchMap$com$lenzetech$blelib$scan$BleWorkerError[bleWorkerError.ordinal()];
            if (i == 1) {
                showPermissionsDialog(0);
            } else if (i == 2) {
                showPermissionsDialog(1);
            } else if (i == 3) {
                showPermissionsDialog(2);
            } else {
                Toast.makeText(this, "Not handle bleWorkerError=" + bleWorkerError, 1).show();
            }
        }
    }

    /* JADX INFO: renamed from: com.lenzetech.blelib.activity.BleLibPermissionBtActivity$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$lenzetech$blelib$scan$BleWorkerError;

        static {
            int[] iArr = new int[BleWorkerError.values().length];
            $SwitchMap$com$lenzetech$blelib$scan$BleWorkerError = iArr;
            try {
                iArr[BleWorkerError.ERROR_BLUETOOTH_DISABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lenzetech$blelib$scan$BleWorkerError[BleWorkerError.ERROR_GPS_DISABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lenzetech$blelib$scan$BleWorkerError[BleWorkerError.ERROR_NOT_LOCATION_PERMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void showPermissionsDialog(final int i) {
        String string;
        String string2 = "";
        if (i == 0) {
            string2 = getResources().getString(R.string.dialog_ble_title);
            string = getResources().getString(R.string.dialog_ble_message);
        } else if (i == 1) {
            string2 = getResources().getString(R.string.dialog_gps_title);
            string = getResources().getString(R.string.dialog_gps_message);
        } else if (i != 2) {
            string = "";
        } else {
            string2 = getResources().getString(R.string.dialog_position_title);
            string = getResources().getString(R.string.dialog_position_message);
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this).setTitle(string2).setMessage(string).setIcon(R.mipmap.ic_launcher).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.lenzetech.blelib.activity.BleLibPermissionBtActivity.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = i;
                if (i3 == 0) {
                    BleLibPermissionBtActivity.this.mBleWorkerVerify.enableBluetooth();
                } else if (i3 == 1) {
                    BleLibPermissionBtActivity.this.mBleWorkerVerify.enableGps(BleLibPermissionBtActivity.this);
                } else {
                    if (i3 != 2) {
                        return;
                    }
                    ActivityCompat.requestPermissions(BleLibPermissionBtActivity.this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 2145);
                }
            }
        }).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.lenzetech.blelib.activity.BleLibPermissionBtActivity.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
            }
        }).create();
        alertDialogCreate.show();
        alertDialogCreate.getButton(-1).setTextColor(getResources().getColor(R.color.black));
        alertDialogCreate.getButton(-2).setTextColor(getResources().getColor(R.color.black));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 2145) {
            if (iArr[0] == 0) {
                return;
            }
            int i2 = iArr[0];
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }
}
