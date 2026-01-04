package y;

import I.c;
import java.util.HashMap;
import java.util.Set;
import v.b;
import z.g;

/* renamed from: y.d  reason: case insensitive filesystem */
public class C0804d {

    /* renamed from: a  reason: collision with root package name */
    public g f7624a = null;

    /* renamed from: b  reason: collision with root package name */
    public int f7625b = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f7626c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f7627d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f7628e = 0;

    /* renamed from: f  reason: collision with root package name */
    public float f7629f = Float.NaN;

    /* renamed from: g  reason: collision with root package name */
    public float f7630g = Float.NaN;
    public float h = Float.NaN;

    /* renamed from: i  reason: collision with root package name */
    public float f7631i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    public float f7632j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    public float f7633k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    public float f7634l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    public float f7635m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    public float f7636n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public float f7637o = Float.NaN;

    /* renamed from: p  reason: collision with root package name */
    public float f7638p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    public final HashMap f7639q = new HashMap();

    public C0804d() {
    }

    public static float a(float f2, float f3, float f4, float f5) {
        boolean isNaN = Float.isNaN(f2);
        boolean isNaN2 = Float.isNaN(f3);
        if (isNaN && isNaN2) {
            return Float.NaN;
        }
        if (isNaN) {
            f2 = f4;
        }
        if (isNaN2) {
            f3 = f4;
        }
        return c.g(f3, f2, f5, f2);
    }

    public static void interpolate(int i2, int i3, C0804d dVar, C0804d dVar2, C0804d dVar3, C0803c cVar, float f2) {
        float f3;
        float f4;
        int i4;
        int i5;
        int i6;
        float f5;
        HashMap hashMap;
        C0802b bVar;
        C0802b bVar2;
        int i7;
        int i8;
        int i9;
        int i10 = i2;
        int i11 = i3;
        C0804d dVar4 = dVar;
        C0804d dVar5 = dVar2;
        C0804d dVar6 = dVar3;
        C0803c cVar2 = cVar;
        float f6 = f2;
        float f7 = 100.0f * f6;
        int i12 = (int) f7;
        int i13 = dVar5.f7625b;
        int i14 = dVar5.f7626c;
        int i15 = dVar6.f7625b;
        int i16 = dVar6.f7626c;
        int i17 = dVar5.f7627d - i13;
        int i18 = dVar5.f7628e - i14;
        int i19 = dVar6.f7627d - i15;
        float f8 = f7;
        int i20 = dVar6.f7628e - i16;
        int i21 = i12;
        float f9 = dVar5.f7638p;
        float f10 = dVar6.f7638p;
        if (!Float.isNaN(f9) || Float.isNaN(f10)) {
            f3 = f9;
        } else {
            f3 = 1.0f;
        }
        if (Float.isNaN(f3) || !Float.isNaN(f10)) {
            f4 = f10;
        } else {
            f4 = 1.0f;
        }
        if (dVar4.f7624a == null || cVar2.f7612a.size() <= 0) {
            f5 = f6;
            i4 = i15;
            i5 = i14;
            i6 = i13;
        } else {
            String str = dVar4.f7624a.f7753l;
            int i22 = i13;
            int i23 = i21;
            while (true) {
                hashMap = cVar2.f7612a;
                if (i23 < 0) {
                    bVar = null;
                    break;
                }
                HashMap hashMap2 = (HashMap) hashMap.get(Integer.valueOf(i23));
                if (hashMap2 != null && (bVar = (C0802b) hashMap2.get(str)) != null) {
                    break;
                }
                i23--;
                cVar2 = cVar;
            }
            String str2 = dVar4.f7624a.f7753l;
            int i24 = i14;
            int i25 = i21;
            int i26 = i15;
            while (true) {
                if (i25 > 100) {
                    bVar2 = null;
                    break;
                }
                HashMap hashMap3 = (HashMap) hashMap.get(Integer.valueOf(i25));
                if (hashMap3 != null && (bVar2 = (C0802b) hashMap3.get(str2)) != null) {
                    break;
                }
                i25++;
            }
            if (bVar == bVar2) {
                bVar2 = null;
            }
            if (bVar != null) {
                i6 = (int) (bVar.f7610b * ((float) i10));
                i5 = (int) (bVar.f7611c * ((float) i11));
                i7 = bVar.f7609a;
            } else {
                i5 = i24;
                i6 = i22;
                i7 = 0;
            }
            if (bVar2 != null) {
                i9 = (int) (bVar2.f7610b * ((float) i10));
                i16 = (int) (bVar2.f7611c * ((float) i11));
                i8 = bVar2.f7609a;
            } else {
                i9 = i26;
                i8 = 100;
            }
            f5 = (f8 - ((float) i7)) / ((float) (i8 - i7));
            i4 = i9;
        }
        dVar4.f7624a = dVar5.f7624a;
        int i27 = (int) ((((float) (i4 - i6)) * f5) + ((float) i6));
        dVar4.f7625b = i27;
        int i28 = (int) ((f5 * ((float) (i16 - i5))) + ((float) i5));
        dVar4.f7626c = i28;
        float f11 = 1.0f - f6;
        dVar4.f7627d = i27 + ((int) ((((float) i19) * f6) + (((float) i17) * f11)));
        dVar4.f7628e = i28 + ((int) ((((float) i20) * f6) + (f11 * ((float) i18))));
        dVar4.f7629f = a(dVar5.f7629f, dVar6.f7629f, 0.5f, f6);
        dVar4.f7630g = a(dVar5.f7630g, dVar6.f7630g, 0.5f, f6);
        dVar4.h = a(dVar5.h, dVar6.h, 0.0f, f6);
        dVar4.f7631i = a(dVar5.f7631i, dVar6.f7631i, 0.0f, f6);
        dVar4.f7632j = a(dVar5.f7632j, dVar6.f7632j, 0.0f, f6);
        dVar4.f7636n = a(dVar5.f7636n, dVar6.f7636n, 1.0f, f6);
        dVar4.f7637o = a(dVar5.f7637o, dVar6.f7637o, 1.0f, f6);
        dVar4.f7633k = a(dVar5.f7633k, dVar6.f7633k, 0.0f, f6);
        dVar4.f7634l = a(dVar5.f7634l, dVar6.f7634l, 0.0f, f6);
        dVar4.f7635m = a(dVar5.f7635m, dVar6.f7635m, 0.0f, f6);
        dVar4.f7638p = a(f3, f4, 1.0f, f6);
        HashMap hashMap4 = dVar6.f7639q;
        Set<String> keySet = hashMap4.keySet();
        HashMap hashMap5 = dVar4.f7639q;
        hashMap5.clear();
        for (String str3 : keySet) {
            HashMap hashMap6 = dVar5.f7639q;
            if (hashMap6.containsKey(str3)) {
                v.c cVar3 = (v.c) hashMap6.get(str3);
                v.c cVar4 = (v.c) hashMap4.get(str3);
                v.c cVar5 = new v.c(cVar3);
                hashMap5.put(str3, cVar5);
                if (cVar3.c() == 1) {
                    cVar5.setValue((Object) Float.valueOf(a(cVar3.b(), cVar4.b(), 0.0f, f6)));
                } else {
                    int c3 = cVar3.c();
                    float[] fArr = new float[c3];
                    float[] fArr2 = new float[c3];
                    cVar3.getValuesToInterpolate(fArr);
                    cVar4.getValuesToInterpolate(fArr2);
                    for (int i29 = 0; i29 < c3; i29++) {
                        fArr[i29] = a(fArr[i29], fArr2[i29], 0.0f, f6);
                        cVar5.setValue(fArr);
                    }
                }
            }
        }
    }

