package com.lenzetech.colorful.utils;

import android.graphics.Color;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.lenzetech.colorful.application.MyApplication;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class VoiceDBModule {
    private static final int START_RECORD = 0;
    private static VoiceDBModule voiceDBModule;
    private File mFileRec;
    private MediaRecorder mMediaRecorder;
    private Thread mThread;
    private float volume;
    private MyHandle mHandle = null;
    public boolean isRecording = false;
    private boolean isListener = false;
    private boolean isThreading = true;
    private float lastVolume = 0.0f;
    private boolean isLight = true;

    public static VoiceDBModule getInstance() {
        if (voiceDBModule == null) {
            voiceDBModule = new VoiceDBModule();
        }
        return voiceDBModule;
    }

    public void openVoiceDB() {
        Log.e("开始录音", "开始录音1");
        if (this.mHandle == null) {
            this.mHandle = new MyHandle();
        }
        if (this.isRecording) {
            return;
        }
        Log.e("开始录音", "开始录音2");
        this.isListener = true;
        this.isRecording = true;
        this.isThreading = true;
        Message message = new Message();
        message.what = 0;
        this.mHandle.sendMessage(message);
    }

    public void closeVoiceDB() {
        Log.e("结束录音", "结束录音");
        if (this.isRecording) {
            this.isListener = false;
            this.isThreading = false;
            this.isRecording = false;
            this.mMediaRecorder.reset();
            this.mFileRec.delete();
            Calculator.dbstart = 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void beginstart() {
        this.isListener = true;
        this.mFileRec = FileUtil.createFile("test.amr");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRecord(File file) {
        try {
            MediaRecorder mediaRecorder = new MediaRecorder();
            this.mMediaRecorder = mediaRecorder;
            mediaRecorder.setAudioSource(1);
            this.mMediaRecorder.setOutputFormat(1);
            this.mMediaRecorder.setAudioEncoder(1);
            this.mMediaRecorder.setOutputFile(file.getAbsolutePath());
            this.mMediaRecorder.prepare();
            this.mMediaRecorder.start();
            this.isRecording = true;
        } catch (IOException e) {
            e.printStackTrace();
        }
        Thread thread = new Thread(new Runnable() { // from class: com.lenzetech.colorful.utils.VoiceDBModule.1
            @Override // java.lang.Runnable
            public void run() {
                while (VoiceDBModule.this.isThreading) {
                    try {
                        if (VoiceDBModule.this.isListener) {
                            VoiceDBModule.this.volume = VoiceDBModule.this.mMediaRecorder.getMaxAmplitude();
                            if (VoiceDBModule.this.volume > 0.0f && VoiceDBModule.this.volume < 1000000.0f) {
                                Calculator.setDbCount(((float) Math.log10(VoiceDBModule.this.volume)) * 20.0f);
                                Log.e("分贝信息", Calculator.dbstart + "");
                                float f = Calculator.dblast;
                                MyApplication.getInstance();
                                if (f <= 120 - MyApplication.micSeekbarValue || Math.abs(VoiceDBModule.this.volume - Calculator.dblast) <= 10.0f) {
                                    if (VoiceDBModule.this.isLight) {
                                        VoiceDBModule.this.isLight = false;
                                    }
                                } else {
                                    VoiceDBModule.this.lastVolume = Calculator.dblast;
                                    VoiceDBModule voiceDBModule2 = VoiceDBModule.this;
                                    voiceDBModule2.converArgbToRgb(ColorUtils.argb((voiceDBModule2.volume - 30.0f) * 0.02f, Color.red(ColorUtils.COLOR_LIST_140[((int) VoiceDBModule.this.volume) % 140]), Color.green(ColorUtils.COLOR_LIST_140[((int) VoiceDBModule.this.volume) % 140]), Color.blue(ColorUtils.COLOR_LIST_140[((int) VoiceDBModule.this.volume) % 140])));
                                    VoiceDBModule.this.isLight = true;
                                }
                            }
                        }
                        Log.v("activity", "db = " + Calculator.dbstart);
                        Thread.sleep(200L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                        VoiceDBModule.this.isListener = false;
                    }
                }
            }
        });
        this.mThread = thread;
        thread.start();
    }

    public void converArgbToRgb(int i) {
        byte[] bArr = {(byte) ((16711680 & i) >> 16), (byte) ((65280 & i) >> 8), (byte) (i & 255)};
        Log.e("R", ((int) bArr[0]) + "");
        Log.e("G", ((int) bArr[1]) + "");
        Log.e("B", ((int) bArr[2]) + "");
        if (bArr[0] == 0 || bArr[1] == 0 || bArr[1] == 0) {
            return;
        }
        changColorRGB(bArr[0], bArr[1], bArr[2]);
    }

    private void changColorRGB(int i, int i2, int i3) {
        float[] fArrRgbToHsv = RgbToHsv.rgbToHsv(i, i2, i3);
        int i4 = (int) fArrRgbToHsv[0];
        int i5 = (int) (fArrRgbToHsv[1] * 1000.0f);
        MyApplication.getInstance().write(new byte[]{-68, 9, 6, (byte) (i4 / 255), (byte) (i4 % 255), (byte) (i5 / 255), (byte) (i5 % 255), 0, 0, 85});
    }

    class MyHandle extends Handler {
        MyHandle() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 0) {
                VoiceDBModule.this.beginstart();
                if (VoiceDBModule.this.mFileRec != null) {
                    Log.e("创建文件失败3", "文件失败2");
                    VoiceDBModule voiceDBModule = VoiceDBModule.this;
                    voiceDBModule.startRecord(voiceDBModule.mFileRec);
                } else {
                    Log.e("创建文件失败", "文件失败");
                }
            }
            super.handleMessage(message);
        }
    }
}
