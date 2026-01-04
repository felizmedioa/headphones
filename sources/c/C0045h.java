package C;

import B.C0036f;
import B.q;
import D.a;
import D.b;
import D.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.HashMap;
import java.util.HashSet;
import x.u;

/* renamed from: C.h  reason: case insensitive filesystem */
public class C0045h extends C0041d {

    /* renamed from: e  reason: collision with root package name */
    public int f552e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f553f = -1;

    /* renamed from: g  reason: collision with root package name */
    public String f554g = null;
    public float h = Float.NaN;

    /* renamed from: i  reason: collision with root package name */
    public float f555i = 0.0f;

    /* renamed from: j  reason: collision with root package name */
    public float f556j = 0.0f;

    /* renamed from: k  reason: collision with root package name */
    public float f557k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    public int f558l = -1;

    /* renamed from: m  reason: collision with root package name */
    public float f559m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    public float f560n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public float f561o = Float.NaN;

    /* renamed from: p  reason: collision with root package name */
    public float f562p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    public float f563q = Float.NaN;

    /* renamed from: r  reason: collision with root package name */
    public float f564r = Float.NaN;

    /* renamed from: s  reason: collision with root package name */
    public float f565s = Float.NaN;

    /* renamed from: t  reason: collision with root package name */
    public float f566t = Float.NaN;

    /* renamed from: u  reason: collision with root package name */
    public float f567u = Float.NaN;

    /* renamed from: v  reason: collision with root package name */
    public float f568v = Float.NaN;

    /* renamed from: w  reason: collision with root package name */
    public float f569w = Float.NaN;

    public C0045h() {
        this.f535d = new HashMap();
    }

    /* renamed from: a */
    public final C0041d clone() {
        C0045h hVar = new C0045h();
        super.b(this);
        hVar.f552e = this.f552e;
        hVar.f553f = this.f553f;
        hVar.f554g = this.f554g;
        hVar.h = this.h;
        hVar.f555i = this.f555i;
        hVar.f556j = this.f556j;
        hVar.f557k = this.f557k;
        hVar.f558l = this.f558l;
        hVar.f559m = this.f559m;
        hVar.f560n = this.f560n;
        hVar.f561o = this.f561o;
        hVar.f562p = this.f562p;
        hVar.f563q = this.f563q;
        hVar.f564r = this.f564r;
        hVar.f565s = this.f565s;
        hVar.f566t = this.f566t;
        hVar.f567u = this.f567u;
        hVar.f568v = this.f568v;
        hVar.f569w = this.f569w;
        return hVar;
    }

