package androidx.constraintlayout.widget;

import D.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.g;
import z.C0817a;
import z.g;
import z.m;

public class a extends b {

    /* renamed from: i  reason: collision with root package name */
    public int f2712i;

    /* renamed from: j  reason: collision with root package name */
    public int f2713j;

    /* renamed from: k  reason: collision with root package name */
    public C0817a f2714k;

    public a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.f2714k.f7667C0;
    }

    public int getMargin() {
        return this.f2714k.f7668D0;
    }

    public int getType() {
        return this.f2712i;
    }

    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        this.f2714k = new C0817a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.f728b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 26) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.f2714k.setAllowsGoneWidget(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == 27) {
                    this.f2714k.setMargin(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f2718d = this.f2714k;
        validateParams();
    }

    public final void i(g gVar, int i2, boolean z2) {
        this.f2713j = i2;
        if (z2) {
            int i3 = this.f2712i;
            if (i3 == 5) {
                this.f2713j = 1;
            } else if (i3 == 6) {
                this.f2713j = 0;
            }
        } else {
            int i4 = this.f2712i;
            if (i4 == 5) {
                this.f2713j = 0;
            } else if (i4 == 6) {
                this.f2713j = 1;
            }
        }
        if (gVar instanceof C0817a) {
            ((C0817a) gVar).setBarrierType(this.f2713j);
        }
    }

    public void loadParameters(g.a aVar, m mVar, ConstraintLayout.a aVar2, SparseArray<z.g> sparseArray) {
        super.loadParameters(aVar, mVar, aVar2, sparseArray);
        if (mVar instanceof C0817a) {
            C0817a aVar3 = (C0817a) mVar;
            i(aVar3, aVar.f2754e.f2796g0, ((z.h) mVar.f7729X).f7786E0);
            g.b bVar = aVar.f2754e;
            aVar3.setAllowsGoneWidget(bVar.f2811o0);
            aVar3.setMargin(bVar.f2797h0);
        }
    }

    public void resolveRtl(z.g gVar, boolean z2) {
        i(gVar, this.f2712i, z2);
    }

    public void setAllowsGoneWidget(boolean z2) {
        this.f2714k.setAllowsGoneWidget(z2);
    }

    public void setDpMargin(int i2) {
        C0817a aVar = this.f2714k;
        aVar.setMargin((int) ((((float) i2) * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i2) {
        this.f2714k.setMargin(i2);
    }

    public void setType(int i2) {
        this.f2712i = i2;
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public a(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        super.setVisibility(8);
    }
}
