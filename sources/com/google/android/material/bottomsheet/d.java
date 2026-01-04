package com.google.android.material.bottomsheet;

import S.C0144l0;
import S.C0167x0;
import S.Y0;
import S.t1;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.Window;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.reflect.Method;
import k1.C0495c;
import o1.C0621i;
import w1.C0761h;

public final class d extends BottomSheetBehavior.a {

    /* renamed from: a  reason: collision with root package name */
    public final Boolean f4472a;

    /* renamed from: b  reason: collision with root package name */
    public final Y0 f4473b;

    /* renamed from: c  reason: collision with root package name */
    public Window f4474c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4475d;

    public d(View view, Y0 y02) {
        ColorStateList colorStateList;
        Integer num;
        this.f4473b = y02;
        C0761h hVar = BottomSheetBehavior.q(view).f4448j;
        if (hVar != null) {
            colorStateList = hVar.f7319a.f7343c;
        } else {
            Method method = C0167x0.f1675a;
            colorStateList = C0144l0.g(view);
        }
        if (colorStateList != null) {
            this.f4472a = Boolean.valueOf(com.bumptech.glide.d.G(colorStateList.getDefaultColor()));
            return;
        }
        ColorStateList b3 = C0495c.b(view.getBackground());
        if (b3 != null) {
            num = Integer.valueOf(b3.getDefaultColor());
        } else {
            num = null;
        }
        if (num != null) {
            this.f4472a = Boolean.valueOf(com.bumptech.glide.d.G(num.intValue()));
        } else {
            this.f4472a = null;
        }
    }

    public final void a(View view) {
        b(view);
    }

    public final void b(View view) {
        boolean z2;
        int top = view.getTop();
        Y0 y02 = this.f4473b;
        if (top < y02.d()) {
            Window window = this.f4474c;
            if (window != null) {
                Boolean bool = this.f4472a;
                if (bool == null) {
                    z2 = this.f4475d;
                } else {
                    z2 = bool.booleanValue();
                }
                C0621i.setLightStatusBar(window, z2);
            }
            view.setPadding(view.getPaddingLeft(), y02.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
        } else if (view.getTop() != 0) {
            Window window2 = this.f4474c;
            if (window2 != null) {
                C0621i.setLightStatusBar(window2, this.f4475d);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void c(Window window) {
        if (this.f4474c != window) {
            this.f4474c = window;
            if (window != null) {
                this.f4475d = new t1(window, window.getDecorView()).f1669a.d();
            }
        }
    }

    public void onSlide(View view, float f2) {
        b(view);
    }

    public void onStateChanged(View view, int i2) {
        b(view);
    }
}
