package C;

import B.q;
import D.b;
import D.h;
import android.content.Context;
import android.util.AttributeSet;
import java.util.HashMap;
import java.util.HashSet;
import x.u;

/* renamed from: C.f  reason: case insensitive filesystem */
public class C0043f extends C0041d {

    /* renamed from: e  reason: collision with root package name */
    public int f537e = -1;

    /* renamed from: f  reason: collision with root package name */
    public float f538f = Float.NaN;

    /* renamed from: g  reason: collision with root package name */
    public float f539g = Float.NaN;
    public float h = Float.NaN;

    /* renamed from: i  reason: collision with root package name */
    public float f540i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    public float f541j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    public float f542k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    public float f543l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    public float f544m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    public float f545n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public float f546o = Float.NaN;

    /* renamed from: p  reason: collision with root package name */
    public float f547p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    public float f548q = Float.NaN;

    /* renamed from: r  reason: collision with root package name */
    public float f549r = Float.NaN;

    /* renamed from: s  reason: collision with root package name */
    public float f550s = Float.NaN;

    public C0043f() {
        this.f535d = new HashMap();
    }

    /* renamed from: a */
    public final C0041d clone() {
        C0043f fVar = new C0043f();
        super.b(this);
        fVar.f537e = this.f537e;
        fVar.f538f = this.f538f;
        fVar.f539g = this.f539g;
        fVar.h = this.h;
        fVar.f540i = this.f540i;
        fVar.f541j = this.f541j;
        fVar.f542k = this.f542k;
        fVar.f543l = this.f543l;
        fVar.f544m = this.f544m;
        fVar.f545n = this.f545n;
        fVar.f546o = this.f546o;
        fVar.f547p = this.f547p;
        fVar.f548q = this.f548q;
        fVar.f549r = this.f549r;
        fVar.f550s = this.f550s;
        return fVar;
    }

