package com.lenzetech.colorful.colorful_ui;

import android.app.AlertDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.fragment.app.Fragment;
import com.clj.fastble.data.BleDevice;
import com.inuker.bluetooth.library.utils.ByteUtils;
import com.lenzetech.colorful.application.MyApplication;
import com.lenzetech.colorful.eventbus.EventType;
import com.lenzetech.colorful.eventbus.MessageEvent;
import com.lenzetech.colorful.utils.TimerUtils;
import com.lenzetech.colorful.view.WeekBtn;
import com.lenzetech.ledcolorful.R;
import com.liys.lswitch.BaseSwitch;
import com.liys.lswitch.LSwitch;
import java.util.Calendar;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class timer extends Fragment implements View.OnClickListener {
    private LSwitch lsTimeOff;
    private LSwitch lsTimeOn;
    private TextView textView_time_close;
    private TextView textView_time_open;
    private WeekBtn weekBtn11;
    private WeekBtn weekBtn12;
    private WeekBtn weekBtn13;
    private WeekBtn weekBtn14;
    private WeekBtn weekBtn15;
    private WeekBtn weekBtn16;
    private WeekBtn weekBtn17;
    private WeekBtn weekBtn21;
    private WeekBtn weekBtn22;
    private WeekBtn weekBtn23;
    private WeekBtn weekBtn24;
    private WeekBtn weekBtn25;
    private WeekBtn weekBtn26;
    private WeekBtn weekBtn27;
    private boolean timeOn = false;
    private boolean timeOff = false;
    private int open_hour = 0;
    private int open_min = 0;
    private int close_hour = 0;
    private int close_min = 0;
    private boolean[] week_select_open = {false, false, false, false, false, false, false, false};
    private boolean[] week_select_close = {false, false, false, false, false, false, false, false};
    View.OnClickListener onClickListener_open = new View.OnClickListener() { // from class: com.lenzetech.colorful.colorful_ui.timer.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.button_11 /* 2131296353 */:
                    timer.this.week_select_open[0] = true ^ timer.this.week_select_open[0];
                    break;
                case R.id.button_12 /* 2131296354 */:
                    timer.this.week_select_open[1] = !timer.this.week_select_open[1];
                    break;
                case R.id.button_13 /* 2131296355 */:
                    timer.this.week_select_open[2] = true ^ timer.this.week_select_open[2];
                    break;
                case R.id.button_14 /* 2131296356 */:
                    timer.this.week_select_open[3] = true ^ timer.this.week_select_open[3];
                    break;
                case R.id.button_15 /* 2131296357 */:
                    timer.this.week_select_open[4] = true ^ timer.this.week_select_open[4];
                    break;
                case R.id.button_16 /* 2131296358 */:
                    timer.this.week_select_open[5] = true ^ timer.this.week_select_open[5];
                    break;
                case R.id.button_17 /* 2131296359 */:
                    timer.this.week_select_open[6] = true ^ timer.this.week_select_open[6];
                    break;
            }
            timer.this.updateWeekByData();
            timer.this.setOpenSet();
        }
    };
    View.OnClickListener onClickListener_close = new View.OnClickListener() { // from class: com.lenzetech.colorful.colorful_ui.timer.4
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.button_21 /* 2131296360 */:
                    timer.this.week_select_close[0] = true ^ timer.this.week_select_close[0];
                    break;
                case R.id.button_22 /* 2131296361 */:
                    timer.this.week_select_close[1] = !timer.this.week_select_close[1];
                    break;
                case R.id.button_23 /* 2131296362 */:
                    timer.this.week_select_close[2] = true ^ timer.this.week_select_close[2];
                    break;
                case R.id.button_24 /* 2131296363 */:
                    timer.this.week_select_close[3] = true ^ timer.this.week_select_close[3];
                    break;
                case R.id.button_25 /* 2131296364 */:
                    timer.this.week_select_close[4] = true ^ timer.this.week_select_close[4];
                    break;
                case R.id.button_26 /* 2131296365 */:
                    timer.this.week_select_close[5] = true ^ timer.this.week_select_close[5];
                    break;
                case R.id.button_27 /* 2131296366 */:
                    timer.this.week_select_close[6] = true ^ timer.this.week_select_close[6];
                    break;
            }
            timer.this.updateWeekByData();
            timer.this.setCloseSet();
        }
    };

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_timer, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView(view);
    }

    private void initView(View view) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.textView_time_open = (TextView) view.findViewById(R.id.time_text_open);
        this.textView_time_close = (TextView) view.findViewById(R.id.time_text_close);
        this.lsTimeOn = (LSwitch) view.findViewById(R.id.ls_time_on);
        this.lsTimeOff = (LSwitch) view.findViewById(R.id.ls_time_off);
        this.textView_time_open.setOnClickListener(this);
        this.textView_time_close.setOnClickListener(this);
        this.weekBtn11 = (WeekBtn) view.findViewById(R.id.button_11);
        this.weekBtn12 = (WeekBtn) view.findViewById(R.id.button_12);
        this.weekBtn13 = (WeekBtn) view.findViewById(R.id.button_13);
        this.weekBtn14 = (WeekBtn) view.findViewById(R.id.button_14);
        this.weekBtn15 = (WeekBtn) view.findViewById(R.id.button_15);
        this.weekBtn16 = (WeekBtn) view.findViewById(R.id.button_16);
        this.weekBtn17 = (WeekBtn) view.findViewById(R.id.button_17);
        this.weekBtn21 = (WeekBtn) view.findViewById(R.id.button_21);
        this.weekBtn22 = (WeekBtn) view.findViewById(R.id.button_22);
        this.weekBtn23 = (WeekBtn) view.findViewById(R.id.button_23);
        this.weekBtn24 = (WeekBtn) view.findViewById(R.id.button_24);
        this.weekBtn25 = (WeekBtn) view.findViewById(R.id.button_25);
        this.weekBtn26 = (WeekBtn) view.findViewById(R.id.button_26);
        this.weekBtn27 = (WeekBtn) view.findViewById(R.id.button_27);
        this.weekBtn11.setWeekString(getString(R.string.w1));
        this.weekBtn12.setWeekString(getString(R.string.w2));
        this.weekBtn13.setWeekString(getString(R.string.w3));
        this.weekBtn14.setWeekString(getString(R.string.w4));
        this.weekBtn15.setWeekString(getString(R.string.w5));
        this.weekBtn16.setWeekString(getString(R.string.w6));
        this.weekBtn17.setWeekString(getString(R.string.w7));
        this.weekBtn21.setWeekString(getString(R.string.w1));
        this.weekBtn22.setWeekString(getString(R.string.w2));
        this.weekBtn23.setWeekString(getString(R.string.w3));
        this.weekBtn24.setWeekString(getString(R.string.w4));
        this.weekBtn25.setWeekString(getString(R.string.w5));
        this.weekBtn26.setWeekString(getString(R.string.w6));
        this.weekBtn27.setWeekString(getString(R.string.w7));
        this.weekBtn11.setOnClickListener(this.onClickListener_open);
        this.weekBtn12.setOnClickListener(this.onClickListener_open);
        this.weekBtn13.setOnClickListener(this.onClickListener_open);
        this.weekBtn14.setOnClickListener(this.onClickListener_open);
        this.weekBtn15.setOnClickListener(this.onClickListener_open);
        this.weekBtn16.setOnClickListener(this.onClickListener_open);
        this.weekBtn17.setOnClickListener(this.onClickListener_open);
        this.weekBtn21.setOnClickListener(this.onClickListener_close);
        this.weekBtn22.setOnClickListener(this.onClickListener_close);
        this.weekBtn23.setOnClickListener(this.onClickListener_close);
        this.weekBtn24.setOnClickListener(this.onClickListener_close);
        this.weekBtn25.setOnClickListener(this.onClickListener_close);
        this.weekBtn26.setOnClickListener(this.onClickListener_close);
        this.weekBtn27.setOnClickListener(this.onClickListener_close);
        TimerUtils.updatePhoenTimerToLight();
        getDeviceOpenAndCloseTimer();
        this.week_select_open[7] = true;
        this.week_select_close[7] = true;
        this.lsTimeOn.setOnCheckedListener(new BaseSwitch.OnCheckedListener() { // from class: com.lenzetech.colorful.colorful_ui.timer.1
            @Override // com.liys.lswitch.BaseSwitch.OnCheckedListener
            public void onChecked(boolean z) {
                if (z == timer.this.week_select_open[7]) {
                    timer.this.week_select_open[7] = !z;
                }
                timer.this.timeOn = z;
                timer.this.setOpenSet();
                Log.e("开灯-是否启用", z + "");
            }
        });
        this.lsTimeOff.setOnCheckedListener(new BaseSwitch.OnCheckedListener() { // from class: com.lenzetech.colorful.colorful_ui.timer.2
            @Override // com.liys.lswitch.BaseSwitch.OnCheckedListener
            public void onChecked(boolean z) {
                if (z == timer.this.week_select_close[7]) {
                    timer.this.week_select_close[7] = !z;
                }
                timer.this.timeOff = z;
                timer.this.setCloseSet();
                Log.e("关灯-是否启用", z + "");
            }
        });
        updateOpenTimeByData();
        updateCloseTimeByData();
        updateWeekByData();
    }

    public byte getBoolArrayBte(boolean[] zArr) {
        int i = 0;
        for (int i2 = 0; i2 < zArr.length; i2++) {
            i |= zArr[i2] ? 1 << i2 : 0 << i2;
        }
        return (byte) i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOpenSet() {
        Log.d("设置Timer开灯信息：", this.timeOn + "," + this.open_hour + "," + this.open_min + "," + ((int) getBoolArrayBte(this.week_select_open)));
        if (this.timeOn) {
            MyApplication.getInstance().write(new byte[]{-68, 13, 6, 1, 1, 1, getBoolArrayBte(this.week_select_open), (byte) this.open_hour, (byte) this.open_min, 85});
        } else {
            MyApplication.getInstance().write(new byte[]{-68, 13, 6, 1, 1, 0, getBoolArrayBte(this.week_select_open), (byte) this.open_hour, (byte) this.open_min, 85});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCloseSet() {
        Log.d("设置Timer关灯信息：", this.timeOff + "," + this.close_hour + "," + this.close_min + "," + ((int) getBoolArrayBte(this.week_select_close)));
        if (this.timeOff) {
            MyApplication.getInstance().write(new byte[]{-68, 13, 6, 1, 0, 1, getBoolArrayBte(this.week_select_close), (byte) this.close_hour, (byte) this.close_min, 85});
        } else {
            MyApplication.getInstance().write(new byte[]{-68, 13, 6, 1, 0, 0, getBoolArrayBte(this.week_select_close), (byte) this.close_hour, (byte) this.close_min, 85});
        }
    }

    private void updateOpenTimeByData() {
        this.textView_time_open.setText(TimerUtils.getTimerString(this.open_hour, this.open_min));
        this.lsTimeOn.setChecked(this.timeOn);
    }

    private void updateCloseTimeByData() {
        this.textView_time_close.setText(TimerUtils.getTimerString(this.close_hour, this.close_min));
        this.lsTimeOff.setChecked(this.timeOff);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateWeekByData() {
        this.weekBtn11.setSelect(this.week_select_open[0]);
        this.weekBtn12.setSelect(this.week_select_open[1]);
        this.weekBtn13.setSelect(this.week_select_open[2]);
        this.weekBtn14.setSelect(this.week_select_open[3]);
        this.weekBtn15.setSelect(this.week_select_open[4]);
        this.weekBtn16.setSelect(this.week_select_open[5]);
        this.weekBtn17.setSelect(this.week_select_open[6]);
        this.weekBtn21.setSelect(this.week_select_close[0]);
        this.weekBtn22.setSelect(this.week_select_close[1]);
        this.weekBtn23.setSelect(this.week_select_close[2]);
        this.weekBtn24.setSelect(this.week_select_close[3]);
        this.weekBtn25.setSelect(this.week_select_close[4]);
        this.weekBtn26.setSelect(this.week_select_close[5]);
        this.weekBtn27.setSelect(this.week_select_close[6]);
    }

    public static boolean[] getBooleanArray(byte b) {
        boolean[] zArr = new boolean[8];
        for (int i = 0; i <= 7; i++) {
            if ((b & 1) == 1) {
                zArr[i] = true;
            } else {
                zArr[i] = false;
            }
            b = (byte) (b >> 1);
        }
        return zArr;
    }

    private void chooseTime(final int i) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = View.inflate(getActivity(), R.layout.layout_dialog_time, null);
        Button button = (Button) viewInflate.findViewById(R.id.bt_cancel);
        Button button2 = (Button) viewInflate.findViewById(R.id.bt_yes);
        final TimePicker timePicker = (TimePicker) viewInflate.findViewById(R.id.time_picker);
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(11);
        int i3 = calendar.get(12);
        timePicker.setIs24HourView(true);
        timePicker.setCurrentHour(Integer.valueOf(i2));
        timePicker.setCurrentMinute(Integer.valueOf(i3));
        builder.setView(viewInflate).create();
        final AlertDialog alertDialogShow = builder.show();
        button.setOnClickListener(new View.OnClickListener() { // from class: com.lenzetech.colorful.colorful_ui.timer.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                alertDialogShow.dismiss();
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.lenzetech.colorful.colorful_ui.timer.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (i == 1) {
                    timer.this.open_hour = timePicker.getCurrentHour().intValue();
                    timer.this.open_min = timePicker.getCurrentMinute().intValue();
                    timer.this.textView_time_open.setText(TimerUtils.getTimerString(timer.this.open_hour, timer.this.open_min));
                    timer.this.setOpenSet();
                } else {
                    timer.this.close_hour = timePicker.getCurrentHour().intValue();
                    timer.this.close_min = timePicker.getCurrentMinute().intValue();
                    timer.this.textView_time_close.setText(TimerUtils.getTimerString(timer.this.close_hour, timer.this.close_min));
                    timer.this.setCloseSet();
                }
                alertDialogShow.dismiss();
            }
        });
    }

    private void getDeviceOpenAndCloseTimer() {
        List<BleDevice> allConnectedDevice = MyApplication.getInstance().bleManager.getAllConnectedDevice();
        if (allConnectedDevice.size() > 0) {
            Log.d("获取设备的消息", "" + allConnectedDevice.get(0).getName());
            MyApplication.getInstance().notify(allConnectedDevice.get(0));
        }
        MyApplication.getInstance().write(new byte[]{-68, 12, 1, 1, 85});
    }

    /* JADX INFO: renamed from: com.lenzetech.colorful.colorful_ui.timer$7, reason: invalid class name */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$lenzetech$colorful$eventbus$EventType;

        static {
            int[] iArr = new int[EventType.values().length];
            $SwitchMap$com$lenzetech$colorful$eventbus$EventType = iArr;
            try {
                iArr[EventType.BT_NOTIFY_MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(MessageEvent messageEvent) {
        if (AnonymousClass7.$SwitchMap$com$lenzetech$colorful$eventbus$EventType[messageEvent.getEventType().ordinal()] != 1) {
            return;
        }
        byte[] bytesInfo = messageEvent.getBytesInfo();
        Log.d("获取设备的消息-用户开关灯信息", ByteUtils.byteToString(bytesInfo));
        if (Integer.parseInt(String.valueOf((int) bytesInfo[1])) != 13) {
            Log.d("获取设备的消息-用户开关灯信息", "无效返回信息");
            MyApplication.getInstance().write(new byte[]{-68, 12, 1, 1, 85});
            return;
        }
        Byte bValueOf = Byte.valueOf(bytesInfo[6]);
        if (Integer.parseInt(String.valueOf((int) bytesInfo[4])) == 1) {
            this.week_select_open = getBooleanArray(bValueOf.byteValue());
            this.open_hour = Integer.parseInt(String.valueOf((int) bytesInfo[7]));
            this.open_min = Integer.parseInt(String.valueOf((int) bytesInfo[8]));
            if (Integer.parseInt(String.valueOf((int) bytesInfo[5])) == 1) {
                this.timeOn = true;
            } else {
                this.timeOn = false;
            }
        } else if (Integer.parseInt(String.valueOf((int) bytesInfo[4])) == 0) {
            this.week_select_close = getBooleanArray(bValueOf.byteValue());
            this.close_hour = Integer.parseInt(String.valueOf((int) bytesInfo[7]));
            this.close_min = Integer.parseInt(String.valueOf((int) bytesInfo[8]));
            if (Integer.parseInt(String.valueOf((int) bytesInfo[5])) == 1) {
                this.timeOff = true;
            } else {
                this.timeOff = false;
            }
        }
        updateOpenTimeByData();
        updateCloseTimeByData();
        updateWeekByData();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.time_text_close /* 2131296718 */:
                chooseTime(2);
                break;
            case R.id.time_text_open /* 2131296719 */:
                chooseTime(1);
                break;
        }
    }
}
