package C;

import B.F;
import B.q;
import D.b;
import D.h;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: C.m  reason: case insensitive filesystem */
public class C0050m extends C0041d {

    /* renamed from: e  reason: collision with root package name */
    public int f584e = -1;

    /* renamed from: f  reason: collision with root package name */
    public float f585f = Float.NaN;

    /* renamed from: g  reason: collision with root package name */
    public float f586g = Float.NaN;
    public float h = Float.NaN;

    /* renamed from: i  reason: collision with root package name */
    public float f587i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    public float f588j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    public float f589k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    public float f590l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    public float f591m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    public float f592n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public float f593o = Float.NaN;

    /* renamed from: p  reason: collision with root package name */
    public float f594p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    public float f595q = Float.NaN;

    /* renamed from: r  reason: collision with root package name */
    public int f596r = 0;

    /* renamed from: s  reason: collision with root package name */
    public float f597s = Float.NaN;

    /* renamed from: t  reason: collision with root package name */
    public float f598t = 0.0f;

    public C0050m() {
        this.f535d = new HashMap();
    }

    /* renamed from: a */
    public final C0041d clone() {
        C0050m mVar = new C0050m();
        super.b(this);
        mVar.f584e = this.f584e;
        mVar.f596r = this.f596r;
        mVar.f597s = this.f597s;
        mVar.f598t = this.f598t;
        mVar.f595q = this.f595q;
        mVar.f585f = this.f585f;
        mVar.f586g = this.f586g;
        mVar.h = this.h;
        mVar.f589k = this.f589k;
        mVar.f587i = this.f587i;
        mVar.f588j = this.f588j;
        mVar.f590l = this.f590l;
        mVar.f591m = this.f591m;
        mVar.f592n = this.f592n;
        mVar.f593o = this.f593o;
        mVar.f594p = this.f594p;
        return mVar;
    }

