package u;

import java.util.ArrayList;

public class c implements e {

    /* renamed from: a  reason: collision with root package name */
    public m f6937a = null;

    /* renamed from: b  reason: collision with root package name */
    public float f6938b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f6939c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final b f6940d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6941e = false;

    public c() {
    }

    public m a(boolean[] zArr) {
        return f(zArr, (m) null);
    }

    public void addError(m mVar) {
        int i2 = mVar.f6986e;
        float f2 = 1.0f;
        if (i2 != 1) {
            if (i2 == 2) {
                f2 = 1000.0f;
            } else if (i2 == 3) {
                f2 = 1000000.0f;
            } else if (i2 == 4) {
                f2 = 1.0E9f;
            } else if (i2 == 5) {
                f2 = 1.0E12f;
            }
        }
        this.f6940d.put(mVar, f2);
    }

    public final void b(f fVar, int i2) {
        this.f6940d.put(fVar.e(i2, "ep"), 1.0f);
        this.f6940d.put(fVar.e(i2, "em"), -1.0f);
    }

    public final void c(m mVar, m mVar2, m mVar3, int i2) {
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z2 = true;
            }
            this.f6938b = (float) i2;
        }
        if (!z2) {
            this.f6940d.put(mVar, -1.0f);
            this.f6940d.put(mVar2, 1.0f);
            this.f6940d.put(mVar3, 1.0f);
            return;
        }
        this.f6940d.put(mVar, 1.0f);
        this.f6940d.put(mVar2, -1.0f);
        this.f6940d.put(mVar3, -1.0f);
    }

    public void clear() {
        this.f6940d.clear();
        this.f6937a = null;
        this.f6938b = 0.0f;
    }

    public final void d(m mVar, m mVar2, m mVar3, int i2) {
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z2 = true;
            }
            this.f6938b = (float) i2;
        }
        if (!z2) {
            this.f6940d.put(mVar, -1.0f);
            this.f6940d.put(mVar2, 1.0f);
            this.f6940d.put(mVar3, -1.0f);
            return;
        }
        this.f6940d.put(mVar, 1.0f);
        this.f6940d.put(mVar2, -1.0f);
        this.f6940d.put(mVar3, 1.0f);
    }

    public boolean e() {
        if (this.f6937a == null && this.f6938b == 0.0f && this.f6940d.g() == 0) {
            return true;
        }
        return false;
    }

    public final m f(boolean[] zArr, m mVar) {
        l lVar;
        int g2 = this.f6940d.g();
        m mVar2 = null;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < g2; i2++) {
            float a3 = this.f6940d.a(i2);
            if (a3 < 0.0f) {
                m d3 = this.f6940d.d(i2);
                if ((zArr == null || !zArr[d3.f6984c]) && d3 != mVar && (((lVar = d3.f6990j) == l.f6978b || lVar == l.f6979c) && a3 < f2)) {
                    f2 = a3;
                    mVar2 = d3;
                }
            }
        }
        return mVar2;
    }

    public final void g(m mVar) {
        m mVar2 = this.f6937a;
        if (mVar2 != null) {
            this.f6940d.put(mVar2, -1.0f);
            this.f6937a.f6985d = -1;
            this.f6937a = null;
        }
        float e2 = this.f6940d.e(mVar, true) * -1.0f;
        this.f6937a = mVar;
        if (e2 != 1.0f) {
            this.f6938b /= e2;
            this.f6940d.divideByAmount(e2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0047, code lost:
        r7 = r10.f6940d.a(r3);
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0082  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String h() {
        /*
            r10 = this;
            u.m r0 = r10.f6937a
            if (r0 != 0) goto L_0x0007
            java.lang.String r0 = "0"
            goto L_0x0017
        L_0x0007:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            u.m r1 = r10.f6937a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L_0x0017:
            java.lang.String r1 = " = "
            java.lang.String r0 = I.c.k(r0, r1)
            float r1 = r10.f6938b
            r2 = 1
            r3 = 0
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x0035
            java.lang.StringBuilder r0 = I.c.n(r0)
            float r1 = r10.f6938b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            goto L_0x0036
        L_0x0035:
            r1 = 0
        L_0x0036:
            u.b r5 = r10.f6940d
            int r5 = r5.g()
        L_0x003c:
            if (r3 >= r5) goto L_0x009d
            u.b r6 = r10.f6940d
            u.m r6 = r6.d(r3)
            if (r6 != 0) goto L_0x0047
            goto L_0x009a
        L_0x0047:
            u.b r7 = r10.f6940d
            float r7 = r7.a(r3)
            int r8 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r8 != 0) goto L_0x0052
            goto L_0x009a
        L_0x0052:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L_0x0067
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 >= 0) goto L_0x0077
            java.lang.String r1 = "- "
            java.lang.String r0 = I.c.k(r0, r1)
        L_0x0064:
            float r7 = r7 * r9
            goto L_0x0077
        L_0x0067:
            if (r8 <= 0) goto L_0x0070
            java.lang.String r1 = " + "
            java.lang.String r0 = I.c.k(r0, r1)
            goto L_0x0077
        L_0x0070:
            java.lang.String r1 = " - "
            java.lang.String r0 = I.c.k(r0, r1)
            goto L_0x0064
        L_0x0077:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x0082
            java.lang.String r0 = I.c.k(r0, r6)
            goto L_0x0099
        L_0x0082:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L_0x0099:
            r1 = 1
        L_0x009a:
            int r3 = r3 + 1
            goto L_0x003c
        L_0x009d:
            if (r1 != 0) goto L_0x00a5
            java.lang.String r1 = "0.0"
            java.lang.String r0 = I.c.k(r0, r1)
        L_0x00a5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u.c.h():java.lang.String");
    }

    public void initFromRow(e eVar) {
        if (eVar instanceof c) {
            c cVar = (c) eVar;
            this.f6937a = null;
            this.f6940d.clear();
            for (int i2 = 0; i2 < cVar.f6940d.g(); i2++) {
                this.f6940d.add(cVar.f6940d.d(i2), cVar.f6940d.a(i2), true);
            }
        }
    }

    public void reset() {
        this.f6937a = null;
        this.f6940d.clear();
        this.f6938b = 0.0f;
        this.f6941e = false;
    }

    public String toString() {
        return h();
    }

    public void updateFromFinalVariable(f fVar, m mVar, boolean z2) {
        if (mVar != null && mVar.f6988g) {
            float c3 = this.f6940d.c(mVar);
            this.f6938b = (mVar.f6987f * c3) + this.f6938b;
            this.f6940d.e(mVar, z2);
            if (z2) {
                mVar.removeFromRow(this);
            }
            if (this.f6940d.g() == 0) {
                this.f6941e = true;
                fVar.f6948b = true;
            }
        }
    }

    public void updateFromRow(f fVar, c cVar, boolean z2) {
        float f2 = this.f6940d.f(cVar, z2);
        this.f6938b = (cVar.f6938b * f2) + this.f6938b;
        if (z2) {
            cVar.f6937a.removeFromRow(this);
        }
        if (this.f6937a != null && this.f6940d.g() == 0) {
            this.f6941e = true;
            fVar.f6948b = true;
        }
    }

    public void updateFromSynonymVariable(f fVar, m mVar, boolean z2) {
        if (mVar != null && mVar.f6994n) {
            float c3 = this.f6940d.c(mVar);
            this.f6938b = (mVar.f6996p * c3) + this.f6938b;
            this.f6940d.e(mVar, z2);
            if (z2) {
                mVar.removeFromRow(this);
            }
            this.f6940d.add(fVar.f6958m.f6944c[mVar.f6995o], c3, z2);
            if (this.f6940d.g() == 0) {
                this.f6941e = true;
                fVar.f6948b = true;
            }
        }
    }

    public void updateFromSystem(f fVar) {
        ArrayList arrayList;
        if (fVar.f6953g.length != 0) {
            boolean z2 = false;
            while (!z2) {
                int g2 = this.f6940d.g();
                int i2 = 0;
                while (true) {
                    arrayList = this.f6939c;
                    if (i2 >= g2) {
                        break;
                    }
                    m d3 = this.f6940d.d(i2);
                    if (d3.f6985d != -1 || d3.f6988g || d3.f6994n) {
                        arrayList.add(d3);
                    }
                    i2++;
                }
                int size = arrayList.size();
                if (size > 0) {
                    for (int i3 = 0; i3 < size; i3++) {
                        m mVar = (m) arrayList.get(i3);
                        if (mVar.f6988g) {
                            updateFromFinalVariable(fVar, mVar, true);
                        } else if (mVar.f6994n) {
                            updateFromSynonymVariable(fVar, mVar, true);
                        } else {
                            updateFromRow(fVar, fVar.f6953g[mVar.f6985d], true);
                        }
                    }
                    arrayList.clear();
                } else {
                    z2 = true;
                }
            }
            if (this.f6937a != null && this.f6940d.g() == 0) {
                this.f6941e = true;
                fVar.f6948b = true;
            }
        }
    }

    public c(d dVar) {
        this.f6940d = new C0729a(this, dVar);
    }
}
