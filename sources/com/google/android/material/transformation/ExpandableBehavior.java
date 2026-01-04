package com.google.android.material.transformation;

import D1.a;
import S.C0167x0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.lang.reflect.Method;
import java.util.ArrayList;
import m1.C0526b;

@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.a {

    /* renamed from: a  reason: collision with root package name */
    public int f4930a = 0;

    public ExpandableBehavior() {
    }

    public abstract boolean b(View view, View view2);

    public final boolean c(CoordinatorLayout coordinatorLayout, View view, View view2) {
        C0526b bVar = (C0526b) view2;
        boolean z2 = ((FloatingActionButton) bVar).f4681o.f5922b;
        int i2 = 2;
        if (z2) {
            int i3 = this.f4930a;
            if (!(i3 == 0 || i3 == 2)) {
                return false;
            }
        } else if (this.f4930a != 1) {
            return false;
        }
        if (z2) {
            i2 = 1;
        }
        this.f4930a = i2;
        l((View) bVar, view, z2, true);
        return true;
    }

    public final boolean e(CoordinatorLayout coordinatorLayout, View view, int i2) {
        C0526b bVar;
        boolean z2;
        int i3;
        int i4 = 1;
        Method method = C0167x0.f1675a;
        if (!view.isLaidOut()) {
            ArrayList e2 = coordinatorLayout.e(view);
            int size = e2.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    bVar = null;
                    break;
                }
                View view2 = (View) e2.get(i5);
                if (b(view, view2)) {
                    bVar = (C0526b) view2;
                    break;
                }
                i5++;
            }
            if (bVar != null && (!(z2 = ((FloatingActionButton) bVar).f4681o.f5922b) ? this.f4930a == 1 : (i3 = this.f4930a) == 0 || i3 == 2)) {
                if (!z2) {
                    i4 = 2;
                }
                this.f4930a = i4;
                view.getViewTreeObserver().addOnPreDrawListener(new a(this, view, i4, bVar));
            }
        }
        return false;
    }

    public abstract void l(View view, View view2, boolean z2, boolean z3);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
