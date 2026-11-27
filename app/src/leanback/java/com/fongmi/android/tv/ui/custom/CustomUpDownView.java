package com.fongmi.android.tv.ui.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.fongmi.android.tv.utils.KeyUtil;
import com.google.android.material.textview.MaterialTextView;

public class CustomUpDownView extends MaterialTextView {

    private UpListener upListener;
    private DownListener downListener;
    private boolean adjustHorizontally;

    public CustomUpDownView(@NonNull Context context) {
        super(context);
    }

    public CustomUpDownView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public void setUpListener(UpListener upListener) {
        this.upListener = upListener;
    }

    public void setDownListener(DownListener downListener) {
        this.downListener = downListener;
    }

    public void setAdjustHorizontally(boolean adjustHorizontally) {
        this.adjustHorizontally = adjustHorizontally;
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (KeyUtil.isActionDown(event)) {
            if (upListener != null && (adjustHorizontally ? KeyUtil.isRightKey(event) : KeyUtil.isUpKey(event))) {
                upListener.onUp();
                return true;
            }
            if (downListener != null && (adjustHorizontally ? KeyUtil.isLeftKey(event) : KeyUtil.isDownKey(event))) {
                downListener.onDown();
                return true;
            }
        }
        return super.dispatchKeyEvent(event);
    }

    public interface UpListener {

        void onUp();
    }

    public interface DownListener {

        void onDown();
    }
}
