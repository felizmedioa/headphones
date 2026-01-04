package com.google.android.material.behavior;

import B0.q;
import S.C0167x0;
import T.h;
import Y0.c;
import Y0.d;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b0.C0347i;
import java.lang.reflect.Method;

public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.a {

    /* renamed from: a  reason: collision with root package name */
    public C0347i f4368a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4369b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4370c;

    /* renamed from: d  reason: collision with root package name */
    public float f4371d = 0.0f;

    /* renamed from: e  reason: collision with root package name */
    public boolean f4372e;

    /* renamed from: f  reason: collision with root package name */
    public int f4373f = 2;

    /* renamed from: g  reason: collision with root package name */
    public float f4374g = 0.5f;
    public float h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    public float f4375i = 0.5f;

    /* renamed from: j  reason: collision with root package name */
    public final c f4376j = new c(this);

    public boolean d(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C0347i iVar;
        boolean z2 = this.f4369b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z2 = coordinatorLayout.i(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f4369b = z2;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f4369b = false;
        }
        if (z2) {
            if (this.f4368a == null) {
                boolean z3 = this.f4372e;
                c cVar = this.f4376j;
                if (z3) {
                    float f2 = this.f4371d;
                    iVar = new C0347i(coordinatorLayout.getContext(), coordinatorLayout, cVar);
                    iVar.f3976b = (int) ((1.0f / f2) * ((float) iVar.f3976b));
                } else {
                    iVar = new C0347i(coordinatorLayout.getContext(), coordinatorLayout, cVar);
                }
                this.f4368a = iVar;
            }
            if (this.f4370c || !this.f4368a.o(motionEvent)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean e(CoordinatorLayout coordinatorLayout, View view, int i2) {
        Method method = C0167x0.f1675a;
        if (view.getImportantForAccessibility() == 0) {
            C0167x0.setImportantForAccessibility(view, 1);
            C0167x0.removeAccessibilityAction(view, 1048576);
            if (l(view)) {
                C0167x0.replaceAccessibilityAction(view, h.a.f1705j, (CharSequence) null, new q(7, this));
            }
        }
        return false;
    }

    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f4368a == null) {
            return false;
        }
        if (this.f4370c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f4368a.processTouchEvent(motionEvent);
        return true;
    }

    public boolean l(View view) {
        return true;
    }

    public void setDragDismissDistance(float f2) {
        this.f4374g = Math.min(Math.max(0.0f, f2), 1.0f);
    }

    public void setEndAlphaSwipeDistance(float f2) {
        this.f4375i = Math.min(Math.max(0.0f, f2), 1.0f);
    }

    public void setSensitivity(float f2) {
        this.f4371d = f2;
        this.f4372e = true;
    }

    public void setStartAlphaSwipeDistance(float f2) {
        this.h = Math.min(Math.max(0.0f, f2), 1.0f);
    }

    public void setSwipeDirection(int i2) {
        this.f4373f = i2;
    }

    public void setListener(d dVar) {
    }
}
