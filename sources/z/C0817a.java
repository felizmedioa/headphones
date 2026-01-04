package z;

import I.c;
import java.util.HashMap;
import u.f;
import u.m;

/* renamed from: z.a  reason: case insensitive filesystem */
public class C0817a extends m {

    /* renamed from: B0  reason: collision with root package name */
    public int f7666B0 = 0;

    /* renamed from: C0  reason: collision with root package name */
    public boolean f7667C0 = true;

    /* renamed from: D0  reason: collision with root package name */
    public int f7668D0 = 0;

    /* renamed from: E0  reason: collision with root package name */
    public boolean f7669E0 = false;

    public C0817a() {
    }

    public void addToSolver(f fVar, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        int i3;
        int i4;
        f fVar2 = fVar;
        C0821e[] eVarArr = this.f7725T;
        C0821e eVar = this.f7718L;
        eVarArr[0] = eVar;
        C0821e eVar2 = this.f7719M;
        eVarArr[2] = eVar2;
        C0821e eVar3 = this.N;
        eVarArr[1] = eVar3;
        C0821e eVar4 = this.f7720O;
        eVarArr[3] = eVar4;
        for (C0821e eVar5 : eVarArr) {
            eVar5.f7701i = fVar2.f(eVar5);
        }
        int i5 = this.f7666B0;
        if (i5 >= 0 && i5 < 4) {
            C0821e eVar6 = eVarArr[i5];
            if (!this.f7669E0) {
                x();
            }
            if (this.f7669E0) {
                this.f7669E0 = false;
                int i6 = this.f7666B0;
                if (i6 == 0 || i6 == 1) {
                    fVar2.addEquality(eVar.f7701i, this.f7737c0);
                    fVar2.addEquality(eVar3.f7701i, this.f7737c0);
                } else if (i6 == 2 || i6 == 3) {
                    fVar2.addEquality(eVar2.f7701i, this.f7739d0);
                    fVar2.addEquality(eVar4.f7701i, this.f7739d0);
                }
            } else {
                int i7 = 0;
                while (true) {
                    if (i7 >= this.f7851A0) {
                        z3 = false;
                        break;
                    }
                    g gVar = this.f7852z0[i7];
                    if (this.f7667C0 || gVar.b()) {
                        int i8 = this.f7666B0;
                        C0822f fVar3 = C0822f.f7704c;
                        if (((i8 == 0 || i8 == 1) && gVar.f7728W[0] == fVar3 && gVar.f7718L.f7699f != null && gVar.N.f7699f != null) || ((i8 == 2 || i8 == 3) && gVar.f7728W[1] == fVar3 && gVar.f7719M.f7699f != null && gVar.f7720O.f7699f != null)) {
                            z3 = true;
                        }
                    }
                    i7++;
                }
                z3 = true;
                if (eVar.f() || eVar3.f()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (eVar2.f() || eVar4.f()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z3 || (((i4 = this.f7666B0) != 0 || !z4) && ((i4 != 2 || !z5) && ((i4 != 1 || !z4) && (i4 != 3 || !z5))))) {
                    i2 = 4;
                } else {
                    i2 = 5;
                }
                for (int i9 = 0; i9 < this.f7851A0; i9++) {
                    g gVar2 = this.f7852z0[i9];
                    if (this.f7667C0 || gVar2.b()) {
                        m f2 = fVar2.f(gVar2.f7725T[this.f7666B0]);
                        int i10 = this.f7666B0;
                        C0821e eVar7 = gVar2.f7725T[i10];
                        eVar7.f7701i = f2;
                        C0821e eVar8 = eVar7.f7699f;
                        if (eVar8 == null || eVar8.f7697d != this) {
                            i3 = 0;
                        } else {
                            i3 = eVar7.f7700g;
                        }
                        if (i10 == 0 || i10 == 2) {
                            fVar2.addLowerBarrier(eVar6.f7701i, f2, this.f7668D0 - i3, z3);
                        } else {
                            fVar2.addGreaterBarrier(eVar6.f7701i, f2, this.f7668D0 + i3, z3);
                        }
                        fVar2.b(eVar6.f7701i, f2, this.f7668D0 + i3, i2);
                    }
                }
                int i11 = this.f7666B0;
                if (i11 == 0) {
                    fVar2.b(eVar3.f7701i, eVar.f7701i, 0, 8);
                    fVar2.b(eVar.f7701i, this.f7729X.N.f7701i, 0, 4);
                    fVar2.b(eVar.f7701i, this.f7729X.f7718L.f7701i, 0, 0);
                } else if (i11 == 1) {
                    fVar2.b(eVar.f7701i, eVar3.f7701i, 0, 8);
                    fVar2.b(eVar.f7701i, this.f7729X.f7718L.f7701i, 0, 4);
                    fVar2.b(eVar.f7701i, this.f7729X.N.f7701i, 0, 0);
                } else if (i11 == 2) {
                    fVar2.b(eVar4.f7701i, eVar2.f7701i, 0, 8);
                    fVar2.b(eVar2.f7701i, this.f7729X.f7720O.f7701i, 0, 4);
                    fVar2.b(eVar2.f7701i, this.f7729X.f7719M.f7701i, 0, 0);
                } else if (i11 == 3) {
                    fVar2.b(eVar2.f7701i, eVar4.f7701i, 0, 8);
                    fVar2.b(eVar2.f7701i, this.f7729X.f7719M.f7701i, 0, 4);
                    fVar2.b(eVar2.f7701i, this.f7729X.f7720O.f7701i, 0, 0);
                }
            }
        }
    }

    public final boolean b() {
        return true;
    }

    public void copy(g gVar, HashMap<g, g> hashMap) {
        super.copy(gVar, hashMap);
        C0817a aVar = (C0817a) gVar;
        this.f7666B0 = aVar.f7666B0;
        this.f7667C0 = aVar.f7667C0;
        this.f7668D0 = aVar.f7668D0;
    }

    public void setAllowsGoneWidget(boolean z2) {
        this.f7667C0 = z2;
    }

    public void setBarrierType(int i2) {
        this.f7666B0 = i2;
    }

    public void setMargin(int i2) {
        this.f7668D0 = i2;
    }

    public final boolean t() {
        return this.f7669E0;
    }

    public final String toString() {
        String m2 = c.m(new StringBuilder("[Barrier] "), this.f7760o0, " {");
        for (int i2 = 0; i2 < this.f7851A0; i2++) {
            g gVar = this.f7852z0[i2];
            if (i2 > 0) {
                m2 = c.k(m2, ", ");
            }
            StringBuilder n2 = c.n(m2);
            n2.append(gVar.f7760o0);
            m2 = n2.toString();
        }
        return c.k(m2, "}");
    }

    public final boolean u() {
        return this.f7669E0;
    }

    public final boolean x() {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        boolean z2 = true;
        while (true) {
            i2 = this.f7851A0;
            if (i5 >= i2) {
                break;
            }
            g gVar = this.f7852z0[i5];
            if ((this.f7667C0 || gVar.b()) && ((((i3 = this.f7666B0) == 0 || i3 == 1) && !gVar.t()) || (((i4 = this.f7666B0) == 2 || i4 == 3) && !gVar.u()))) {
                z2 = false;
            }
            i5++;
        }
        if (!z2 || i2 <= 0) {
            return false;
        }
        int i6 = 0;
        boolean z3 = false;
        for (int i7 = 0; i7 < this.f7851A0; i7++) {
            g gVar2 = this.f7852z0[i7];
            if (this.f7667C0 || gVar2.b()) {
                C0820d dVar = C0820d.f7689d;
                C0820d dVar2 = C0820d.f7687b;
                C0820d dVar3 = C0820d.f7688c;
                C0820d dVar4 = C0820d.f7686a;
                if (!z3) {
                    int i8 = this.f7666B0;
                    if (i8 == 0) {
                        i6 = gVar2.d(dVar4).c();
                    } else if (i8 == 1) {
                        i6 = gVar2.d(dVar3).c();
                    } else if (i8 == 2) {
                        i6 = gVar2.d(dVar2).c();
                    } else if (i8 == 3) {
                        i6 = gVar2.d(dVar).c();
                    }
                    z3 = true;
                }
                int i9 = this.f7666B0;
                if (i9 == 0) {
                    i6 = Math.min(i6, gVar2.d(dVar4).c());
                } else if (i9 == 1) {
                    i6 = Math.max(i6, gVar2.d(dVar3).c());
                } else if (i9 == 2) {
                    i6 = Math.min(i6, gVar2.d(dVar2).c());
                } else if (i9 == 3) {
                    i6 = Math.max(i6, gVar2.d(dVar).c());
                }
            }
        }
        int i10 = i6 + this.f7668D0;
        int i11 = this.f7666B0;
        if (i11 == 0 || i11 == 1) {
            setFinalHorizontal(i10, i10);
        } else {
            setFinalVertical(i10, i10);
        }
        this.f7669E0 = true;
        return true;
    }

    public final int y() {
        int i2 = this.f7666B0;
        if (i2 == 0 || i2 == 1) {
            return 0;
        }
        if (i2 == 2 || i2 == 3) {
            return 1;
        }
        return -1;
    }

    public C0817a(String str) {
        setDebugName(str);
    }
}
