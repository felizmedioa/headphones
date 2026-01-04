package com.google.android.material.timepicker;

import S.C0167x0;
import V0.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.g;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import w1.C0756c;
import w1.C0761h;
import w1.C0763j;

public class i extends ConstraintLayout {

    /* renamed from: s  reason: collision with root package name */
    public final h f4923s;

    /* renamed from: t  reason: collision with root package name */
    public int f4924t;

    /* renamed from: u  reason: collision with root package name */
    public final C0761h f4925u;

    public i(Context context) {
        this(context, (AttributeSet) null);
    }

    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i2, layoutParams);
        if (view.getId() == -1) {
            Method method = C0167x0.f1675a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            h hVar = this.f4923s;
            handler.removeCallbacks(hVar);
            handler.post(hVar);
        }
    }

    public void k() {
        int i2;
        g gVar = new g();
        gVar.clone((ConstraintLayout) this);
        HashMap hashMap = new HashMap();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i4 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i4 == null) {
                    i4 = 1;
                }
                if (!hashMap.containsKey(i4)) {
                    hashMap.put(i4, new ArrayList());
                }
                ((List) hashMap.get(i4)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            List<View> list = (List) entry.getValue();
            if (((Integer) entry.getKey()).intValue() == 2) {
                i2 = Math.round(((float) this.f4924t) * 0.66f);
            } else {
                i2 = this.f4924t;
            }
            float f2 = 0.0f;
            for (View id : list) {
                gVar.constrainCircle(id.getId(), R.id.circle_center, i2, f2);
                f2 += 360.0f / ((float) list.size());
            }
        }
        gVar.applyTo(this);
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        k();
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            h hVar = this.f4923s;
            handler.removeCallbacks(hVar);
            handler.post(hVar);
        }
    }

    public void setBackgroundColor(int i2) {
        this.f4925u.setFillColor(ColorStateList.valueOf(i2));
    }

    public void setRadius(int i2) {
        this.f4924t = i2;
        k();
    }

    public i(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public i(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        C0761h hVar = new C0761h();
        this.f4925u = hVar;
        hVar.setCornerSize((C0756c) new C0763j(0.5f));
        this.f4925u.setFillColor(ColorStateList.valueOf(-1));
        C0167x0.setBackground(this, this.f4925u);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f1767D, i2, 0);
        this.f4924t = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f4923s = new h(this);
        obtainStyledAttributes.recycle();
    }
}
