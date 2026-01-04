package z;

import java.util.ArrayList;
import java.util.HashMap;
import u.c;
import u.f;
import u.m;

public class k extends g {

    /* renamed from: A0  reason: collision with root package name */
    public int f7845A0 = -1;

    /* renamed from: B0  reason: collision with root package name */
    public int f7846B0 = -1;

    /* renamed from: C0  reason: collision with root package name */
    public C0821e f7847C0 = this.f7719M;

    /* renamed from: D0  reason: collision with root package name */
    public int f7848D0;

    /* renamed from: E0  reason: collision with root package name */
    public boolean f7849E0;

    /* renamed from: z0  reason: collision with root package name */
    public float f7850z0 = -1.0f;

    public k() {
        this.f7848D0 = 0;
        this.f7726U.clear();
        this.f7726U.add(this.f7847C0);
        int length = this.f7725T.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f7725T[i2] = this.f7847C0;
        }
    }

    public void addToSolver(f fVar, boolean z2) {
        boolean z3;
        h hVar = (h) this.f7729X;
        if (hVar != null) {
            C0821e d3 = hVar.d(C0820d.f7686a);
            C0821e d4 = hVar.d(C0820d.f7688c);
            g gVar = this.f7729X;
            C0822f fVar2 = C0822f.f7703b;
            boolean z4 = true;
            if (gVar == null || gVar.f7728W[0] != fVar2) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (this.f7848D0 == 0) {
                d3 = hVar.d(C0820d.f7687b);
                d4 = hVar.d(C0820d.f7689d);
                g gVar2 = this.f7729X;
                if (gVar2 == null || gVar2.f7728W[1] != fVar2) {
                    z4 = false;
                }
                z3 = z4;
            }
            if (this.f7849E0) {
                C0821e eVar = this.f7847C0;
                if (eVar.f7696c) {
                    m f2 = fVar.f(eVar);
                    fVar.addEquality(f2, this.f7847C0.c());
                    if (this.f7845A0 != -1) {
                        if (z3) {
                            fVar.addGreaterThan(fVar.f(d4), f2, 0, 5);
                        }
                    } else if (this.f7846B0 != -1 && z3) {
                        m f3 = fVar.f(d4);
                        fVar.addGreaterThan(f2, fVar.f(d3), 0, 5);
                        fVar.addGreaterThan(f3, f2, 0, 5);
                    }
                    this.f7849E0 = false;
                    return;
                }
            }
            if (this.f7845A0 != -1) {
                m f4 = fVar.f(this.f7847C0);
                fVar.b(f4, fVar.f(d3), this.f7845A0, 8);
                if (z3) {
                    fVar.addGreaterThan(fVar.f(d4), f4, 0, 5);
                }
            } else if (this.f7846B0 != -1) {
                m f5 = fVar.f(this.f7847C0);
                m f6 = fVar.f(d4);
                fVar.b(f5, f6, -this.f7846B0, 8);
                if (z3) {
                    fVar.addGreaterThan(f5, fVar.f(d3), 0, 5);
                    fVar.addGreaterThan(f6, f5, 0, 5);
                }
            } else if (this.f7850z0 != -1.0f) {
                m f7 = fVar.f(this.f7847C0);
                m f8 = fVar.f(d4);
                float f9 = this.f7850z0;
                c g2 = fVar.g();
                g2.f6940d.put(f7, -1.0f);
                g2.f6940d.put(f8, f9);
                fVar.addConstraint(g2);
            }
        }
    }

    public final boolean b() {
        return true;
    }

    public void copy(g gVar, HashMap<g, g> hashMap) {
        super.copy(gVar, hashMap);
        k kVar = (k) gVar;
        this.f7850z0 = kVar.f7850z0;
        this.f7845A0 = kVar.f7845A0;
        this.f7846B0 = kVar.f7846B0;
        setOrientation(kVar.f7848D0);
    }

    public void cyclePosition() {
        if (this.f7845A0 != -1) {
            float l2 = ((float) l()) / ((float) this.f7729X.k());
            if (this.f7848D0 == 0) {
                l2 = ((float) m()) / ((float) this.f7729X.f());
            }
            setGuidePercent(l2);
        } else if (this.f7850z0 != -1.0f) {
            int k2 = this.f7729X.k() - l();
            if (this.f7848D0 == 0) {
                k2 = this.f7729X.f() - m();
            }
            setGuideEnd(k2);
        } else if (this.f7846B0 != -1) {
            int l3 = l();
            if (this.f7848D0 == 0) {
                l3 = m();
            }
            setGuideBegin(l3);
        }
    }

    public final C0821e d(C0820d dVar) {
        int ordinal = dVar.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        return null;
                    }
                }
            }
            if (this.f7848D0 == 0) {
                return this.f7847C0;
            }
            return null;
        }
        if (this.f7848D0 == 1) {
            return this.f7847C0;
        }
        return null;
    }

    public void setFinalValue(int i2) {
        this.f7847C0.setFinalValue(i2);
        this.f7849E0 = true;
    }

    public void setGuideBegin(int i2) {
        if (i2 > -1) {
            this.f7850z0 = -1.0f;
            this.f7845A0 = i2;
            this.f7846B0 = -1;
        }
    }

    public void setGuideEnd(int i2) {
        if (i2 > -1) {
            this.f7850z0 = -1.0f;
            this.f7845A0 = -1;
            this.f7846B0 = i2;
        }
    }

    public void setGuidePercent(int i2) {
        setGuidePercent(((float) i2) / 100.0f);
    }

    public void setOrientation(int i2) {
        if (this.f7848D0 != i2) {
            this.f7848D0 = i2;
            ArrayList arrayList = this.f7726U;
            arrayList.clear();
            if (this.f7848D0 == 1) {
                this.f7847C0 = this.f7718L;
            } else {
                this.f7847C0 = this.f7719M;
            }
            arrayList.add(this.f7847C0);
            C0821e[] eVarArr = this.f7725T;
            int length = eVarArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                eVarArr[i3] = this.f7847C0;
            }
        }
    }

    public final boolean t() {
        return this.f7849E0;
    }

    public final boolean u() {
        return this.f7849E0;
    }

    public void updateFromSolver(f fVar, boolean z2) {
        if (this.f7729X != null) {
            C0821e eVar = this.f7847C0;
            fVar.getClass();
            int j2 = f.j(eVar);
            if (this.f7848D0 == 1) {
                setX(j2);
                setY(0);
                setHeight(this.f7729X.f());
                setWidth(0);
                return;
            }
            setX(0);
            setY(j2);
            setWidth(this.f7729X.k());
            setHeight(0);
        }
    }

    public void setGuidePercent(float f2) {
        if (f2 > -1.0f) {
            this.f7850z0 = f2;
            this.f7845A0 = -1;
            this.f7846B0 = -1;
        }
    }

    public void setMinimumPosition(int i2) {
    }
}
