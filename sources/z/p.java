package z;

import A.b;
import A.c;
import androidx.constraintlayout.widget.d;

public class p extends m {

    /* renamed from: B0  reason: collision with root package name */
    public int f7854B0 = 0;

    /* renamed from: C0  reason: collision with root package name */
    public int f7855C0 = 0;

    /* renamed from: D0  reason: collision with root package name */
    public int f7856D0 = 0;

    /* renamed from: E0  reason: collision with root package name */
    public int f7857E0 = 0;

    /* renamed from: F0  reason: collision with root package name */
    public int f7858F0 = 0;

    /* renamed from: G0  reason: collision with root package name */
    public int f7859G0 = 0;

    /* renamed from: H0  reason: collision with root package name */
    public boolean f7860H0 = false;

    /* renamed from: I0  reason: collision with root package name */
    public int f7861I0 = 0;

    /* renamed from: J0  reason: collision with root package name */
    public int f7862J0 = 0;

    /* renamed from: K0  reason: collision with root package name */
    public final b.a f7863K0 = new b.a();

    /* renamed from: L0  reason: collision with root package name */
    public c f7864L0 = null;

    public void applyRtl(boolean z2) {
        int i2 = this.f7856D0;
        if (i2 <= 0 && this.f7857E0 <= 0) {
            return;
        }
        if (z2) {
            this.f7858F0 = this.f7857E0;
            this.f7859G0 = i2;
            return;
        }
        this.f7858F0 = i2;
        this.f7859G0 = this.f7857E0;
    }

    public void captureWidgets() {
        for (int i2 = 0; i2 < this.f7851A0; i2++) {
            g gVar = this.f7852z0[i2];
            if (gVar != null) {
                gVar.setInVirtualLayout(true);
            }
        }
    }

    public void setMeasure(int i2, int i3) {
        this.f7861I0 = i2;
        this.f7862J0 = i3;
    }

    public void setPadding(int i2) {
        this.f7854B0 = i2;
        this.f7855C0 = i2;
        this.f7856D0 = i2;
        this.f7857E0 = i2;
    }

    public void setPaddingBottom(int i2) {
        this.f7855C0 = i2;
    }

    public void setPaddingEnd(int i2) {
        this.f7857E0 = i2;
    }

    public void setPaddingLeft(int i2) {
        this.f7858F0 = i2;
    }

    public void setPaddingRight(int i2) {
        this.f7859G0 = i2;
    }

    public void setPaddingStart(int i2) {
        this.f7856D0 = i2;
        this.f7858F0 = i2;
        this.f7859G0 = i2;
    }

    public void setPaddingTop(int i2) {
        this.f7854B0 = i2;
    }

    public void updateConstraints(h hVar) {
        captureWidgets();
    }

    public final void x(g gVar, C0822f fVar, int i2, C0822f fVar2, int i3) {
        c cVar;
        g gVar2;
        while (true) {
            cVar = this.f7864L0;
            if (cVar != null || (gVar2 = this.f7729X) == null) {
                b.a aVar = this.f7863K0;
                aVar.f3a = fVar;
                aVar.f4b = fVar2;
                aVar.f5c = i2;
                aVar.f6d = i3;
                ((d) cVar).measure(gVar, aVar);
                gVar.setWidth(aVar.f7e);
                gVar.setHeight(aVar.f8f);
                gVar.setHasBaseline(aVar.h);
                gVar.setBaselineDistance(aVar.f9g);
            } else {
                this.f7864L0 = ((h) gVar2).f7785D0;
            }
        }
        b.a aVar2 = this.f7863K0;
        aVar2.f3a = fVar;
        aVar2.f4b = fVar2;
        aVar2.f5c = i2;
        aVar2.f6d = i3;
        ((d) cVar).measure(gVar, aVar2);
        gVar.setWidth(aVar2.f7e);
        gVar.setHeight(aVar2.f8f);
        gVar.setHasBaseline(aVar2.h);
        gVar.setBaselineDistance(aVar2.f9g);
    }

    public void measure(int i2, int i3, int i4, int i5) {
    }
}
