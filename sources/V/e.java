package v;

import java.util.HashMap;
import java.util.LinkedHashMap;
import x.C0771D;
import x.r;
import x.u;
import y.C0804d;

public final class e implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public float f7135a = 1.0f;

    /* renamed from: b  reason: collision with root package name */
    public int f7136b;

    /* renamed from: c  reason: collision with root package name */
    public float f7137c = 0.0f;

    /* renamed from: d  reason: collision with root package name */
    public float f7138d = 0.0f;

    /* renamed from: e  reason: collision with root package name */
    public float f7139e = 0.0f;

    /* renamed from: f  reason: collision with root package name */
    public float f7140f = 1.0f;

    /* renamed from: g  reason: collision with root package name */
    public float f7141g = 1.0f;
    public float h = Float.NaN;

    /* renamed from: i  reason: collision with root package name */
    public float f7142i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    public float f7143j = 0.0f;

    /* renamed from: k  reason: collision with root package name */
    public float f7144k = 0.0f;

    /* renamed from: l  reason: collision with root package name */
    public float f7145l = 0.0f;

    /* renamed from: m  reason: collision with root package name */
    public final LinkedHashMap f7146m = new LinkedHashMap();

    public static boolean a(float f2, float f3) {
        if (Float.isNaN(f2) || Float.isNaN(f3)) {
            if (Float.isNaN(f2) != Float.isNaN(f3)) {
                return true;
            }
            return false;
        } else if (Math.abs(f2 - f3) > 1.0E-6f) {
            return true;
        } else {
            return false;
        }
    }

    public void addValues(HashMap<String, u> hashMap, int i2) {
        for (String next : hashMap.keySet()) {
            u uVar = hashMap.get(next);
            next.getClass();
            float f2 = 1.0f;
            float f3 = Float.NaN;
            float f4 = 0.0f;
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
                case 92909918:
                    if (next.equals("alpha")) {
                        c3 = 11;
                        break;
                    }
                    break;
                case 803192288:
                    if (next.equals("pathRotate")) {
                        c3 = 12;
                        break;
                    }
                    break;
            }
            switch (c3) {
                case 0:
                    if (!Float.isNaN(this.f7138d)) {
                        f4 = this.f7138d;
                    }
                    uVar.setPoint(i2, f4);
                    break;
                case 1:
                    if (!Float.isNaN(this.f7139e)) {
                        f4 = this.f7139e;
                    }
                    uVar.setPoint(i2, f4);
                    break;
                case 2:
                    if (!Float.isNaN(this.f7137c)) {
                        f4 = this.f7137c;
                    }
                    uVar.setPoint(i2, f4);
                    break;
                case 3:
                    if (!Float.isNaN(this.f7143j)) {
                        f4 = this.f7143j;
                    }
                    uVar.setPoint(i2, f4);
                    break;
                case 4:
                    if (!Float.isNaN(this.f7144k)) {
                        f4 = this.f7144k;
                    }
                    uVar.setPoint(i2, f4);
                    break;
                case 5:
                    if (!Float.isNaN(this.f7145l)) {
                        f4 = this.f7145l;
                    }
                    uVar.setPoint(i2, f4);
                    break;
                case 6:
                    if (Float.isNaN(Float.NaN)) {
                        f3 = 0.0f;
                    }
                    uVar.setPoint(i2, f3);
                    break;
                case 7:
                    if (!Float.isNaN(this.h)) {
                        f4 = this.h;
                    }
                    uVar.setPoint(i2, f4);
                    break;
                case 8:
                    if (!Float.isNaN(this.f7142i)) {
                        f4 = this.f7142i;
                    }
                    uVar.setPoint(i2, f4);
                    break;
                case 9:
                    if (!Float.isNaN(this.f7140f)) {
                        f2 = this.f7140f;
                    }
                    uVar.setPoint(i2, f2);
                    break;
                case 10:
                    if (!Float.isNaN(this.f7141g)) {
                        f2 = this.f7141g;
                    }
                    uVar.setPoint(i2, f2);
                    break;
                case 11:
                    if (!Float.isNaN(this.f7135a)) {
                        f2 = this.f7135a;
                    }
                    uVar.setPoint(i2, f2);
                    break;
                case 12:
                    if (Float.isNaN(Float.NaN)) {
                        f3 = 0.0f;
                    }
                    uVar.setPoint(i2, f3);
                    break;
                default:
                    if (!next.startsWith("CUSTOM")) {
                        C0771D.loge("MotionPaths", "UNKNOWN spline ".concat(next));
                        break;
                    } else {
                        String str = next.split(",")[1];
                        LinkedHashMap linkedHashMap = this.f7146m;
                        if (!linkedHashMap.containsKey(str)) {
                            break;
                        } else {
                            c cVar = (c) linkedHashMap.get(str);
                            if (!(uVar instanceof u.a)) {
                                C0771D.loge("MotionPaths", next + " ViewSpline not a CustomSet frame = " + i2 + ", value" + cVar.b() + uVar);
                                break;
                            } else {
                                ((u.a) uVar).setPoint(i2, cVar);
                                break;
                            }
                        }
                    }
            }
        }
    }

    public void applyParameters(g gVar) {
        float f2;
        int i2;
        int i3 = gVar.f7164c.f7169a;
        this.f7136b = i3;
        if (i3 != 4) {
            f2 = 0.0f;
        } else {
            f2 = gVar.f7162a.f7638p;
        }
        this.f7135a = f2;
        C0804d dVar = gVar.f7162a;
        this.f7137c = dVar.f7632j;
        this.f7138d = dVar.h;
        this.f7139e = dVar.f7631i;
        this.f7140f = dVar.f7636n;
        this.f7141g = dVar.f7637o;
        this.h = dVar.f7629f;
        this.f7142i = dVar.f7630g;
        this.f7143j = dVar.f7633k;
        this.f7144k = dVar.f7634l;
        this.f7145l = dVar.f7635m;
        for (String str : dVar.f7639q.keySet()) {
            c cVar = (c) gVar.f7162a.f7639q.get(str);
            if (!(cVar == null || (i2 = cVar.f7101b) == 903 || i2 == 904 || i2 == 906)) {
                this.f7146m.put(str, cVar);
            }
        }
    }

    public final int compareTo(Object obj) {
        ((e) obj).getClass();
        return Float.compare(0.0f, 0.0f);
    }

    public void setState(r rVar, g gVar, int i2, float f2) {
        int i3 = rVar.f7532b;
        applyParameters(gVar);
        this.h = Float.NaN;
        this.f7142i = Float.NaN;
        if (i2 == 1) {
            this.f7137c = f2 - 90.0f;
        } else if (i2 == 2) {
            this.f7137c = f2 + 90.0f;
        }
    }

    public void setState(g gVar) {
        C0804d dVar = gVar.f7162a;
        int i2 = dVar.f7625b;
        int i3 = dVar.f7627d;
        int i4 = dVar.f7628e;
        applyParameters(gVar);
    }
}