    public void addCustomColor(String str, int i2) {
        setCustomAttribute(str, 902, i2);
    }

    public void addCustomFloat(String str, float f2) {
        setCustomAttribute(str, 901, f2);
    }

    public final void b(g gVar) {
        if (gVar != null) {
            this.f7624a = gVar;
            this.f7625b = gVar.l();
            this.f7626c = this.f7624a.m();
            g gVar2 = this.f7624a;
            this.f7627d = gVar2.l() + gVar2.f7730Y;
            g gVar3 = this.f7624a;
            this.f7628e = gVar3.m() + gVar3.f7731Z;
            updateAttributes(this.f7624a.f7751k);
        }
    }

    public void setCustomAttribute(String str, int i2, float f2) {
        HashMap hashMap = this.f7639q;
        if (hashMap.containsKey(str)) {
            ((v.c) hashMap.get(str)).setFloatValue(f2);
        } else {
            hashMap.put(str, new v.c(str, i2, f2));
        }
    }

    public void updateAttributes(C0804d dVar) {
        if (dVar != null) {
            this.f7629f = dVar.f7629f;
            this.f7630g = dVar.f7630g;
            this.h = dVar.h;
            this.f7631i = dVar.f7631i;
            this.f7632j = dVar.f7632j;
            this.f7633k = dVar.f7633k;
            this.f7634l = dVar.f7634l;
            this.f7635m = dVar.f7635m;
            this.f7636n = dVar.f7636n;
            this.f7637o = dVar.f7637o;
            this.f7638p = dVar.f7638p;
            HashMap hashMap = this.f7639q;
            hashMap.clear();
            for (v.c cVar : dVar.f7639q.values()) {
                hashMap.put(cVar.f7100a, new v.c(cVar));
            }
        }
    }

    public void setCustomAttribute(String str, int i2, int i3) {
        HashMap hashMap = this.f7639q;
        if (hashMap.containsKey(str)) {
            ((v.c) hashMap.get(str)).setIntValue(i3);
        } else {
            hashMap.put(str, new v.c(str, i2, i3));
        }
    }

    public void setCustomAttribute(String str, int i2, boolean z2) {
        HashMap hashMap = this.f7639q;
        if (hashMap.containsKey(str)) {
            ((v.c) hashMap.get(str)).setBooleanValue(z2);
        } else {
            hashMap.put(str, new v.c(str, i2, z2));
        }
    }

    public void setCustomAttribute(String str, int i2, String str2) {
        HashMap hashMap = this.f7639q;
        if (hashMap.containsKey(str)) {
            ((v.c) hashMap.get(str)).setStringValue(str2);
        } else {
            hashMap.put(str, new v.c(str, i2, str2));
        }
    }

    public C0804d(g gVar) {
        this.f7624a = gVar;
    }

    public C0804d(C0804d dVar) {
        this.f7624a = dVar.f7624a;
        this.f7625b = dVar.f7625b;
        this.f7626c = dVar.f7626c;
        this.f7627d = dVar.f7627d;
        this.f7628e = dVar.f7628e;
        updateAttributes(dVar);
    }

    public void setCustomValue(b bVar, float[] fArr) {
    }
}
