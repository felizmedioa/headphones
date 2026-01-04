package w;

import java.io.PrintStream;
import java.util.HashMap;
import java.util.HashSet;
import v.c;
import x.u;

public class b extends C0747a {

    /* renamed from: c  reason: collision with root package name */
    public int f7216c = -1;

    /* renamed from: d  reason: collision with root package name */
    public float f7217d = Float.NaN;

    /* renamed from: e  reason: collision with root package name */
    public float f7218e = Float.NaN;

    /* renamed from: f  reason: collision with root package name */
    public float f7219f = Float.NaN;

    /* renamed from: g  reason: collision with root package name */
    public float f7220g = Float.NaN;
    public float h = Float.NaN;

    /* renamed from: i  reason: collision with root package name */
    public float f7221i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    public float f7222j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    public float f7223k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    public float f7224l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    public float f7225m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    public float f7226n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public float f7227o = Float.NaN;

    /* renamed from: p  reason: collision with root package name */
    public float f7228p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    public float f7229q = Float.NaN;

    public b() {
        this.f7215b = new HashMap();
    }

    public final boolean a(int i2, int i3) {
        if (i2 == 100) {
            this.f7214a = i3;
            return true;
        } else if (i2 == 301) {
            this.f7216c = i3;
            return true;
        } else if (i2 == 302 || a(i2, i3)) {
            return true;
        } else {
            return super.a(i2, i3);
        }
    }

