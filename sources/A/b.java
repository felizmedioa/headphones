package A;

import androidx.constraintlayout.widget.d;
import java.util.ArrayList;
import z.C0822f;
import z.g;
import z.h;

public class b {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f0a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public final a f1b = new a();

    /* renamed from: c  reason: collision with root package name */
    public final h f2c;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public C0822f f3a;

        /* renamed from: b  reason: collision with root package name */
        public C0822f f4b;

        /* renamed from: c  reason: collision with root package name */
        public int f5c;

        /* renamed from: d  reason: collision with root package name */
        public int f6d;

        /* renamed from: e  reason: collision with root package name */
        public int f7e;

        /* renamed from: f  reason: collision with root package name */
        public int f8f;

        /* renamed from: g  reason: collision with root package name */
        public int f9g;
        public boolean h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f10i;

        /* renamed from: j  reason: collision with root package name */
        public int f11j;
    }

    public b(h hVar) {
        this.f2c = hVar;
    }

    public final boolean a(int i2, c cVar, g gVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C0822f[] fVarArr = gVar.f7728W;
        C0822f fVar = fVarArr[0];
        a aVar = this.f1b;
        aVar.f3a = fVar;
        aVar.f4b = fVarArr[1];
        aVar.f5c = gVar.k();
        aVar.f6d = gVar.f();
        aVar.f10i = false;
        aVar.f11j = i2;
        C0822f fVar2 = aVar.f3a;
        C0822f fVar3 = C0822f.f7704c;
        if (fVar2 == fVar3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (aVar.f4b == fVar3) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || gVar.f7733a0 <= 0.0f) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z3 || gVar.f7733a0 <= 0.0f) {
            z5 = false;
        } else {
            z5 = true;
        }
        C0822f fVar4 = C0822f.f7702a;
        int[] iArr = gVar.f7773v;
        if (z4 && iArr[0] == 4) {
            aVar.f3a = fVar4;
        }
        if (z5 && iArr[1] == 4) {
            aVar.f4b = fVar4;
        }
        ((d) cVar).measure(gVar, aVar);
        gVar.setWidth(aVar.f7e);
        gVar.setHeight(aVar.f8f);
        gVar.setHasBaseline(aVar.h);
        gVar.setBaselineDistance(aVar.f9g);
        aVar.f11j = 0;
        return aVar.f10i;
    }

    public final void b(h hVar, int i2, int i3, int i4) {
        if (hVar.f7787F0 != null) {
            System.nanoTime();
        }
        int i5 = hVar.f7746h0;
        int i6 = hVar.f7748i0;
        hVar.setMinWidth(0);
        hVar.setMinHeight(0);
        hVar.setWidth(i3);
        hVar.setHeight(i4);
        hVar.setMinWidth(i5);
        hVar.setMinHeight(i6);
        h hVar2 = this.f2c;
        hVar2.setPass(i2);
        hVar2.layout();
        if (hVar.f7787F0 != null) {
            System.nanoTime();
            hVar.f7787F0.getClass();
        }
    }

    public void updateHierarchy(h hVar) {
        ArrayList arrayList = this.f0a;
        arrayList.clear();
        int size = hVar.f7865z0.size();
        for (int i2 = 0; i2 < size; i2++) {
            g gVar = (g) hVar.f7865z0.get(i2);
            C0822f[] fVarArr = gVar.f7728W;
            C0822f fVar = fVarArr[0];
            C0822f fVar2 = C0822f.f7704c;
            if (fVar == fVar2 || fVarArr[1] == fVar2) {
                arrayList.add(gVar);
            }
        }
        hVar.invalidateGraph();
    }
}
