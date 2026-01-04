package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import m.C0508B;
import m.k;
import m.l;
import m.p;
import m.z;
import n.A1;

public final class ExpandedMenuView extends ListView implements k, C0508B, AdapterView.OnItemClickListener {

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f2293b = {16842964, 16843049};

    /* renamed from: a  reason: collision with root package name */
    public l f2294a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842868);
    }

    public final boolean a(p pVar) {
        return this.f2294a.m(pVar, (z) null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    public void initialize(l lVar) {
        this.f2294a = lVar;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    public void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        a((p) getAdapter().getItem(i2));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        A1 e2 = A1.e(context, attributeSet, f2293b, i2, 0);
        TypedArray typedArray = e2.f5931b;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(e2.b(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(e2.b(1));
        }
        e2.recycle();
    }
}
