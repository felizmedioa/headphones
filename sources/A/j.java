package A;

import A.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import z.C0817a;
import z.C0820d;
import z.C0821e;
import z.C0822f;
import z.g;
import z.h;
import z.k;

public class j {

    /* renamed from: a  reason: collision with root package name */
    public static final b.a f33a = new b.a();

    public static boolean a(g gVar) {
        h hVar;
        boolean z2;
        boolean z3;
        C0822f[] fVarArr = gVar.f7728W;
        C0822f fVar = fVarArr[0];
        C0822f fVar2 = fVarArr[1];
        g gVar2 = gVar.f7729X;
        if (gVar2 != null) {
            hVar = (h) gVar2;
        } else {
            hVar = null;
        }
        C0822f fVar3 = C0822f.f7702a;
        if (hVar != null) {
            C0822f fVar4 = hVar.f7728W[0];
        }
        if (hVar != null) {
            C0822f fVar5 = hVar.f7728W[1];
        }
        C0822f fVar6 = C0822f.f7704c;
        C0822f fVar7 = C0822f.f7703b;
        if (fVar == fVar3 || gVar.t() || fVar == fVar7 || ((fVar == fVar6 && gVar.f7769t == 0 && gVar.f7733a0 == 0.0f && gVar.n(0)) || (fVar == fVar6 && gVar.f7769t == 1 && gVar.o(0, gVar.k())))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (fVar2 == fVar3 || gVar.u() || fVar2 == fVar7 || ((fVar2 == fVar6 && gVar.f7771u == 0 && gVar.f7733a0 == 0.0f && gVar.n(1)) || (fVar2 == fVar6 && gVar.f7771u == 1 && gVar.o(1, gVar.f())))) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((gVar.f7733a0 <= 0.0f || (!z2 && !z3)) && (!z2 || !z3)) {
            return false;
        }
        return true;
    }

    public static void b(int i2, c cVar, g gVar, boolean z2) {
        boolean z3;
        C0821e eVar;
        C0821e eVar2;
        boolean z4;
        C0821e eVar3;
        C0821e eVar4;
        c cVar2 = cVar;
        g gVar2 = gVar;
        boolean z5 = z2;
        if (!gVar2.f7759o) {
            if (!(gVar2 instanceof h) && gVar2.s() && a(gVar2)) {
                h.A(gVar2, cVar2, new b.a());
            }
            C0821e d3 = gVar2.d(C0820d.f7686a);
            C0821e d4 = gVar2.d(C0820d.f7688c);
            int c3 = d3.c();
            int c4 = d4.c();
            HashSet hashSet = d3.f7694a;
            C0822f fVar = C0822f.f7704c;
            if (hashSet != null && d3.f7696c) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    C0821e eVar5 = (C0821e) it.next();
                    g gVar3 = eVar5.f7697d;
                    int i3 = i2 + 1;
                    boolean a3 = a(gVar3);
                    if (gVar3.s() && a3) {
                        h.A(gVar3, cVar2, new b.a());
                    }
                    C0821e eVar6 = gVar3.f7718L;
                    C0821e eVar7 = gVar3.N;
                    if ((eVar5 != eVar6 || (eVar4 = eVar7.f7699f) == null || !eVar4.f7696c) && (eVar5 != eVar7 || (eVar3 = eVar6.f7699f) == null || !eVar3.f7696c)) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    C0822f fVar2 = gVar3.f7728W[0];
                    if (fVar2 != fVar || a3) {
                        if (!gVar3.s()) {
                            if (eVar5 == eVar6 && eVar7.f7699f == null) {
                                int d5 = eVar6.d() + c3;
                                gVar3.setFinalHorizontal(d5, gVar3.k() + d5);
                                b(i3, cVar2, gVar3, z5);
                            } else if (eVar5 == eVar7 && eVar6.f7699f == null) {
                                int d6 = c3 - eVar7.d();
                                gVar3.setFinalHorizontal(d6 - gVar3.k(), d6);
                                b(i3, cVar2, gVar3, z5);
                            } else if (z4 && !gVar3.q()) {
                                c(i3, cVar2, gVar3, z5);
                            }
                        }
                    } else if (fVar2 == fVar && gVar3.f7777x >= 0 && gVar3.f7775w >= 0) {
                        if ((gVar3.f7756m0 == 8 || (gVar3.f7769t == 0 && gVar3.f7733a0 == 0.0f)) && !gVar3.q() && !gVar3.f7715I && z4 && !gVar3.q()) {
                            d(i3, gVar2, cVar2, gVar3, z5);
                        }
                    }
                }
            }
            if (!(gVar2 instanceof k)) {
                HashSet hashSet2 = d4.f7694a;
                if (hashSet2 != null && d4.f7696c) {
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        C0821e eVar8 = (C0821e) it2.next();
                        g gVar4 = eVar8.f7697d;
                        int i4 = i2 + 1;
                        boolean a4 = a(gVar4);
                        if (gVar4.s() && a4) {
                            h.A(gVar4, cVar2, new b.a());
                        }
                        C0821e eVar9 = gVar4.f7718L;
                        C0821e eVar10 = gVar4.N;
                        if ((eVar8 != eVar9 || (eVar2 = eVar10.f7699f) == null || !eVar2.f7696c) && (eVar8 != eVar10 || (eVar = eVar9.f7699f) == null || !eVar.f7696c)) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        C0822f fVar3 = gVar4.f7728W[0];
                        if (fVar3 != fVar || a4) {
                            if (!gVar4.s()) {
                                if (eVar8 == eVar9 && eVar10.f7699f == null) {
                                    int d7 = eVar9.d() + c4;
                                    gVar4.setFinalHorizontal(d7, gVar4.k() + d7);
                                    b(i4, cVar2, gVar4, z5);
                                } else if (eVar8 == eVar10 && eVar9.f7699f == null) {
                                    int d8 = c4 - eVar10.d();
                                    gVar4.setFinalHorizontal(d8 - gVar4.k(), d8);
                                    b(i4, cVar2, gVar4, z5);
                                } else if (z3 && !gVar4.q()) {
                                    c(i4, cVar2, gVar4, z5);
                                }
                            }
                        } else if (fVar3 == fVar && gVar4.f7777x >= 0 && gVar4.f7775w >= 0) {
                            if ((gVar4.f7756m0 == 8 || (gVar4.f7769t == 0 && gVar4.f7733a0 == 0.0f)) && !gVar4.q() && !gVar4.f7715I && z3 && !gVar4.q()) {
                                d(i4, gVar2, cVar2, gVar4, z5);
                            }
                        }
                    }
                }
                gVar2.markHorizontalSolvingPassDone();
            }
        }
    }

    public static void c(int i2, c cVar, g gVar, boolean z2) {
        float f2;
        float f3 = gVar.f7750j0;
        C0821e eVar = gVar.f7718L;
        int c3 = eVar.f7699f.c();
        C0821e eVar2 = gVar.N;
        int c4 = eVar2.f7699f.c();
        int d3 = eVar.d() + c3;
        int d4 = c4 - eVar2.d();
        if (c3 == c4) {
            f3 = 0.5f;
        } else {
            c3 = d3;
            c4 = d4;
        }
        int k2 = gVar.k();
        int i3 = (c4 - c3) - k2;
        if (c3 > c4) {
            i3 = (c3 - c4) - k2;
        }
        if (i3 > 0) {
            f2 = (f3 * ((float) i3)) + 0.5f;
        } else {
            f2 = f3 * ((float) i3);
        }
        int i4 = ((int) f2) + c3;
        int i5 = i4 + k2;
        if (c3 > c4) {
            i5 = i4 - k2;
        }
        gVar.setFinalHorizontal(i4, i5);
        b(i2 + 1, cVar, gVar, z2);
    }

    public static void d(int i2, g gVar, c cVar, g gVar2, boolean z2) {
        int i3;
        float f2 = gVar2.f7750j0;
        C0821e eVar = gVar2.f7718L;
        int d3 = eVar.d() + eVar.f7699f.c();
        C0821e eVar2 = gVar2.N;
        int c3 = eVar2.f7699f.c() - eVar2.d();
        if (c3 >= d3) {
            int k2 = gVar2.k();
            if (gVar2.f7756m0 != 8) {
                int i4 = gVar2.f7769t;
                if (i4 == 2) {
                    if (gVar instanceof h) {
                        i3 = gVar.k();
                    } else {
                        i3 = gVar.f7729X.k();
                    }
                    k2 = (int) (gVar2.f7750j0 * 0.5f * ((float) i3));
                } else if (i4 == 0) {
                    k2 = c3 - d3;
                }
                k2 = Math.max(gVar2.f7775w, k2);
                int i5 = gVar2.f7777x;
                if (i5 > 0) {
                    k2 = Math.min(i5, k2);
                }
            }
            int i6 = d3 + ((int) ((f2 * ((float) ((c3 - d3) - k2))) + 0.5f));
            gVar2.setFinalHorizontal(i6, k2 + i6);
            b(i2 + 1, cVar, gVar2, z2);
        }
    }

    public static void e(int i2, c cVar, g gVar) {
        float f2;
        float f3 = gVar.f7752k0;
        C0821e eVar = gVar.f7719M;
        int c3 = eVar.f7699f.c();
        C0821e eVar2 = gVar.f7720O;
        int c4 = eVar2.f7699f.c();
        int d3 = eVar.d() + c3;
        int d4 = c4 - eVar2.d();
        if (c3 == c4) {
            f3 = 0.5f;
        } else {
            c3 = d3;
            c4 = d4;
        }
        int f4 = gVar.f();
        int i3 = (c4 - c3) - f4;
        if (c3 > c4) {
            i3 = (c3 - c4) - f4;
        }
        if (i3 > 0) {
            f2 = (f3 * ((float) i3)) + 0.5f;
        } else {
            f2 = f3 * ((float) i3);
        }
        int i4 = (int) f2;
        int i5 = c3 + i4;
        int i6 = i5 + f4;
        if (c3 > c4) {
            i5 = c3 - i4;
            i6 = i5 - f4;
        }
        gVar.setFinalVertical(i5, i6);
        g(i2 + 1, cVar, gVar);
    }

    public static void f(int i2, g gVar, c cVar, g gVar2) {
        int i3;
        float f2 = gVar2.f7752k0;
        C0821e eVar = gVar2.f7719M;
        int d3 = eVar.d() + eVar.f7699f.c();
        C0821e eVar2 = gVar2.f7720O;
        int c3 = eVar2.f7699f.c() - eVar2.d();
        if (c3 >= d3) {
            int f3 = gVar2.f();
            if (gVar2.f7756m0 != 8) {
                int i4 = gVar2.f7771u;
                if (i4 == 2) {
                    if (gVar instanceof h) {
                        i3 = gVar.f();
                    } else {
                        i3 = gVar.f7729X.f();
                    }
                    f3 = (int) (f2 * 0.5f * ((float) i3));
                } else if (i4 == 0) {
                    f3 = c3 - d3;
                }
                f3 = Math.max(gVar2.f7781z, f3);
                int i5 = gVar2.f7707A;
                if (i5 > 0) {
                    f3 = Math.min(i5, f3);
                }
            }
            int i6 = d3 + ((int) ((f2 * ((float) ((c3 - d3) - f3))) + 0.5f));
            gVar2.setFinalVertical(i6, f3 + i6);
            g(i2 + 1, cVar, gVar2);
        }
    }

    public static void g(int i2, c cVar, g gVar) {
        boolean z2;
        C0821e eVar;
        C0821e eVar2;
        boolean z3;
        C0821e eVar3;
        C0821e eVar4;
        c cVar2 = cVar;
        g gVar2 = gVar;
        if (!gVar2.f7761p) {
            if (!(gVar2 instanceof h) && gVar2.s() && a(gVar2)) {
                h.A(gVar2, cVar2, new b.a());
            }
            C0821e d3 = gVar2.d(C0820d.f7687b);
            C0821e d4 = gVar2.d(C0820d.f7689d);
            int c3 = d3.c();
            int c4 = d4.c();
            HashSet hashSet = d3.f7694a;
            C0822f fVar = C0822f.f7704c;
            if (hashSet != null && d3.f7696c) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    C0821e eVar5 = (C0821e) it.next();
                    g gVar3 = eVar5.f7697d;
                    int i3 = i2 + 1;
                    boolean a3 = a(gVar3);
                    if (gVar3.s() && a3) {
                        h.A(gVar3, cVar2, new b.a());
                    }
                    C0821e eVar6 = gVar3.f7719M;
                    C0821e eVar7 = gVar3.f7720O;
                    if ((eVar5 != eVar6 || (eVar4 = eVar7.f7699f) == null || !eVar4.f7696c) && (eVar5 != eVar7 || (eVar3 = eVar6.f7699f) == null || !eVar3.f7696c)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    C0822f fVar2 = gVar3.f7728W[1];
                    if (fVar2 != fVar || a3) {
                        if (!gVar3.s()) {
                            if (eVar5 == eVar6 && eVar7.f7699f == null) {
                                int d5 = eVar6.d() + c3;
                                gVar3.setFinalVertical(d5, gVar3.f() + d5);
                                g(i3, cVar2, gVar3);
                            } else if (eVar5 == eVar7 && eVar6.f7699f == null) {
                                int d6 = c3 - eVar7.d();
                                gVar3.setFinalVertical(d6 - gVar3.f(), d6);
                                g(i3, cVar2, gVar3);
                            } else if (z3 && !gVar3.r()) {
                                e(i3, cVar2, gVar3);
                            }
                        }
                    } else if (fVar2 == fVar && gVar3.f7707A >= 0 && gVar3.f7781z >= 0) {
                        if ((gVar3.f7756m0 == 8 || (gVar3.f7771u == 0 && gVar3.f7733a0 == 0.0f)) && !gVar3.r() && !gVar3.f7715I && z3 && !gVar3.r()) {
                            f(i3, gVar2, cVar2, gVar3);
                        }
                    }
                }
            }
            if (!(gVar2 instanceof k)) {
                HashSet hashSet2 = d4.f7694a;
                if (hashSet2 != null && d4.f7696c) {
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        C0821e eVar8 = (C0821e) it2.next();
                        g gVar4 = eVar8.f7697d;
                        int i4 = i2 + 1;
                        boolean a4 = a(gVar4);
                        if (gVar4.s() && a4) {
                            h.A(gVar4, cVar2, new b.a());
                        }
                        C0821e eVar9 = gVar4.f7719M;
                        C0821e eVar10 = gVar4.f7720O;
                        if ((eVar8 != eVar9 || (eVar2 = eVar10.f7699f) == null || !eVar2.f7696c) && (eVar8 != eVar10 || (eVar = eVar9.f7699f) == null || !eVar.f7696c)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        C0822f fVar3 = gVar4.f7728W[1];
                        if (fVar3 != fVar || a4) {
                            if (!gVar4.s()) {
                                if (eVar8 == eVar9 && eVar10.f7699f == null) {
                                    int d7 = eVar9.d() + c4;
                                    gVar4.setFinalVertical(d7, gVar4.f() + d7);
                                    g(i4, cVar2, gVar4);
                                } else if (eVar8 == eVar10 && eVar9.f7699f == null) {
                                    int d8 = c4 - eVar10.d();
                                    gVar4.setFinalVertical(d8 - gVar4.f(), d8);
                                    g(i4, cVar2, gVar4);
                                } else if (z2 && !gVar4.r()) {
                                    e(i4, cVar2, gVar4);
                                }
                            }
                        } else if (fVar3 == fVar && gVar4.f7707A >= 0 && gVar4.f7781z >= 0) {
                            if ((gVar4.f7756m0 == 8 || (gVar4.f7771u == 0 && gVar4.f7733a0 == 0.0f)) && !gVar4.r() && !gVar4.f7715I && z2 && !gVar4.r()) {
                                f(i4, gVar2, cVar2, gVar4);
                            }
                        }
                    }
                }
                C0821e d9 = gVar2.d(C0820d.f7690e);
                if (d9.f7694a != null && d9.f7696c) {
                    int c5 = d9.c();
                    Iterator it3 = d9.f7694a.iterator();
                    while (it3.hasNext()) {
                        C0821e eVar11 = (C0821e) it3.next();
                        g gVar5 = eVar11.f7697d;
                        int i5 = i2 + 1;
                        boolean a5 = a(gVar5);
                        if (gVar5.s() && a5) {
                            h.A(gVar5, cVar2, new b.a());
                        }
                        if ((gVar5.f7728W[1] != fVar || a5) && !gVar5.s() && eVar11 == gVar5.f7721P) {
                            gVar5.setFinalBaseline(eVar11.d() + c5);
                            g(i5, cVar2, gVar5);
                        }
                    }
                }
                gVar2.markVerticalSolvingPassDone();
            }
        }
    }

    public static void solvingPass(h hVar, c cVar) {
        C0822f[] fVarArr = hVar.f7728W;
        C0822f fVar = fVarArr[0];
        C0822f fVar2 = fVarArr[1];
        hVar.resetFinalResolution();
        ArrayList arrayList = hVar.f7865z0;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((g) arrayList.get(i2)).resetFinalResolution();
        }
        boolean z2 = hVar.f7786E0;
        C0822f fVar3 = C0822f.f7702a;
        if (fVar == fVar3) {
            hVar.setFinalHorizontal(0, hVar.k());
        } else {
            hVar.setFinalLeft(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i3 = 0; i3 < size; i3++) {
            g gVar = (g) arrayList.get(i3);
            if (gVar instanceof k) {
                k kVar = (k) gVar;
                if (kVar.f7848D0 == 1) {
                    int i4 = kVar.f7845A0;
                    if (i4 != -1) {
                        kVar.setFinalValue(i4);
                    } else if (kVar.f7846B0 != -1 && hVar.t()) {
                        kVar.setFinalValue(hVar.k() - kVar.f7846B0);
                    } else if (hVar.t()) {
                        kVar.setFinalValue((int) ((kVar.f7850z0 * ((float) hVar.k())) + 0.5f));
                    }
                    z3 = true;
                }
            } else if ((gVar instanceof C0817a) && ((C0817a) gVar).y() == 0) {
                z4 = true;
            }
        }
        if (z3) {
            for (int i5 = 0; i5 < size; i5++) {
                g gVar2 = (g) arrayList.get(i5);
                if (gVar2 instanceof k) {
                    k kVar2 = (k) gVar2;
                    if (kVar2.f7848D0 == 1) {
                        b(0, cVar, kVar2, z2);
                    }
                }
            }
        }
        b(0, cVar, hVar, z2);
        if (z4) {
            for (int i6 = 0; i6 < size; i6++) {
                g gVar3 = (g) arrayList.get(i6);
                if (gVar3 instanceof C0817a) {
                    C0817a aVar = (C0817a) gVar3;
                    if (aVar.y() == 0 && aVar.x()) {
                        b(1, cVar, aVar, z2);
                    }
                }
            }
        }
        if (fVar2 == fVar3) {
            hVar.setFinalVertical(0, hVar.f());
        } else {
            hVar.setFinalTop(0);
        }
        boolean z5 = false;
        boolean z6 = false;
        for (int i7 = 0; i7 < size; i7++) {
            g gVar4 = (g) arrayList.get(i7);
            if (gVar4 instanceof k) {
                k kVar3 = (k) gVar4;
                if (kVar3.f7848D0 == 0) {
                    int i8 = kVar3.f7845A0;
                    if (i8 != -1) {
                        kVar3.setFinalValue(i8);
                    } else if (kVar3.f7846B0 != -1 && hVar.u()) {
                        kVar3.setFinalValue(hVar.f() - kVar3.f7846B0);
                    } else if (hVar.u()) {
                        kVar3.setFinalValue((int) ((kVar3.f7850z0 * ((float) hVar.f())) + 0.5f));
                    }
                    z5 = true;
                }
            } else if ((gVar4 instanceof C0817a) && ((C0817a) gVar4).y() == 1) {
                z6 = true;
            }
        }
        if (z5) {
            for (int i9 = 0; i9 < size; i9++) {
                g gVar5 = (g) arrayList.get(i9);
                if (gVar5 instanceof k) {
                    k kVar4 = (k) gVar5;
                    if (kVar4.f7848D0 == 0) {
                        g(1, cVar, kVar4);
                    }
                }
            }
        }
        g(0, cVar, hVar);
        if (z6) {
            for (int i10 = 0; i10 < size; i10++) {
                g gVar6 = (g) arrayList.get(i10);
                if (gVar6 instanceof C0817a) {
                    C0817a aVar2 = (C0817a) gVar6;
                    if (aVar2.y() == 1 && aVar2.x()) {
                        g(1, cVar, aVar2);
                    }
                }
            }
        }
        for (int i11 = 0; i11 < size; i11++) {
            g gVar7 = (g) arrayList.get(i11);
            if (gVar7.s() && a(gVar7)) {
                h.A(gVar7, cVar, f33a);
                if (!(gVar7 instanceof k)) {
                    b(0, cVar, gVar7, z2);
                    g(0, cVar, gVar7);
                } else if (((k) gVar7).f7848D0 == 0) {
                    g(0, cVar, gVar7);
                } else {
                    b(0, cVar, gVar7, z2);
                }
            }
        }
    }
}
