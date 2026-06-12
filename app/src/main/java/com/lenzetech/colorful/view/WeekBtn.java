package com.lenzetech.colorful.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lenzetech.ledcolorful.R;

/* JADX INFO: loaded from: classes.dex */
public class WeekBtn extends RelativeLayout {
    private final Paint maskPaint;
    private float rect_adius;
    RelativeLayout relativeLayout;
    private final RectF roundRect;
    TextView textView;
    private final Paint zonePaint;

    public WeekBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.roundRect = new RectF();
        this.rect_adius = 40.0f;
        this.maskPaint = new Paint();
        this.zonePaint = new Paint();
        LayoutInflater.from(context).inflate(R.layout.button_week, this);
        init();
        this.relativeLayout = (RelativeLayout) findViewById(R.id.container);
        this.textView = (TextView) findViewById(R.id.text_tip);
        setSelect(false);
    }

    public WeekBtn(Context context) {
        super(context);
        this.roundRect = new RectF();
        this.rect_adius = 40.0f;
        this.maskPaint = new Paint();
        this.zonePaint = new Paint();
    }

    public WeekBtn(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.roundRect = new RectF();
        this.rect_adius = 40.0f;
        this.maskPaint = new Paint();
        this.zonePaint = new Paint();
    }

    private void init() {
        this.maskPaint.setAntiAlias(true);
        this.maskPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.zonePaint.setAntiAlias(true);
        this.zonePaint.setColor(-1);
        this.rect_adius *= getResources().getDisplayMetrics().density;
    }

    public void setCorner(float f) {
        this.rect_adius = f;
        invalidate();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.roundRect.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.roundRect, this.zonePaint, 31);
        RectF rectF = this.roundRect;
        float f = this.rect_adius;
        canvas.drawRoundRect(rectF, f, f, this.zonePaint);
        canvas.saveLayer(this.roundRect, this.maskPaint, 31);
        super.draw(canvas);
        canvas.restore();
    }

    public void setSelect(boolean z) {
        if (z) {
            this.relativeLayout.setBackgroundColor(getResources().getColor(R.color.white));
            this.textView.setTextColor(getResources().getColor(R.color.back));
        } else {
            this.relativeLayout.setBackgroundColor(getResources().getColor(R.color.background));
            this.textView.setTextColor(-1);
        }
    }

    public void setWeekString(String str) {
        this.textView.setText(str);
    }

    public void setBackGroundColor(int[] iArr) {
        this.relativeLayout.setBackgroundColor(Color.rgb(iArr[0], iArr[1], iArr[2]));
        Log.d("颜色ss" + iArr[0] + ":" + iArr[1], iArr[2] + "2");
    }
}
