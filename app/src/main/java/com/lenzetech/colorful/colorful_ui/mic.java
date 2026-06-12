package com.lenzetech.colorful.colorful_ui;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import androidx.fragment.app.Fragment;
import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.lenzetech.colorful.application.MyApplication;
import com.lenzetech.colorful.utils.VoiceDBModule;
import com.lenzetech.ledcolorful.R;
import nl.invissvenska.pulsatingripple.PulsatingLayout;

/* JADX INFO: loaded from: classes.dex */
public class mic extends Fragment implements View.OnClickListener {
    private static final int REQUEST_READ_STORAGE = 1;
    private static final int REQUEST_RECORD_AUDIO = 3;
    private static final int REQUEST_WRITE_STORAGE = 2;
    private ImageView imgMic;
    private View mContentView;
    private SeekBar micSeekBar;
    private RadioGroup rgMicMode;
    private PulsatingLayout rippleView;
    private SegmentedButtonGroup sbgChangeMic;
    private boolean isOn = true;
    private boolean havePermission = true;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mContentView = layoutInflater.inflate(R.layout.fragment_mic_colorful, viewGroup, false);
        requestMicPermission();
        initView();
        clickEvent();
        return this.mContentView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    private void requestMicPermission() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (getContext().checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 1);
                Log.d("权限请求", "---读权限不够---");
            }
            if (getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 2);
                Log.d("权限请求", "---写权限不够---");
            }
            if (getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 3);
                Log.d("权限请求", "---录音权限不够---");
                this.havePermission = false;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                return;
            }
            Log.d("权限请求", "---读权限够了---");
            requestMicPermission();
            return;
        }
        if (i == 2) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                return;
            }
            Log.d("权限请求", "---写权限够了---");
            requestMicPermission();
            return;
        }
        if (i == 3 && iArr.length > 0 && iArr[0] == 0) {
            Log.d("权限请求", "---录音权限够了---");
            this.havePermission = true;
            requestMicPermission();
        }
    }

    private void initView() {
        this.imgMic = (ImageView) this.mContentView.findViewById(R.id.mic_on_off);
        this.rgMicMode = (RadioGroup) this.mContentView.findViewById(R.id.rg_mic_mode);
        this.micSeekBar = (SeekBar) this.mContentView.findViewById(R.id.mic_seekbar);
        this.sbgChangeMic = (SegmentedButtonGroup) this.mContentView.findViewById(R.id.sbg_chang_mic);
        this.rippleView = (PulsatingLayout) this.mContentView.findViewById(R.id.ripple_view);
        this.imgMic.setOnClickListener(this);
        int progress = this.micSeekBar.getProgress();
        MyApplication.getInstance();
        if (progress != MyApplication.micSeekbarValue) {
            SeekBar seekBar = this.micSeekBar;
            MyApplication.getInstance();
            seekBar.setProgress(MyApplication.micSeekbarValue);
        }
        MyApplication.getInstance().write(new byte[]{-68, 15, 1, 1, 85});
    }

    private void clickEvent() {
        this.sbgChangeMic.setOnPositionChangedListener(new SegmentedButtonGroup.OnPositionChangedListener() { // from class: com.lenzetech.colorful.colorful_ui.mic.1
            @Override // com.addisonelliott.segmentedbutton.SegmentedButtonGroup.OnPositionChangedListener
            public void onPositionChanged(int i) {
                if (i != 0) {
                    if (i != 1) {
                        return;
                    }
                    mic.this.startMic();
                    mic.this.rgMicMode.setVisibility(4);
                    MyApplication.getInstance().write(new byte[]{-68, 15, 1, 0, 85});
                    return;
                }
                mic.this.stopMic();
                if (mic.this.rgMicMode.getCheckedRadioButtonId() != R.id.rb_classic) {
                    mic.this.rgMicMode.check(R.id.rb_classic);
                } else {
                    MyApplication.getInstance().write(new byte[]{-68, 15, 1, 1, 85});
                }
                mic.this.rgMicMode.setVisibility(0);
            }
        });
        this.rgMicMode.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.lenzetech.colorful.colorful_ui.mic.2
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                switch (i) {
                    case R.id.rb_classic /* 2131296604 */:
                        MyApplication.getInstance().write(new byte[]{-68, 17, 1, 1, 85});
                        break;
                    case R.id.rb_disco /* 2131296605 */:
                        MyApplication.getInstance().write(new byte[]{-68, 17, 1, 4, 85});
                        break;
                    case R.id.rb_dynamic /* 2131296606 */:
                        MyApplication.getInstance().write(new byte[]{-68, 17, 1, 3, 85});
                        break;
                    case R.id.rb_soft /* 2131296607 */:
                        MyApplication.getInstance().write(new byte[]{-68, 17, 1, 2, 85});
                        break;
                }
            }
        });
        this.micSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.lenzetech.colorful.colorful_ui.mic.3
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                MyApplication.getInstance();
                MyApplication.micSeekbarValue = seekBar.getProgress();
                MyApplication.getInstance().write(new byte[]{-68, 18, 1, (byte) seekBar.getProgress(), 85});
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.mic_on_off) {
            return;
        }
        if (this.isOn) {
            this.isOn = false;
            if (this.sbgChangeMic.getPosition() == 1) {
                stopMic();
                return;
            }
            return;
        }
        this.isOn = true;
        if (this.sbgChangeMic.getPosition() == 1) {
            startMic();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startMic() {
        Log.e("按钮", "onoff_on_btn");
        this.rippleView.startAnimation();
        if (this.havePermission) {
            VoiceDBModule.getInstance().openVoiceDB();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopMic() {
        Log.e("按钮", "onoff_off_btn");
        this.rippleView.stopAnimation();
        if (this.havePermission) {
            VoiceDBModule.getInstance().closeVoiceDB();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        stopMic();
    }
}
