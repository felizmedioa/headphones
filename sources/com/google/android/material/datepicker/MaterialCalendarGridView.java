package com.google.android.material.datepicker;

import S.C0123b;
import S.C0167x0;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.syrstore.buds3prosamsung.R;
import java.util.Calendar;

final class MaterialCalendarGridView extends GridView {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4559a;

    public MaterialCalendarGridView(Context context) {
        this(context, (AttributeSet) null);
    }

    public final y a() {
        return (y) super.getAdapter();
    }

    public final Adapter getAdapter() {
        return (y) super.getAdapter();
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((y) super.getAdapter()).notifyDataSetChanged();
    }

    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        y yVar = (y) super.getAdapter();
        yVar.getClass();
        int max = Math.max(yVar.a(), getFirstVisiblePosition());
        int min = Math.min(yVar.c(), getLastVisiblePosition());
        yVar.getItem(max);
        yVar.getItem(min);
        throw null;
    }

    public final void onFocusChanged(boolean z2, int i2, Rect rect) {
        if (!z2) {
            super.onFocusChanged(false, i2, rect);
        } else if (i2 == 33) {
            setSelection(((y) super.getAdapter()).c());
        } else if (i2 == 130) {
            setSelection(((y) super.getAdapter()).a());
        } else {
            super.onFocusChanged(true, i2, rect);
        }
    }

    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (!super.onKeyDown(i2, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((y) super.getAdapter()).a()) {
            return true;
        }
        if (19 != i2) {
            return false;
        }
        setSelection(((y) super.getAdapter()).a());
        return true;
    }

    public void onMeasure(int i2, int i3) {
        if (this.f4559a) {
            super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
            getLayoutParams().height = getMeasuredHeight();
            return;
        }
        super.onMeasure(i2, i3);
    }

    public void setSelection(int i2) {
        if (i2 < ((y) super.getAdapter()).a()) {
            super.setSelection(((y) super.getAdapter()).a());
        } else {
            super.setSelection(i2);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: getAdapter  reason: collision with other method in class */
    public final ListAdapter m11getAdapter() {
        return (y) super.getAdapter();
    }

    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof y) {
            super.setAdapter(listAdapter);
            return;
        }
        throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", new Object[]{MaterialCalendarGridView.class.getCanonicalName(), y.class.getCanonicalName()}));
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        H.c((Calendar) null);
        if (u.x(getContext(), 16843277)) {
            setNextFocusLeftId(R.id.cancel_button);
            setNextFocusRightId(R.id.confirm_button);
        }
        this.f4559a = u.x(getContext(), R.attr.nestedScrollable);
        C0167x0.setAccessibilityDelegate(this, new C0123b());
    }
}
