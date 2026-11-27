package com.fongmi.android.tv.ui.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

import com.fongmi.android.tv.R;

public class VodControlLayout extends RelativeLayout {

    private static final float SAFE_AREA_FRACTION = 0.05f;

    private View controls;
    private View more;

    public VodControlLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        controls = findViewById(R.id.vod_controls);
        more = findViewById(R.id.more);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int focusClearance = Math.round(2 * getResources().getDisplayMetrics().density);
        int horizontalInset = (int) Math.ceil(MeasureSpec.getSize(widthMeasureSpec) * SAFE_AREA_FRACTION) + focusClearance;
        int verticalInset = (int) Math.ceil(MeasureSpec.getSize(heightMeasureSpec) * SAFE_AREA_FRACTION) + focusClearance;

        if (controls.getPaddingStart() != horizontalInset || controls.getPaddingBottom() != verticalInset) {
            controls.setPaddingRelative(horizontalInset, controls.getPaddingTop(), horizontalInset, verticalInset);
        }

        LayoutParams menu = (LayoutParams) more.getLayoutParams();
        menu.leftMargin = horizontalInset;
        menu.rightMargin = horizontalInset;
        menu.topMargin = verticalInset;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}
