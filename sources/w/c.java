package w;

import java.io.PrintStream;
import java.util.HashMap;
import java.util.HashSet;
import x.C0771D;
import x.k;
import x.u;

public class c extends C0747a {

    /* renamed from: c  reason: collision with root package name */
    public int f7230c = -1;

    /* renamed from: d  reason: collision with root package name */
    public String f7231d = null;

    /* renamed from: e  reason: collision with root package name */
    public float f7232e = Float.NaN;

    /* renamed from: f  reason: collision with root package name */
    public float f7233f = 0.0f;

    /* renamed from: g  reason: collision with root package name */
    public float f7234g = 0.0f;
    public float h = Float.NaN;

    /* renamed from: i  reason: collision with root package name */
    public float f7235i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    public float f7236j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    public float f7237k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    public float f7238l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    public float f7239m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    public float f7240n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public float f7241o = Float.NaN;

    /* renamed from: p  reason: collision with root package name */
    public float f7242p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    public float f7243q = Float.NaN;

    /* renamed from: r  reason: collision with root package name */
    public float f7244r = Float.NaN;

    /* renamed from: s  reason: collision with root package name */
    public float f7245s = Float.NaN;

    public c() {
        this.f7215b = new HashMap();
    }

    public final boolean a(int i2, int i3) {
        if (i2 != 401) {
            if (i2 == 421) {
                this.f7230c = i3;
            } else if (b(i2, (float) i3)) {
                return true;
            } else {
                return super.a(i2, i3);
            }
        }
        return true;
    }

    public void addCycleValues(HashMap<String, k> hashMap) {
        k kVar;
        k kVar2;
        HashMap<String, k> hashMap2 = hashMap;
        for (String next : hashMap2.keySet()) {
            if (next.startsWith("CUSTOM")) {
                v.c cVar = (v.c) this.f7215b.get(next.substring(7));
                if (!(cVar == null || cVar.f7101b != 901 || (kVar2 = hashMap2.get(next)) == null)) {
                    kVar2.setPoint(this.f7214a, this.f7230c, this.f7231d, -1, this.f7232e, this.f7233f, this.f7234g / 360.0f, cVar.b(), cVar);
                }
            } else {
                float g2 = g(next);
                if (!Float.isNaN(g2) && (kVar = hashMap2.get(next)) != null) {
                    int i2 = this.f7214a;
                    int i3 = this.f7230c;
                    String str = this.f7231d;
                    float f2 = this.f7232e;
                    kVar.setPoint(i2, i3, str, -1, f2, this.f7233f, this.f7234g / 360.0f, g2);
                }
            }
        }
    }

