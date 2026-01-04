package u;

import I.c;
import java.util.Arrays;
import z.C0820d;
import z.C0821e;
import z.g;

public class f {

    /* renamed from: q  reason: collision with root package name */
    public static boolean f6945q = false;

    /* renamed from: r  reason: collision with root package name */
    public static g f6946r;

    /* renamed from: a  reason: collision with root package name */
    public int f6947a = 1000;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6948b = false;

    /* renamed from: c  reason: collision with root package name */
    public int f6949c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final k f6950d;

    /* renamed from: e  reason: collision with root package name */
    public int f6951e = 32;

    /* renamed from: f  reason: collision with root package name */
    public int f6952f = 32;

    /* renamed from: g  reason: collision with root package name */
    public c[] f6953g = new c[32];
    public boolean h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean[] f6954i = new boolean[32];

    /* renamed from: j  reason: collision with root package name */
    public int f6955j = 1;

    /* renamed from: k  reason: collision with root package name */
    public int f6956k = 0;

    /* renamed from: l  reason: collision with root package name */
    public int f6957l = 32;

    /* renamed from: m  reason: collision with root package name */
    public final d f6958m;

    /* renamed from: n  reason: collision with root package name */
    public m[] f6959n = new m[1000];

    /* renamed from: o  reason: collision with root package name */
    public int f6960o = 0;

    /* renamed from: p  reason: collision with root package name */
    public c f6961p;

    public f() {
        n();
        d dVar = new d();
        this.f6958m = dVar;
        this.f6950d = new k(dVar);
        this.f6961p = new c(dVar);
    }

