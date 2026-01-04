package v;

import B0.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import w.C0747a;
import w.f;
import x.C0769B;
import x.C0773F;
import x.C0775b;
import x.C0777d;
import x.C0779f;
import x.k;
import x.r;
import x.u;
import y.C0804d;

public class d implements C0769B {

    /* renamed from: A  reason: collision with root package name */
    public int f7106A = -1;

    /* renamed from: B  reason: collision with root package name */
    public float f7107B = Float.NaN;

    /* renamed from: C  reason: collision with root package name */
    public q f7108C = null;

    /* renamed from: D  reason: collision with root package name */
    public d f7109D;

    /* renamed from: a  reason: collision with root package name */
    public g f7110a;

    /* renamed from: b  reason: collision with root package name */
    public int f7111b = 0;

    /* renamed from: c  reason: collision with root package name */
    public final f f7112c = new f();

    /* renamed from: d  reason: collision with root package name */
    public final f f7113d = new f();

    /* renamed from: e  reason: collision with root package name */
    public final e f7114e = new e();

    /* renamed from: f  reason: collision with root package name */
    public final e f7115f = new e();

    /* renamed from: g  reason: collision with root package name */
    public C0777d[] f7116g;
    public C0775b h;

    /* renamed from: i  reason: collision with root package name */
    public float f7117i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    public float f7118j = 0.0f;

    /* renamed from: k  reason: collision with root package name */
    public float f7119k = 1.0f;

    /* renamed from: l  reason: collision with root package name */
    public int[] f7120l;

    /* renamed from: m  reason: collision with root package name */
    public double[] f7121m;

    /* renamed from: n  reason: collision with root package name */
    public double[] f7122n;

    /* renamed from: o  reason: collision with root package name */
    public String[] f7123o;

    /* renamed from: p  reason: collision with root package name */
    public int[] f7124p;

    /* renamed from: q  reason: collision with root package name */
    public final float[] f7125q = new float[4];

    /* renamed from: r  reason: collision with root package name */
    public final ArrayList f7126r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    public final float[] f7127s = new float[1];

    /* renamed from: t  reason: collision with root package name */
    public final ArrayList f7128t = new ArrayList();

    /* renamed from: u  reason: collision with root package name */
    public HashMap f7129u;

    /* renamed from: v  reason: collision with root package name */
    public HashMap f7130v;

    /* renamed from: w  reason: collision with root package name */
    public HashMap f7131w;

    /* renamed from: x  reason: collision with root package name */
    public f[] f7132x;

    /* renamed from: y  reason: collision with root package name */
    public int f7133y = -1;

    /* renamed from: z  reason: collision with root package name */
    public int f7134z = -1;

    public d(g gVar) {
        new r();
        setView(gVar);
    }

    public final boolean a(int i2, int i3) {
        if (i2 == 509) {
            setPathMotionArc(i3);
            return true;
        } else if (i2 == 610) {
            this.f7106A = i3;
            return true;
        } else if (i2 != 704) {
            return false;
        } else {
            return true;
        }
    }

    public void addKey(C0747a aVar) {
        this.f7128t.add(aVar);
    }

    public final boolean b(int i2, float f2) {
        if (602 == i2) {
            this.f7107B = f2;
            return true;
        } else if (600 != i2) {
            return false;
        } else {
            this.f7117i = f2;
            return true;
        }
    }

    public void buildPath(float[] fArr, int i2) {
        u uVar;
        u uVar2;
        k kVar;
        int i3 = i2;
        float f2 = 1.0f;
        float f3 = 1.0f / ((float) (i3 - 1));
        HashMap hashMap = this.f7130v;
        k kVar2 = null;
        if (hashMap == null) {
            uVar = null;
        } else {
            uVar = (u) hashMap.get("translationX");
        }
        HashMap hashMap2 = this.f7130v;
        if (hashMap2 == null) {
            uVar2 = null;
        } else {
            uVar2 = (u) hashMap2.get("translationY");
        }
        HashMap hashMap3 = this.f7131w;
        if (hashMap3 == null) {
            kVar = null;
        } else {
            kVar = (k) hashMap3.get("translationX");
        }
        HashMap hashMap4 = this.f7131w;
        if (hashMap4 != null) {
            kVar2 = (k) hashMap4.get("translationY");
        }
        int i4 = 0;
        while (i4 < i3) {
            float f4 = ((float) i4) * f3;
            float f5 = this.f7119k;
            float f6 = 0.0f;
            if (f5 != f2) {
                float f7 = this.f7118j;
                if (f4 < f7) {
                    f4 = 0.0f;
                }
                if (f4 > f7 && ((double) f4) < 1.0d) {
                    f4 = Math.min((f4 - f7) * f5, f2);
                }
            }
            double d3 = (double) f4;
            C0779f fVar = this.f7112c.f7148a;
            Iterator it = this.f7126r.iterator();
            float f8 = Float.NaN;
            while (it.hasNext()) {
                f fVar2 = (f) it.next();
                C0779f fVar3 = fVar2.f7148a;
                if (fVar3 != null) {
                    float f9 = fVar2.f7149b;
                    if (f9 < f4) {
                        f6 = f9;
                        fVar = fVar3;
                    } else if (Float.isNaN(f8)) {
                        f8 = fVar2.f7149b;
                    }
                }
                int i5 = i2;
            }
            if (fVar != null) {
                if (Float.isNaN(f8)) {
                    f8 = 1.0f;
                }
                float f10 = f8 - f6;
                d3 = (double) ((((float) fVar.a((double) ((f4 - f6) / f10))) * f10) + f6);
            }
            this.f7116g[0].getPos(d3, this.f7121m);
            C0775b bVar = this.h;
            if (bVar != null) {
                double[] dArr = this.f7121m;
                if (dArr.length > 0) {
                    bVar.getPos(d3, dArr);
                }
            }
            int[] iArr = this.f7120l;
            int i6 = i4 * 2;
            this.f7112c.b(d3, iArr, this.f7121m, fArr, i6);
            if (kVar != null) {
                fArr[i6] = kVar.a(f4) + fArr[i6];
            } else if (uVar != null) {
                fArr[i6] = uVar.a(f4) + fArr[i6];
            }
            if (kVar2 != null) {
                int i7 = i6 + 1;
                fArr[i7] = kVar2.a(f4) + fArr[i7];
            } else if (uVar2 != null) {
                int i8 = i6 + 1;
                fArr[i8] = uVar2.a(f4) + fArr[i8];
            }
            i4++;
            i3 = i2;
            f2 = 1.0f;
        }
    }