    public final boolean b(int i2, float f2) {
        if (i2 == 315) {
            this.h = f2;
            return true;
        } else if (i2 == 403) {
            this.f7235i = f2;
            return true;
        } else if (i2 != 416) {
            switch (i2) {
                case 304:
                    this.f7243q = f2;
                    return true;
                case 305:
                    this.f7244r = f2;
                    return true;
                case 306:
                    this.f7245s = f2;
                    return true;
                case 307:
                    this.f7236j = f2;
                    return true;
                case 308:
                    this.f7239m = f2;
                    return true;
                case 309:
                    this.f7240n = f2;
                    return true;
                case 310:
                    this.f7237k = f2;
                    return true;
                case 311:
                    this.f7241o = f2;
                    return true;
                case 312:
                    this.f7242p = f2;
                    return true;
                default:
                    switch (i2) {
                        case 423:
                            this.f7232e = f2;
                            return true;
                        case 424:
                            this.f7233f = f2;
                            return true;
                        case 425:
                            this.f7234g = f2;
                            return true;
                        default:
                            return false;
                    }
            }
        } else {
            this.f7238l = f2;
            return true;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c(java.lang.String r3) {
        /*
            r2 = this;
            r3.getClass()
            r0 = -1
            int r1 = r3.hashCode()
            switch(r1) {
                case -1581616630: goto L_0x010f;
                case -1310311125: goto L_0x0103;
                case -1249320806: goto L_0x00f7;
                case -1249320805: goto L_0x00eb;
                case -1249320804: goto L_0x00df;
                case -1225497657: goto L_0x00d3;
                case -1225497656: goto L_0x00c7;
                case -1225497655: goto L_0x00bb;
                case -1019779949: goto L_0x00ad;
                case -1001078227: goto L_0x009f;
                case -991726143: goto L_0x0091;
                case -987906986: goto L_0x0083;
                case -987906985: goto L_0x0076;
                case -908189618: goto L_0x0069;
                case -908189617: goto L_0x005c;
                case 92909918: goto L_0x004f;
                case 106629499: goto L_0x0042;
                case 579057826: goto L_0x0035;
                case 803192288: goto L_0x0028;
                case 1532805160: goto L_0x001b;
                case 1941332754: goto L_0x000e;
                default: goto L_0x000b;
            }
        L_0x000b:
            r3 = -1
            goto L_0x011a
        L_0x000e:
            java.lang.String r1 = "visibility"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0017
            goto L_0x000b
        L_0x0017:
            r3 = 20
            goto L_0x011a
        L_0x001b:
            java.lang.String r1 = "waveShape"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0024
            goto L_0x000b
        L_0x0024:
            r3 = 19
            goto L_0x011a
        L_0x0028:
            java.lang.String r1 = "pathRotate"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0031
            goto L_0x000b
        L_0x0031:
            r3 = 18
            goto L_0x011a
        L_0x0035:
            java.lang.String r1 = "curveFit"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x003e
            goto L_0x000b
        L_0x003e:
            r3 = 17
            goto L_0x011a
        L_0x0042:
            java.lang.String r1 = "phase"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x004b
            goto L_0x000b
        L_0x004b:
            r3 = 16
            goto L_0x011a
        L_0x004f:
            java.lang.String r1 = "alpha"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0058
            goto L_0x000b
        L_0x0058:
            r3 = 15
            goto L_0x011a
        L_0x005c:
            java.lang.String r1 = "scaleY"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0065
            goto L_0x000b
        L_0x0065:
            r3 = 14
            goto L_0x011a
        L_0x0069:
            java.lang.String r1 = "scaleX"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0072
            goto L_0x000b
        L_0x0072:
            r3 = 13
            goto L_0x011a
        L_0x0076:
            java.lang.String r1 = "pivotY"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x007f
            goto L_0x000b
        L_0x007f:
            r3 = 12
            goto L_0x011a
        L_0x0083:
            java.lang.String r1 = "pivotX"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x008d
            goto L_0x000b
        L_0x008d:
            r3 = 11
            goto L_0x011a
        L_0x0091:
            java.lang.String r1 = "period"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x009b
            goto L_0x000b
        L_0x009b:
            r3 = 10
            goto L_0x011a
        L_0x009f:
            java.lang.String r1 = "progress"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x00a9
            goto L_0x000b
        L_0x00a9:
            r3 = 9
            goto L_0x011a
        L_0x00ad:
            java.lang.String r1 = "offset"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x00b7
            goto L_0x000b
        L_0x00b7:
            r3 = 8
            goto L_0x011a
        L_0x00bb:
            java.lang.String r1 = "translationZ"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x00c5
            goto L_0x000b
        L_0x00c5:
            r3 = 7
            goto L_0x011a
        L_0x00c7:
            java.lang.String r1 = "translationY"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x00d1
            goto L_0x000b
        L_0x00d1:
            r3 = 6
            goto L_0x011a
        L_0x00d3:
            java.lang.String r1 = "translationX"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x00dd
            goto L_0x000b
        L_0x00dd:
            r3 = 5
            goto L_0x011a
        L_0x00df:
            java.lang.String r1 = "rotationZ"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x00e9
            goto L_0x000b
        L_0x00e9:
            r3 = 4
            goto L_0x011a
        L_0x00eb:
            java.lang.String r1 = "rotationY"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x00f5
            goto L_0x000b
        L_0x00f5:
            r3 = 3
            goto L_0x011a
        L_0x00f7:
            java.lang.String r1 = "rotationX"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0101
            goto L_0x000b
        L_0x0101:
            r3 = 2
            goto L_0x011a
        L_0x0103:
            java.lang.String r1 = "easing"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x010d
            goto L_0x000b
        L_0x010d:
            r3 = 1
            goto L_0x011a
        L_0x010f:
            java.lang.String r1 = "customWave"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x0119
            goto L_0x000b
        L_0x0119:
            r3 = 0
        L_0x011a:
            switch(r3) {
                case 0: goto L_0x015a;
                case 1: goto L_0x0157;
                case 2: goto L_0x0154;
                case 3: goto L_0x0151;
                case 4: goto L_0x014e;
                case 5: goto L_0x014b;
                case 6: goto L_0x0148;
                case 7: goto L_0x0145;
                case 8: goto L_0x0142;
                case 9: goto L_0x013f;
                case 10: goto L_0x013c;
                case 11: goto L_0x0139;
                case 12: goto L_0x0136;
                case 13: goto L_0x0133;
                case 14: goto L_0x0130;
                case 15: goto L_0x012d;
                case 16: goto L_0x012a;
                case 17: goto L_0x0127;
                case 18: goto L_0x0124;
                case 19: goto L_0x0121;
                case 20: goto L_0x011e;
                default: goto L_0x011d;
            }
        L_0x011d:
            return r0
        L_0x011e:
            r3 = 402(0x192, float:5.63E-43)
            return r3
        L_0x0121:
            r3 = 421(0x1a5, float:5.9E-43)
            return r3
        L_0x0124:
            r3 = 416(0x1a0, float:5.83E-43)
            return r3
        L_0x0127:
            r3 = 401(0x191, float:5.62E-43)
            return r3
        L_0x012a:
            r3 = 425(0x1a9, float:5.96E-43)
            return r3
        L_0x012d:
            r3 = 403(0x193, float:5.65E-43)
            return r3
        L_0x0130:
            r3 = 312(0x138, float:4.37E-43)
            return r3
        L_0x0133:
            r3 = 311(0x137, float:4.36E-43)
            return r3
        L_0x0136:
            r3 = 314(0x13a, float:4.4E-43)
            return r3
        L_0x0139:
            r3 = 313(0x139, float:4.39E-43)
            return r3
        L_0x013c:
            r3 = 423(0x1a7, float:5.93E-43)
            return r3
        L_0x013f:
            r3 = 315(0x13b, float:4.41E-43)
            return r3
        L_0x0142:
            r3 = 424(0x1a8, float:5.94E-43)
            return r3
        L_0x0145:
            r3 = 306(0x132, float:4.29E-43)
            return r3
        L_0x0148:
            r3 = 305(0x131, float:4.27E-43)
            return r3
        L_0x014b:
            r3 = 304(0x130, float:4.26E-43)
            return r3
        L_0x014e:
            r3 = 310(0x136, float:4.34E-43)
            return r3
        L_0x0151:
            r3 = 309(0x135, float:4.33E-43)
            return r3
        L_0x0154:
            r3 = 308(0x134, float:4.32E-43)
            return r3
        L_0x0157:
            r3 = 420(0x1a4, float:5.89E-43)
            return r3
        L_0x015a:
            r3 = 422(0x1a6, float:5.91E-43)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: w.c.c(java.lang.String):int");
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        return null;
    }

    public final boolean d(int i2, String str) {
        if (i2 != 420) {
            if (i2 != 422) {
                return super.d(i2, str);
            }
            this.f7231d = str;
        }
        return true;
    }

    public void dump() {
        PrintStream printStream = System.out;
        printStream.println("MotionKeyCycle{mWaveShape=" + this.f7230c + ", mWavePeriod=" + this.f7232e + ", mWaveOffset=" + this.f7233f + ", mWavePhase=" + this.f7234g + ", mRotation=" + this.f7237k + '}');
    }

    public final C0747a f() {
        return null;
    }

    public final float g(String str) {
        str.getClass();
        char c3 = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c3 = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c3 = 1;
                    break;
                }
                break;
            case -1249320804:
                if (str.equals("rotationZ")) {
                    c3 = 2;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c3 = 3;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c3 = 4;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c3 = 5;
                    break;
                }
                break;
            case -1019779949:
                if (str.equals("offset")) {
                    c3 = 6;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c3 = 7;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c3 = 8;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c3 = 9;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c3 = 10;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c3 = 11;
                    break;
                }
                break;
            case 106629499:
                if (str.equals("phase")) {
                    c3 = 12;
                    break;
                }
                break;
            case 803192288:
                if (str.equals("pathRotate")) {
                    c3 = 13;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                return this.f7239m;
            case 1:
                return this.f7240n;
            case 2:
                return this.f7237k;
            case 3:
                return this.f7243q;
            case 4:
                return this.f7244r;
            case 5:
                return this.f7245s;
            case 6:
                return this.f7233f;
            case 7:
                return this.h;
            case 8:
                return this.f7241o;
            case 9:
                return this.f7242p;
            case 10:
                return this.f7236j;
            case 11:
                return this.f7235i;
            case 12:
                return this.f7234g;
            case 13:
                return this.f7238l;
            default:
                return Float.NaN;
        }
    }

    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f7235i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f7236j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f7237k)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f7239m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f7240n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f7241o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f7242p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f7238l)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f7243q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f7244r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f7245s)) {
            hashSet.add("translationZ");
        }
        if (this.f7215b.size() > 0) {
            for (String str : this.f7215b.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void printAttributes() {
        HashSet hashSet = new HashSet();
        getAttributeNames(hashSet);
        C0771D.log(" ------------- " + this.f7214a + " -------------");
        C0771D.log("MotionKeyCycle{Shape=" + this.f7230c + ", Period=" + this.f7232e + ", Offset=" + this.f7233f + ", Phase=" + this.f7234g + '}');
        String[] strArr = (String[]) hashSet.toArray(new String[0]);
        for (int i2 = 0; i2 < strArr.length; i2++) {
            C0771D.log(strArr[i2] + ":" + g(strArr[i2]));
        }
    }

    public void addValues(HashMap<String, u> hashMap) {
    }
}
