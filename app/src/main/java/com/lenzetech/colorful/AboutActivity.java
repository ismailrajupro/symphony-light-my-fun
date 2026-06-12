package com.lenzetech.colorful;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class AboutActivity extends Activity {
    private ImageView ivBack;
    private TextView tvVersion;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.lenzetech.ledcolorful.R.layout.activity_about);
        this.tvVersion = (TextView) findViewById(com.lenzetech.ledcolorful.R.id.tv_version);
        this.ivBack = (ImageView) findViewById(com.lenzetech.ledcolorful.R.id.iv_back);
        this.tvVersion.setText("V" + getVerName(this));
        this.ivBack.setOnClickListener(new View.OnClickListener() { // from class: com.lenzetech.colorful.AboutActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AboutActivity.this.finish();
            }
        });
    }

    public static String getVerName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }
}