    public void addCycleValues(HashMap<String, C0036f> hashMap) {
        float f2;
        C0036f fVar;
        float f3;
        C0036f fVar2;
        for (String next : hashMap.keySet()) {
            if (next.startsWith("CUSTOM")) {
                b bVar = (b) this.f535d.get(next.substring(7));
                if (!(bVar == null || bVar.f706c != a.f697b || (fVar2 = hashMap.get(next)) == null)) {
                    fVar2.setPoint(this.f532a, this.f553f, this.f554g, this.f558l, this.h, this.f555i, this.f556j, bVar.a(), bVar);
                }
            } else {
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
                    case 156108012:
                        if (next.equals("waveOffset")) {
                            c3 = 12;
                            break;
                        }
                        break;
                    case 1530034690:
                        if (next.equals("wavePhase")) {
                            c3 = 13;
                            break;
                        }
                        break;
                }
                switch (c3) {
                    case 0:
                        f3 = this.f563q;
                        break;
                    case 1:
                        f3 = this.f564r;
                        break;
                    case 2:
                        f3 = this.f567u;
                        break;
                    case 3:
                        f3 = this.f568v;
                        break;
                    case 4:
                        f3 = this.f569w;
                        break;
                    case 5:
                        f3 = this.f557k;
                        break;
                    case 6:
                        f3 = this.f565s;
                        break;
                    case 7:
                        f3 = this.f566t;
                        break;
                    case 8:
                        f3 = this.f561o;
                        break;
                    case 9:
                        f3 = this.f560n;
                        break;
                    case 10:
                        f3 = this.f562p;
                        break;
                    case 11:
                        f3 = this.f559m;
                        break;
                    case 12:
                        f3 = this.f555i;
                        break;
                    case 13:
                        f3 = this.f556j;
                        break;
                    default:
                        if (!next.startsWith("CUSTOM")) {
                            Log.v("WARNING! KeyCycle", "  UNKNOWN  ".concat(next));
                        }
                        f2 = Float.NaN;
                        break;
                }
                f2 = f3;
                if (!Float.isNaN(f2) && (fVar = hashMap.get(next)) != null) {
                    fVar.setPoint(this.f532a, this.f553f, this.f554g, this.f558l, this.h, this.f555i, this.f556j, f2);
                }
            }
        }
    }

    public void addValues(HashMap<String, q> hashMap) {
        C0039b.logStack("KeyCycle", "add " + hashMap.size() + " values", 2);
        for (String next : hashMap.keySet()) {
            u uVar = hashMap.get(next);
            if (uVar != null) {
                next.getClass();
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
                    case 156108012:
                        if (next.equals("waveOffset")) {
                            c3 = 12;
                            break;
                        }
                        break;
                    case 1530034690:
                        if (next.equals("wavePhase")) {
                            c3 = 13;
                            break;
                        }
                        break;
                }
                switch (c3) {
                    case 0:
                        uVar.setPoint(this.f532a, this.f563q);
                        break;
                    case 1:
                        uVar.setPoint(this.f532a, this.f564r);
                        break;
                    case 2:
                        uVar.setPoint(this.f532a, this.f567u);
                        break;
                    case 3:
                        uVar.setPoint(this.f532a, this.f568v);
                        break;
                    case 4:
                        uVar.setPoint(this.f532a, this.f569w);
                        break;
                    case 5:
                        uVar.setPoint(this.f532a, this.f557k);
                        break;
                    case 6:
                        uVar.setPoint(this.f532a, this.f565s);
                        break;
                    case 7:
                        uVar.setPoint(this.f532a, this.f566t);
                        break;
                    case 8:
                        uVar.setPoint(this.f532a, this.f561o);
                        break;
                    case 9:
                        uVar.setPoint(this.f532a, this.f560n);
                        break;
                    case 10:
                        uVar.setPoint(this.f532a, this.f562p);
                        break;
                    case 11:
                        uVar.setPoint(this.f532a, this.f559m);
                        break;
                    case 12:
                        uVar.setPoint(this.f532a, this.f555i);
                        break;
                    case 13:
                        uVar.setPoint(this.f532a, this.f556j);
                        break;
                    default:
                        if (next.startsWith("CUSTOM")) {
                            break;
                        } else {
                            Log.v("WARNING KeyCycle", "  UNKNOWN  ".concat(next));
                            break;
                        }
                }
            }
        }
    }

    public void getAttributeNames(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f559m)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f560n)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f561o)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f563q)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f564r)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f565s)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f566t)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f562p)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f567u)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f568v)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f569w)) {
            hashSet.add("translationZ");
        }
        if (this.f535d.size() > 0) {
            for (String str : this.f535d.keySet()) {
                hashSet.add("CUSTOM," + str);
            }
        }
    }

    public void load(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.h);
        SparseIntArray sparseIntArray = C0044g.f551a;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            SparseIntArray sparseIntArray2 = C0044g.f551a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    if (!H.f320O0) {
                        if (obtainStyledAttributes.peekValue(index).type != 3) {
                            this.f533b = obtainStyledAttributes.getResourceId(index, this.f533b);
                            break;
                        } else {
                            this.f534c = obtainStyledAttributes.getString(index);
                            break;
                        }
                    } else {
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f533b);
                        this.f533b = resourceId;
                        if (resourceId != -1) {
                            break;
                        } else {
                            this.f534c = obtainStyledAttributes.getString(index);
                            break;
                        }
                    }
                case 2:
                    this.f532a = obtainStyledAttributes.getInt(index, this.f532a);
                    break;
                case 3:
                    obtainStyledAttributes.getString(index);
                    break;
                case 4:
                    this.f552e = obtainStyledAttributes.getInteger(index, this.f552e);
                    break;
                case 5:
                    if (obtainStyledAttributes.peekValue(index).type != 3) {
                        this.f553f = obtainStyledAttributes.getInt(index, this.f553f);
                        break;
                    } else {
                        this.f554g = obtainStyledAttributes.getString(index);
                        this.f553f = 7;
                        break;
                    }
                case 6:
                    this.h = obtainStyledAttributes.getFloat(index, this.h);
                    break;
                case 7:
                    if (obtainStyledAttributes.peekValue(index).type != 5) {
                        this.f555i = obtainStyledAttributes.getFloat(index, this.f555i);
                        break;
                    } else {
                        this.f555i = obtainStyledAttributes.getDimension(index, this.f555i);
                        break;
                    }
                case 8:
                    this.f558l = obtainStyledAttributes.getInt(index, this.f558l);
                    break;
                case 9:
                    this.f559m = obtainStyledAttributes.getFloat(index, this.f559m);
                    break;
                case 10:
                    this.f560n = obtainStyledAttributes.getDimension(index, this.f560n);
                    break;
                case 11:
                    this.f561o = obtainStyledAttributes.getFloat(index, this.f561o);
                    break;
                case 12:
                    this.f563q = obtainStyledAttributes.getFloat(index, this.f563q);
                    break;
                case 13:
                    this.f564r = obtainStyledAttributes.getFloat(index, this.f564r);
                    break;
                case 14:
                    this.f562p = obtainStyledAttributes.getFloat(index, this.f562p);
                    break;
                case 15:
                    this.f565s = obtainStyledAttributes.getFloat(index, this.f565s);
                    break;
                case 16:
                    this.f566t = obtainStyledAttributes.getFloat(index, this.f566t);
                    break;
                case 17:
                    this.f567u = obtainStyledAttributes.getDimension(index, this.f567u);
                    break;
                case 18:
                    this.f568v = obtainStyledAttributes.getDimension(index, this.f568v);
                    break;
                case 19:
                    this.f569w = obtainStyledAttributes.getDimension(index, this.f569w);
                    break;
                case 20:
                    this.f557k = obtainStyledAttributes.getFloat(index, this.f557k);
                    break;
                case 21:
                    this.f556j = obtainStyledAttributes.getFloat(index, this.f556j) / 360.0f;
                    break;
                default:
                    Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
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
            case 1530034690:
                if (str.equals("wavePhase")) {
                    c3 = 16;
                    break;
                }
                break;
            case 1532805160:
                if (str.equals("waveShape")) {
                    c3 = 17;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                this.f557k = C0041d.c(obj);
                return;
            case 1:
                obj.toString();
                return;
            case 2:
                this.f563q = C0041d.c(obj);
                return;
            case 3:
                this.f564r = C0041d.c(obj);
                return;
            case 4:
                this.f567u = C0041d.c(obj);
                return;
            case 5:
                this.f568v = C0041d.c(obj);
                return;
            case 6:
                this.f569w = C0041d.c(obj);
                return;
            case 7:
                this.f565s = C0041d.c(obj);
                return;
            case 8:
                this.f566t = C0041d.c(obj);
                return;
            case 9:
                this.f561o = C0041d.c(obj);
                return;
            case 10:
                this.f560n = C0041d.c(obj);
                return;
            case 11:
                this.f562p = C0041d.c(obj);
                return;
            case 12:
                this.f559m = C0041d.c(obj);
                return;
            case 13:
                this.f555i = C0041d.c(obj);
                return;
            case 14:
                this.h = C0041d.c(obj);
                return;
            case 15:
                this.f552e = C0041d.d(obj);
                return;
            case 16:
                this.f556j = C0041d.c(obj);
                return;
            case 17:
                if (obj instanceof Integer) {
                    this.f553f = C0041d.d(obj);
                    return;
                }
                this.f553f = 7;
                this.f554g = obj.toString();
                return;
            default:
                return;
        }
    }
}
