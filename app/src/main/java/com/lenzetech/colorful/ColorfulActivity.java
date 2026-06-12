package com.lenzetech.colorful;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.NavigationUI;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.itheima.wheelpicker.WheelPicker;
import com.lenzetech.blelib.activity.BleLibPermissionBtActivity;
import com.lenzetech.colorful.adapter.BleListAdapter;
import com.lenzetech.colorful.application.MyApplication;
import com.lenzetech.colorful.entity.BleListItem;
import com.lenzetech.colorful.eventbus.EventType;
import com.lenzetech.colorful.eventbus.MessageEvent;
import com.lenzetech.colorful.room.AppDatabase;
import com.lenzetech.colorful.utils.ShareData;
import com.lenzetech.colorful.utils.TimerUtils;
import com.yanzhenjie.recyclerview.OnItemMenuClickListener;
import com.yanzhenjie.recyclerview.SwipeMenu;
import com.yanzhenjie.recyclerview.SwipeMenuBridge;
import com.yanzhenjie.recyclerview.SwipeMenuCreator;
import com.yanzhenjie.recyclerview.SwipeMenuItem;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class ColorfulActivity extends BleLibPermissionBtActivity implements View.OnClickListener {
    private SwipeRecyclerView bindRecycler;
    private BleListAdapter bleAdapter;
    private BleListAdapter bleBindAdapter;
    private DrawerLayout drawerLayout;
    private ImageButton ibBlueTooth;
    private ImageButton ibSet;
    private LinearLayout llAbout;
    private LinearLayout llSetLine;
    private LinearLayout llSetPoint;
    private NavController navController;
    private BottomNavigationView navView;
    private RecyclerView recyclerView;
    private TextView tvBleNum;
    private TextView tvTopbar;
    private List<BleListItem> bleList = new ArrayList();
    private List<BleListItem> bleBindList = new ArrayList();

    @Override // com.lenzetech.blelib.activity.BleLibPermissionBtActivity
    protected boolean isEnableWorkBleLibBluetoothActivity() {
        return true;
    }

    @Override // com.lenzetech.blelib.activity.BleLibPermissionBtActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        if (Build.VERSION.SDK_INT < 31 || ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_SCAN) == 0) {
            MyApplication.getInstance().startScan(true);
        } else {
            requestPermissions(new String[]{Manifest.permission.BLUETOOTH_SCAN, Manifest.permission.BLUETOOTH_CONNECT, Manifest.permission.ACCESS_FINE_LOCATION}, 100);
        }
        Log.d("getAllConnectedDevice", "=" + MyApplication.getInstance().bleManager.getAllConnectedDevice().size());
        this.tvBleNum.setText(Integer.toString(MyApplication.getInstance().bleManager.getAllConnectedDevice().size()));
    }

    @Override
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 100 && iArr.length > 0 && iArr[0] == 0) {
            MyApplication.getInstance().startScan(true);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        MyApplication.getInstance().stopScan();
        EventBus.getDefault().unregister(this);
        MyApplication.getInstance().bleManager.disconnectAllDevice();
        MyApplication.getInstance().bleManager.destroy();
    }

    @Override // com.lenzetech.blelib.activity.BleLibPermissionBtActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.lenzetech.ledcolorful.R.layout.activity_colorful);
        ShareData.setDefaultActivity(this, 2);
        this.bleBindList = AppDatabase.getInstance(this).bleDao().selectBindBle();
        initView();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            getWindow().getDecorView().setSystemUiVisibility(5122);
        }
    }

    /* JADX INFO: renamed from: com.lenzetech.colorful.ColorfulActivity$12, reason: invalid class name */
    static /* synthetic */ class AnonymousClass12 {
        static final /* synthetic */ int[] $SwitchMap$com$lenzetech$colorful$eventbus$EventType;

        static {
            int[] iArr = new int[EventType.values().length];
            $SwitchMap$com$lenzetech$colorful$eventbus$EventType = iArr;
            try {
                iArr[EventType.BT_NOTIFY_MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lenzetech$colorful$eventbus$EventType[EventType.BT_START_SCAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lenzetech$colorful$eventbus$EventType[EventType.BT_UPDATE_SCAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lenzetech$colorful$eventbus$EventType[EventType.REMOVE_SCAN_BLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$lenzetech$colorful$eventbus$EventType[EventType.BT_CONNECTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$lenzetech$colorful$eventbus$EventType[EventType.BT_DISCONNECTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$lenzetech$colorful$eventbus$EventType[EventType.BT_CONNECTING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(MessageEvent messageEvent) {
        switch (AnonymousClass12.$SwitchMap$com$lenzetech$colorful$eventbus$EventType[messageEvent.getEventType().ordinal()]) {
            case 1:
                if (messageEvent.getBytesInfo()[1] == 5) {
                    Log.d("设备通知消息", "亮度" + TimerUtils.bytesToInt2(messageEvent.getBytesInfo(), 3));
                    MyApplication.getInstance().mingDu = TimerUtils.bytesToInt2(messageEvent.getBytesInfo(), 3);
                }
                if (messageEvent.getBytesInfo()[1] == 8) {
                    Log.d("设备通知消息", "速度" + ((int) messageEvent.getBytesInfo()[3]));
                    MyApplication.getInstance().speed = messageEvent.getBytesInfo()[3];
                }
                if (messageEvent.getBytesInfo()[1] == 16) {
                    Log.d("设备通知消息", "灵敏度" + ((int) messageEvent.getBytesInfo()[3]));
                    MyApplication.getInstance();
                    MyApplication.micSeekbarValue = messageEvent.getBytesInfo()[3];
                }
                break;
            case 2:
            case 3:
                this.bleList.clear();
                Iterator<BleListItem> it = MyApplication.getInstance().bleDeviceHashMap.keySet().iterator();
                while (it.hasNext()) {
                    this.bleList.add(it.next());
                }
                this.bleAdapter.notifyDataSetChanged();
                break;
            case 4:
                this.bleList.remove(messageEvent.getBytesInfo()[0]);
                this.bleAdapter.notifyDataSetChanged();
                this.bleBindList.clear();
                runOnUiThread(new Runnable() { // from class: com.lenzetech.colorful.ColorfulActivity.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ColorfulActivity.this.bleBindList.addAll(AppDatabase.getInstance(ColorfulActivity.this.getApplicationContext()).bleDao().selectBindBle());
                        ColorfulActivity.this.bleBindAdapter.notifyDataSetChanged();
                        Log.d("设备列表", "刷新设备");
                    }
                });
                Log.d("设备列表", "刷新设备");
                break;
            case 5:
                TimerUtils.updatePhoenTimerToLight();
                MyApplication.getInstance().write(new byte[]{-68, 14, 1, 0, 85});
            case 6:
                runOnUiThread(new Runnable() { // from class: com.lenzetech.colorful.ColorfulActivity.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ColorfulActivity.this.tvBleNum.setText(Integer.toString(MyApplication.getInstance().bleManager.getAllConnectedDevice().size()));
                        Log.d("getAllConnectedDevice", "=" + MyApplication.getInstance().bleManager.getAllConnectedDevice().size());
                    }
                });
            case 7:
                this.bleBindList.clear();
                runOnUiThread(new Runnable() { // from class: com.lenzetech.colorful.ColorfulActivity.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ColorfulActivity.this.bleBindList.addAll(AppDatabase.getInstance(ColorfulActivity.this.getApplicationContext()).bleDao().selectBindBle());
                        ColorfulActivity.this.bleBindAdapter.notifyDataSetChanged();
                        Log.d("设备列表", "刷新设备");
                    }
                });
                Log.d("设备列表", "刷新设备");
                break;
        }
    }

    private void initView() {
        if (Build.VERSION.SDK_INT >= 21) {
            getWindow().getDecorView().setSystemUiVisibility(8448);
            getWindow().setStatusBarColor(0);
        }
        this.drawerLayout = (DrawerLayout) findViewById(com.lenzetech.ledcolorful.R.id.drawer);
        this.llSetLine = (LinearLayout) findViewById(com.lenzetech.ledcolorful.R.id.ll_set_line);
        this.llSetPoint = (LinearLayout) findViewById(com.lenzetech.ledcolorful.R.id.ll_set_point);
        this.llAbout = (LinearLayout) findViewById(com.lenzetech.ledcolorful.R.id.ll_about);
        this.navView = (BottomNavigationView) findViewById(com.lenzetech.ledcolorful.R.id.nav_view);
        this.navView.inflateMenu(com.lenzetech.ledcolorful.R.menu.bottom_nav_menu);
        this.navController = Navigation.findNavController(this, com.lenzetech.ledcolorful.R.id.nav_host_fragment);
        this.ibBlueTooth = (ImageButton) findViewById(com.lenzetech.ledcolorful.R.id.ib_bluetooth);
        this.ibSet = (ImageButton) findViewById(com.lenzetech.ledcolorful.R.id.ib_set);
        this.tvTopbar = (TextView) findViewById(com.lenzetech.ledcolorful.R.id.tv_topbar);
        this.tvBleNum = (TextView) findViewById(com.lenzetech.ledcolorful.R.id.tv_ble_num);
        this.llSetLine.setOnClickListener(this);
        this.llSetPoint.setOnClickListener(this);
        this.llAbout.setOnClickListener(this);
        this.ibBlueTooth.setOnClickListener(this);
        this.ibSet.setOnClickListener(this);
        this.navView.setOnNavigationItemReselectedListener(new BottomNavigationView.OnNavigationItemReselectedListener() { // from class: com.lenzetech.colorful.ColorfulActivity.4
            @Override // com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemReselectedListener
            public void onNavigationItemReselected(MenuItem menuItem) {
                NavigationUI.onNavDestinationSelected(menuItem, ColorfulActivity.this.navController);
                ColorfulActivity.this.ibBlueTooth.setBackground(ColorfulActivity.this.getResources().getDrawable(com.lenzetech.ledcolorful.R.mipmap.ic_ble));
                ColorfulActivity.this.changeTopbar(menuItem.getItemId());
            }
        });
        this.navView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: com.lenzetech.colorful.ColorfulActivity.5
            @Override // com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemSelectedListener
            public boolean onNavigationItemSelected(MenuItem menuItem) {
                NavigationUI.onNavDestinationSelected(menuItem, ColorfulActivity.this.navController);
                ColorfulActivity.this.ibBlueTooth.setBackground(ColorfulActivity.this.getResources().getDrawable(com.lenzetech.ledcolorful.R.mipmap.ic_ble));
                ColorfulActivity.this.changeTopbar(menuItem.getItemId());
                return true;
            }
        });
        this.recyclerView = (RecyclerView) findViewById(com.lenzetech.ledcolorful.R.id.blelist_recycle);
        this.bindRecycler = (SwipeRecyclerView) findViewById(com.lenzetech.ledcolorful.R.id.bind_recycle);
        this.bleAdapter = new BleListAdapter(this.bleList, this);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.recyclerView.setAdapter(this.bleAdapter);
        this.bleBindAdapter = new BleListAdapter(this.bleBindList, this);
        this.bindRecycler.setLayoutManager(new LinearLayoutManager(this));
        this.bindRecycler.setSwipeMenuCreator(new SwipeMenuCreator() { // from class: com.lenzetech.colorful.ColorfulActivity.6
            @Override // com.yanzhenjie.recyclerview.SwipeMenuCreator
            public void onCreateMenu(SwipeMenu swipeMenu, SwipeMenu swipeMenu2, int i) {
                SwipeMenuItem swipeMenuItem = new SwipeMenuItem(ColorfulActivity.this);
                swipeMenuItem.setBackgroundColor(ColorfulActivity.this.getResources().getColor(com.lenzetech.ledcolorful.R.color.red)).setText(ColorfulActivity.this.getResources().getString(com.lenzetech.ledcolorful.R.string.del_ble)).setTextColor(-1).setHeight(-1).setWidth(170);
                swipeMenu2.addMenuItem(swipeMenuItem);
            }
        });
        this.bindRecycler.setOnItemMenuClickListener(new OnItemMenuClickListener() { // from class: com.lenzetech.colorful.ColorfulActivity.7
            @Override // com.yanzhenjie.recyclerview.OnItemMenuClickListener
            public void onItemClick(SwipeMenuBridge swipeMenuBridge, int i) {
                swipeMenuBridge.closeMenu();
                MyApplication.getInstance().disConnectBindDevice(((BleListItem) ColorfulActivity.this.bleBindList.get(i)).getMac());
                AppDatabase.getInstance(ColorfulActivity.this).bleDao().deleteBindBle(((BleListItem) ColorfulActivity.this.bleBindList.get(i)).getMac());
                ColorfulActivity.this.bleBindList.remove(i);
                ColorfulActivity.this.bleBindAdapter.notifyDataSetChanged();
                MyApplication.getInstance().startScan(false);
            }
        });
        this.bindRecycler.setAdapter(this.bleBindAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeTopbar(int i) {
        if (i == com.lenzetech.ledcolorful.R.id.color) {
            this.tvTopbar.setText(getResources().getString(com.lenzetech.ledcolorful.R.string.title_color));
        } else if (i == com.lenzetech.ledcolorful.R.id.mic) {
            this.tvTopbar.setText(getResources().getString(com.lenzetech.ledcolorful.R.string.title_mic));
        } else if (i == com.lenzetech.ledcolorful.R.id.mode) {
            this.tvTopbar.setText(getResources().getString(com.lenzetech.ledcolorful.R.string.title_mode));
        } else if (i == com.lenzetech.ledcolorful.R.id.music) {
            this.tvTopbar.setText(getResources().getString(com.lenzetech.ledcolorful.R.string.title_music));
        } else if (i == com.lenzetech.ledcolorful.R.id.timer) {
            this.tvTopbar.setText(getResources().getString(com.lenzetech.ledcolorful.R.string.title_timer));
        }
    }

    private void showSetLineDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View viewInflate = View.inflate(this, com.lenzetech.ledcolorful.R.layout.dialog_set_line, null);
        Button button = (Button) viewInflate.findViewById(com.lenzetech.ledcolorful.R.id.bt_yes);
        Button button2 = (Button) viewInflate.findViewById(com.lenzetech.ledcolorful.R.id.bt_cancel);
        final WheelPicker wheelPicker = (WheelPicker) viewInflate.findViewById(com.lenzetech.ledcolorful.R.id.wp_line);
        ArrayList arrayList = new ArrayList();
        arrayList.add("RGB");
        arrayList.add("RBG");
        arrayList.add("GRB");
        arrayList.add("GBR");
        arrayList.add("BRG");
        arrayList.add("BGR");
        wheelPicker.setData(arrayList);
        builder.setView(viewInflate).create();
        final AlertDialog alertDialogShow = builder.show();
        button.setOnClickListener(new View.OnClickListener() { // from class: com.lenzetech.colorful.ColorfulActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MyApplication.getInstance().write(new byte[]{-68, 2, 1, (byte) (wheelPicker.getCurrentItemPosition() + 1), 85});
                alertDialogShow.dismiss();
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.lenzetech.colorful.ColorfulActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                alertDialogShow.dismiss();
            }
        });
    }

    private void showSetPointDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View viewInflate = View.inflate(this, com.lenzetech.ledcolorful.R.layout.dialog_set_point, null);
        Button button = (Button) viewInflate.findViewById(com.lenzetech.ledcolorful.R.id.bt_yes);
        Button button2 = (Button) viewInflate.findViewById(com.lenzetech.ledcolorful.R.id.bt_cancel);
        final EditText editText = (EditText) viewInflate.findViewById(com.lenzetech.ledcolorful.R.id.et_point);
        builder.setView(viewInflate).create();
        final AlertDialog alertDialogShow = builder.show();
        button.setOnClickListener(new View.OnClickListener() { // from class: com.lenzetech.colorful.ColorfulActivity.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int i = Integer.parseInt(editText.getText().toString());
                if (i < 8 || i > 300) {
                    Toast.makeText(ColorfulActivity.this.getApplicationContext(), com.lenzetech.ledcolorful.R.string.input_true_point, 0).show();
                } else {
                    alertDialogShow.dismiss();
                    MyApplication.getInstance().write(new byte[]{-68, 3, 2, (byte) (i / 256), (byte) (i % 256), 85});
                }
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.lenzetech.colorful.ColorfulActivity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                alertDialogShow.dismiss();
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == com.lenzetech.ledcolorful.R.id.ib_bluetooth) {
            this.drawerLayout.openDrawer(3);
            MyApplication.getInstance().stopScan();
            MyApplication.getInstance().startScan(false);
        } else {
            if (id == com.lenzetech.ledcolorful.R.id.ib_set) {
                this.drawerLayout.openDrawer(5);
                return;
            }
            if (id == com.lenzetech.ledcolorful.R.id.ll_about) {
                this.drawerLayout.closeDrawer(5);
                startActivity(new Intent(this, (Class<?>) AboutActivity.class));
            } else if (id == com.lenzetech.ledcolorful.R.id.ll_set_line) {
                this.drawerLayout.closeDrawer(5);
                showSetLineDialog();
            } else if (id == com.lenzetech.ledcolorful.R.id.ll_set_point) {
                this.drawerLayout.closeDrawer(5);
                showSetPointDialog();
            }
        }
    }
}