    public static int j(Object obj) {
        m mVar = ((C0821e) obj).f7701i;
        if (mVar != null) {
            return (int) (mVar.f6987f + 0.5f);
        }
        return 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: u.m} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final u.m a(u.l r6, java.lang.String r7) {
        /*
            r5 = this;
            u.d r0 = r5.f6958m
            u.i r0 = r0.f6943b
            int r1 = r0.f6971b
            r2 = 0
            if (r1 <= 0) goto L_0x0014
            int r1 = r1 + -1
            java.lang.Object[] r3 = r0.f6970a
            r4 = r3[r1]
            r3[r1] = r2
            r0.f6971b = r1
            r2 = r4
        L_0x0014:
            u.m r2 = (u.m) r2
            if (r2 != 0) goto L_0x0021
            u.m r2 = new u.m
            r2.<init>((u.l) r6, (java.lang.String) r7)
            r2.setType(r6, r7)
            goto L_0x0027
        L_0x0021:
            r2.reset()
            r2.setType(r6, r7)
        L_0x0027:
            int r6 = r5.f6960o
            int r7 = r5.f6947a
            if (r6 < r7) goto L_0x003b
            int r7 = r7 * 2
            r5.f6947a = r7
            u.m[] r6 = r5.f6959n
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r7)
            u.m[] r6 = (u.m[]) r6
            r5.f6959n = r6
        L_0x003b:
            u.m[] r6 = r5.f6959n
            int r7 = r5.f6960o
            int r0 = r7 + 1
            r5.f6960o = r0
            r6[r7] = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: u.f.a(u.l, java.lang.String):u.m");
    }

    public void addCenterPoint(g gVar, g gVar2, float f2, int i2) {
        g gVar3 = gVar;
        g gVar4 = gVar2;
        C0820d dVar = C0820d.f7686a;
        m f3 = f(gVar3.d(dVar));
        C0820d dVar2 = C0820d.f7687b;
        m f4 = f(gVar3.d(dVar2));
        C0820d dVar3 = C0820d.f7688c;
        m f5 = f(gVar3.d(dVar3));
        C0820d dVar4 = C0820d.f7689d;
        m f6 = f(gVar3.d(dVar4));
        m f7 = f(gVar4.d(dVar));
        m f8 = f(gVar4.d(dVar2));
        m f9 = f(gVar4.d(dVar3));
        m f10 = f(gVar4.d(dVar4));
        c g2 = g();
        double d3 = (double) f2;
        double d4 = (double) i2;
        g2.f6940d.put(f8, 0.5f);
        g2.f6940d.put(f10, 0.5f);
        g2.f6940d.put(f4, -0.5f);
        g2.f6940d.put(f6, -0.5f);
        g2.f6938b = -((float) (Math.sin(d3) * d4));
        addConstraint(g2);
        c g3 = g();
        g3.f6940d.put(f7, 0.5f);
        g3.f6940d.put(f9, 0.5f);
        g3.f6940d.put(f3, -0.5f);
        g3.f6940d.put(f5, -0.5f);
        g3.f6938b = -((float) (Math.cos(d3) * d4));
        addConstraint(g3);
    }

    public void addCentering(m mVar, m mVar2, int i2, float f2, m mVar3, m mVar4, int i3, int i4) {
        c g2 = g();
        if (mVar2 == mVar3) {
            g2.f6940d.put(mVar, 1.0f);
            g2.f6940d.put(mVar4, 1.0f);
            g2.f6940d.put(mVar2, -2.0f);
        } else if (f2 == 0.5f) {
            g2.f6940d.put(mVar, 1.0f);
            g2.f6940d.put(mVar2, -1.0f);
            g2.f6940d.put(mVar3, -1.0f);
            g2.f6940d.put(mVar4, 1.0f);
            if (i2 > 0 || i3 > 0) {
                g2.f6938b = (float) ((-i2) + i3);
            }
        } else if (f2 <= 0.0f) {
            g2.f6940d.put(mVar, -1.0f);
            g2.f6940d.put(mVar2, 1.0f);
            g2.f6938b = (float) i2;
        } else if (f2 >= 1.0f) {
            g2.f6940d.put(mVar4, -1.0f);
            g2.f6940d.put(mVar3, 1.0f);
            g2.f6938b = (float) (-i3);
        } else {
            float f3 = 1.0f - f2;
            g2.f6940d.put(mVar, f3 * 1.0f);
            g2.f6940d.put(mVar2, f3 * -1.0f);
            g2.f6940d.put(mVar3, -1.0f * f2);
            g2.f6940d.put(mVar4, 1.0f * f2);
            if (i2 > 0 || i3 > 0) {
                g2.f6938b = (((float) i3) * f2) + (((float) (-i2)) * f3);
            }
        }
        if (i4 != 8) {
            g2.b(this, i4);
        }
        addConstraint(g2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0063, code lost:
        if (r4.f6993m <= 1) goto L_0x0065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0067, code lost:
        r11 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0071, code lost:
        if (r4.f6993m <= 1) goto L_0x0065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0088, code lost:
        if (r4.f6993m <= 1) goto L_0x008a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x008c, code lost:
        r13 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0096, code lost:
        if (r4.f6993m <= 1) goto L_0x008a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0123  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void addConstraint(u.c r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            if (r1 != 0) goto L_0x0008
            goto L_0x0135
        L_0x0008:
            int r2 = r0.f6956k
            r3 = 1
            int r2 = r2 + r3
            int r4 = r0.f6957l
            if (r2 >= r4) goto L_0x0017
            int r2 = r0.f6955j
            int r2 = r2 + r3
            int r4 = r0.f6952f
            if (r2 < r4) goto L_0x001a
        L_0x0017:
            r0.k()
        L_0x001a:
            boolean r2 = r1.f6941e
            if (r2 != 0) goto L_0x012f
            r1.updateFromSystem(r0)
            boolean r2 = r1.e()
            if (r2 == 0) goto L_0x0029
            goto L_0x0135
        L_0x0029:
            float r2 = r1.f6938b
            r5 = 0
            int r6 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r6 >= 0) goto L_0x003b
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r2 = r2 * r6
            r1.f6938b = r2
            u.b r2 = r1.f6940d
            r2.invert()
        L_0x003b:
            u.b r2 = r1.f6940d
            int r2 = r2.g()
            r6 = 0
            r8 = r6
            r9 = r8
            r7 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
        L_0x0049:
            u.l r14 = u.l.f6977a
            if (r7 >= r2) goto L_0x00a6
            u.b r15 = r1.f6940d
            float r15 = r15.a(r7)
            u.b r4 = r1.f6940d
            u.m r4 = r4.d(r7)
            r16 = 0
            u.l r5 = r4.f6990j
            if (r5 != r14) goto L_0x007e
            if (r8 != 0) goto L_0x006b
            int r5 = r4.f6993m
            if (r5 > r3) goto L_0x0067
        L_0x0065:
            r11 = 1
            goto L_0x0068
        L_0x0067:
            r11 = 0
        L_0x0068:
            r8 = r4
            r10 = r15
            goto L_0x00a2
        L_0x006b:
            int r5 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r5 <= 0) goto L_0x0074
            int r5 = r4.f6993m
            if (r5 > r3) goto L_0x0067
            goto L_0x0065
        L_0x0074:
            if (r11 != 0) goto L_0x00a2
            int r5 = r4.f6993m
            if (r5 > r3) goto L_0x00a2
            r8 = r4
            r10 = r15
            r11 = 1
            goto L_0x00a2
        L_0x007e:
            if (r8 != 0) goto L_0x00a2
            int r5 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
            if (r5 >= 0) goto L_0x00a2
            if (r9 != 0) goto L_0x0090
            int r5 = r4.f6993m
            if (r5 > r3) goto L_0x008c
        L_0x008a:
            r13 = 1
            goto L_0x008d
        L_0x008c:
            r13 = 0
        L_0x008d:
            r9 = r4
            r12 = r15
            goto L_0x00a2
        L_0x0090:
            int r5 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r5 <= 0) goto L_0x0099
            int r5 = r4.f6993m
            if (r5 > r3) goto L_0x008c
            goto L_0x008a
        L_0x0099:
            if (r13 != 0) goto L_0x00a2
            int r5 = r4.f6993m
            if (r5 > r3) goto L_0x00a2
            r9 = r4
            r12 = r15
            r13 = 1
        L_0x00a2:
            int r7 = r7 + 1
            r5 = 0
            goto L_0x0049
        L_0x00a6:
            r16 = 0
            if (r8 == 0) goto L_0x00ab
            goto L_0x00ac
        L_0x00ab:
            r8 = r9
        L_0x00ac:
            if (r8 != 0) goto L_0x00b0
            r2 = 1
            goto L_0x00b4
        L_0x00b0:
            r1.g(r8)
            r2 = 0
        L_0x00b4:
            u.b r4 = r1.f6940d
            int r4 = r4.g()
            if (r4 != 0) goto L_0x00be
            r1.f6941e = r3
        L_0x00be:
            if (r2 == 0) goto L_0x011e
            int r2 = r0.f6955j
            int r2 = r2 + r3
            int r4 = r0.f6952f
            if (r2 < r4) goto L_0x00ca
            r0.k()
        L_0x00ca:
            u.l r2 = u.l.f6978b
            u.m r2 = r0.a(r2, r6)
            int r4 = r0.f6949c
            int r4 = r4 + r3
            r0.f6949c = r4
            int r5 = r0.f6955j
            int r5 = r5 + r3
            r0.f6955j = r5
            r2.f6984c = r4
            u.d r5 = r0.f6958m
            u.m[] r7 = r5.f6944c
            r7[r4] = r2
            r1.f6937a = r2
            int r4 = r0.f6956k
            r17.c(r18)
            int r7 = r0.f6956k
            int r4 = r4 + r3
            if (r7 != r4) goto L_0x011e
            u.c r4 = r0.f6961p
            r4.initFromRow(r1)
            u.c r4 = r0.f6961p
            r0.m(r4)
            int r4 = r2.f6985d
            r7 = -1
            if (r4 != r7) goto L_0x011f
            u.m r4 = r1.f6937a
            if (r4 != r2) goto L_0x010a
            u.m r2 = r1.f(r6, r2)
            if (r2 == 0) goto L_0x010a
            r1.g(r2)
        L_0x010a:
            boolean r2 = r1.f6941e
            if (r2 != 0) goto L_0x0113
            u.m r2 = r1.f6937a
            r2.updateReferencesWithNewDefinition(r0, r1)
        L_0x0113:
            u.i r2 = r5.f6942a
            r2.a(r1)
            int r2 = r0.f6956k
            int r2 = r2 - r3
            r0.f6956k = r2
            goto L_0x011f
        L_0x011e:
            r3 = 0
        L_0x011f:
            u.m r2 = r1.f6937a
            if (r2 == 0) goto L_0x0135
            u.l r2 = r2.f6990j
            if (r2 == r14) goto L_0x012d
            float r2 = r1.f6938b
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 < 0) goto L_0x0135
        L_0x012d:
            r4 = r3
            goto L_0x0130
        L_0x012f:
            r4 = 0
        L_0x0130:
            if (r4 != 0) goto L_0x0135
            r17.c(r18)
        L_0x0135:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.f.addConstraint(u.c):void");
    }

    public void addEquality(m mVar, int i2) {
        int i3 = mVar.f6985d;
        if (i3 == -1) {
            float f2 = (float) i2;
            mVar.setFinalValue(this, f2);
            for (int i4 = 0; i4 < this.f6949c + 1; i4++) {
                m mVar2 = this.f6958m.f6944c[i4];
                if (mVar2 != null && mVar2.f6994n && mVar2.f6995o == mVar.f6984c) {
                    mVar2.setFinalValue(this, mVar2.f6996p + f2);
                }
            }
        } else if (i3 != -1) {
            c cVar = this.f6953g[i3];
            if (cVar.f6941e) {
                cVar.f6938b = (float) i2;
            } else if (cVar.f6940d.g() == 0) {
                cVar.f6941e = true;
                cVar.f6938b = (float) i2;
            } else {
                c g2 = g();
                if (i2 < 0) {
                    g2.f6938b = (float) (i2 * -1);
                    g2.f6940d.put(mVar, 1.0f);
                } else {
                    g2.f6938b = (float) i2;
                    g2.f6940d.put(mVar, -1.0f);
                }
                addConstraint(g2);
            }
        } else {
            c g3 = g();
            g3.f6937a = mVar;
            float f3 = (float) i2;
            mVar.f6987f = f3;
            g3.f6938b = f3;
            g3.f6941e = true;
            addConstraint(g3);
        }
    }

    public void addGreaterBarrier(m mVar, m mVar2, int i2, boolean z2) {
        c g2 = g();
        m h2 = h();
        h2.f6986e = 0;
        g2.c(mVar, mVar2, h2, i2);
        addConstraint(g2);
    }

    public void addGreaterThan(m mVar, m mVar2, int i2, int i3) {
        c g2 = g();
        m h2 = h();
        h2.f6986e = 0;
        g2.c(mVar, mVar2, h2, i2);
        if (i3 != 8) {
            g2.f6940d.put(e(i3, (String) null), (float) ((int) (g2.f6940d.c(h2) * -1.0f)));
        }
        addConstraint(g2);
    }

    public void addLowerBarrier(m mVar, m mVar2, int i2, boolean z2) {
        c g2 = g();
        m h2 = h();
        h2.f6986e = 0;
        g2.d(mVar, mVar2, h2, i2);
        addConstraint(g2);
    }

    public void addLowerThan(m mVar, m mVar2, int i2, int i3) {
        c g2 = g();
        m h2 = h();
        h2.f6986e = 0;
        g2.d(mVar, mVar2, h2, i2);
        if (i3 != 8) {
            g2.f6940d.put(e(i3, (String) null), (float) ((int) (g2.f6940d.c(h2) * -1.0f)));
        }
        addConstraint(g2);
    }

    public void addRatio(m mVar, m mVar2, m mVar3, m mVar4, float f2, int i2) {
        c g2 = g();
        g2.f6940d.put(mVar, -1.0f);
        g2.f6940d.put(mVar2, 1.0f);
        g2.f6940d.put(mVar3, f2);
        g2.f6940d.put(mVar4, -f2);
        if (i2 != 8) {
            g2.b(this, i2);
        }
        addConstraint(g2);
    }

    public void addSynonym(m mVar, m mVar2, int i2) {
        if (mVar.f6985d == -1 && i2 == 0) {
            boolean z2 = mVar2.f6994n;
            d dVar = this.f6958m;
            if (z2) {
                mVar2 = dVar.f6944c[mVar2.f6995o];
            }
            if (mVar.f6994n) {
                m mVar3 = dVar.f6944c[mVar.f6995o];
            } else {
                mVar.setSynonym(this, mVar2, 0.0f);
            }
        } else {
            b(mVar, mVar2, i2, 8);
        }
    }

    public final void b(m mVar, m mVar2, int i2, int i3) {
        if (i3 == 8 && mVar2.f6988g && mVar.f6985d == -1) {
            mVar.setFinalValue(this, mVar2.f6987f + ((float) i2));
            return;
        }
        c g2 = g();
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z2 = true;
            }
            g2.f6938b = (float) i2;
        }
        if (!z2) {
            g2.f6940d.put(mVar, -1.0f);
            g2.f6940d.put(mVar2, 1.0f);
        } else {
            g2.f6940d.put(mVar, 1.0f);
            g2.f6940d.put(mVar2, -1.0f);
        }
        if (i3 != 8) {
            g2.b(this, i3);
        }
        addConstraint(g2);
    }

    public final void c(c cVar) {
        int i2;
        if (cVar.f6941e) {
            cVar.f6937a.setFinalValue(this, cVar.f6938b);
        } else {
            c[] cVarArr = this.f6953g;
            int i3 = this.f6956k;
            cVarArr[i3] = cVar;
            m mVar = cVar.f6937a;
            mVar.f6985d = i3;
            this.f6956k = i3 + 1;
            mVar.updateReferencesWithNewDefinition(this, cVar);
        }
        if (this.f6948b) {
            int i4 = 0;
            while (i4 < this.f6956k) {
                if (this.f6953g[i4] == null) {
                    System.out.println("WTF");
                }
                c cVar2 = this.f6953g[i4];
                if (cVar2 != null && cVar2.f6941e) {
                    cVar2.f6937a.setFinalValue(this, cVar2.f6938b);
                    this.f6958m.f6942a.a(cVar2);
                    this.f6953g[i4] = null;
                    int i5 = i4 + 1;
                    int i6 = i5;
                    while (true) {
                        i2 = this.f6956k;
                        if (i5 >= i2) {
                            break;
                        }
                        c[] cVarArr2 = this.f6953g;
                        int i7 = i5 - 1;
                        c cVar3 = cVarArr2[i5];
                        cVarArr2[i7] = cVar3;
                        m mVar2 = cVar3.f6937a;
                        if (mVar2.f6985d == i5) {
                            mVar2.f6985d = i7;
                        }
                        i6 = i5;
                        i5++;
                    }
                    if (i6 < i2) {
                        this.f6953g[i6] = null;
                    }
                    this.f6956k = i2 - 1;
                    i4--;
                }
                i4++;
            }
            this.f6948b = false;
        }
    }

    public final void d() {
        for (int i2 = 0; i2 < this.f6956k; i2++) {
            c cVar = this.f6953g[i2];
            cVar.f6937a.f6987f = cVar.f6938b;
        }
    }

    public void displayReadableRows() {
        d dVar;
        i();
        String str = " num vars " + this.f6949c + "\n";
        int i2 = 0;
        while (true) {
            int i3 = this.f6949c + 1;
            dVar = this.f6958m;
            if (i2 >= i3) {
                break;
            }
            m mVar = dVar.f6944c[i2];
            if (mVar != null && mVar.f6988g) {
                str = str + " $[" + i2 + "] => " + mVar + " = " + mVar.f6987f + "\n";
            }
            i2++;
        }
        String k2 = c.k(str, "\n");
        for (int i4 = 0; i4 < this.f6949c + 1; i4++) {
            m[] mVarArr = dVar.f6944c;
            m mVar2 = mVarArr[i4];
            if (mVar2 != null && mVar2.f6994n) {
                k2 = k2 + " ~[" + i4 + "] => " + mVar2 + " = " + mVarArr[mVar2.f6995o] + " + " + mVar2.f6996p + "\n";
            }
        }
        String k3 = c.k(k2, "\n\n #  ");
        for (int i5 = 0; i5 < this.f6956k; i5++) {
            StringBuilder n2 = c.n(k3);
            n2.append(this.f6953g[i5].h());
            k3 = c.k(n2.toString(), "\n #  ");
        }
        k kVar = this.f6950d;
        if (kVar != null) {
            k3 = k3 + "Goal: " + kVar + "\n";
        }
        System.out.println(k3);
    }

    public void displayVariablesReadableRows() {
        i();
        String str = "";
        for (int i2 = 0; i2 < this.f6956k; i2++) {
            if (this.f6953g[i2].f6937a.f6990j == l.f6977a) {
                StringBuilder n2 = c.n(str);
                n2.append(this.f6953g[i2].h());
                str = c.k(n2.toString(), "\n");
            }
        }
        StringBuilder n3 = c.n(str);
        n3.append(this.f6950d);
        n3.append("\n");
        System.out.println(n3.toString());
    }

    public final m e(int i2, String str) {
        if (this.f6955j + 1 >= this.f6952f) {
            k();
        }
        m a3 = a(l.f6979c, str);
        int i3 = this.f6949c + 1;
        this.f6949c = i3;
        this.f6955j++;
        a3.f6984c = i3;
        a3.f6986e = i2;
        this.f6958m.f6944c[i3] = a3;
        this.f6950d.addError(a3);
        return a3;
    }

    public final m f(Object obj) {
        m mVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f6955j + 1 >= this.f6952f) {
            k();
        }
        if (obj instanceof C0821e) {
            C0821e eVar = (C0821e) obj;
            mVar = eVar.f7701i;
            d dVar = this.f6958m;
            if (mVar == null) {
                eVar.resetSolverVariable(dVar);
                mVar = eVar.f7701i;
            }
            int i2 = mVar.f6984c;
            if (i2 != -1 && i2 <= this.f6949c && dVar.f6944c[i2] != null) {
                return mVar;
            }
            if (i2 != -1) {
                mVar.reset();
            }
            int i3 = this.f6949c + 1;
            this.f6949c = i3;
            this.f6955j++;
            mVar.f6984c = i3;
            mVar.f6990j = l.f6977a;
            dVar.f6944c[i3] = mVar;
        }
        return mVar;
    }

    public void fillMetrics(g gVar) {
        f6946r = gVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: u.c} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final u.c g() {
        /*
            r6 = this;
            u.d r0 = r6.f6958m
            u.i r1 = r0.f6942a
            int r2 = r1.f6971b
            r3 = 0
            if (r2 <= 0) goto L_0x0014
            int r2 = r2 + -1
            java.lang.Object[] r4 = r1.f6970a
            r5 = r4[r2]
            r4[r2] = r3
            r1.f6971b = r2
            r3 = r5
        L_0x0014:
            u.c r3 = (u.c) r3
            if (r3 != 0) goto L_0x001e
            u.c r3 = new u.c
            r3.<init>(r0)
            goto L_0x0021
        L_0x001e:
            r3.reset()
        L_0x0021:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: u.f.g():u.c");
    }

    public final m h() {
        if (this.f6955j + 1 >= this.f6952f) {
            k();
        }
        m a3 = a(l.f6978b, (String) null);
        int i2 = this.f6949c + 1;
        this.f6949c = i2;
        this.f6955j++;
        a3.f6984c = i2;
        this.f6958m.f6944c[i2] = a3;
        return a3;
    }

    public final void i() {
        System.out.println("Display Rows (" + this.f6956k + "x" + this.f6955j + ")\n");
    }

    public final void k() {
        int i2 = this.f6951e * 2;
        this.f6951e = i2;
        this.f6953g = (c[]) Arrays.copyOf(this.f6953g, i2);
        d dVar = this.f6958m;
        dVar.f6944c = (m[]) Arrays.copyOf(dVar.f6944c, this.f6951e);
        int i3 = this.f6951e;
        this.f6954i = new boolean[i3];
        this.f6952f = i3;
        this.f6957l = i3;
        g gVar = f6946r;
        if (gVar != null) {
            gVar.f6963b = Math.max(gVar.f6963b, (long) i3);
            long j2 = f6946r.f6963b;
        }
    }

    public final void l(k kVar) {
        g gVar = f6946r;
        if (gVar != null) {
            gVar.f6967f = Math.max(gVar.f6967f, (long) this.f6955j);
            g gVar2 = f6946r;
            gVar2.f6968g = Math.max(gVar2.f6968g, (long) this.f6956k);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= this.f6956k) {
                break;
            }
            c cVar = this.f6953g[i2];
            l lVar = cVar.f6937a.f6990j;
            l lVar2 = l.f6977a;
            if (lVar != lVar2) {
                float f2 = 0.0f;
                if (cVar.f6938b < 0.0f) {
                    boolean z2 = false;
                    int i3 = 0;
                    while (!z2) {
                        i3++;
                        float f3 = Float.MAX_VALUE;
                        int i4 = 0;
                        int i5 = -1;
                        int i6 = -1;
                        int i7 = 0;
                        while (i4 < this.f6956k) {
                            c cVar2 = this.f6953g[i4];
                            if (cVar2.f6937a.f6990j != lVar2 && !cVar2.f6941e && cVar2.f6938b < f2) {
                                int g2 = cVar2.f6940d.g();
                                for (int i8 = 0; i8 < g2; i8++) {
                                    m d3 = cVar2.f6940d.d(i8);
                                    float c3 = cVar2.f6940d.c(d3);
                                    if (c3 > 0.0f) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f4 = d3.h[i9] / c3;
                                            if ((f4 < f3 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i6 = d3.f6984c;
                                                i5 = i4;
                                                f3 = f4;
                                            }
                                        }
                                    }
                                }
                            }
                            i4++;
                            f2 = 0.0f;
                        }
                        if (i5 != -1) {
                            c cVar3 = this.f6953g[i5];
                            cVar3.f6937a.f6985d = -1;
                            cVar3.g(this.f6958m.f6944c[i6]);
                            m mVar = cVar3.f6937a;
                            mVar.f6985d = i5;
                            mVar.updateReferencesWithNewDefinition(this, cVar3);
                        } else {
                            z2 = true;
                        }
                        if (i3 > this.f6955j / 2) {
                            z2 = true;
                        }
                        f2 = 0.0f;
                    }
                }
            }
            i2++;
        }
        m(kVar);
        d();
    }

    public final void m(c cVar) {
        for (int i2 = 0; i2 < this.f6955j; i2++) {
            this.f6954i[i2] = false;
        }
        boolean z2 = false;
        int i3 = 0;
        while (!z2) {
            i3++;
            if (i3 < this.f6955j * 2) {
                m mVar = cVar.f6937a;
                if (mVar != null) {
                    this.f6954i[mVar.f6984c] = true;
                }
                m a3 = cVar.a(this.f6954i);
                if (a3 != null) {
                    boolean[] zArr = this.f6954i;
                    int i4 = a3.f6984c;
                    if (!zArr[i4]) {
                        zArr[i4] = true;
                    } else {
                        return;
                    }
                }
                if (a3 != null) {
                    float f2 = Float.MAX_VALUE;
                    int i5 = -1;
                    for (int i6 = 0; i6 < this.f6956k; i6++) {
                        c cVar2 = this.f6953g[i6];
                        if (cVar2.f6937a.f6990j != l.f6977a && !cVar2.f6941e && cVar2.f6940d.b(a3)) {
                            float c3 = cVar2.f6940d.c(a3);
                            if (c3 < 0.0f) {
                                float f3 = (-cVar2.f6938b) / c3;
                                if (f3 < f2) {
                                    i5 = i6;
                                    f2 = f3;
                                }
                            }
                        }
                    }
                    if (i5 > -1) {
                        c cVar3 = this.f6953g[i5];
                        cVar3.f6937a.f6985d = -1;
                        cVar3.g(a3);
                        m mVar2 = cVar3.f6937a;
                        mVar2.f6985d = i5;
                        mVar2.updateReferencesWithNewDefinition(this, cVar3);
                    }
                } else {
                    z2 = true;
                }
            } else {
                return;
            }
        }
    }

    public void minimize() {
        k kVar = this.f6950d;
        if (kVar.e()) {
            d();
        } else if (this.h) {
            g gVar = f6946r;
            if (gVar != null) {
                gVar.f6964c++;
            }
            for (int i2 = 0; i2 < this.f6956k; i2++) {
                if (!this.f6953g[i2].f6941e) {
                    l(kVar);
                    return;
                }
            }
            d();
        } else {
            l(kVar);
        }
    }

    public final void n() {
        for (int i2 = 0; i2 < this.f6956k; i2++) {
            c cVar = this.f6953g[i2];
            if (cVar != null) {
                this.f6958m.f6942a.a(cVar);
            }
            this.f6953g[i2] = null;
        }
    }

    public void removeRow(c cVar) {
        m mVar;
        int i2;
        if (cVar.f6941e && (mVar = cVar.f6937a) != null) {
            int i3 = mVar.f6985d;
            if (i3 != -1) {
                while (true) {
                    i2 = this.f6956k - 1;
                    if (i3 >= i2) {
                        break;
                    }
                    c[] cVarArr = this.f6953g;
                    int i4 = i3 + 1;
                    c cVar2 = cVarArr[i4];
                    m mVar2 = cVar2.f6937a;
                    if (mVar2.f6985d == i4) {
                        mVar2.f6985d = i3;
                    }
                    cVarArr[i3] = cVar2;
                    i3 = i4;
                }
                this.f6956k = i2;
            }
            m mVar3 = cVar.f6937a;
            if (!mVar3.f6988g) {
                mVar3.setFinalValue(this, cVar.f6938b);
            }
            this.f6958m.f6942a.a(cVar);
        }
    }

    public void reset() {
        d dVar;
        int i2 = 0;
        while (true) {
            dVar = this.f6958m;
            m[] mVarArr = dVar.f6944c;
            if (i2 >= mVarArr.length) {
                break;
            }
            m mVar = mVarArr[i2];
            if (mVar != null) {
                mVar.reset();
            }
            i2++;
        }
        dVar.f6943b.releaseAll(this.f6959n, this.f6960o);
        this.f6960o = 0;
        Arrays.fill(dVar.f6944c, (Object) null);
        this.f6949c = 0;
        this.f6950d.clear();
        this.f6955j = 1;
        for (int i3 = 0; i3 < this.f6956k; i3++) {
            c cVar = this.f6953g[i3];
        }
        n();
        this.f6956k = 0;
        this.f6961p = new c(dVar);
    }
}
