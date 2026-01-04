package y;

import B0.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import v.c;
import v.d;
import v.e;
import v.f;
import w.b;
import x.C0768A;
import x.C0769B;
import x.C0775b;
import x.C0777d;
import x.C0779f;
import x.C0781h;
import x.k;
import x.u;
import z.C0822f;
import z.g;
import z.h;

/* renamed from: y.c  reason: case insensitive filesystem */
public class C0803c implements C0769B {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f7612a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f7613b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final C0768A f7614c = new C0768A();

    /* renamed from: d  reason: collision with root package name */
    public C0779f f7615d = null;

    /* renamed from: e  reason: collision with root package name */
    public float f7616e = 0.0f;

    public C0803c(C0801a aVar) {
    }

    public final boolean a(int i2, int i3) {
        return false;
    }

    public void addCustomColor(int i2, String str, String str2, int i3) {
        C0804d dVar;
        a f2 = f(i2, str);
        if (i2 == 0) {
            dVar = f2.f7617a;
        } else if (i2 == 1) {
            dVar = f2.f7618b;
        } else {
            dVar = f2.f7619c;
        }
        dVar.addCustomColor(str2, i3);
    }

    public void addCustomFloat(int i2, String str, String str2, float f2) {
        C0804d dVar;
        a f3 = f(i2, str);
        if (i2 == 0) {
            dVar = f3.f7617a;
        } else if (i2 == 1) {
            dVar = f3.f7618b;
        } else {
            dVar = f3.f7619c;
        }
        dVar.addCustomFloat(str2, f2);
    }

    public void addKeyAttribute(String str, C0768A a3) {
        f(0, str).setKeyAttribute(a3);
    }

    public void addKeyCycle(String str, C0768A a3) {
        f(0, str).setKeyCycle(a3);
    }

    public void addKeyPosition(String str, C0768A a3) {
        f(0, str).setKeyPosition(a3);
    }

    public final boolean b(int i2, float f2) {
        if (i2 != 706) {
            return false;
        }
        this.f7616e = f2;
        return false;
    }

    public final int c(String str) {
        return 0;
    }

    public void calcStagger() {
        boolean z2;
        float f2;
        float f3;
        float f4 = this.f7616e;
        if (f4 != 0.0f) {
            if (((double) f4) < 0.0d) {
                z2 = true;
            } else {
                z2 = false;
            }
            float abs = Math.abs(f4);
            HashMap hashMap = this.f7613b;
            Iterator it = hashMap.keySet().iterator();
            do {
                f2 = Float.MAX_VALUE;
                f3 = -3.4028235E38f;
                if (!it.hasNext()) {
                    for (String str : hashMap.keySet()) {
                        f fVar = ((a) hashMap.get(str)).f7620d.f7113d;
                        float f5 = fVar.f7151d + fVar.f7152e;
                        f2 = Math.min(f2, f5);
                        f3 = Math.max(f3, f5);
                    }
                    for (String str2 : hashMap.keySet()) {
                        d dVar = ((a) hashMap.get(str2)).f7620d;
                        f fVar2 = dVar.f7113d;
                        float f6 = fVar2.f7151d + fVar2.f7152e;
                        float f7 = f3 - f2;
                        float f8 = abs - (((f6 - f2) * abs) / f7);
                        if (z2) {
                            f8 = abs - (((f3 - f6) / f7) * abs);
                        }
                        dVar.setStaggerScale(1.0f / (1.0f - abs));
                        dVar.setStaggerOffset(f8);
                    }
                    return;
                }
            } while (Float.isNaN(((a) hashMap.get((String) it.next())).f7620d.f7117i));
            for (String str3 : hashMap.keySet()) {
                float f9 = ((a) hashMap.get(str3)).f7620d.f7117i;
                if (!Float.isNaN(f9)) {
                    f2 = Math.min(f2, f9);
                    f3 = Math.max(f3, f9);
                }
            }
            for (String str4 : hashMap.keySet()) {
                d dVar2 = ((a) hashMap.get(str4)).f7620d;
                float f10 = dVar2.f7117i;
                if (!Float.isNaN(f10)) {
                    float f11 = 1.0f / (1.0f - abs);
                    float f12 = f3 - f2;
                    float f13 = abs - (((f10 - f2) * abs) / f12);
                    if (z2) {
                        f13 = abs - (((f3 - f10) / f12) * abs);
                    }
                    dVar2.setStaggerScale(f11);
                    dVar2.setStaggerOffset(f13);
                }
            }
        }
    }