    public void addTimeValues(HashMap<String, F> hashMap) {
        for (String next : hashMap.keySet()) {
            F f2 = hashMap.get(next);
            if (f2 != null) {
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
                        case -1225497657:
                            if (next.equals("translationX")) {
                                c3 = 2;
                                break;
                            }
                            break;
                        case -1225497656:
                            if (next.equals("translationY")) {
                                c3 = 3;
                                break;
                            }
                            break;
                        case -1225497655:
                            if (next.equals("translationZ")) {
                                c3 = 4;
                                break;
                            }
                            break;
                        case -1001078227:
                            if (next.equals("progress")) {
                                c3 = 5;
                                break;
                            }
                            break;
                        case -908189618:
                            if (next.equals("scaleX")) {
                                c3 = 6;
                                break;
                            }
                            break;
                        case -908189617:
                            if (next.equals("scaleY")) {
                                c3 = 7;
                                break;
                            }
                            break;
                        case -40300674:
                            if (next.equals("rotation")) {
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
                        case 37232917:
                            if (next.equals("transitionPathRotate")) {
                                c3 = 10;
                                break;
                            }
                            break;
                        case 92909918:
                            if (next.equals("alpha")) {
                                c3 = 11;
                                break;
                            }
                            break;
                    }
                    switch (c3) {
                        case 0:
                            if (Float.isNaN(this.f587i)) {
                                break;
                            } else {
                                f2.setPoint(this.f532a, this.f587i, this.f597s, this.f596r, this.f598t);
                                break;
                            }
                        case 1:
                            if (Float.isNaN(this.f588j)) {
                                break;
                            } else {
                                f2.setPoint(this.f532a, this.f588j, this.f597s, this.f596r, this.f598t);
                                break;
                            }
                        case 2:
                            if (Float.isNaN(this.f592n)) {
                                break;
                            } else {
                                f2.setPoint(this.f532a, this.f592n, this.f597s, this.f596r, this.f598t);
                                break;
                            }
                        case 3:
                            if (Float.isNaN(this.f593o)) {
                                break;
                            } else {
                                f2.setPoint(this.f532a, this.f593o, this.f597s, this.f596r, this.f598t);
                                break;
                            }
                        case 4:
                            if (Float.isNaN(this.f594p)) {
                                break;
                            } else {
                                f2.setPoint(this.f532a, this.f594p, this.f597s, this.f596r, this.f598t);
                                break;
                            }
                        case 5:
                            if (Float.isNaN(this.f595q)) {
                                break;
                            } else {
                                f2.setPoint(this.f532a, this.f595q, this.f597s, this.f596r, this.f598t);
                                break;
                            }
                        case 6:
                            if (Float.isNaN(this.f590l)) {
                                break;
                            } else {
                                f2.setPoint(this.f532a, this.f590l, this.f597s, this.f596r, this.f598t);
                                break;
                            }
                        case 7:
                            if (Float.isNaN(this.f591m)) {
                                break;
                            } else {
                                f2.setPoint(this.f532a, this.f591m, this.f597s, this.f596r, this.f598t);
                                break;
                            }
                        case 8:
                            if (Float.isNaN(this.h)) {
                                break;
                            } else {
                                f2.setPoint(this.f532a, this.h, this.f597s, this.f596r, this.f598t);
                                break;
                            }
                        case 9:
                            if (Float.isNaN(this.f586g)) {
                                break;
                            } else {
                                f2.setPoint(this.f532a, this.f586g, this.f597s, this.f596r, this.f598t);
                                break;
                            }
                        case 10:
                            if (Float.isNaN(this.f589k)) {
                                break;
                            } else {
                                f2.setPoint(this.f532a, this.f589k, this.f597s, this.f596r, this.f598t);
                                break;
                            }
                        case 11:
                            if (Float.isNaN(this.f585f)) {
                                break;
                            } else {
                                f2.setPoint(this.f532a, this.f585f, this.f597s, this.f596r, this.f598t);
                                break;
                            }
                        default:
                            Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + next + "\"");
                            break;
                    }
                } else {
                    b bVar = (b) this.f535d.get(next.substring(7));
                    if (bVar != null) {
                        ((F.a) f2).setPoint(this.f532a, bVar, this.f597s, this.f596r, this.f598t);
                    }
                }
            }
        }
    }

    public void addValues(HashMap<String, q> hashMap) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f585f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f586g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f587i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f588j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f592n)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f593o)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f594p)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f589k)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f590l)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f591m)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f595q)) {
            hashSet.add("progress");
        }
        if (this.f535d.size() > 0) {
            for (String str : this.f535d.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void load(Context context, AttributeSet attributeSet) {
        C0049l.read(this, context.obtainStyledAttributes(attributeSet, h.f735j));
    }

    public void setInterpolation(HashMap<String, Integer> hashMap) {
        if (this.f584e != -1) {
            if (!Float.isNaN(this.f585f)) {
                hashMap.put("alpha", Integer.valueOf(this.f584e));
            }
            if (!Float.isNaN(this.f586g)) {
                hashMap.put("elevation", Integer.valueOf(this.f584e));
            }
            if (!Float.isNaN(this.h)) {
                hashMap.put("rotation", Integer.valueOf(this.f584e));
            }
            if (!Float.isNaN(this.f587i)) {
                hashMap.put("rotationX", Integer.valueOf(this.f584e));
            }
            if (!Float.isNaN(this.f588j)) {
                hashMap.put("rotationY", Integer.valueOf(this.f584e));
            }
            if (!Float.isNaN(this.f592n)) {
                hashMap.put("translationX", Integer.valueOf(this.f584e));
            }
            if (!Float.isNaN(this.f593o)) {
                hashMap.put("translationY", Integer.valueOf(this.f584e));
            }
            if (!Float.isNaN(this.f594p)) {
                hashMap.put("translationZ", Integer.valueOf(this.f584e));
            }
            if (!Float.isNaN(this.f589k)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.f584e));
            }
            if (!Float.isNaN(this.f590l)) {
                hashMap.put("scaleX", Integer.valueOf(this.f584e));
            }
            if (!Float.isNaN(this.f590l)) {
                hashMap.put("scaleY", Integer.valueOf(this.f584e));
            }
            if (!Float.isNaN(this.f595q)) {
                hashMap.put("progress", Integer.valueOf(this.f584e));
            }
            if (this.f535d.size() > 0) {
                for (String str : this.f535d.keySet()) {
                    hashMap.put("CUSTOM," + str, Integer.valueOf(this.f584e));
                }
            }
        }
    }

    public void setValue(String str, Object obj) {
        str.getClass();
        char c3 = 65535;
        switch (str.hashCode()) {
            case -1913008125:
                if (str.equals("motionProgress")) {
                    c3 = 0;
                    break;
                }
                break;
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c3 = 1;
                    break;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    c3 = 2;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c3 = 3;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c3 = 4;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c3 = 5;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c3 = 6;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c3 = 7;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c3 = 8;
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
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
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c3 = 11;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c3 = 12;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c3 = 13;
                    break;
                }
                break;
            case 184161818:
                if (str.equals("wavePeriod")) {
                    c3 = 14;
                    break;
                }
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    c3 = 15;
                    break;
                }
                break;
            case 1532805160:
                if (str.equals("waveShape")) {
                    c3 = 16;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                this.f595q = C0041d.c(obj);
                return;
            case 1:
                obj.toString();
                return;
            case 2:
                this.f587i = C0041d.c(obj);
                return;
            case 3:
                this.f588j = C0041d.c(obj);
                return;
            case 4:
                this.f592n = C0041d.c(obj);
                return;
            case 5:
                this.f593o = C0041d.c(obj);
                return;
            case 6:
                this.f594p = C0041d.c(obj);
                return;
            case 7:
                this.f590l = C0041d.c(obj);
                return;
            case 8:
                this.f591m = C0041d.c(obj);
                return;
            case 9:
                this.h = C0041d.c(obj);
                return;
            case 10:
                this.f586g = C0041d.c(obj);
                return;
            case 11:
                this.f589k = C0041d.c(obj);
                return;
            case 12:
                this.f585f = C0041d.c(obj);
                return;
            case 13:
                this.f598t = C0041d.c(obj);
                return;
            case 14:
                this.f597s = C0041d.c(obj);
                return;
            case 15:
                this.f584e = C0041d.d(obj);
                return;
            case 16:
                if (obj instanceof Integer) {
                    this.f596r = C0041d.d(obj);
                    return;
                }
                this.f596r = 7;
                obj.toString();
                return;
            default:
                return;
        }
    }
}
