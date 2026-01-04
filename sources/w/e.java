package w;

import java.util.HashMap;
import java.util.HashSet;
import v.c;
import x.C0771D;
import x.u;
import x.z;

public class e extends C0747a {

    /* renamed from: c  reason: collision with root package name */
    public float f7255c = Float.NaN;

    /* renamed from: d  reason: collision with root package name */
    public float f7256d = Float.NaN;

    /* renamed from: e  reason: collision with root package name */
    public float f7257e = Float.NaN;

    /* renamed from: f  reason: collision with root package name */
    public float f7258f = Float.NaN;

    /* renamed from: g  reason: collision with root package name */
    public float f7259g = Float.NaN;
    public float h = Float.NaN;

    /* renamed from: i  reason: collision with root package name */
    public float f7260i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    public float f7261j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    public float f7262k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    public float f7263l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    public float f7264m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    public float f7265n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public int f7266o = 0;

    /* renamed from: p  reason: collision with root package name */
    public float f7267p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    public float f7268q = 0.0f;

    public e() {
        this.f7215b = new HashMap();
    }

    public final boolean a(int i2, int i3) {
        if (i2 == 100) {
            this.f7214a = i3;
            return true;
        } else if (i2 != 421) {
            return super.a(i2, i3);
        } else {
            this.f7266o = i3;
            return true;
        }
    }

    public void addTimeValues(HashMap<String, z> hashMap) {
        for (String next : hashMap.keySet()) {
            z zVar = hashMap.get(next);
            if (zVar != null) {
                if (!next.startsWith("CUSTOM")) {
                    char c3 = 65535;
                    switch (next.hashCode()) {
                        case -1249320806:
                            if (next.equals("rotationX")) {
                                c3 = 0;
                                break;
                            }
                            break;
                        case -1249320805:
                            if (next.equals("rotationY")) {
                                c3 = 1;
                                break;
                            }
                            break;
                        case -1249320804:
                            if (next.equals("rotationZ")) {
                                c3 = 2;
                                break;
                            }
                            break;
                        case -1225497657:
                            if (next.equals("translationX")) {
                                c3 = 3;
                                break;
                            }
                            break;
                        case -1225497656:
                            if (next.equals("translationY")) {
                                c3 = 4;
                                break;
                            }
                            break;
                        case -1225497655:
                            if (next.equals("translationZ")) {
                                c3 = 5;
                                break;
                            }
                            break;
                        case -1001078227:
                            if (next.equals("progress")) {
                                c3 = 6;
                                break;
                            }
                            break;
                        case -908189618:
                            if (next.equals("scaleX")) {
                                c3 = 7;
                                break;
                            }
                            break;
                        case -908189617:
                            if (next.equals("scaleY")) {
                                c3 = 8;
                                break;
                            }
                            break;
                        case -4379043:
                            if (next.equals("elevation")) {
                                c3 = 9;
                                break;
                            }
                            break;
                        case 92909918:
                            if (next.equals("alpha")) {
                                c3 = 10;
                                break;
                            }
                            break;
                        case 803192288:
                            if (next.equals("pathRotate")) {
                                c3 = 11;
                                break;
                            }
                            break;
                    }
                    switch (c3) {
                        case 0:
                            if (Float.isNaN(this.f7258f)) {
                                break;
                            } else {
                                zVar.setPoint(this.f7214a, this.f7258f, this.f7267p, this.f7266o, this.f7268q);
                                break;
                            }
                        case 1:
                            if (Float.isNaN(this.f7259g)) {
                                break;
                            } else {
                                zVar.setPoint(this.f7214a, this.f7259g, this.f7267p, this.f7266o, this.f7268q);
                                break;
                            }
                        case 2:
                            if (Float.isNaN(this.f7257e)) {
                                break;
                            } else {
                                zVar.setPoint(this.f7214a, this.f7257e, this.f7267p, this.f7266o, this.f7268q);
                                break;
                            }
                        case 3:
                            if (Float.isNaN(this.f7262k)) {
                                break;
                            } else {
                                zVar.setPoint(this.f7214a, this.f7262k, this.f7267p, this.f7266o, this.f7268q);
                                break;
                            }
                        case 4:
                            if (Float.isNaN(this.f7263l)) {
                                break;
                            } else {
                                zVar.setPoint(this.f7214a, this.f7263l, this.f7267p, this.f7266o, this.f7268q);
                                break;
                            }
                        case 5:
                            if (Float.isNaN(this.f7264m)) {
                                break;
                            } else {
                                zVar.setPoint(this.f7214a, this.f7264m, this.f7267p, this.f7266o, this.f7268q);
                                break;
                            }
                        case 6:
                            if (Float.isNaN(this.f7265n)) {
                                break;
                            } else {
                                zVar.setPoint(this.f7214a, this.f7265n, this.f7267p, this.f7266o, this.f7268q);
                                break;
                            }
                        case 7:
                            if (Float.isNaN(this.f7260i)) {
                                break;
                            } else {
                                zVar.setPoint(this.f7214a, this.f7260i, this.f7267p, this.f7266o, this.f7268q);
                                break;
                            }
                        case 8:
                            if (Float.isNaN(this.f7261j)) {
                                break;
                            } else {
                                zVar.setPoint(this.f7214a, this.f7261j, this.f7267p, this.f7266o, this.f7268q);
                                break;
                            }
                        case 9:
                            if (Float.isNaN(this.f7264m)) {
                                break;
                            } else {
                                zVar.setPoint(this.f7214a, this.f7264m, this.f7267p, this.f7266o, this.f7268q);
                                break;
                            }
                        case 10:
                            if (Float.isNaN(this.f7255c)) {
                                break;
                            } else {
                                zVar.setPoint(this.f7214a, this.f7255c, this.f7267p, this.f7266o, this.f7268q);
                                break;
                            }
                        case 11:
                            if (Float.isNaN(this.h)) {
                                break;
                            } else {
                                zVar.setPoint(this.f7214a, this.h, this.f7267p, this.f7266o, this.f7268q);
                                break;
                            }
                        default:
                            C0771D.loge("KeyTimeCycles", "UNKNOWN addValues \"" + next + "\"");
                            break;
                    }
                } else {
                    c cVar = (c) this.f7215b.get(next.substring(7));
                    if (cVar != null) {
                        ((z.a) zVar).setPoint(this.f7214a, cVar, this.f7267p, this.f7266o, this.f7268q);
                    }
                }
            }
        }
    }

