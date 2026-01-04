package w;

import java.util.HashMap;
import java.util.HashSet;
import v.g;
import x.C0780g;
import x.u;

public class d extends C0747a {

    /* renamed from: c  reason: collision with root package name */
    public int f7246c = -1;

    /* renamed from: d  reason: collision with root package name */
    public String f7247d = null;

    /* renamed from: e  reason: collision with root package name */
    public int f7248e = -1;

    /* renamed from: f  reason: collision with root package name */
    public float f7249f = Float.NaN;

    /* renamed from: g  reason: collision with root package name */
    public float f7250g = Float.NaN;
    public float h = Float.NaN;

    /* renamed from: i  reason: collision with root package name */
    public float f7251i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    public float f7252j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    public float f7253k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    public int f7254l = 0;

    public final boolean a(int i2, int i3) {
        if (i2 == 100) {
            this.f7214a = i3;
            return true;
        } else if (i2 == 508) {
            this.f7246c = i3;
            return true;
        } else if (i2 != 510) {
            return super.a(i2, i3);
        } else {
            this.f7254l = i3;
            return true;
        }
    }

    public final boolean b(int i2, float f2) {
        switch (i2) {
            case 503:
                this.f7249f = f2;
                return true;
            case 504:
                this.f7250g = f2;
                return true;
            case 505:
                this.f7249f = f2;
                this.f7250g = f2;
                return true;
            case 506:
                this.h = f2;
                return true;
            case 507:
                this.f7251i = f2;
                return true;
            default:
                return false;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c(java.lang.String r3) {
        /*
            r2 = this;
            r0 = -1
            r3.getClass()
            int r1 = r3.hashCode()
            switch(r1) {
                case -1812823328: goto L_0x004f;
                case -1127236479: goto L_0x0044;
                case -1017587252: goto L_0x0039;
                case -827014263: goto L_0x002e;
                case -200259324: goto L_0x0023;
                case 428090547: goto L_0x0018;
                case 428090548: goto L_0x000d;
                default: goto L_0x000b;
            }
        L_0x000b:
            r3 = -1
            goto L_0x0059
        L_0x000d:
            java.lang.String r1 = "percentY"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0016
            goto L_0x000b
        L_0x0016:
            r3 = 6
            goto L_0x0059
        L_0x0018:
            java.lang.String r1 = "percentX"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0021
            goto L_0x000b
        L_0x0021:
            r3 = 5
            goto L_0x0059
        L_0x0023:
            java.lang.String r1 = "sizePercent"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x002c
            goto L_0x000b
        L_0x002c:
            r3 = 4
            goto L_0x0059
        L_0x002e:
            java.lang.String r1 = "drawPath"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0037
            goto L_0x000b
        L_0x0037:
            r3 = 3
            goto L_0x0059
        L_0x0039:
            java.lang.String r1 = "percentHeight"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0042
            goto L_0x000b
        L_0x0042:
            r3 = 2
            goto L_0x0059
        L_0x0044:
            java.lang.String r1 = "percentWidth"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x004d
            goto L_0x000b
        L_0x004d:
            r3 = 1
            goto L_0x0059
        L_0x004f:
            java.lang.String r1 = "transitionEasing"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0058
            goto L_0x000b
        L_0x0058:
            r3 = 0
        L_0x0059:
            switch(r3) {
                case 0: goto L_0x006f;
                case 1: goto L_0x006c;
                case 2: goto L_0x0069;
                case 3: goto L_0x0066;
                case 4: goto L_0x0063;
                case 5: goto L_0x0060;
                case 6: goto L_0x005d;
                default: goto L_0x005c;
            }
        L_0x005c:
            return r0
        L_0x005d:
            r3 = 507(0x1fb, float:7.1E-43)
            return r3
        L_0x0060:
            r3 = 506(0x1fa, float:7.09E-43)
            return r3
        L_0x0063:
            r3 = 505(0x1f9, float:7.08E-43)
            return r3
        L_0x0066:
            r3 = 502(0x1f6, float:7.03E-43)
            return r3
        L_0x0069:
            r3 = 504(0x1f8, float:7.06E-43)
            return r3
        L_0x006c:
            r3 = 503(0x1f7, float:7.05E-43)
            return r3
        L_0x006f:
            r3 = 501(0x1f5, float:7.02E-43)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: w.d.c(java.lang.String):int");
    }

    public final boolean d(int i2, String str) {
        if (i2 != 501) {
            return super.d(i2, str);
        }
        this.f7247d = str.toString();
        return true;
    }

    /* renamed from: f */
    public final C0747a clone() {
        d dVar = new d();
        dVar.f7214a = this.f7214a;
        dVar.f7247d = this.f7247d;
        dVar.f7248e = this.f7248e;
        dVar.f7249f = this.f7249f;
        dVar.f7250g = Float.NaN;
        dVar.h = this.h;
        dVar.f7251i = this.f7251i;
        dVar.f7252j = this.f7252j;
        dVar.f7253k = this.f7253k;
        return dVar;
    }

    public void positionAttributes(g gVar, C0780g gVar2, C0780g gVar3, float f2, float f3, String[] strArr, float[] fArr) {
        int i2 = this.f7254l;
        if (i2 == 1) {
            gVar2.getClass();
            gVar3.getClass();
            double d3 = (double) 0.0f;
            float hypot = (float) Math.hypot(d3, d3);
            if (((double) hypot) < 1.0E-4d) {
                System.out.println("distance ~ 0");
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                return;
            }
            float f4 = 0.0f / hypot;
            float f5 = (f3 - 0.0f) * f4;
            float f6 = (f2 - 0.0f) * f4;
            float f7 = (f5 - f6) / hypot;
            float f8 = (f6 + f5) / hypot;
            String str = strArr[0];
            if (str == null) {
                strArr[0] = "percentX";
                strArr[1] = "percentY";
                fArr[0] = f8;
                fArr[1] = f7;
            } else if ("percentX".equals(str)) {
                fArr[0] = f8;
                fArr[1] = f7;
            }
        } else if (i2 != 2) {
            gVar2.getClass();
            gVar3.getClass();
            String str2 = strArr[0];
            if (str2 == null) {
                strArr[0] = "percentX";
                fArr[0] = (f2 - 0.0f) / 0.0f;
                strArr[1] = "percentY";
                fArr[1] = (f3 - 0.0f) / 0.0f;
            } else if ("percentX".equals(str2)) {
                fArr[0] = (f2 - 0.0f) / 0.0f;
                fArr[1] = (f3 - 0.0f) / 0.0f;
            } else {
                fArr[1] = (f2 - 0.0f) / 0.0f;
                fArr[0] = (f3 - 0.0f) / 0.0f;
            }
        } else {
            gVar2.getClass();
            gVar3.getClass();
            gVar.getClass();
            throw null;
        }
    }

    public void addValues(HashMap<String, u> hashMap) {
    }

    public void getAttributeNames(HashSet<String> hashSet) {
    }
}
