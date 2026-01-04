package z;

import A.k;
import A.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import u.d;
import u.l;
import u.m;

/* renamed from: z.e  reason: case insensitive filesystem */
public class C0821e {

    /* renamed from: a  reason: collision with root package name */
    public HashSet f7694a = null;

    /* renamed from: b  reason: collision with root package name */
    public int f7695b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7696c;

    /* renamed from: d  reason: collision with root package name */
    public final g f7697d;

    /* renamed from: e  reason: collision with root package name */
    public final C0820d f7698e;

    /* renamed from: f  reason: collision with root package name */
    public C0821e f7699f;

    /* renamed from: g  reason: collision with root package name */
    public int f7700g = 0;
    public int h = Integer.MIN_VALUE;

    /* renamed from: i  reason: collision with root package name */
    public m f7701i;

    public C0821e(g gVar, C0820d dVar) {
        this.f7697d = gVar;
        this.f7698e = dVar;
    }

    public final void a(C0821e eVar, int i2) {
        b(eVar, i2, Integer.MIN_VALUE, false);
    }

    public final boolean b(C0821e eVar, int i2, int i3, boolean z2) {
        if (eVar == null) {
            reset();
            return true;
        } else if (!z2 && !h(eVar)) {
            return false;
        } else {
            this.f7699f = eVar;
            if (eVar.f7694a == null) {
                eVar.f7694a = new HashSet();
            }
            HashSet hashSet = this.f7699f.f7694a;
            if (hashSet != null) {
                hashSet.add(this);
            }
            this.f7700g = i2;
            this.h = i3;
            return true;
        }
    }

    public final int c() {
        if (!this.f7696c) {
            return 0;
        }
        return this.f7695b;
    }

    public void copyFrom(C0821e eVar, HashMap<g, g> hashMap) {
        HashSet hashSet;
        C0821e eVar2 = this.f7699f;
        if (!(eVar2 == null || (hashSet = eVar2.f7694a) == null)) {
            hashSet.remove(this);
        }
        C0821e eVar3 = eVar.f7699f;
        if (eVar3 != null) {
            this.f7699f = hashMap.get(eVar3.f7697d).d(eVar3.f7698e);
        } else {
            this.f7699f = null;
        }
        C0821e eVar4 = this.f7699f;
        if (eVar4 != null) {
            if (eVar4.f7694a == null) {
                eVar4.f7694a = new HashSet();
            }
            this.f7699f.f7694a.add(this);
        }
        this.f7700g = eVar.f7700g;
        this.h = eVar.h;
    }

    public final int d() {
        C0821e eVar;
        if (this.f7697d.f7756m0 == 8) {
            return 0;
        }
        int i2 = this.h;
        if (i2 == Integer.MIN_VALUE || (eVar = this.f7699f) == null || eVar.f7697d.f7756m0 != 8) {
            return this.f7700g;
        }
        return i2;
    }

    public final C0821e e() {
        C0820d dVar = this.f7698e;
        int ordinal = dVar.ordinal();
        g gVar = this.f7697d;
        switch (ordinal) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return gVar.N;
            case 2:
                return gVar.f7720O;
            case 3:
                return gVar.f7718L;
            case 4:
                return gVar.f7719M;
            default:
                throw new AssertionError(dVar.name());
        }
    }

    public final boolean f() {
        HashSet hashSet = this.f7694a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((C0821e) it.next()).e().g()) {
                return true;
            }
        }
        return false;
    }

    public void findDependents(int i2, ArrayList<r> arrayList, r rVar) {
        HashSet hashSet = this.f7694a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                k.a(((C0821e) it.next()).f7697d, i2, arrayList, rVar);
            }
        }
    }

    public final boolean g() {
        if (this.f7699f != null) {
            return true;
        }
        return false;
    }

    public final boolean h(C0821e eVar) {
        boolean z2;
        boolean z3;
        if (eVar == null) {
            return false;
        }
        C0820d dVar = C0820d.f7690e;
        C0820d dVar2 = this.f7698e;
        g gVar = eVar.f7697d;
        C0820d dVar3 = eVar.f7698e;
        if (dVar3 != dVar2) {
            int ordinal = dVar2.ordinal();
            C0820d dVar4 = C0820d.f7688c;
            C0820d dVar5 = C0820d.f7686a;
            C0820d dVar6 = C0820d.h;
            C0820d dVar7 = C0820d.f7692g;
            switch (ordinal) {
                case 0:
                case 7:
                case 8:
                    return false;
                case 1:
                case 3:
                    if (dVar3 == dVar5 || dVar3 == dVar4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!(gVar instanceof k)) {
                        return z2;
                    }
                    if (z2 || dVar3 == dVar7) {
                        return true;
                    }
                    return false;
                case 2:
                case 4:
                    if (dVar3 == C0820d.f7687b || dVar3 == C0820d.f7689d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!(gVar instanceof k)) {
                        return z3;
                    }
                    if (z3 || dVar3 == dVar6) {
                        return true;
                    }
                    return false;
                case 5:
                    if (dVar3 == dVar5 || dVar3 == dVar4) {
                        return false;
                    }
                    return true;
                case 6:
                    if (dVar3 == dVar || dVar3 == dVar7 || dVar3 == dVar6) {
                        return false;
                    }
                    return true;
                default:
                    throw new AssertionError(dVar2.name());
            }
        } else if (dVar2 != dVar || (gVar.f7713G && this.f7697d.f7713G)) {
            return true;
        } else {
            return false;
        }
    }

    public void reset() {
        HashSet hashSet;
        C0821e eVar = this.f7699f;
        if (!(eVar == null || (hashSet = eVar.f7694a) == null)) {
            hashSet.remove(this);
            if (this.f7699f.f7694a.size() == 0) {
                this.f7699f.f7694a = null;
            }
        }
        this.f7694a = null;
        this.f7699f = null;
        this.f7700g = 0;
        this.h = Integer.MIN_VALUE;
        this.f7696c = false;
        this.f7695b = 0;
    }

    public void resetFinalResolution() {
        this.f7696c = false;
        this.f7695b = 0;
    }

    public void resetSolverVariable(d dVar) {
        m mVar = this.f7701i;
        if (mVar == null) {
            this.f7701i = new m(l.f6977a, (String) null);
        } else {
            mVar.reset();
        }
    }

    public void setFinalValue(int i2) {
        this.f7695b = i2;
        this.f7696c = true;
    }

    public void setGoneMargin(int i2) {
        if (g()) {
            this.h = i2;
        }
    }

    public void setMargin(int i2) {
        if (g()) {
            this.f7700g = i2;
        }
    }

    public final String toString() {
        return this.f7697d.f7760o0 + ":" + this.f7698e.toString();
    }
}
