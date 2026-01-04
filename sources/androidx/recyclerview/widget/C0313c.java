package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.recyclerview.widget.c  reason: case insensitive filesystem */
public interface C0313c {
    void addView(View view, int i2);

    void attachViewToParent(View view, int i2, ViewGroup.LayoutParams layoutParams);

    void detachViewFromParent(int i2);

    void onEnteredHiddenState(View view);

    void onLeftHiddenState(View view);

    void removeAllViews();

    void removeViewAt(int i2);
}
