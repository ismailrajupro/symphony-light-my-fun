package com.lenzetech.colorful.colorful_ui;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.SeekBar;
import androidx.fragment.app.Fragment;
import com.addisonelliott.segmentedbutton.SegmentedButtonGroup;
import com.lenzetech.colorful.application.MyApplication;
import com.lenzetech.colorful.entity.ColorPickerMode;
import com.lenzetech.colorful.utils.RgbToHsv;
import com.lenzetech.colorful.utils.ShareData;
import com.lenzetech.colorful.view.ColorBtn;
import com.lenzetech.colorful.view.ColorView01;
import com.lenzetech.colorful.view.ColorView02;
import com.lenzetech.colorful.view.ColorView03;
import com.lenzetech.colorful.view.ColorView04;
import com.lenzetech.ledcolorful.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class color extends Fragment implements View.OnTouchListener {
    private CheckBox cbLight;
    ColorBtn colorBtn11;
    ColorBtn colorBtn12;
    ColorBtn colorBtn13;
    ColorBtn colorBtn14;
    ColorBtn colorBtn15;
    ColorBtn colorBtn21;
    ColorBtn colorBtn22;
    ColorBtn colorBtn23;
    ColorBtn colorBtn24;
    ColorBtn colorBtn25;
    private ColorView01 colorView01;
    private ColorView02 colorView02;
    private ColorView03 colorView03;
    private ColorView04 colorView04;
    private SeekBar liangdu_seekbar;
    private SegmentedButtonGroup sbgChangeColor;
    List<ColorBtn> colorBtnList = new ArrayList();
    int[] colorArray = {1, 2, 3};
    private int currentSelectBtnIndex = 1;
    boolean isTouching = false;
    ColorPickerMode colorPickerMode = ColorPickerMode.COLOR_FULL;

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_color_colorful, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (ShareData.isFirstLoad(getContext())) {
            setDefaultColor();
        }
        initView(view);
    }

    void setDefaultColor() {
        ShareData.setColorByIndex(getContext(), 1, 0, 255, 0);
        ShareData.setColorByIndex(getContext(), 2, 255, 0, 0);
        ShareData.setColorByIndex(getContext(), 3, 0, 255, 255);
        ShareData.setColorByIndex(getContext(), 4, 255, 0, 255);
        ShareData.setColorByIndex(getContext(), 5, 255, 255, 0);
        ShareData.setColorByIndex(getContext(), 6, 255, 255, 255);
    }

    private void initView(View view) {
        this.cbLight = (CheckBox) view.findViewById(R.id.cb_light);
        this.colorView01 = (ColorView01) view.findViewById(R.id.colorview_01);
        this.colorView02 = (ColorView02) view.findViewById(R.id.colorview_02);
        this.colorView03 = (ColorView03) view.findViewById(R.id.colorview_03);
        this.colorView04 = (ColorView04) view.findViewById(R.id.colorview_04);
        this.sbgChangeColor = (SegmentedButtonGroup) view.findViewById(R.id.sbg_chang_color);
        this.colorView01.setOnTouchListener(this);
        this.colorView02.setOnTouchListener(this);
        this.colorView03.setOnTouchListener(this);
        this.colorView04.setOnTouchListener(this);
        setColorPickerMode();
        SeekBar seekBar = (SeekBar) view.findViewById(R.id.light_seekbar);
        this.liangdu_seekbar = seekBar;
        seekBar.setProgress(MyApplication.getInstance().mingDu);
        this.colorView02.setOnUpActionListener(new ColorView02.OnUpActionListener() { // from class: com.lenzetech.colorful.colorful_ui.color.1
            @Override // com.lenzetech.colorful.view.ColorView02.OnUpActionListener
            public void OnUp(int i) {
                MyApplication.getInstance().write(new byte[]{-68, 19, 2, (byte) (i / 256), (byte) (i % 256), 85});
                Log.d("View-ACTION_THETA", "value=" + i);
            }
        });
        this.cbLight.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.lenzetech.colorful.colorful_ui.color.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    MyApplication.getInstance().write(new byte[]{-68, 1, 1, 0, 85});
                } else {
                    MyApplication.getInstance().write(new byte[]{-68, 1, 1, 1, 85});
                }
            }
        });
        this.liangdu_seekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.lenzetech.colorful.colorful_ui.color.3
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
                int progress = seekBar2.getProgress();
                if (progress < 3) {
                    progress = 3;
                }
                MyApplication.getInstance().write(new byte[]{-68, 5, 6, (byte) (progress / 256), (byte) (progress % 256), 0, 0, 0, 0, 85});
                MyApplication.getInstance().mingDu = progress;
            }
        });
        this.colorBtn11 = (ColorBtn) view.findViewById(R.id.button_11);
        this.colorBtn12 = (ColorBtn) view.findViewById(R.id.button_12);
        this.colorBtn13 = (ColorBtn) view.findViewById(R.id.button_13);
        this.colorBtn14 = (ColorBtn) view.findViewById(R.id.button_14);
        this.colorBtn15 = (ColorBtn) view.findViewById(R.id.button_15);
        this.colorBtn21 = (ColorBtn) view.findViewById(R.id.button_21);
        this.colorBtn22 = (ColorBtn) view.findViewById(R.id.button_22);
        this.colorBtn23 = (ColorBtn) view.findViewById(R.id.button_23);
        this.colorBtn24 = (ColorBtn) view.findViewById(R.id.button_24);
        this.colorBtn25 = (ColorBtn) view.findViewById(R.id.button_25);
        this.colorBtnList.add(this.colorBtn11);
        this.colorBtnList.add(this.colorBtn12);
        this.colorBtnList.add(this.colorBtn13);
        this.colorBtnList.add(this.colorBtn14);
        this.colorBtnList.add(this.colorBtn15);
        this.colorBtnList.add(this.colorBtn21);
        this.colorBtnList.add(this.colorBtn22);
        this.colorBtnList.add(this.colorBtn23);
        this.colorBtnList.add(this.colorBtn24);
        this.colorBtnList.add(this.colorBtn25);
        this.colorBtn11.setShowHook(true);
        this.colorBtn15.setBtnType(2);
        Log.e("ShareData颜色", ShareData.getColorByIndex(getContext(), 1).toString());
        int[] colorByIndex = ShareData.getColorByIndex(getContext(), 1);
        if (colorByIndex[0] == 0 && colorByIndex[1] == 0 && colorByIndex[2] == 0) {
            ShareData.setColorByIndex(getContext(), 1, 225, 0, 0);
            ShareData.setColorByIndex(getContext(), 2, 225, 225, 0);
            ShareData.setColorByIndex(getContext(), 3, 0, 225, 0);
            ShareData.setColorByIndex(getContext(), 4, 0, 225, 225);
            ShareData.setColorByIndex(getContext(), 5, 0, 0, 225);
            ShareData.setColorByIndex(getContext(), 6, 225, 0, 225);
            ShareData.setColorByIndex(getContext(), 7, 225, 225, 225);
        } else {
            this.colorBtn11.setBackGroundColor(colorByIndex);
            this.colorBtn12.setBackGroundColor(ShareData.getColorByIndex(getContext(), 2));
            this.colorBtn13.setBackGroundColor(ShareData.getColorByIndex(getContext(), 3));
            this.colorBtn14.setBackGroundColor(ShareData.getColorByIndex(getContext(), 4));
            this.colorBtn15.setBackGroundColor(ShareData.getColorByIndex(getContext(), 5));
        }
        for (int i = 0; i < this.colorBtnList.size(); i++) {
            this.colorBtnList.get(i).setOnClickListener(new View.OnClickListener() { // from class: com.lenzetech.colorful.colorful_ui.color.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    for (int i2 = 0; i2 < color.this.colorBtnList.size(); i2++) {
                        color.this.colorBtnList.get(i2).setShowHook(false);
                    }
                    switch (view2.getId()) {
                        case R.id.button_11 /* 2131296353 */:
                            color.this.currentSelectBtnIndex = 1;
                            color.this.colorBtn11.setShowHook(true);
                            color.this.setConcentValueType(ShareData.getColorTypeByIndex(color.this.getContext(), 1));
                            color.this.sendColorByid1to6(1);
                            break;
                        case R.id.button_12 /* 2131296354 */:
                            color.this.currentSelectBtnIndex = 2;
                            color.this.colorBtn12.setShowHook(true);
                            color.this.setConcentValueType(ShareData.getColorTypeByIndex(color.this.getContext(), 2));
                            color.this.sendColorByid1to6(2);
                            break;
                        case R.id.button_13 /* 2131296355 */:
                            color.this.currentSelectBtnIndex = 3;
                            color.this.colorBtn13.setShowHook(true);
                            color.this.setConcentValueType(ShareData.getColorTypeByIndex(color.this.getContext(), 3));
                            color.this.sendColorByid1to6(3);
                            break;
                        case R.id.button_14 /* 2131296356 */:
                            color.this.currentSelectBtnIndex = 4;
                            color.this.colorBtn14.setShowHook(true);
                            color.this.setConcentValueType(ShareData.getColorTypeByIndex(color.this.getContext(), 4));
                            color.this.sendColorByid1to6(4);
                            break;
                        case R.id.button_15 /* 2131296357 */:
                            color.this.currentSelectBtnIndex = 5;
                            color.this.changColorRGB(0, 0, 255);
                            color.this.colorBtn15.setShowHook(true);
                            color.this.sbgChangeColor.setPosition(2, true);
                            color.this.sendColorByid1to6(5);
                            break;
                        case R.id.button_21 /* 2131296360 */:
                            color.this.changColorRGB(255, 0, 0);
                            color.this.colorBtn21.setShowHook(true);
                            break;
                        case R.id.button_22 /* 2131296361 */:
                            color.this.changColorRGB(255, 255, 0);
                            color.this.colorBtn22.setShowHook(true);
                            break;
                        case R.id.button_23 /* 2131296362 */:
                            color.this.changColorRGB(0, 255, 0);
                            color.this.colorBtn23.setShowHook(true);
                            break;
                        case R.id.button_24 /* 2131296363 */:
                            color.this.changColorRGB(0, 255, 255);
                            color.this.colorBtn24.setShowHook(true);
                            break;
                        case R.id.button_25 /* 2131296364 */:
                            color.this.changColorRGB(255, 254, 255);
                            color.this.colorBtn25.setShowHook(true);
                            break;
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    /* JADX INFO: renamed from: com.lenzetech.colorful.colorful_ui.color$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$lenzetech$colorful$entity$ColorPickerMode;

        static {
            int[] iArr = new int[ColorPickerMode.values().length];
            $SwitchMap$com$lenzetech$colorful$entity$ColorPickerMode = iArr;
            try {
                iArr[ColorPickerMode.COLOR_FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lenzetech$colorful$entity$ColorPickerMode[ColorPickerMode.COLOR_WHEEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lenzetech$colorful$entity$ColorPickerMode[ColorPickerMode.COLOR_WARM_COLD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lenzetech$colorful$entity$ColorPickerMode[ColorPickerMode.COLOR_BLACK_WHITE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void writeColorByMode() {
        int i = AnonymousClass6.$SwitchMap$com$lenzetech$colorful$entity$ColorPickerMode[this.colorPickerMode.ordinal()];
        if (i == 1) {
            changClor_01();
            Log.e("模式判定", "COLOR_FULL");
            return;
        }
        if (i == 2) {
            Log.e("模式判定", "COLOR_WHEEL");
            changClor_01();
        } else if (i == 3) {
            Log.e("模式判定", "COLOR_WARM_COLD");
        } else {
            if (i != 4) {
                return;
            }
            Log.e("模式判定", "COLOR_BLACK_WHITE");
            changClor_03();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendColorByid1to6(int i) {
        int[] colorByIndex = ShareData.getColorByIndex(getContext(), i);
        float[] fArrRgbToHsv = RgbToHsv.rgbToHsv(colorByIndex[0], colorByIndex[1], colorByIndex[2]);
        int i2 = (int) fArrRgbToHsv[0];
        int i3 = (int) (fArrRgbToHsv[1] * 1000.0f);
        MyApplication.getInstance().write(new byte[]{-68, 4, 6, (byte) (i2 / 255), (byte) (i2 % 255), (byte) (i3 / 255), (byte) (i3 % 255), 0, 0, 85});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changColorRGB(int i, int i2, int i3) {
        float[] fArrRgbToHsv = RgbToHsv.rgbToHsv(i, i2, i3);
        int i4 = (int) fArrRgbToHsv[0];
        int i5 = (int) (fArrRgbToHsv[1] * 1000.0f);
        MyApplication.getInstance().write(new byte[]{-68, 4, 6, (byte) (i4 / 255), (byte) (i4 % 255), (byte) (i5 / 255), (byte) (i5 % 255), 0, 0, 85});
    }

    private void changClor_01() {
        int[] iArr = this.colorArray;
        float[] fArrRgbToHsv = RgbToHsv.rgbToHsv(iArr[0], iArr[1], iArr[2]);
        int i = (int) fArrRgbToHsv[0];
        int i2 = (int) (fArrRgbToHsv[1] * 1000.0f);
        MyApplication.getInstance().write(new byte[]{-68, 4, 6, (byte) (i / 255), (byte) (i % 255), (byte) (i2 / 255), (byte) (i2 % 255), 0, 0, 85});
    }

    private void changClor_02() {
        int i = (this.colorArray[2] * 100) / 255;
        float[] fArrRgbToHsv = RgbToHsv.rgbToHsv(100 - i, i, 255);
        int i2 = (int) fArrRgbToHsv[0];
        int i3 = (int) (fArrRgbToHsv[1] * 1000.0f);
        MyApplication.getInstance().write(new byte[]{-68, 18, 6, (byte) (i2 / 255), (byte) (i2 % 255), (byte) (i3 / 255), (byte) (i3 % 255), -1, -1, 85});
    }

    private void changClor_03() {
        int i = (this.colorArray[2] * 100) / 255;
        Log.e("黑白", "R" + i);
        float[] fArrRgbToHsv = RgbToHsv.rgbToHsv(i, i, i);
        int i2 = (int) fArrRgbToHsv[0];
        int i3 = ((int) fArrRgbToHsv[1]) * 1000;
        MyApplication.getInstance().write(new byte[]{-68, 4, 6, (byte) (i2 / 255), (byte) (i2 % 255), (byte) (i3 / 255), (byte) (i3 % 255), 0, 0, 85});
    }

    private void setBackColorByid() {
        ColorBtn colorBtn;
        int i = this.currentSelectBtnIndex;
        if (i == 1) {
            colorBtn = this.colorBtn11;
        } else if (i == 2) {
            colorBtn = this.colorBtn12;
        } else if (i == 3) {
            colorBtn = this.colorBtn13;
        } else if (i == 4) {
            colorBtn = this.colorBtn14;
        } else if (i == 5) {
            colorBtn = this.colorBtn15;
        } else {
            colorBtn = this.colorBtn11;
        }
        int[] iArr = this.colorArray;
        colorBtn.setBackGroundColor(iArr[0], iArr[1], iArr[2]);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        switch (view.getId()) {
            case R.id.colorview_01 /* 2131296391 */:
                this.colorArray = this.colorView01.getRGBArray();
                break;
            case R.id.colorview_02 /* 2131296392 */:
                this.colorArray = this.colorView02.getRGBArray();
                break;
            case R.id.colorview_03 /* 2131296393 */:
                this.colorArray = this.colorView03.getRGBArray();
                break;
            case R.id.colorview_04 /* 2131296394 */:
                this.colorArray = this.colorView04.getRGBArray();
                break;
        }
        if (motionEvent.getAction() == 1) {
            this.isTouching = false;
            writeColorByMode();
        } else if (motionEvent.getAction() == 2) {
            writeColorByMode();
        } else if (motionEvent.getAction() == 0) {
            this.isTouching = true;
            writeColorByMode();
        }
        Log.e("颜色变化", this.currentSelectBtnIndex + ",R" + this.colorArray[0] + ",G" + this.colorArray[1] + ",B" + this.colorArray[2]);
        switch (view.getId()) {
            case R.id.colorview_01 /* 2131296391 */:
                ShareData.setColorTypeByIndex(getContext(), this.currentSelectBtnIndex, 0);
                if (this.currentSelectBtnIndex == 5) {
                    for (int i = 0; i < this.colorBtnList.size(); i++) {
                        this.colorBtnList.get(i).setShowHook(false);
                    }
                    this.currentSelectBtnIndex = 1;
                    this.colorBtnList.get(0).setShowHook(true);
                }
                break;
            case R.id.colorview_02 /* 2131296392 */:
                this.currentSelectBtnIndex = 5;
                for (int i2 = 0; i2 < this.colorBtnList.size(); i2++) {
                    this.colorBtnList.get(i2).setShowHook(false);
                }
                this.colorBtnList.get(4).setShowHook(true);
                break;
            case R.id.colorview_04 /* 2131296394 */:
                ShareData.setColorTypeByIndex(getContext(), this.currentSelectBtnIndex, 1);
                if (this.currentSelectBtnIndex == 5) {
                    for (int i3 = 0; i3 < this.colorBtnList.size(); i3++) {
                        this.colorBtnList.get(i3).setShowHook(false);
                    }
                    this.currentSelectBtnIndex = 1;
                    this.colorBtnList.get(0).setShowHook(true);
                }
                break;
        }
        Context context = getContext();
        int i4 = this.currentSelectBtnIndex;
        int[] iArr = this.colorArray;
        ShareData.setColorByIndex(context, i4, iArr[0], iArr[1], iArr[2]);
        setBackColorByid();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConcentValueType(int i) {
        if (i == 0) {
            this.sbgChangeColor.setPosition(0, true);
        } else if (i == 1) {
            this.sbgChangeColor.setPosition(1, true);
        }
    }

    private void setColorPickerMode() {
        this.sbgChangeColor.setOnPositionChangedListener(new SegmentedButtonGroup.OnPositionChangedListener() { // from class: com.lenzetech.colorful.colorful_ui.color.5
            @Override // com.addisonelliott.segmentedbutton.SegmentedButtonGroup.OnPositionChangedListener
            public void onPositionChanged(int i) {
                if (i == 0) {
                    color.this.colorPickerMode = ColorPickerMode.COLOR_FULL;
                    ColorView01 colorView01 = color.this.colorView01;
                    ColorView01 unused = color.this.colorView01;
                    colorView01.setVisibility(0);
                    ColorView02 colorView02 = color.this.colorView02;
                    ColorView02 unused2 = color.this.colorView02;
                    colorView02.setVisibility(4);
                    ColorView03 colorView03 = color.this.colorView03;
                    ColorView03 unused3 = color.this.colorView03;
                    colorView03.setVisibility(4);
                    ColorView04 colorView04 = color.this.colorView04;
                    ColorView04 unused4 = color.this.colorView04;
                    colorView04.setVisibility(4);
                    return;
                }
                if (i == 1) {
                    color.this.colorPickerMode = ColorPickerMode.COLOR_WHEEL;
                    ColorView01 colorView012 = color.this.colorView01;
                    ColorView01 unused5 = color.this.colorView01;
                    colorView012.setVisibility(4);
                    ColorView02 colorView022 = color.this.colorView02;
                    ColorView02 unused6 = color.this.colorView02;
                    colorView022.setVisibility(4);
                    ColorView03 colorView032 = color.this.colorView03;
                    ColorView03 unused7 = color.this.colorView03;
                    colorView032.setVisibility(4);
                    ColorView04 colorView042 = color.this.colorView04;
                    ColorView04 unused8 = color.this.colorView04;
                    colorView042.setVisibility(0);
                    return;
                }
                if (i != 2) {
                    return;
                }
                color.this.colorPickerMode = ColorPickerMode.COLOR_WARM_COLD;
                ColorView01 colorView013 = color.this.colorView01;
                ColorView01 unused9 = color.this.colorView01;
                colorView013.setVisibility(4);
                ColorView02 colorView023 = color.this.colorView02;
                ColorView02 unused10 = color.this.colorView02;
                colorView023.setVisibility(0);
                ColorView03 colorView033 = color.this.colorView03;
                ColorView03 unused11 = color.this.colorView03;
                colorView033.setVisibility(4);
                ColorView04 colorView043 = color.this.colorView04;
                ColorView04 unused12 = color.this.colorView04;
                colorView043.setVisibility(4);
            }
        });
    }
}