    public void clear() {
        this.f7613b.clear();
    }

    public final boolean d(int i2, String str) {
        if (i2 != 705) {
            return false;
        }
        this.f7615d = C0779f.c(str);
        return false;
    }

    public final boolean e(int i2, boolean z2) {
        return false;
    }

    public final a f(int i2, String str) {
        HashMap hashMap = this.f7613b;
        a aVar = (a) hashMap.get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f7614c.applyDelta((C0769B) aVar2.f7620d);
        aVar2.f7622f.updateMotion(aVar2.f7620d);
        hashMap.put(str, aVar2);
        return aVar2;
    }

    public void fillKeyPositions(C0804d dVar, float[] fArr, float[] fArr2, float[] fArr3) {
        C0802b bVar;
        int i2 = 0;
        for (int i3 = 0; i3 <= 100; i3++) {
            HashMap hashMap = (HashMap) this.f7612a.get(Integer.valueOf(i3));
            if (!(hashMap == null || (bVar = (C0802b) hashMap.get(dVar.f7624a.f7753l)) == null)) {
                fArr[i2] = bVar.f7610b;
                fArr2[i2] = bVar.f7611c;
                fArr3[i2] = (float) bVar.f7609a;
                i2++;
            }
        }
    }

    public void interpolate(int i2, int i3, float f2) {
        C0779f fVar = this.f7615d;
        if (fVar != null) {
            f2 = (float) fVar.a((double) f2);
        }
        HashMap hashMap = this.f7613b;
        for (String str : hashMap.keySet()) {
            ((a) hashMap.get(str)).interpolate(i2, i3, f2, this);
        }
    }

    public void setTransitionProperties(C0768A a3) {
        a3.applyDelta(this.f7614c);
        a3.applyDelta((C0769B) this);
    }

    public void updateFrom(h hVar, int i2) {
        C0822f[] fVarArr = hVar.f7728W;
        C0822f fVar = fVarArr[0];
        C0822f fVar2 = fVarArr[1];
        ArrayList arrayList = hVar.f7865z0;
        int size = arrayList.size();
        a[] aVarArr = new a[size];
        for (int i3 = 0; i3 < size; i3++) {
            g gVar = (g) arrayList.get(i3);
            a f2 = f(i2, gVar.f7753l);
            aVarArr[i3] = f2;
            f2.update(gVar, i2);
            String str = f2.f7620d.f7112c.f7156j;
            if (str != null) {
                f2.setPathRelative(f(i2, str));
            }
        }
        calcStagger();
    }