    public void addValues(HashMap<String, q> hashMap) {
        for (String next : hashMap.keySet()) {
            u uVar = hashMap.get(next);
            if (uVar != null) {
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
                        case -760884510:
                            if (next.equals("transformPivotX")) {
                                c3 = 8;
                                break;
                            }
                            break;
                        case -760884509:
                            if (next.equals("transformPivotY")) {
                                c3 = 9;
                                break;
                            }
                            break;
                        case -40300674:
                            if (next.equals("rotation")) {
                                c3 = 10;
                                break;
                            }
                            break;
                        case -4379043:
                            if (next.equals("elevation")) {
                                c3 = 11;
                                break;
                            }
                            break;
                        case 37232917:
                            if (next.equals("transitionPathRotate")) {
                                c3 = 12;
                                break;
                            }
                            break;
                        case 92909918:
                            if (next.equals("alpha")) {
                                c3 = 13;
                                break;
                            }
                            break;
                    }
                    switch (c3) {
                        case 0:
                            if (Float.isNaN(this.f540i)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f540i);
                                break;
                            }
                        case 1:
                            if (Float.isNaN(this.f541j)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f541j);
                                break;
                            }
                        case 2:
                            if (Float.isNaN(this.f547p)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f547p);
                                break;
                            }
                        case 3:
                            if (Float.isNaN(this.f548q)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f548q);
                                break;
                            }
                        case 4:
                            if (Float.isNaN(this.f549r)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f549r);
                                break;
                            }
                        case 5:
                            if (Float.isNaN(this.f550s)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f550s);
                                break;
                            }
                        case 6:
                            if (Float.isNaN(this.f545n)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f545n);
                                break;
                            }
                        case 7:
                            if (Float.isNaN(this.f546o)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f546o);
                                break;
                            }
                        case 8:
                            if (Float.isNaN(this.f540i)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f542k);
                                break;
                            }
                        case 9:
                            if (Float.isNaN(this.f541j)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f543l);
                                break;
                            }
                        case 10:
                            if (Float.isNaN(this.h)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.h);
                                break;
                            }
                        case 11:
                            if (Float.isNaN(this.f539g)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f539g);
                                break;
                            }
                        case 12:
                            if (Float.isNaN(this.f544m)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f544m);
                                break;
                            }
                        case 13:
                            if (Float.isNaN(this.f538f)) {
                                break;
                            } else {
                                uVar.setPoint(this.f532a, this.f538f);
                                break;
                            }
                    }
                } else {
                    b bVar = (b) this.f535d.get(next.substring(7));
                    if (bVar != null) {
                        ((q.a) uVar).setPoint(this.f532a, bVar);
                    }
                }
            }
        }
    }

    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f538f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f539g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f540i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f541j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f542k)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f543l)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f547p)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f548q)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f549r)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f544m)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f545n)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f546o)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f550s)) {
            hashSet.add("progress");
        }
        if (this.f535d.size() > 0) {
            for (String str : this.f535d.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void load(Context context, AttributeSet attributeSet) {
        C0042e.read(this, context.obtainStyledAttributes(attributeSet, h.f733g));
    }

    public void setInterpolation(HashMap<String, Integer> hashMap) {
        if (this.f537e != -1) {
            if (!Float.isNaN(this.f538f)) {
                hashMap.put("alpha", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.f539g)) {
                hashMap.put("elevation", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.h)) {
                hashMap.put("rotation", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.f540i)) {
                hashMap.put("rotationX", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.f541j)) {
                hashMap.put("rotationY", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.f542k)) {
                hashMap.put("transformPivotX", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.f543l)) {
                hashMap.put("transformPivotY", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.f547p)) {
                hashMap.put("translationX", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.f548q)) {
                hashMap.put("translationY", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.f549r)) {
                hashMap.put("translationZ", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.f544m)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.f545n)) {
                hashMap.put("scaleX", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.f546o)) {
                hashMap.put("scaleY", Integer.valueOf(this.f537e));
            }
            if (!Float.isNaN(this.f550s)) {
                hashMap.put("progress", Integer.valueOf(this.f537e));
            }
            if (this.f535d.size() > 0) {
                for (String str : this.f535d.keySet()) {
                    hashMap.put("CUSTOM," + str, Integer.valueOf(this.f537e));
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
            case -760884510:
                if (str.equals("transformPivotX")) {
                    c3 = 9;
                    break;
                }
                break;
            case -760884509:
                if (str.equals("transformPivotY")) {
                    c3 = 10;
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c3 = 11;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c3 = 12;
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c3 = 13;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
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
            case 1941332754:
                if (str.equals("visibility")) {
                    c3 = 16;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                this.f550s = C0041d.c(obj);
                return;
            case 1:
                obj.toString();
                return;
            case 2:
                this.f540i = C0041d.c(obj);
                return;
            case 3:
                this.f541j = C0041d.c(obj);
                return;
            case 4:
                this.f547p = C0041d.c(obj);
                return;
            case 5:
                this.f548q = C0041d.c(obj);
                return;
            case 6:
                this.f549r = C0041d.c(obj);
                return;
            case 7:
                this.f545n = C0041d.c(obj);
                return;
            case 8:
                this.f546o = C0041d.c(obj);
                return;
            case 9:
                this.f542k = C0041d.c(obj);
                return;
            case 10:
                this.f543l = C0041d.c(obj);
                return;
            case 11:
                this.h = C0041d.c(obj);
                return;
            case 12:
                this.f539g = C0041d.c(obj);
                return;
            case 13:
                this.f544m = C0041d.c(obj);
                return;
            case 14:
                this.f538f = C0041d.c(obj);
                return;
            case 15:
                this.f537e = C0041d.d(obj);
                return;
            case 16:
                if (obj instanceof Boolean) {
                    ((Boolean) obj).booleanValue();
                    return;
                } else {
                    Boolean.parseBoolean(obj.toString());
                    return;
                }
            default:
                return;
        }
    }
}