    public void buildRect(float f2, float[] fArr, int i2) {
        this.f7116g[0].getPos((double) f(f2, (float[]) null), this.f7121m);
        int[] iArr = this.f7120l;
        double[] dArr = this.f7121m;
        f fVar = this.f7112c;
        float f3 = fVar.f7151d;
        float f4 = fVar.f7152e;
        float f5 = fVar.f7153f;
        float f6 = fVar.f7154g;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            float f7 = (float) dArr[i3];
            int i4 = iArr[i3];
            if (i4 == 1) {
                f3 = f7;
            } else if (i4 == 2) {
                f4 = f7;
            } else if (i4 == 3) {
                f5 = f7;
            } else if (i4 == 4) {
                f6 = f7;
            }
        }
        d dVar = fVar.f7158l;
        if (dVar != null) {
            dVar.getClass();
            double d3 = (double) 0.0f;
            double d4 = (double) f3;
            double d5 = (double) f4;
            f4 = (float) ((d3 - (Math.cos(d5) * d4)) - ((double) (f6 / 2.0f)));
            f3 = (float) (((Math.sin(d5) * d4) + d3) - ((double) (f5 / 2.0f)));
        }
        float f8 = f5 + f3;
        float f9 = f6 + f4;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        float f10 = f3 + 0.0f;
        float f11 = f4 + 0.0f;
        float f12 = f8 + 0.0f;
        float f13 = f9 + 0.0f;
        fArr[i2] = f10;
        fArr[i2 + 1] = f11;
        fArr[i2 + 2] = f12;
        fArr[i2 + 3] = f11;
        fArr[i2 + 4] = f12;
        fArr[i2 + 5] = f13;
        fArr[i2 + 6] = f10;
        fArr[i2 + 7] = f13;
    }

    public final int c(String str) {
        return 0;
    }

    public final boolean d(int i2, String str) {
        if (705 == i2 || 611 == i2) {
            this.f7108C = new q(13, C0779f.c(str));
            return true;
        } else if (605 != i2) {
            return false;
        } else {
            this.f7112c.f7156j = str;
            return true;
        }
    }

    public final boolean e(int i2, boolean z2) {
        return false;
    }

    public final float f(float f2, float[] fArr) {
        float f3 = 0.0f;
        float f4 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f5 = this.f7119k;
            if (((double) f5) != 1.0d) {
                float f6 = this.f7118j;
                if (f2 < f6) {
                    f2 = 0.0f;
                }
                if (f2 > f6 && ((double) f2) < 1.0d) {
                    f2 = Math.min((f2 - f6) * f5, 1.0f);
                }
            }
        }
        C0779f fVar = this.f7112c.f7148a;
        Iterator it = this.f7126r.iterator();
        float f7 = Float.NaN;
        while (it.hasNext()) {
            f fVar2 = (f) it.next();
            C0779f fVar3 = fVar2.f7148a;
            if (fVar3 != null) {
                float f8 = fVar2.f7149b;
                if (f8 < f2) {
                    fVar = fVar3;
                    f3 = f8;
                } else if (Float.isNaN(f7)) {
                    f7 = fVar2.f7149b;
                }
            }
        }
        if (fVar != null) {
            if (!Float.isNaN(f7)) {
                f4 = f7;
            }
            float f9 = f4 - f3;
            double d3 = (double) ((f2 - f3) / f9);
            f2 = (((float) fVar.a(d3)) * f9) + f3;
            if (fArr != null) {
                fArr[0] = (float) fVar.b(d3);
            }
        }
        return f2;
    }

    public void getCenter(double d3, float[] fArr, float[] fArr2) {
        float f2;
        double d4 = d3;
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f7116g[0].getPos(d4, dArr);
        this.f7116g[0].getSlope(d4, dArr2);
        float f3 = 0.0f;
        Arrays.fill(fArr2, 0.0f);
        int[] iArr = this.f7120l;
        f fVar = this.f7112c;
        float f4 = fVar.f7151d;
        float f5 = fVar.f7152e;
        float f6 = fVar.f7153f;
        float f7 = fVar.f7154g;
        float f8 = 0.0f;
        int i2 = 0;
        float f9 = 0.0f;
        float f10 = 0.0f;
        while (i2 < iArr.length) {
            float f11 = (float) dArr[i2];
            float f12 = (float) dArr2[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f4 = f11;
                f3 = f12;
            } else if (i3 == 2) {
                f5 = f11;
                f8 = f12;
            } else if (i3 == 3) {
                f6 = f11;
                f9 = f12;
            } else if (i3 == 4) {
                f7 = f11;
                f10 = f12;
            }
            i2++;
            double d5 = d3;
            float[] fArr3 = fArr2;
        }
        float f13 = (f9 / 2.0f) + f3;
        float f14 = (f10 / 2.0f) + f8;
        d dVar = fVar.f7158l;
        if (dVar != null) {
            float[] fArr4 = new float[2];
            float[] fArr5 = new float[2];
            dVar.getCenter(d3, fArr4, fArr5);
            float f15 = fArr4[0];
            float f16 = fArr4[1];
            float f17 = fArr5[0];
            float f18 = fArr5[1];
            double d6 = (double) f4;
            double d7 = (double) f5;
            float sin = (float) (((Math.sin(d7) * d6) + ((double) f15)) - ((double) (f6 / 2.0f)));
            float cos = (float) ((((double) f16) - (Math.cos(d7) * d6)) - ((double) (f7 / 2.0f)));
            double d8 = (double) f3;
            f2 = 2.0f;
            double d9 = (double) f8;
            f14 = (float) ((Math.sin(d7) * d9) + (((double) f18) - (Math.cos(d7) * d8)));
            f5 = cos;
            f4 = sin;
            f13 = (float) ((Math.cos(d7) * d9) + (Math.sin(d7) * d8) + ((double) f17));
        } else {
            f2 = 2.0f;
        }
        fArr[0] = (f6 / f2) + f4 + 0.0f;
        fArr[1] = (f7 / f2) + f5 + 0.0f;
        fArr2[0] = f13;
        fArr2[1] = f14;
    }

    public void getDpDt(float f2, float f3, float f4, float[] fArr) {
        double[] dArr;
        float[] fArr2 = this.f7127s;
        float f5 = f(f2, fArr2);
        C0777d[] dVarArr = this.f7116g;
        int i2 = 0;
        if (dVarArr != null) {
            double d3 = (double) f5;
            dVarArr[0].getSlope(d3, this.f7122n);
            this.f7116g[0].getPos(d3, this.f7121m);
            float f6 = fArr2[0];
            while (true) {
                dArr = this.f7122n;
                if (i2 >= dArr.length) {
                    break;
                }
                dArr[i2] = dArr[i2] * ((double) f6);
                i2++;
            }
            C0775b bVar = this.h;
            if (bVar != null) {
                double[] dArr2 = this.f7121m;
                if (dArr2.length > 0) {
                    bVar.getPos(d3, dArr2);
                    this.h.getSlope(d3, this.f7122n);
                    int[] iArr = this.f7120l;
                    double[] dArr3 = this.f7122n;
                    this.f7112c.getClass();
                    f.c(f3, f4, fArr, iArr, dArr3);
                    return;
                }
                return;
            }
            int[] iArr2 = this.f7120l;
            this.f7112c.getClass();
            f.c(f3, f4, fArr, iArr2, dArr);
            return;
        }
        f fVar = this.f7113d;
        float f7 = fVar.f7151d;
        f fVar2 = this.f7112c;
        float f8 = f7 - fVar2.f7151d;
        float f9 = fVar.f7152e - fVar2.f7152e;
        fArr[0] = (((fVar.f7153f - fVar2.f7153f) + f8) * f3) + ((1.0f - f3) * f8);
        fArr[1] = (((fVar.f7154g - fVar2.f7154g) + f9) * f4) + ((1.0f - f4) * f9);
    }

    public void setDrawPath(int i2) {
        this.f7112c.getClass();
    }

    public void setEnd(g gVar) {
        f fVar = this.f7113d;
        fVar.f7149b = 1.0f;
        fVar.f7150c = 1.0f;
        C0804d dVar = this.f7110a.f7162a;
        int i2 = dVar.f7625b;
        int i3 = dVar.f7626c;
        fVar.f7151d = (float) i2;
        fVar.f7152e = (float) i3;
        fVar.f7153f = (float) (dVar.f7627d - i2);
        fVar.f7154g = (float) (dVar.f7628e - i3);
        C0804d dVar2 = gVar.f7162a;
        int i4 = dVar2.f7625b;
        int i5 = dVar2.f7626c;
        fVar.f7151d = (float) i4;
        fVar.f7152e = (float) i5;
        fVar.f7153f = (float) (dVar2.f7627d - i4);
        fVar.f7154g = (float) (dVar2.f7628e - i5);
        fVar.applyParameters(gVar);
        this.f7115f.setState(gVar);
    }

    public void setIdString(String str) {
        this.f7112c.getClass();
    }

    public void setPathMotionArc(int i2) {
        this.f7133y = i2;
    }

    public void setStaggerOffset(float f2) {
        this.f7118j = f2;
    }

    public void setStaggerScale(float f2) {
        this.f7119k = f2;
    }

    public void setStart(g gVar) {
        f fVar = this.f7112c;
        fVar.f7149b = 0.0f;
        fVar.f7150c = 0.0f;
        C0804d dVar = gVar.f7162a;
        int i2 = dVar.f7625b;
        int i3 = dVar.f7626c;
        fVar.f7151d = (float) i2;
        fVar.f7152e = (float) i3;
        fVar.f7153f = (float) (dVar.f7627d - i2);
        fVar.f7154g = (float) (dVar.f7628e - i3);
        fVar.applyParameters(gVar);
        this.f7114e.setState(gVar);
        gVar.f7162a.getClass();
    }

    public void setStartState(C0773F f2, g gVar, int i2, int i3, int i4) {
        f fVar = this.f7112c;
        fVar.f7149b = 0.0f;
        fVar.f7150c = 0.0f;
        r rVar = new r();
        if (i2 == 1) {
            int i5 = f2.f7455b;
            int i6 = f2.f7457d;
            int i7 = f2.f7456c;
            int i8 = f2.f7458e;
            int i9 = ((i7 + i8) - (i6 - i5)) / 2;
            rVar.f7532b = i9;
            int i10 = i3 - (((i8 - i7) + (i5 + i6)) / 2);
            rVar.f7534d = i10;
            rVar.f7533c = (i6 - i5) + i9;
            rVar.f7531a = (i8 - i7) + i10;
        } else if (i2 == 2) {
            int i11 = f2.f7455b;
            int i12 = f2.f7457d;
            int i13 = f2.f7456c;
            int i14 = f2.f7458e;
            int i15 = i4 - (((i12 - i11) + (i13 + i14)) / 2);
            rVar.f7532b = i15;
            int i16 = ((i11 + i12) - (i14 - i13)) / 2;
            rVar.f7534d = i16;
            rVar.f7533c = (i12 - i11) + i15;
            rVar.f7531a = (i14 - i13) + i16;
        }
        int i17 = rVar.f7532b;
        float f3 = (float) i17;
        int i18 = rVar.f7534d;
        float f4 = (float) (rVar.f7533c - i17);
        fVar.f7151d = f3;
        fVar.f7152e = (float) i18;
        fVar.f7153f = f4;
        fVar.f7154g = (float) (rVar.f7531a - i18);
        this.f7114e.setState(rVar, gVar, i2, f2.f7454a);
    }

    public void setTransformPivotTarget(int i2) {
        this.f7134z = i2;
    }

    public void setView(g gVar) {
        this.f7110a = gVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v32, resolved type: v.f} */
    /* JADX WARNING: type inference failed for: r5v17, types: [x.i, x.k] */
    /* JADX WARNING: type inference failed for: r4v31, types: [x.u, x.t] */
    /* JADX WARNING: type inference failed for: r1v107, types: [x.u, x.t] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setup(int r33, int r34, float r35, long r36) {
        /*
            r32 = this;
            r0 = r32
            r4 = 4
            java.util.HashSet r7 = new java.util.HashSet
            r7.<init>()
            java.util.HashSet r7 = new java.util.HashSet
            r7.<init>()
            java.util.HashSet r8 = new java.util.HashSet
            r8.<init>()
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>()
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            v.d r11 = r0.f7109D
            v.f r12 = r0.f7113d
            v.f r13 = r0.f7112c
            if (r11 != 0) goto L_0x0025
            goto L_0x0031
        L_0x0025:
            v.f r14 = r11.f7112c
            r13.setupRelative(r11, r14)
            v.d r11 = r0.f7109D
            v.f r14 = r11.f7113d
            r12.setupRelative(r11, r14)
        L_0x0031:
            int r11 = r0.f7133y
            r14 = -1
            if (r11 == r14) goto L_0x003c
            int r15 = r13.f7155i
            if (r15 != r14) goto L_0x003c
            r13.f7155i = r11
        L_0x003c:
            v.e r11 = r0.f7114e
            float r15 = r11.f7135a
            r35 = 3
            v.e r2 = r0.f7115f
            r36 = 1
            float r6 = r2.f7135a
            boolean r6 = v.e.a(r15, r6)
            java.lang.String r15 = "alpha"
            if (r6 == 0) goto L_0x0053
            r8.add(r15)
        L_0x0053:
            r6 = 0
            boolean r16 = v.e.a(r6, r6)
            java.lang.String r1 = "translationZ"
            if (r16 == 0) goto L_0x005f
            r8.add(r1)
        L_0x005f:
            r16 = 2
            int r5 = r11.f7136b
            int r3 = r2.f7136b
            if (r5 == r3) goto L_0x006e
            if (r5 == r4) goto L_0x006b
            if (r3 != r4) goto L_0x006e
        L_0x006b:
            r8.add(r15)
        L_0x006e:
            float r3 = r11.f7137c
            float r5 = r2.f7137c
            boolean r3 = v.e.a(r3, r5)
            if (r3 == 0) goto L_0x007d
            java.lang.String r3 = "rotationZ"
            r8.add(r3)
        L_0x007d:
            r3 = 2143289344(0x7fc00000, float:NaN)
            boolean r5 = java.lang.Float.isNaN(r3)
            java.lang.String r15 = "pathRotate"
            if (r5 == 0) goto L_0x008d
            boolean r5 = java.lang.Float.isNaN(r3)
            if (r5 != 0) goto L_0x0090
        L_0x008d:
            r8.add(r15)
        L_0x0090:
            boolean r5 = java.lang.Float.isNaN(r3)
            if (r5 == 0) goto L_0x009c
            boolean r5 = java.lang.Float.isNaN(r3)
            if (r5 != 0) goto L_0x00a1
        L_0x009c:
            java.lang.String r5 = "progress"
            r8.add(r5)
        L_0x00a1:
            float r5 = r11.f7138d
            float r3 = r2.f7138d
            boolean r3 = v.e.a(r5, r3)
            if (r3 == 0) goto L_0x00b0
            java.lang.String r3 = "rotationX"
            r8.add(r3)
        L_0x00b0:
            float r3 = r11.f7139e
            float r5 = r2.f7139e
            boolean r3 = v.e.a(r3, r5)
            if (r3 == 0) goto L_0x00bf
            java.lang.String r3 = "rotationY"
            r8.add(r3)
        L_0x00bf:
            float r3 = r11.h
            float r5 = r2.h
            boolean r3 = v.e.a(r3, r5)
            if (r3 == 0) goto L_0x00ce
            java.lang.String r3 = "pivotX"
            r8.add(r3)
        L_0x00ce:
            float r3 = r11.f7142i
            float r5 = r2.f7142i
            boolean r3 = v.e.a(r3, r5)
            if (r3 == 0) goto L_0x00dd
            java.lang.String r3 = "pivotY"
            r8.add(r3)
        L_0x00dd:
            float r3 = r11.f7140f
            float r5 = r2.f7140f
            boolean r3 = v.e.a(r3, r5)
            if (r3 == 0) goto L_0x00ec
            java.lang.String r3 = "scaleX"
            r8.add(r3)
        L_0x00ec:
            float r3 = r11.f7141g
            float r5 = r2.f7141g
            boolean r3 = v.e.a(r3, r5)
            if (r3 == 0) goto L_0x00fb
            java.lang.String r3 = "scaleY"
            r8.add(r3)
        L_0x00fb:
            float r3 = r11.f7143j
            float r5 = r2.f7143j
            boolean r3 = v.e.a(r3, r5)
            if (r3 == 0) goto L_0x010a
            java.lang.String r3 = "translationX"
            r8.add(r3)
        L_0x010a:
            float r3 = r11.f7144k
            float r5 = r2.f7144k
            boolean r3 = v.e.a(r3, r5)
            if (r3 == 0) goto L_0x0119
            java.lang.String r3 = "translationY"
            r8.add(r3)
        L_0x0119:
            float r3 = r11.f7145l
            float r5 = r2.f7145l
            boolean r3 = v.e.a(r3, r5)
            if (r3 == 0) goto L_0x0126
            r8.add(r1)
        L_0x0126:
            boolean r1 = v.e.a(r6, r6)
            if (r1 == 0) goto L_0x0131
            java.lang.String r1 = "elevation"
            r8.add(r1)
        L_0x0131:
            java.util.ArrayList r1 = r0.f7128t
            java.util.ArrayList r3 = r0.f7126r
            if (r1 == 0) goto L_0x01fe
            java.util.Iterator r18 = r1.iterator()
            r19 = 0
        L_0x013d:
            boolean r20 = r18.hasNext()
            if (r20 == 0) goto L_0x01f7
            java.lang.Object r20 = r18.next()
            r21 = 4
            r4 = r20
            w.a r4 = (w.C0747a) r4
            boolean r5 = r4 instanceof w.d
            if (r5 == 0) goto L_0x01c3
            r25 = r4
            w.d r25 = (w.d) r25
            v.f r22 = new v.f
            v.f r4 = r0.f7112c
            v.f r5 = r0.f7113d
            r23 = r33
            r24 = r34
            r26 = r4
            r27 = r5
            r22.<init>(r23, r24, r25, r26, r27)
            r5 = r22
            r4 = r25
            java.util.Iterator r22 = r3.iterator()
            r6 = 0
        L_0x016f:
            boolean r24 = r22.hasNext()
            if (r24 == 0) goto L_0x018e
            java.lang.Object r24 = r22.next()
            r14 = r24
            v.f r14 = (v.f) r14
            r24 = r1
            float r1 = r5.f7150c
            r26 = r1
            float r1 = r14.f7150c
            int r1 = (r26 > r1 ? 1 : (r26 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x018a
            r6 = r14
        L_0x018a:
            r1 = r24
            r14 = -1
            goto L_0x016f
        L_0x018e:
            r24 = r1
            if (r6 == 0) goto L_0x0195
            r3.remove(r6)
        L_0x0195:
            int r1 = java.util.Collections.binarySearch(r3, r5)
            if (r1 != 0) goto L_0x01b5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r14 = " KeyPath position \""
            r6.<init>(r14)
            float r14 = r5.f7150c
            r6.append(r14)
            java.lang.String r14 = "\" outside of range"
            r6.append(r14)
            java.lang.String r6 = r6.toString()
            java.lang.String r14 = "MotionController"
            x.C0771D.loge(r14, r6)
        L_0x01b5:
            int r1 = -r1
            int r1 = r1 + -1
            r3.add(r1, r5)
            int r1 = r4.f7246c
            r4 = -1
            if (r1 == r4) goto L_0x01f0
            r0.f7111b = r1
            goto L_0x01f0
        L_0x01c3:
            r24 = r1
            boolean r1 = r4 instanceof w.c
            if (r1 == 0) goto L_0x01cd
            r4.getAttributeNames(r9)
            goto L_0x01f0
        L_0x01cd:
            boolean r1 = r4 instanceof w.e
            if (r1 == 0) goto L_0x01d5
            r4.getAttributeNames(r7)
            goto L_0x01f0
        L_0x01d5:
            boolean r1 = r4 instanceof w.f
            if (r1 == 0) goto L_0x01ea
            if (r19 != 0) goto L_0x01e0
            java.util.ArrayList r19 = new java.util.ArrayList
            r19.<init>()
        L_0x01e0:
            r1 = r19
            w.f r4 = (w.f) r4
            r1.add(r4)
            r19 = r1
            goto L_0x01f0
        L_0x01ea:
            r4.setInterpolation(r10)
            r4.getAttributeNames(r8)
        L_0x01f0:
            r1 = r24
            r4 = 4
            r6 = 0
            r14 = -1
            goto L_0x013d
        L_0x01f7:
            r24 = r1
            r1 = r19
        L_0x01fb:
            r21 = 4
            goto L_0x0202
        L_0x01fe:
            r24 = r1
            r1 = 0
            goto L_0x01fb
        L_0x0202:
            if (r1 == 0) goto L_0x020f
            r4 = 0
            w.f[] r5 = new w.f[r4]
            java.lang.Object[] r1 = r1.toArray(r5)
            w.f[] r1 = (w.f[]) r1
            r0.f7132x = r1
        L_0x020f:
            boolean r1 = r8.isEmpty()
            java.lang.String r5 = ","
            java.lang.String r6 = "CUSTOM,"
            if (r1 != 0) goto L_0x02fb
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f7130v = r1
            java.util.Iterator r1 = r8.iterator()
        L_0x0224:
            boolean r14 = r1.hasNext()
            if (r14 == 0) goto L_0x0296
            java.lang.Object r14 = r1.next()
            java.lang.String r14 = (java.lang.String) r14
            boolean r18 = r14.startsWith(r6)
            if (r18 == 0) goto L_0x027a
            x.m r4 = new x.m
            r4.<init>()
            java.lang.String[] r18 = r14.split(r5)
            r34 = r1
            r1 = r18[r36]
            java.util.Iterator r18 = r24.iterator()
        L_0x0247:
            boolean r19 = r18.hasNext()
            if (r19 == 0) goto L_0x0270
            java.lang.Object r19 = r18.next()
            r22 = r3
            r3 = r19
            w.a r3 = (w.C0747a) r3
            r19 = r7
            java.util.HashMap r7 = r3.f7215b
            if (r7 != 0) goto L_0x0262
        L_0x025d:
            r7 = r19
            r3 = r22
            goto L_0x0247
        L_0x0262:
            java.lang.Object r7 = r7.get(r1)
            v.c r7 = (v.c) r7
            if (r7 == 0) goto L_0x025d
            int r3 = r3.f7214a
            r4.append(r3, r7)
            goto L_0x025d
        L_0x0270:
            r22 = r3
            r19 = r7
            x.u$a r1 = new x.u$a
            r1.<init>(r14, r4)
            goto L_0x0287
        L_0x027a:
            r34 = r1
            r22 = r3
            r19 = r7
            x.t r1 = new x.t
            r1.<init>()
            r1.f7537f = r14
        L_0x0287:
            r1.setType(r14)
            java.util.HashMap r3 = r0.f7130v
            r3.put(r14, r1)
            r1 = r34
            r7 = r19
            r3 = r22
            goto L_0x0224
        L_0x0296:
            r22 = r3
            r19 = r7
            if (r24 == 0) goto L_0x02b6
            java.util.Iterator r1 = r24.iterator()
        L_0x02a0:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x02b6
            java.lang.Object r3 = r1.next()
            w.a r3 = (w.C0747a) r3
            boolean r4 = r3 instanceof w.b
            if (r4 == 0) goto L_0x02a0
            java.util.HashMap r4 = r0.f7130v
            r3.addValues(r4)
            goto L_0x02a0
        L_0x02b6:
            java.util.HashMap r1 = r0.f7130v
            r4 = 0
            r11.addValues(r1, r4)
            java.util.HashMap r1 = r0.f7130v
            r3 = 100
            r2.addValues(r1, r3)
            java.util.HashMap r1 = r0.f7130v
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x02cd:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x02ff
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = r10.containsKey(r2)
            if (r3 == 0) goto L_0x02ec
            java.lang.Object r3 = r10.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto L_0x02ec
            int r3 = r3.intValue()
            goto L_0x02ed
        L_0x02ec:
            r3 = 0
        L_0x02ed:
            java.util.HashMap r4 = r0.f7130v
            java.lang.Object r2 = r4.get(r2)
            x.u r2 = (x.u) r2
            if (r2 == 0) goto L_0x02cd
            r2.setup(r3)
            goto L_0x02cd
        L_0x02fb:
            r22 = r3
            r19 = r7
        L_0x02ff:
            boolean r1 = r19.isEmpty()
            if (r1 != 0) goto L_0x03c0
            java.util.HashMap r1 = r0.f7129u
            if (r1 != 0) goto L_0x0310
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f7129u = r1
        L_0x0310:
            java.util.Iterator r1 = r19.iterator()
        L_0x0314:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x036e
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.util.HashMap r3 = r0.f7129u
            boolean r3 = r3.containsKey(r2)
            if (r3 == 0) goto L_0x0329
            goto L_0x0314
        L_0x0329:
            boolean r3 = r2.startsWith(r6)
            if (r3 == 0) goto L_0x0363
            x.m r3 = new x.m
            r3.<init>()
            java.lang.String[] r4 = r2.split(r5)
            r4 = r4[r36]
            java.util.Iterator r7 = r24.iterator()
        L_0x033e:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L_0x035d
            java.lang.Object r11 = r7.next()
            w.a r11 = (w.C0747a) r11
            java.util.HashMap r14 = r11.f7215b
            if (r14 != 0) goto L_0x034f
            goto L_0x033e
        L_0x034f:
            java.lang.Object r14 = r14.get(r4)
            v.c r14 = (v.c) r14
            if (r14 == 0) goto L_0x033e
            int r11 = r11.f7214a
            r3.append(r11, r14)
            goto L_0x033e
        L_0x035d:
            x.u$a r4 = new x.u$a
            r4.<init>(r2, r3)
            goto L_0x036a
        L_0x0363:
            x.t r4 = new x.t
            r4.<init>()
            r4.f7537f = r2
        L_0x036a:
            r4.setType(r2)
            goto L_0x0314
        L_0x036e:
            if (r24 == 0) goto L_0x038c
            java.util.Iterator r1 = r24.iterator()
        L_0x0374:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x038c
            java.lang.Object r2 = r1.next()
            w.a r2 = (w.C0747a) r2
            boolean r3 = r2 instanceof w.e
            if (r3 == 0) goto L_0x0374
            w.e r2 = (w.e) r2
            java.util.HashMap r3 = r0.f7129u
            r2.addTimeValues(r3)
            goto L_0x0374
        L_0x038c:
            java.util.HashMap r1 = r0.f7129u
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x0396:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x03c0
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = r10.containsKey(r2)
            if (r3 == 0) goto L_0x03b3
            java.lang.Object r3 = r10.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            goto L_0x03b4
        L_0x03b3:
            r3 = 0
        L_0x03b4:
            java.util.HashMap r4 = r0.f7129u
            java.lang.Object r2 = r4.get(r2)
            x.z r2 = (x.z) r2
            r2.setup(r3)
            goto L_0x0396
        L_0x03c0:
            int r1 = r22.size()
            int r5 = r1 + 2
            v.f[] r2 = new v.f[r5]
            r4 = 0
            r2[r4] = r13
            int r1 = r1 + 1
            r2[r1] = r12
            int r1 = r22.size()
            if (r1 <= 0) goto L_0x03dc
            int r1 = r0.f7111b
            r3 = -1
            if (r1 != r3) goto L_0x03dc
            r0.f7111b = r4
        L_0x03dc:
            java.util.Iterator r1 = r22.iterator()
            r3 = 1
        L_0x03e1:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x03f3
            java.lang.Object r4 = r1.next()
            v.f r4 = (v.f) r4
            int r7 = r3 + 1
            r2[r3] = r4
            r3 = r7
            goto L_0x03e1
        L_0x03f3:
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.HashMap r3 = r12.f7159m
            java.util.Set r3 = r3.keySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x0402:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x042c
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.util.HashMap r7 = r13.f7159m
            boolean r7 = r7.containsKey(r4)
            if (r7 == 0) goto L_0x0402
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r6)
            r7.append(r4)
            java.lang.String r7 = r7.toString()
            boolean r7 = r8.contains(r7)
            if (r7 != 0) goto L_0x0402
            r1.add(r4)
            goto L_0x0402
        L_0x042c:
            r4 = 0
            java.lang.String[] r3 = new java.lang.String[r4]
            java.lang.Object[] r1 = r1.toArray(r3)
            java.lang.String[] r1 = (java.lang.String[]) r1
            r0.f7123o = r1
            int r1 = r1.length
            int[] r1 = new int[r1]
            r0.f7124p = r1
            r1 = 0
        L_0x043d:
            java.lang.String[] r3 = r0.f7123o
            int r4 = r3.length
            if (r1 >= r4) goto L_0x0475
            r3 = r3[r1]
            int[] r4 = r0.f7124p
            r17 = 0
            r4[r1] = r17
            r4 = 0
        L_0x044b:
            if (r4 >= r5) goto L_0x0472
            r6 = r2[r4]
            java.util.HashMap r6 = r6.f7159m
            boolean r6 = r6.containsKey(r3)
            if (r6 == 0) goto L_0x046f
            r6 = r2[r4]
            java.util.HashMap r6 = r6.f7159m
            java.lang.Object r6 = r6.get(r3)
            v.c r6 = (v.c) r6
            if (r6 == 0) goto L_0x046f
            int[] r3 = r0.f7124p
            r4 = r3[r1]
            int r6 = r6.c()
            int r6 = r6 + r4
            r3[r1] = r6
            goto L_0x0472
        L_0x046f:
            int r4 = r4 + 1
            goto L_0x044b
        L_0x0472:
            int r1 = r1 + 1
            goto L_0x043d
        L_0x0475:
            r17 = 0
            r1 = r2[r17]
            int r1 = r1.f7155i
            r4 = -1
            if (r1 == r4) goto L_0x0480
            r1 = 1
            goto L_0x0481
        L_0x0480:
            r1 = 0
        L_0x0481:
            int r3 = r3.length
            r4 = 18
            int r4 = r4 + r3
            boolean[] r3 = new boolean[r4]
            r6 = 1
        L_0x0488:
            if (r6 >= r5) goto L_0x04ee
            r7 = r2[r6]
            int r8 = r6 + -1
            r8 = r2[r8]
            float r10 = r7.f7151d
            float r11 = r8.f7151d
            boolean r10 = v.f.a(r10, r11)
            float r11 = r7.f7152e
            float r12 = r8.f7152e
            boolean r11 = v.f.a(r11, r12)
            r17 = 0
            boolean r12 = r3[r17]
            float r14 = r7.f7150c
            r34 = r1
            float r1 = r8.f7150c
            boolean r1 = v.f.a(r14, r1)
            r1 = r1 | r12
            r3[r17] = r1
            boolean r1 = r3[r36]
            if (r10 != 0) goto L_0x04bc
            if (r11 != 0) goto L_0x04bc
            if (r34 == 0) goto L_0x04ba
            goto L_0x04bc
        L_0x04ba:
            r12 = 0
            goto L_0x04bd
        L_0x04bc:
            r12 = 1
        L_0x04bd:
            r1 = r1 | r12
            r3[r36] = r1
            boolean r1 = r3[r16]
            if (r10 != 0) goto L_0x04cb
            if (r11 != 0) goto L_0x04cb
            if (r34 == 0) goto L_0x04c9
            goto L_0x04cb
        L_0x04c9:
            r10 = 0
            goto L_0x04cc
        L_0x04cb:
            r10 = 1
        L_0x04cc:
            r1 = r1 | r10
            r3[r16] = r1
            boolean r1 = r3[r35]
            float r10 = r7.f7153f
            float r11 = r8.f7153f
            boolean r10 = v.f.a(r10, r11)
            r1 = r1 | r10
            r3[r35] = r1
            boolean r1 = r3[r21]
            float r7 = r7.f7154g
            float r8 = r8.f7154g
            boolean r7 = v.f.a(r7, r8)
            r1 = r1 | r7
            r3[r21] = r1
            int r6 = r6 + 1
            r1 = r34
            goto L_0x0488
        L_0x04ee:
            r1 = 1
            r6 = 0
        L_0x04f0:
            if (r1 >= r4) goto L_0x04fb
            boolean r7 = r3[r1]
            if (r7 == 0) goto L_0x04f8
            int r6 = r6 + 1
        L_0x04f8:
            int r1 = r1 + 1
            goto L_0x04f0
        L_0x04fb:
            int[] r1 = new int[r6]
            r0.f7120l = r1
            r1 = 2
            int r6 = java.lang.Math.max(r1, r6)
            double[] r1 = new double[r6]
            r0.f7121m = r1
            double[] r1 = new double[r6]
            r0.f7122n = r1
            r1 = 1
            r6 = 0
        L_0x050e:
            if (r1 >= r4) goto L_0x051e
            boolean r7 = r3[r1]
            if (r7 == 0) goto L_0x051b
            int[] r7 = r0.f7120l
            int r8 = r6 + 1
            r7[r6] = r1
            r6 = r8
        L_0x051b:
            int r1 = r1 + 1
            goto L_0x050e
        L_0x051e:
            int[] r1 = r0.f7120l
            int r1 = r1.length
            r3 = 2
            int[] r4 = new int[r3]
            r4[r36] = r1
            r17 = 0
            r4[r17] = r5
            java.lang.Class r1 = java.lang.Double.TYPE
            java.lang.Object r3 = java.lang.reflect.Array.newInstance(r1, r4)
            double[][] r3 = (double[][]) r3
            double[] r4 = new double[r5]
            r6 = 0
        L_0x0535:
            if (r6 >= r5) goto L_0x058e
            r7 = r2[r6]
            r8 = r3[r6]
            int[] r10 = r0.f7120l
            float r11 = r7.f7150c
            float r12 = r7.f7151d
            float r14 = r7.f7152e
            r18 = r2
            float r2 = r7.f7153f
            r19 = r2
            float r2 = r7.f7154g
            float r7 = r7.h
            r26 = r2
            r27 = r6
            r2 = 6
            float[] r6 = new float[r2]
            r17 = 0
            r6[r17] = r11
            r6[r36] = r12
            r16 = 2
            r6[r16] = r14
            r6[r35] = r19
            r6[r21] = r26
            r2 = 5
            r6[r2] = r7
            r2 = 0
            r7 = 0
        L_0x0567:
            int r11 = r10.length
            if (r2 >= r11) goto L_0x0582
            r11 = r10[r2]
            r12 = 6
            if (r11 >= r12) goto L_0x057b
            int r12 = r7 + 1
            r11 = r6[r11]
            r14 = r6
            r34 = r7
            double r6 = (double) r11
            r8[r34] = r6
            r7 = r12
            goto L_0x057e
        L_0x057b:
            r14 = r6
            r34 = r7
        L_0x057e:
            int r2 = r2 + 1
            r6 = r14
            goto L_0x0567
        L_0x0582:
            r2 = r18[r27]
            float r2 = r2.f7149b
            double r6 = (double) r2
            r4[r27] = r6
            int r6 = r27 + 1
            r2 = r18
            goto L_0x0535
        L_0x058e:
            r18 = r2
            r2 = 0
        L_0x0591:
            int[] r6 = r0.f7120l
            int r7 = r6.length
            if (r2 >= r7) goto L_0x05c6
            r6 = r6[r2]
            r12 = 6
            if (r6 >= r12) goto L_0x05c3
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String[] r7 = v.f.f7147p
            int[] r8 = r0.f7120l
            r8 = r8[r2]
            r7 = r7[r8]
            java.lang.String r8 = " ["
            java.lang.String r6 = I.c.m(r6, r7, r8)
            r7 = 0
        L_0x05af:
            if (r7 >= r5) goto L_0x05c3
            java.lang.StringBuilder r6 = I.c.n(r6)
            r8 = r3[r7]
            r10 = r8[r2]
            r6.append(r10)
            java.lang.String r6 = r6.toString()
            int r7 = r7 + 1
            goto L_0x05af
        L_0x05c3:
            int r2 = r2 + 1
            goto L_0x0591
        L_0x05c6:
            java.lang.String[] r2 = r0.f7123o
            int r2 = r2.length
            int r2 = r2 + 1
            x.d[] r2 = new x.C0777d[r2]
            r0.f7116g = r2
            r2 = 0
        L_0x05d0:
            java.lang.String[] r6 = r0.f7123o
            int r7 = r6.length
            if (r2 >= r7) goto L_0x06af
            r6 = r6[r2]
            r7 = 0
            r8 = 0
            r10 = 0
            r11 = 0
        L_0x05db:
            if (r7 >= r5) goto L_0x068c
            r12 = r18[r7]
            java.util.HashMap r12 = r12.f7159m
            boolean r12 = r12.containsKey(r6)
            if (r12 == 0) goto L_0x0676
            if (r11 != 0) goto L_0x060d
            double[] r10 = new double[r5]
            r11 = r18[r7]
            java.util.HashMap r11 = r11.f7159m
            java.lang.Object r11 = r11.get(r6)
            v.c r11 = (v.c) r11
            if (r11 != 0) goto L_0x05fa
            r11 = 0
        L_0x05f8:
            r12 = 2
            goto L_0x05ff
        L_0x05fa:
            int r11 = r11.c()
            goto L_0x05f8
        L_0x05ff:
            int[] r14 = new int[r12]
            r14[r36] = r11
            r17 = 0
            r14[r17] = r5
            java.lang.Object r11 = java.lang.reflect.Array.newInstance(r1, r14)
            double[][] r11 = (double[][]) r11
        L_0x060d:
            r12 = r18[r7]
            float r14 = r12.f7149b
            r35 = r9
            r34 = r10
            double r9 = (double) r14
            r34[r8] = r9
            r9 = r11[r8]
            java.util.HashMap r10 = r12.f7159m
            java.lang.Object r10 = r10.get(r6)
            v.c r10 = (v.c) r10
            if (r10 != 0) goto L_0x062d
            r21 = r2
            r26 = r6
            r27 = r7
            r37 = r15
            goto L_0x0671
        L_0x062d:
            int r12 = r10.c()
            r14 = 1
            if (r12 != r14) goto L_0x0648
            float r10 = r10.b()
            r37 = r15
            r36 = 1
            double r14 = (double) r10
            r17 = 0
            r9[r17] = r14
        L_0x0641:
            r21 = r2
            r26 = r6
            r27 = r7
            goto L_0x0671
        L_0x0648:
            r37 = r15
            r36 = 1
            int r12 = r10.c()
            float[] r14 = new float[r12]
            r10.getValuesToInterpolate(r14)
            r10 = 0
            r15 = 0
        L_0x0657:
            if (r10 >= r12) goto L_0x0641
            int r19 = r15 + 1
            r21 = r2
            r2 = r14[r10]
            r26 = r6
            r27 = r7
            double r6 = (double) r2
            r9[r15] = r6
            int r10 = r10 + 1
            r15 = r19
            r2 = r21
            r6 = r26
            r7 = r27
            goto L_0x0657
        L_0x0671:
            int r8 = r8 + 1
            r10 = r34
            goto L_0x0680
        L_0x0676:
            r21 = r2
            r26 = r6
            r27 = r7
            r35 = r9
            r37 = r15
        L_0x0680:
            int r7 = r27 + 1
            r9 = r35
            r15 = r37
            r2 = r21
            r6 = r26
            goto L_0x05db
        L_0x068c:
            r21 = r2
            r35 = r9
            r37 = r15
            double[] r2 = java.util.Arrays.copyOf(r10, r8)
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r11, r8)
            double[][] r6 = (double[][]) r6
            x.d[] r7 = r0.f7116g
            int r8 = r21 + 1
            int r9 = r0.f7111b
            x.d r2 = x.C0777d.a(r9, r2, r6)
            r7[r8] = r2
            r9 = r35
            r2 = r8
            r36 = 1
            goto L_0x05d0
        L_0x06af:
            r35 = r9
            r37 = r15
            x.d[] r2 = r0.f7116g
            int r6 = r0.f7111b
            x.d r3 = x.C0777d.a(r6, r4, r3)
            r17 = 0
            r2[r17] = r3
            r2 = r18[r17]
            int r2 = r2.f7155i
            r4 = -1
            if (r2 == r4) goto L_0x06fe
            int[] r2 = new int[r5]
            double[] r3 = new double[r5]
            r12 = 2
            int[] r4 = new int[r12]
            r14 = 1
            r4[r14] = r12
            r4[r17] = r5
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r4)
            double[][] r1 = (double[][]) r1
            r4 = 0
        L_0x06d9:
            if (r4 >= r5) goto L_0x06f7
            r6 = r18[r4]
            int r7 = r6.f7155i
            r2[r4] = r7
            float r7 = r6.f7149b
            double r7 = (double) r7
            r3[r4] = r7
            r7 = r1[r4]
            float r8 = r6.f7151d
            double r8 = (double) r8
            r17 = 0
            r7[r17] = r8
            float r6 = r6.f7152e
            double r8 = (double) r6
            r14 = 1
            r7[r14] = r8
            int r4 = r4 + r14
            goto L_0x06d9
        L_0x06f7:
            x.b r4 = new x.b
            r4.<init>(r2, r3, r1)
            r0.h = r4
        L_0x06fe:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f7131w = r1
            if (r24 == 0) goto L_0x0845
            java.util.Iterator r1 = r35.iterator()
            r2 = 2143289344(0x7fc00000, float:NaN)
        L_0x070d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x080f
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            r4 = r37
            boolean r5 = r3.equals(r4)
            if (r5 == 0) goto L_0x0727
            x.k$a r5 = new x.k$a
            r5.<init>(r3)
            goto L_0x0732
        L_0x0727:
            x.i r5 = new x.i
            r5.<init>()
            int r6 = I.c.e(r3)
            r5.f7490g = r6
        L_0x0732:
            int r6 = r5.f7503e
            r14 = 1
            if (r6 != r14) goto L_0x07fd
            boolean r6 = java.lang.Float.isNaN(r2)
            if (r6 == 0) goto L_0x07fc
            r12 = 2
            float[] r2 = new float[r12]
            r6 = 99
            float r6 = (float) r6
            r7 = 1065353216(0x3f800000, float:1.0)
            float r6 = r7 / r6
            r8 = 0
            r10 = r8
            r14 = r10
            r8 = 0
            r9 = 0
        L_0x074d:
            r7 = 100
            if (r9 >= r7) goto L_0x07f5
            float r7 = (float) r9
            float r7 = r7 * r6
            r34 = r1
            r30 = r2
            double r1 = (double) r7
            x.f r12 = r13.f7148a
            java.util.Iterator r19 = r22.iterator()
            r20 = 2143289344(0x7fc00000, float:NaN)
            r21 = 0
        L_0x0763:
            boolean r25 = r19.hasNext()
            if (r25 == 0) goto L_0x0791
            java.lang.Object r25 = r19.next()
            r26 = r1
            r1 = r25
            v.f r1 = (v.f) r1
            x.f r2 = r1.f7148a
            if (r2 == 0) goto L_0x078e
            r25 = r2
            float r2 = r1.f7149b
            int r28 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r28 >= 0) goto L_0x0784
            r21 = r2
            r12 = r25
            goto L_0x078e
        L_0x0784:
            boolean r2 = java.lang.Float.isNaN(r20)
            if (r2 == 0) goto L_0x078e
            float r1 = r1.f7149b
            r20 = r1
        L_0x078e:
            r1 = r26
            goto L_0x0763
        L_0x0791:
            r26 = r1
            if (r12 == 0) goto L_0x07af
            boolean r1 = java.lang.Float.isNaN(r20)
            if (r1 == 0) goto L_0x079d
            r20 = 1065353216(0x3f800000, float:1.0)
        L_0x079d:
            float r7 = r7 - r21
            float r20 = r20 - r21
            float r7 = r7 / r20
            double r1 = (double) r7
            double r1 = r12.a(r1)
            float r1 = (float) r1
            float r1 = r1 * r20
            float r1 = r1 + r21
            double r1 = (double) r1
            goto L_0x07b1
        L_0x07af:
            r1 = r26
        L_0x07b1:
            x.d[] r7 = r0.f7116g
            r17 = 0
            r7 = r7[r17]
            double[] r12 = r0.f7121m
            r7.getPos((double) r1, (double[]) r12)
            int[] r7 = r0.f7120l
            double[] r12 = r0.f7121m
            r31 = 0
            r26 = r1
            v.f r1 = r0.f7112c
            r25 = r1
            r28 = r7
            r29 = r12
            r25.b(r26, r28, r29, r30, r31)
            if (r9 <= 0) goto L_0x07e3
            r1 = 1
            r2 = r30[r1]
            double r1 = (double) r2
            double r14 = r14 - r1
            r17 = 0
            r1 = r30[r17]
            double r1 = (double) r1
            double r10 = r10 - r1
            double r1 = java.lang.Math.hypot(r14, r10)
            float r1 = (float) r1
            float r8 = r8 + r1
            goto L_0x07e5
        L_0x07e3:
            r17 = 0
        L_0x07e5:
            r1 = r30[r17]
            double r10 = (double) r1
            r14 = 1
            r1 = r30[r14]
            double r1 = (double) r1
            int r9 = r9 + r14
            r14 = r1
            r2 = r30
            r12 = 2
            r1 = r34
            goto L_0x074d
        L_0x07f5:
            r34 = r1
            r14 = 1
            r17 = 0
            r2 = r8
            goto L_0x0801
        L_0x07fc:
            r14 = 1
        L_0x07fd:
            r34 = r1
            r17 = 0
        L_0x0801:
            r5.setType(r3)
            java.util.HashMap r1 = r0.f7131w
            r1.put(r3, r5)
            r1 = r34
            r37 = r4
            goto L_0x070d
        L_0x080f:
            java.util.Iterator r1 = r24.iterator()
        L_0x0813:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x082b
            java.lang.Object r3 = r1.next()
            w.a r3 = (w.C0747a) r3
            boolean r4 = r3 instanceof w.c
            if (r4 == 0) goto L_0x0813
            w.c r3 = (w.c) r3
            java.util.HashMap r4 = r0.f7131w
            r3.addCycleValues(r4)
            goto L_0x0813
        L_0x082b:
            java.util.HashMap r1 = r0.f7131w
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L_0x0835:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0845
            java.lang.Object r3 = r1.next()
            x.k r3 = (x.k) r3
            r3.setup(r2)
            goto L_0x0835
        L_0x0845:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.d.setup(int, int, float, long):void");
    }

    public void setupRelative(d dVar) {
        this.f7109D = dVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" start: x: ");
        f fVar = this.f7112c;
        sb.append(fVar.f7151d);
        sb.append(" y: ");
        sb.append(fVar.f7152e);
        sb.append(" end: x: ");
        f fVar2 = this.f7113d;
        sb.append(fVar2.f7151d);
        sb.append(" y: ");
        sb.append(fVar2.f7152e);
        return sb.toString();
    }
}
