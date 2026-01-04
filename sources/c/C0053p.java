package C;

import B.q;
import D.b;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.g;
import java.util.HashMap;
import java.util.LinkedHashMap;
import x.C0779f;

/* renamed from: C.p  reason: case insensitive filesystem */
public final class C0053p implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public float f619a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    public int f620b = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f621c;

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashMap f622d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    public float f623e = 1.0f;

    /* renamed from: f  reason: collision with root package name */
    public float f624f = 0.0f;

    /* renamed from: g  reason: collision with root package name */
    public float f625g = 0.0f;
    public float h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    public float f626i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    public float f627j = 1.0f;

    /* renamed from: k  reason: collision with root package name */
    public float f628k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    public float f629l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    public float f630m = 0.0f;

    /* renamed from: n  reason: collision with root package name */
    public float f631n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    public float f632o = 0.0f;

    /* renamed from: p  reason: collision with root package name */
    public float f633p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    public float f634q = Float.NaN;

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

    public void addValues(HashMap<String, q> hashMap, int i2) {
        for (String next : hashMap.keySet()) {
            q qVar = hashMap.get(next);
            if (qVar != null) {
                next.getClass();
                float f2 = 1.0f;
                float f3 = 0.0f;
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
                        if (!Float.isNaN(this.h)) {
                            f3 = this.h;
                        }
                        qVar.setPoint(i2, f3);
                        break;
                    case 1:
                        if (!Float.isNaN(this.f619a)) {
                            f3 = this.f619a;
                        }
                        qVar.setPoint(i2, f3);
                        break;
                    case 2:
                        if (!Float.isNaN(this.f630m)) {
                            f3 = this.f630m;
                        }
                        qVar.setPoint(i2, f3);
                        break;
                    case 3:
                        if (!Float.isNaN(this.f631n)) {
                            f3 = this.f631n;
                        }
                        qVar.setPoint(i2, f3);
                        break;
                    case 4:
                        if (!Float.isNaN(this.f632o)) {
                            f3 = this.f632o;
                        }
                        qVar.setPoint(i2, f3);
                        break;
                    case 5:
                        if (!Float.isNaN(this.f634q)) {
                            f3 = this.f634q;
                        }
                        qVar.setPoint(i2, f3);
                        break;
                    case 6:
                        if (!Float.isNaN(this.f626i)) {
                            f2 = this.f626i;
                        }
                        qVar.setPoint(i2, f2);
                        break;
                    case 7:
                        if (!Float.isNaN(this.f627j)) {
                            f2 = this.f627j;
                        }
                        qVar.setPoint(i2, f2);
                        break;
                    case 8:
                        if (!Float.isNaN(this.f628k)) {
                            f3 = this.f628k;
                        }
                        qVar.setPoint(i2, f3);
                        break;
                    case 9:
                        if (!Float.isNaN(this.f629l)) {
                            f3 = this.f629l;
                        }
                        qVar.setPoint(i2, f3);
                        break;
                    case 10:
                        if (!Float.isNaN(this.f625g)) {
                            f3 = this.f625g;
                        }
                        qVar.setPoint(i2, f3);
                        break;
                    case 11:
                        if (!Float.isNaN(this.f624f)) {
                            f3 = this.f624f;
                        }
                        qVar.setPoint(i2, f3);
                        break;
                    case 12:
                        if (!Float.isNaN(this.f633p)) {
                            f3 = this.f633p;
                        }
                        qVar.setPoint(i2, f3);
                        break;
                    case 13:
                        if (!Float.isNaN(this.f623e)) {
                            f2 = this.f623e;
                        }
                        qVar.setPoint(i2, f2);
                        break;
                    default:
                        if (!next.startsWith("CUSTOM")) {
                            Log.e("MotionPaths", "UNKNOWN spline ".concat(next));
                            break;
                        } else {
                            String str = next.split(",")[1];
                            LinkedHashMap linkedHashMap = this.f622d;
                            if (!linkedHashMap.containsKey(str)) {
                                break;
                            } else {
                                b bVar = (b) linkedHashMap.get(str);
                                if (!(qVar instanceof q.a)) {
                                    Log.e("MotionPaths", next + " ViewSpline not a CustomSet frame = " + i2 + ", value" + bVar.a() + qVar);
                                    break;
                                } else {
                                    ((q.a) qVar).setPoint(i2, bVar);
                                    break;
                                }
                            }
                        }
                }
            }
        }
    }

    public void applyParameters(View view) {
        this.f621c = view.getVisibility();
        this.f623e = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f624f = view.getElevation();
        this.f625g = view.getRotation();
        this.h = view.getRotationX();
        this.f619a = view.getRotationY();
        this.f626i = view.getScaleX();
        this.f627j = view.getScaleY();
        this.f628k = view.getPivotX();
        this.f629l = view.getPivotY();
        this.f630m = view.getTranslationX();
        this.f631n = view.getTranslationY();
        this.f632o = view.getTranslationZ();
    }

    public final int compareTo(Object obj) {
        ((C0053p) obj).getClass();
        return Float.compare(0.0f, 0.0f);
    }

    public void setState(View view) {
        view.getX();
        view.getY();
        view.getWidth();
        view.getHeight();
        applyParameters(view);
    }

    public void setState(Rect rect, View view, int i2, float f2) {
        int i3 = rect.left;
        rect.width();
        rect.height();
        applyParameters(view);
        this.f628k = Float.NaN;
        this.f629l = Float.NaN;
        if (i2 == 1) {
            this.f625g = f2 - 90.0f;
        } else if (i2 == 2) {
            this.f625g = f2 + 90.0f;
        }
    }

    public void setState(Rect rect, g gVar, int i2, int i3) {
        int i4 = rect.left;
        rect.width();
        rect.height();
        applyParameters(gVar.g(i3));
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        return;
                    }
                }
            }
            float f2 = this.f625g + 90.0f;
            this.f625g = f2;
            if (f2 > 180.0f) {
                this.f625g = f2 - 360.0f;
                return;
            }
            return;
        }
        this.f625g -= 90.0f;
    }

    public void applyParameters(g.a aVar) {
        float f2;
        g.d dVar = aVar.f2752c;
        int i2 = dVar.f2839c;
        this.f620b = i2;
        int i3 = dVar.f2838b;
        this.f621c = i3;
        if (i3 == 0 || i2 != 0) {
            f2 = dVar.f2840d;
        } else {
            f2 = 0.0f;
        }
        this.f623e = f2;
        g.e eVar = aVar.f2755f;
        boolean z2 = eVar.f2854m;
        this.f624f = eVar.f2855n;
        this.f625g = eVar.f2844b;
        this.h = eVar.f2845c;
        this.f619a = eVar.f2846d;
        this.f626i = eVar.f2847e;
        this.f627j = eVar.f2848f;
        this.f628k = eVar.f2849g;
        this.f629l = eVar.h;
        this.f630m = eVar.f2851j;
        this.f631n = eVar.f2852k;
        this.f632o = eVar.f2853l;
        g.c cVar = aVar.f2753d;
        C0779f.c(cVar.f2828d);
        this.f633p = cVar.h;
        this.f634q = aVar.f2752c.f2841e;
        for (String str : aVar.f2756g.keySet()) {
            b bVar = (b) aVar.f2756g.get(str);
            int ordinal = bVar.f706c.ordinal();
            if (!(ordinal == 4 || ordinal == 5 || ordinal == 7)) {
                this.f622d.put(str, bVar);
            }
        }
    }
}