    public void addValues(HashMap<String, u> hashMap) {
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
                        case -987906986:
                            if (next.equals("pivotX")) {
                                c3 = 7;
                                break;
                            }
                            break;
                        case -987906985:
                            if (next.equals("pivotY")) {
                                c3 = 8;
                                break;
                            }
                            break;
                        case -908189618:
                            if (next.equals("scaleX")) {
                                c3 = 9;
                                break;
                            }
                            break;
                        case -908189617:
                            if (next.equals("scaleY")) {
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
                        case 92909918:
                            if (next.equals("alpha")) {
                                c3 = 12;
                                break;
                            }
                            break;
                        case 803192288:
                            if (next.equals("pathRotate")) {
                                c3 = 13;
                                break;
                            }
                            break;
                    }
                    switch (c3) {
                        case 0:
                            if (Float.isNaN(this.f7220g)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7220g);
                                break;
                            }
                        case 1:
                            if (Float.isNaN(this.h)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.h);
                                break;
                            }
                        case 2:
                            if (Float.isNaN(this.f7219f)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7219f);
                                break;
                            }
                        case 3:
                            if (Float.isNaN(this.f7226n)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7226n);
                                break;
                            }
                        case 4:
                            if (Float.isNaN(this.f7227o)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7227o);
                                break;
                            }
                        case 5:
                            if (Float.isNaN(this.f7228p)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7228p);
                                break;
                            }
                        case 6:
                            if (Float.isNaN(this.f7229q)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7229q);
                                break;
                            }
                        case 7:
                            if (Float.isNaN(this.f7220g)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7221i);
                                break;
                            }
                        case 8:
                            if (Float.isNaN(this.h)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7222j);
                                break;
                            }
                        case 9:
                            if (Float.isNaN(this.f7224l)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7224l);
                                break;
                            }
                        case 10:
                            if (Float.isNaN(this.f7225m)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7225m);
                                break;
                            }
                        case 11:
                            if (Float.isNaN(this.f7218e)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7218e);
                                break;
                            }
                        case 12:
                            if (Float.isNaN(this.f7217d)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7217d);
                                break;
                            }
                        case 13:
                            if (Float.isNaN(this.f7223k)) {
                                break;
                            } else {
                                uVar.setPoint(this.f7214a, this.f7223k);
                                break;
                            }
                        default:
                            System.err.println("not supported by KeyAttributes ".concat(next));
                            break;
                    }
                } else {
                    c cVar = (c) this.f7215b.get(next.substring(7));
                    if (cVar != null) {
                        ((u.a) uVar).setPoint(this.f7214a, cVar);
                    }
                }
            }
        }
    }

    public final boolean b(int i2, float f2) {
        if (i2 != 100) {
            switch (i2) {
                case 303:
                    this.f7217d = f2;
                    return true;
                case 304:
                    this.f7226n = f2;
                    return true;
                case 305:
                    this.f7227o = f2;
                    return true;
                case 306:
                    this.f7228p = f2;
                    return true;
                case 307:
                    this.f7218e = f2;
                    return true;
                case 308:
                    this.f7220g = f2;
                    return true;
                case 309:
                    this.h = f2;
                    return true;
                case 310:
                    this.f7219f = f2;
                    return true;
                case 311:
                    this.f7224l = f2;
                    return true;
                case 312:
                    this.f7225m = f2;
                    return true;
                case 313:
                    this.f7221i = f2;
                    return true;
                case 314:
                    this.f7222j = f2;
                    return true;
                case 315:
                    this.f7229q = f2;
                    return true;
                case 316:
                    this.f7223k = f2;
                    return true;
                default:
                    return false;
            }
        } else {
            this.f7223k = f2;
            return true;
        }
    }

    public final int c(String str) {
        return I.c.d(str);
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        return null;
    }

    public final boolean d(int i2, String str) {
        if (i2 == 101 || i2 == 317) {
            return true;
        }
        return super.d(i2, str);
    }

    public final C0747a f() {
        return null;
    }

    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f7217d)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f7218e)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f7219f)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f7220g)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.h)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f7221i)) {
            hashSet.add("pivotX");
        }
        if (!Float.isNaN(this.f7222j)) {
            hashSet.add("pivotY");
        }
        if (!Float.isNaN(this.f7226n)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f7227o)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f7228p)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f7223k)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f7224l)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f7225m)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f7229q)) {
            hashSet.add("progress");
        }
        if (this.f7215b.size() > 0) {
            for (String str : this.f7215b.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void printAttributes() {
        float f2;
        HashSet hashSet = new HashSet();
        getAttributeNames(hashSet);
        PrintStream printStream = System.out;
        printStream.println(" ------------- " + this.f7214a + " -------------");
        String[] strArr = (String[]) hashSet.toArray(new String[0]);
        for (int i2 = 0; i2 < strArr.length; i2++) {
            int d3 = I.c.d(strArr[i2]);
            PrintStream printStream2 = System.out;
            StringBuilder sb = new StringBuilder();
            sb.append(strArr[i2]);
            sb.append(":");
            if (d3 != 100) {
                switch (d3) {
                    case 303:
                        f2 = this.f7217d;
                        break;
                    case 304:
                        f2 = this.f7226n;
                        break;
                    case 305:
                        f2 = this.f7227o;
                        break;
                    case 306:
                        f2 = this.f7228p;
                        break;
                    case 307:
                        f2 = this.f7218e;
                        break;
                    case 308:
                        f2 = this.f7220g;
                        break;
                    case 309:
                        f2 = this.h;
                        break;
                    case 310:
                        f2 = this.f7219f;
                        break;
                    case 311:
                        f2 = this.f7224l;
                        break;
                    case 312:
                        f2 = this.f7225m;
                        break;
                    case 313:
                        f2 = this.f7221i;
                        break;
                    case 314:
                        f2 = this.f7222j;
                        break;
                    case 315:
                        f2 = this.f7229q;
                        break;
                    case 316:
                        f2 = this.f7223k;
                        break;
                    default:
                        f2 = Float.NaN;
                        break;
                }
            } else {
                f2 = (float) this.f7214a;
            }
            sb.append(f2);
            printStream2.println(sb.toString());
        }
    }

    public void setInterpolation(HashMap<String, Integer> hashMap) {
        if (!Float.isNaN(this.f7217d)) {
            hashMap.put("alpha", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.f7218e)) {
            hashMap.put("elevation", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.f7219f)) {
            hashMap.put("rotationZ", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.f7220g)) {
            hashMap.put("rotationX", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.h)) {
            hashMap.put("rotationY", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.f7221i)) {
            hashMap.put("pivotX", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.f7222j)) {
            hashMap.put("pivotY", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.f7226n)) {
            hashMap.put("translationX", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.f7227o)) {
            hashMap.put("translationY", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.f7228p)) {
            hashMap.put("translationZ", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.f7223k)) {
            hashMap.put("pathRotate", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.f7224l)) {
            hashMap.put("scaleX", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.f7225m)) {
            hashMap.put("scaleY", Integer.valueOf(this.f7216c));
        }
        if (!Float.isNaN(this.f7229q)) {
            hashMap.put("progress", Integer.valueOf(this.f7216c));
        }
        if (this.f7215b.size() > 0) {
            for (String str : this.f7215b.keySet()) {
                hashMap.put("CUSTOM," + str, Integer.valueOf(this.f7216c));
            }
        }
    }
}