    public final boolean b(int i2, float f2) {
        if (i2 == 315) {
            this.f7265n = Float.valueOf(f2).floatValue();
            return true;
        } else if (i2 == 401) {
            Integer.parseInt(Float.valueOf(f2).toString());
            return true;
        } else if (i2 == 403) {
            this.f7255c = f2;
            return true;
        } else if (i2 == 416) {
            this.h = Float.valueOf(f2).floatValue();
            return true;
        } else if (i2 == 423) {
            this.f7267p = Float.valueOf(f2).floatValue();
            return true;
        } else if (i2 != 424) {
            switch (i2) {
                case 304:
                    this.f7262k = Float.valueOf(f2).floatValue();
                    return true;
                case 305:
                    this.f7263l = Float.valueOf(f2).floatValue();
                    return true;
                case 306:
                    this.f7264m = Float.valueOf(f2).floatValue();
                    return true;
                case 307:
                    this.f7256d = Float.valueOf(f2).floatValue();
                    return true;
                case 308:
                    this.f7258f = Float.valueOf(f2).floatValue();
                    return true;
                case 309:
                    this.f7259g = Float.valueOf(f2).floatValue();
                    return true;
                case 310:
                    this.f7257e = Float.valueOf(f2).floatValue();
                    return true;
                case 311:
                    this.f7260i = Float.valueOf(f2).floatValue();
                    return true;
                case 312:
                    this.f7261j = Float.valueOf(f2).floatValue();
                    return true;
                default:
                    return false;
            }
        } else {
            this.f7268q = Float.valueOf(f2).floatValue();
            return true;
        }
    }

    public final int c(String str) {
        return I.c.e(str);
    }

    public final boolean d(int i2, String str) {
        if (i2 == 420) {
            return true;
        }
        if (i2 != 421) {
            return super.d(i2, str);
        }
        this.f7266o = 7;
        return true;
    }

    public final boolean e(int i2, boolean z2) {
        return false;
    }

    /* renamed from: f */
    public final C0747a clone() {
        e eVar = new e();
        eVar.f7214a = this.f7214a;
        eVar.f7266o = this.f7266o;
        eVar.f7267p = this.f7267p;
        eVar.f7268q = this.f7268q;
        eVar.f7265n = this.f7265n;
        eVar.f7255c = this.f7255c;
        eVar.f7256d = this.f7256d;
        eVar.f7257e = this.f7257e;
        eVar.h = this.h;
        eVar.f7258f = this.f7258f;
        eVar.f7259g = this.f7259g;
        eVar.f7260i = this.f7260i;
        eVar.f7261j = this.f7261j;
        eVar.f7262k = this.f7262k;
        eVar.f7263l = this.f7263l;
        eVar.f7264m = this.f7264m;
        return eVar;
    }

    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f7255c)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f7256d)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f7257e)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f7258f)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f7259g)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f7260i)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f7261j)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.h)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f7262k)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f7263l)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f7264m)) {
            hashSet.add("translationZ");
        }
        if (this.f7215b.size() > 0) {
            for (String str : this.f7215b.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void addValues(HashMap<String, u> hashMap) {
    }
}
