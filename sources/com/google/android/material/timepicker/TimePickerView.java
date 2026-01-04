package com.google.android.material.timepicker;

import S.C0123b;
import S.C0167x0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.syrstore.buds3prosamsung.R;
import java.util.Locale;

class TimePickerView extends ConstraintLayout implements j {

    /* renamed from: x  reason: collision with root package name */
    public static final /* synthetic */ int f4912x = 0;

    /* renamed from: s  reason: collision with root package name */
    public final Chip f4913s;

    /* renamed from: t  reason: collision with root package name */
    public final Chip f4914t;

    /* renamed from: u  reason: collision with root package name */
    public final ClockHandView f4915u;

    /* renamed from: v  reason: collision with root package name */
    public final ClockFaceView f4916v;

    /* renamed from: w  reason: collision with root package name */
    public final MaterialButtonToggleGroup f4917w;

    public TimePickerView(Context context) {
        this(context, (AttributeSet) null);
    }

    public void addOnRotateListener(g gVar) {
        this.f4915u.addOnRotateListener(gVar);
    }

    public final void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (view == this && i2 == 0) {
            this.f4914t.sendAccessibilityEvent(8);
        }
    }

    public void setActiveSelection(int i2) {
        boolean z2;
        int i3;
        int i4 = 0;
        boolean z3 = true;
        if (i2 == 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        Chip chip = this.f4913s;
        chip.setChecked(z2);
        if (z2) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        C0167x0.setAccessibilityLiveRegion(chip, i3);
        if (i2 != 10) {
            z3 = false;
        }
        Chip chip2 = this.f4914t;
        chip2.setChecked(z3);
        if (z3) {
            i4 = 2;
        }
        C0167x0.setAccessibilityLiveRegion(chip2, i4);
    }

    public void setAnimateOnTouchUp(boolean z2) {
        this.f4915u.setAnimateOnTouchUp(z2);
    }

    public void setHandRotation(float f2) {
        this.f4915u.setHandRotation(f2);
    }

    public void setHourClickDelegate(C0123b bVar) {
        C0167x0.setAccessibilityDelegate(this.f4913s, bVar);
    }

    public void setMinuteHourDelegate(C0123b bVar) {
        C0167x0.setAccessibilityDelegate(this.f4914t, bVar);
    }

    public void setOnActionUpListener(f fVar) {
        this.f4915u.setOnActionUpListener(fVar);
    }

    public void setValues(String[] strArr, int i2) {
        this.f4916v.setValues(strArr, i2);
    }

    public void showToggle() {
        this.f4917w.setVisibility(0);
    }

    @SuppressLint({"DefaultLocale"})
    public void updateTime(int i2, int i3, int i4) {
        int i5;
        if (i2 == 1) {
            i5 = R.id.material_clock_period_pm_button;
        } else {
            i5 = R.id.material_clock_period_am_button;
        }
        this.f4917w.check(i5);
        Locale locale = getResources().getConfiguration().locale;
        String format = String.format(locale, "%02d", new Object[]{Integer.valueOf(i4)});
        String format2 = String.format(locale, "%02d", new Object[]{Integer.valueOf(i3)});
        Chip chip = this.f4913s;
        if (!TextUtils.equals(chip.getText(), format)) {
            chip.setText(format);
        }
        Chip chip2 = this.f4914t;
        if (!TextUtils.equals(chip2.getText(), format2)) {
            chip2.setText(format2);
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setHandRotation(float f2, boolean z2) {
        this.f4915u.setHandRotation(f2, z2);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        l lVar = new l(this);
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        this.f4916v = (ClockFaceView) findViewById(R.id.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        this.f4917w = materialButtonToggleGroup;
        materialButtonToggleGroup.addOnButtonCheckedListener(new k(this));
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        this.f4913s = chip;
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        this.f4914t = chip2;
        this.f4915u = (ClockHandView) findViewById(R.id.material_clock_hand);
        n nVar = new n(new GestureDetector(getContext(), new m(this)));
        chip.setOnTouchListener(nVar);
        chip2.setOnTouchListener(nVar);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(lVar);
        chip2.setOnClickListener(lVar);
        chip.setAccessibilityClassName("android.view.View");
        chip2.setAccessibilityClassName("android.view.View");
    }
}
