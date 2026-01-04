package com.google.android.material.transformation;

import B0.g;
import S.C0167x0;
import W0.h;
import W0.j;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.syrstore.buds3prosamsung.R;
import java.util.HashMap;

@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i  reason: collision with root package name */
    public HashMap f4939i;

    public FabTransformationSheetBehavior() {
    }

    public final void l(View view, View view2, boolean z2, boolean z3) {
        boolean z4;
        ViewParent parent = view2.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z2) {
                this.f4939i = new HashMap(childCount);
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = coordinatorLayout.getChildAt(i2);
                if (!(childAt.getLayoutParams() instanceof CoordinatorLayout.b) || !(((CoordinatorLayout.b) childAt.getLayoutParams()).f2905a instanceof FabTransformationScrimBehavior)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (childAt != view2 && !z4) {
                    if (!z2) {
                        HashMap hashMap = this.f4939i;
                        if (hashMap != null && hashMap.containsKey(childAt)) {
                            C0167x0.setImportantForAccessibility(childAt, ((Integer) this.f4939i.get(childAt)).intValue());
                        }
                    } else {
                        this.f4939i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        C0167x0.setImportantForAccessibility(childAt, 4);
                    }
                }
            }
            if (!z2) {
                this.f4939i = null;
            }
        }
        super.l(view, view2, z2, z3);
    }

    public final g s(Context context, boolean z2) {
        int i2;
        if (z2) {
            i2 = R.animator.mtrl_fab_transformation_sheet_expand_spec;
        } else {
            i2 = R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        }
        g gVar = new g(3);
        gVar.f262b = h.b(context, i2);
        gVar.f263c = new j(17, 0.0f, 0.0f);
        return gVar;
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