    public void addKeyAttribute(String str, C0768A a3, c[] cVarArr) {
        f(0, str).setKeyAttribute(a3, cVarArr);
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [java.lang.Object, y.b] */
    public void addKeyPosition(String str, int i2, int i3, float f2, float f3) {
        C0768A a3 = new C0768A();
        a3.add(510, 2);
        a3.add(100, i2);
        a3.add(506, f2);
        a3.add(507, f3);
        f(0, str).setKeyPosition(a3);
        ? obj = new Object();
        obj.f7609a = i2;
        obj.f7610b = f2;
        obj.f7611c = f3;
        HashMap hashMap = this.f7612a;
        HashMap hashMap2 = (HashMap) hashMap.get(Integer.valueOf(i2));
        if (hashMap2 == null) {
            hashMap2 = new HashMap();
            hashMap.put(Integer.valueOf(i2), hashMap2);
        }
        hashMap2.put(str, obj);
    }

    /* renamed from: y.c$a */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final C0804d f7617a;

        /* renamed from: b  reason: collision with root package name */
        public final C0804d f7618b;

        /* renamed from: c  reason: collision with root package name */
        public final C0804d f7619c;

        /* renamed from: d  reason: collision with root package name */
        public final d f7620d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f7621e = true;

        /* renamed from: f  reason: collision with root package name */
        public final v.g f7622f;

        /* renamed from: g  reason: collision with root package name */
        public final v.g f7623g;
        public final v.g h;

        public a() {
            new C0781h();
            C0804d dVar = new C0804d();
            this.f7617a = dVar;
            C0804d dVar2 = new C0804d();
            this.f7618b = dVar2;
            C0804d dVar3 = new C0804d();
            this.f7619c = dVar3;
            v.g gVar = new v.g(dVar);
            this.f7622f = gVar;
            v.g gVar2 = new v.g(dVar2);
            this.f7623g = gVar2;
            this.h = new v.g(dVar3);
            d dVar4 = new d(gVar);
            this.f7620d = dVar4;
            dVar4.setStart(gVar);
            dVar4.setEnd(gVar2);
        }

        public void interpolate(int i2, int i3, float f2, C0803c cVar) {
            char c3;
            d dVar;
            float f3;
            float f4;
            float f5;
            d dVar2;
            d dVar3;
            float f6;
            if (this.f7621e) {
                this.f7620d.setup(i2, i3, 1.0f, System.nanoTime());
                this.f7621e = false;
            }
            int i4 = i2;
            int i5 = i3;
            C0804d.interpolate(i4, i5, this.f7619c, this.f7617a, this.f7618b, cVar, f2);
            this.f7619c.getClass();
            System.nanoTime();
            d dVar4 = this.f7620d;
            float f7 = dVar4.f(f2, (float[]) null);
            int i6 = dVar4.f7106A;
            if (i6 != -1) {
                float f8 = 1.0f / ((float) i6);
                float floor = ((float) Math.floor((double) (f7 / f8))) * f8;
                float f9 = (f7 % f8) / f8;
                if (!Float.isNaN(dVar4.f7107B)) {
                    f9 = (f9 + dVar4.f7107B) % 1.0f;
                }
                q qVar = dVar4.f7108C;
                if (qVar != null) {
                    f6 = (float) ((C0779f) qVar.f279b).a((double) f9);
                } else if (((double) f9) > 0.5d) {
                    f6 = 1.0f;
                } else {
                    f6 = 0.0f;
                }
                f7 = (f6 * f8) + floor;
            }
            float f10 = f7;
            HashMap hashMap = dVar4.f7130v;
            v.g gVar = this.h;
            if (hashMap != null) {
                for (u property : hashMap.values()) {
                    property.setProperty(gVar, f10);
                }
            }
            C0777d[] dVarArr = dVar4.f7116g;
            f fVar = dVar4.f7112c;
            if (dVarArr != null) {
                double d3 = (double) f10;
                dVarArr[0].getPos(d3, dVar4.f7121m);
                dVar4.f7116g[0].getSlope(d3, dVar4.f7122n);
                C0775b bVar = dVar4.h;
                if (bVar != null) {
                    double[] dArr = dVar4.f7121m;
                    c3 = 0;
                    if (dArr.length > 0) {
                        bVar.getPos(d3, dArr);
                        dVar4.h.getSlope(d3, dVar4.f7122n);
                    }
                } else {
                    c3 = 0;
                }
                int[] iArr = dVar4.f7120l;
                double[] dArr2 = dVar4.f7121m;
                double[] dArr3 = dVar4.f7122n;
                float f11 = fVar.f7151d;
                float f12 = fVar.f7152e;
                float f13 = fVar.f7153f;
                float f14 = fVar.f7154g;
                if (iArr.length != 0) {
                    if (fVar.f7160n.length <= iArr[iArr.length - 1]) {
                        int i7 = iArr[iArr.length - 1] + 1;
                        fVar.f7160n = new double[i7];
                        fVar.f7161o = new double[i7];
                    }
                }
                float f15 = f11;
                double[] dArr4 = dArr2;
                Arrays.fill(fVar.f7160n, Double.NaN);
                for (int i8 = 0; i8 < iArr.length; i8++) {
                    double[] dArr5 = fVar.f7160n;
                    int i9 = iArr[i8];
                    dArr5[i9] = dArr4[i8];
                    fVar.f7161o[i9] = dArr3[i8];
                }
                float f16 = Float.NaN;
                float f17 = f15;
                int i10 = 0;
                float f18 = 0.0f;
                float f19 = 0.0f;
                float f20 = 0.0f;
                float f21 = 0.0f;
                while (true) {
                    double[] dArr6 = fVar.f7160n;
                    f3 = f13;
                    double[] dArr7 = dArr6;
                    if (i10 >= dArr6.length) {
                        break;
                    }
                    if (Double.isNaN(dArr7[i10])) {
                        dVar3 = dVar4;
                    } else {
                        double d4 = 0.0d;
                        if (!Double.isNaN(fVar.f7160n[i10])) {
                            d4 = fVar.f7160n[i10] + 0.0d;
                        }
                        dVar3 = dVar4;
                        float f22 = (float) d4;
                        float f23 = (float) fVar.f7161o[i10];
                        if (i10 == 1) {
                            f18 = f23;
                            f17 = f22;
                        } else if (i10 == 2) {
                            f19 = f23;
                            f12 = f22;
                        } else if (i10 == 3) {
                            f20 = f23;
                            f3 = f22;
                        } else if (i10 == 4) {
                            f21 = f23;
                            f14 = f22;
                        } else if (i10 == 5) {
                            f16 = f22;
                        }
                    }
                    i10++;
                    dVar4 = dVar3;
                    f13 = f3;
                }
                d dVar5 = dVar4;
                d dVar6 = fVar.f7158l;
                if (dVar6 != null) {
                    float[] fArr = new float[2];
                    dVar2 = dVar5;
                    float[] fArr2 = new float[2];
                    dVar6.getCenter(d3, fArr, fArr2);
                    float f24 = fArr[c3];
                    float f25 = fArr[1];
                    float f26 = fArr2[c3];
                    float f27 = fArr2[1];
                    f5 = f10;
                    f4 = f14;
                    double d5 = (double) f17;
                    double d6 = (double) f12;
                    double sin = (Math.sin(d6) * d5) + ((double) f24);
                    double d7 = d6;
                    float f28 = (float) (sin - ((double) (f3 / 2.0f)));
                    f12 = (float) ((((double) f25) - (Math.cos(d7) * d5)) - ((double) (f4 / 2.0f)));
                    double d8 = (double) f18;
                    double d9 = (double) f19;
                    float cos = (float) ((Math.cos(d7) * d5 * d9) + (Math.sin(d7) * d8) + ((double) f26));
                    float f29 = f28;
                    float sin2 = (float) ((Math.sin(d7) * d5 * d9) + (((double) f27) - (Math.cos(d7) * d8)));
                    if (dArr3.length >= 2) {
                        dArr3[c3] = (double) cos;
                        dArr3[1] = (double) sin2;
                    }
                    if (!Float.isNaN(f16)) {
                        gVar.setRotationZ((float) (Math.toDegrees(Math.atan2((double) sin2, (double) cos)) + ((double) f16)));
                    }
                    f17 = f29;
                } else {
                    dVar2 = dVar5;
                    f5 = f10;
                    f4 = f14;
                    if (!Float.isNaN(f16)) {
                        gVar.setRotationZ(((float) (Math.toDegrees(Math.atan2((double) ((f21 / 2.0f) + f19), (double) ((f20 / 2.0f) + f18))) + ((double) f16))) + 0.0f);
                    }
                }
                float f30 = f17 + 0.5f;
                float f31 = f12 + 0.5f;
                gVar.layout((int) f30, (int) f31, (int) (f30 + f3), (int) (f31 + f4));
                dVar = dVar2;
                if (dVar.f7134z == -1) {
                    int i11 = 1;
                    while (true) {
                        C0777d[] dVarArr2 = dVar.f7116g;
                        if (i11 >= dVarArr2.length) {
                            break;
                        }
                        C0777d dVar7 = dVarArr2[i11];
                        float[] fArr3 = dVar.f7125q;
                        dVar7.getPos(d3, fArr3);
                        ((c) fVar.f7159m.get(dVar.f7123o[i11 - 1])).setInterpolatedValue(gVar, fArr3);
                        i11++;
                    }
                    e eVar = dVar.f7114e;
                    eVar.getClass();
                    if (f5 <= 0.0f) {
                        gVar.setVisibility(eVar.f7136b);
                    } else {
                        e eVar2 = dVar.f7115f;
                        if (f5 >= 1.0f) {
                            gVar.setVisibility(eVar2.f7136b);
                        } else if (eVar2.f7136b != eVar.f7136b) {
                            gVar.setVisibility(4);
                        }
                    }
                    if (dVar.f7132x != null) {
                        int i12 = 0;
                        while (true) {
                            w.f[] fVarArr = dVar.f7132x;
                            if (i12 >= fVarArr.length) {
                                break;
                            }
                            fVarArr[i12].conditionallyFire(f5, gVar);
                            i12++;
                        }
                    }
                    f10 = f5;
                } else {
                    throw null;
                }
            } else {
                dVar = dVar4;
                c3 = 0;
                float f32 = fVar.f7151d;
                f fVar2 = dVar.f7113d;
                float g2 = I.c.g(fVar2.f7151d, f32, f10, f32);
                float f33 = fVar.f7152e;
                float g3 = I.c.g(fVar2.f7152e, f33, f10, f33);
                float f34 = fVar.f7153f;
                float g4 = I.c.g(fVar2.f7153f, f34, f10, f34);
                float f35 = fVar.f7154g;
                float f36 = g2 + 0.5f;
                float f37 = g3 + 0.5f;
                gVar.layout((int) f36, (int) f37, (int) (f36 + g4), (int) (f37 + I.c.g(fVar2.f7154g, f35, f10, f35)));
            }
            HashMap hashMap2 = dVar.f7131w;
            if (hashMap2 != null) {
                for (k kVar : hashMap2.values()) {
                    if (kVar instanceof k.a) {
                        double[] dArr8 = dVar.f7122n;
                        ((k.a) kVar).setPathRotate(gVar, f10, dArr8[c3], dArr8[1]);
                    } else {
                        kVar.setProperty(gVar, f10);
                    }
                }
            }
        }

        public void setKeyAttribute(C0768A a3) {
            b bVar = new b();
            a3.applyDelta((C0769B) bVar);
            this.f7620d.addKey(bVar);
        }

        public void setKeyCycle(C0768A a3) {
            w.c cVar = new w.c();
            a3.applyDelta((C0769B) cVar);
            this.f7620d.addKey(cVar);
        }

        public void setKeyPosition(C0768A a3) {
            w.d dVar = new w.d();
            a3.applyDelta((C0769B) dVar);
            this.f7620d.addKey(dVar);
        }

        public void setPathRelative(a aVar) {
            this.f7620d.setupRelative(aVar.f7620d);
        }

        public void update(g gVar, int i2) {
            d dVar = this.f7620d;
            if (i2 == 0) {
                this.f7617a.b(gVar);
                v.g gVar2 = this.f7622f;
                gVar2.updateMotion(gVar2);
                dVar.setStart(gVar2);
                this.f7621e = true;
            } else if (i2 == 1) {
                this.f7618b.b(gVar);
                dVar.setEnd(this.f7623g);
                this.f7621e = true;
            }
        }

        public void setKeyAttribute(C0768A a3, c[] cVarArr) {
            b bVar = new b();
            a3.applyDelta((C0769B) bVar);
            if (cVarArr != null) {
                for (c cVar : cVarArr) {
                    bVar.f7215b.put(cVar.f7100a, cVar);
                }
            }
            this.f7620d.addKey(bVar);
        }
    }

    public void setTouchUp(float f2, long j2, float f3, float f4) {
    }
}
