package com.google.android.material.datepicker;

import R.g;
import V0.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import com.bumptech.glide.d;
import w1.C0754a;
import w1.C0763j;
import w1.C0765l;

/* renamed from: com.google.android.material.datepicker.c  reason: case insensitive filesystem */
public final class C0375c {
    /* JADX WARNING: type inference failed for: r6v2, types: [com.google.android.material.datepicker.c, java.lang.Object] */
    public static C0375c a(Context context, int i2) {
        boolean z2;
        if (i2 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        g.checkArgument(z2, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i2, a.f1797v);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        d.s(context, obtainStyledAttributes, 4);
        d.s(context, obtainStyledAttributes, 9);
        d.s(context, obtainStyledAttributes, 7);
        obtainStyledAttributes.getDimensionPixelSize(8, 0);
        int resourceId = obtainStyledAttributes.getResourceId(5, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(6, 0);
        C0763j jVar = C0765l.f7363m;
        C0765l.a(context, resourceId, resourceId2, new C0754a((float) 0)).a();
        obtainStyledAttributes.recycle();
        ? obj = new Object();
        g.a(rect.left);
        g.a(rect.top);
        g.a(rect.right);
        g.a(rect.bottom);
        return obj;
    }
}
