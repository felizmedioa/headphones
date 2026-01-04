package C;

import B.q;
import D.b;
import D.h;
import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* renamed from: C.o  reason: case insensitive filesystem */
public class C0052o extends C0041d {

    /* renamed from: e  reason: collision with root package name */
    public float f600e = 0.1f;

    /* renamed from: f  reason: collision with root package name */
    public int f601f = -1;

    /* renamed from: g  reason: collision with root package name */
    public int f602g = -1;
    public int h = -1;

    /* renamed from: i  reason: collision with root package name */
    public RectF f603i = new RectF();

    /* renamed from: j  reason: collision with root package name */
    public RectF f604j = new RectF();

    /* renamed from: k  reason: collision with root package name */
    public HashMap f605k = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    public String f606l = null;

    /* renamed from: m  reason: collision with root package name */
    public int f607m = -1;

    /* renamed from: n  reason: collision with root package name */
    public String f608n = null;

    /* renamed from: o  reason: collision with root package name */
    public String f609o = null;

    /* renamed from: p  reason: collision with root package name */
    public int f610p = -1;

    /* renamed from: q  reason: collision with root package name */
    public int f611q = -1;

    /* renamed from: r  reason: collision with root package name */
    public View f612r = null;

    /* renamed from: s  reason: collision with root package name */
    public boolean f613s = true;

    /* renamed from: t  reason: collision with root package name */
    public boolean f614t = true;

    /* renamed from: u  reason: collision with root package name */
    public boolean f615u = true;

    /* renamed from: v  reason: collision with root package name */
    public float f616v = Float.NaN;

    /* renamed from: w  reason: collision with root package name */
    public float f617w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f618x = false;

    public C0052o() {
        this.f535d = new HashMap();
    }

    public static void f(RectF rectF, View view, boolean z2) {
        rectF.top = (float) view.getTop();
        rectF.bottom = (float) view.getBottom();
        rectF.left = (float) view.getLeft();
        rectF.right = (float) view.getRight();
        if (z2) {
            view.getMatrix().mapRect(rectF);
        }
    }

    /* renamed from: a */
    public final C0041d clone() {
        C0052o oVar = new C0052o();
        super.b(this);
        oVar.f606l = this.f606l;
        oVar.f607m = this.f607m;
        oVar.f608n = this.f608n;
        oVar.f609o = this.f609o;
        oVar.f610p = this.f610p;
        oVar.f611q = this.f611q;
        oVar.f612r = this.f612r;
        oVar.f600e = this.f600e;
        oVar.f613s = this.f613s;
        oVar.f614t = this.f614t;
        oVar.f615u = this.f615u;
        oVar.f616v = this.f616v;
        oVar.f617w = this.f617w;
        oVar.f618x = this.f618x;
        oVar.f603i = this.f603i;
        oVar.f604j = this.f604j;
        oVar.f605k = this.f605k;
        return oVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void conditionallyFire(float r11, android.view.View r12) {
        /*
            r10 = this;
            int r0 = r10.f611q
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 == r3) goto L_0x0061
            android.view.View r0 = r10.f612r
            if (r0 != 0) goto L_0x0019
            android.view.ViewParent r0 = r12.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r4 = r10.f611q
            android.view.View r0 = r0.findViewById(r4)
            r10.f612r = r0
        L_0x0019:
            android.graphics.RectF r0 = r10.f603i
            android.view.View r4 = r10.f612r
            boolean r5 = r10.f618x
            f(r0, r4, r5)
            android.graphics.RectF r0 = r10.f604j
            boolean r4 = r10.f618x
            f(r0, r12, r4)
            android.graphics.RectF r0 = r10.f603i
            android.graphics.RectF r4 = r10.f604j
            boolean r0 = r0.intersect(r4)
            if (r0 == 0) goto L_0x004b
            boolean r0 = r10.f613s
            if (r0 == 0) goto L_0x003b
            r10.f613s = r2
            r0 = 1
            goto L_0x003c
        L_0x003b:
            r0 = 0
        L_0x003c:
            boolean r4 = r10.f615u
            if (r4 == 0) goto L_0x0044
            r10.f615u = r2
            r4 = 1
            goto L_0x0045
        L_0x0044:
            r4 = 0
        L_0x0045:
            r10.f614t = r1
            r5 = r4
            r4 = 0
            goto L_0x00e2
        L_0x004b:
            boolean r0 = r10.f613s
            if (r0 != 0) goto L_0x0053
            r10.f613s = r1
            r0 = 1
            goto L_0x0054
        L_0x0053:
            r0 = 0
        L_0x0054:
            boolean r4 = r10.f614t
            if (r4 == 0) goto L_0x005c
            r10.f614t = r2
            r4 = 1
            goto L_0x005d
        L_0x005c:
            r4 = 0
        L_0x005d:
            r10.f615u = r1
            goto L_0x00e1
        L_0x0061:
            boolean r0 = r10.f613s
            r4 = 0
            if (r0 == 0) goto L_0x0077
            float r0 = r10.f616v
            float r5 = r11 - r0
            float r6 = r10.f617w
            float r6 = r6 - r0
            float r6 = r6 * r5
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x0087
            r10.f613s = r2
            r0 = 1
            goto L_0x0088
        L_0x0077:
            float r0 = r10.f616v
            float r0 = r11 - r0
            float r0 = java.lang.Math.abs(r0)
            float r5 = r10.f600e
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x0087
            r10.f613s = r1
        L_0x0087:
            r0 = 0
        L_0x0088:
            boolean r5 = r10.f614t
            if (r5 == 0) goto L_0x00a1
            float r5 = r10.f616v
            float r6 = r11 - r5
            float r7 = r10.f617w
            float r7 = r7 - r5
            float r7 = r7 * r6
            int r5 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r5 >= 0) goto L_0x00b1
            int r5 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r5 >= 0) goto L_0x00b1
            r10.f614t = r2
            r5 = 1
            goto L_0x00b2
        L_0x00a1:
            float r5 = r10.f616v
            float r5 = r11 - r5
            float r5 = java.lang.Math.abs(r5)
            float r6 = r10.f600e
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L_0x00b1
            r10.f614t = r1
        L_0x00b1:
            r5 = 0
        L_0x00b2:
            boolean r6 = r10.f615u
            if (r6 == 0) goto L_0x00d0
            float r6 = r10.f616v
            float r7 = r11 - r6
            float r8 = r10.f617w
            float r8 = r8 - r6
            float r8 = r8 * r7
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 >= 0) goto L_0x00cb
            int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x00cb
            r10.f615u = r2
            r4 = 1
            goto L_0x00cc
        L_0x00cb:
            r4 = 0
        L_0x00cc:
            r9 = r5
            r5 = r4
            r4 = r9
            goto L_0x00e2
        L_0x00d0:
            float r4 = r10.f616v
            float r4 = r11 - r4
            float r4 = java.lang.Math.abs(r4)
            float r6 = r10.f600e
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L_0x00e0
            r10.f615u = r1
        L_0x00e0:
            r4 = r5
        L_0x00e1:
            r5 = 0
        L_0x00e2:
            r10.f617w = r11
            if (r4 != 0) goto L_0x00ea
            if (r0 != 0) goto L_0x00ea
            if (r5 == 0) goto L_0x00f5
        L_0x00ea:
            android.view.ViewParent r6 = r12.getParent()
            C.H r6 = (C.H) r6
            int r7 = r10.f610p
            r6.fireTrigger(r7, r5, r11)
        L_0x00f5:
            int r11 = r10.f607m
            if (r11 != r3) goto L_0x00fb
            r11 = r12
            goto L_0x0107
        L_0x00fb:
            android.view.ViewParent r11 = r12.getParent()
            C.H r11 = (C.H) r11
            int r6 = r10.f607m
            android.view.View r11 = r11.findViewById(r6)
        L_0x0107:
            if (r4 == 0) goto L_0x0123
            java.lang.String r4 = r10.f608n
            if (r4 == 0) goto L_0x0110
            r10.e(r11, r4)
        L_0x0110:
            int r4 = r10.f601f
            if (r4 == r3) goto L_0x0123
            android.view.ViewParent r4 = r12.getParent()
            C.H r4 = (C.H) r4
            int r6 = r10.f601f
            android.view.View[] r7 = new android.view.View[r1]
            r7[r2] = r11
            r4.viewTransition(r6, r7)
        L_0x0123:
            if (r5 == 0) goto L_0x013f
            java.lang.String r4 = r10.f609o
            if (r4 == 0) goto L_0x012c
            r10.e(r11, r4)
        L_0x012c:
            int r4 = r10.f602g
            if (r4 == r3) goto L_0x013f
            android.view.ViewParent r4 = r12.getParent()
            C.H r4 = (C.H) r4
            int r5 = r10.f602g
            android.view.View[] r6 = new android.view.View[r1]
            r6[r2] = r11
            r4.viewTransition(r5, r6)
        L_0x013f:
            if (r0 == 0) goto L_0x015b
            java.lang.String r0 = r10.f606l
            if (r0 == 0) goto L_0x0148
            r10.e(r11, r0)
        L_0x0148:
            int r0 = r10.h
            if (r0 == r3) goto L_0x015b
            android.view.ViewParent r12 = r12.getParent()
            C.H r12 = (C.H) r12
            int r0 = r10.h
            android.view.View[] r1 = new android.view.View[r1]
            r1[r2] = r11
            r12.viewTransition(r0, r1)
        L_0x015b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.C0052o.conditionallyFire(float, android.view.View):void");
    }

    public final void e(View view, String str) {
        Method method;
        b bVar;
        if (str != null) {
            boolean z2 = false;
            if (str.startsWith(".")) {
                if (str.length() == 1) {
                    z2 = true;
                }
                if (!z2) {
                    str = str.substring(1).toLowerCase(Locale.ROOT);
                }
                for (String str2 : this.f535d.keySet()) {
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    if ((z2 || lowerCase.matches(str)) && (bVar = (b) this.f535d.get(str2)) != null) {
                        bVar.applyCustom(view);
                    }
                }
                return;
            }
            if (this.f605k.containsKey(str)) {
                method = (Method) this.f605k.get(str);
                if (method == null) {
                    return;
                }
            } else {
                method = null;
            }
            if (method == null) {
                try {
                    method = view.getClass().getMethod(str, new Class[0]);
                    this.f605k.put(str, method);
                } catch (NoSuchMethodException unused) {
                    this.f605k.put(str, (Object) null);
                    Log.e("KeyTrigger", "Could not find method \"" + str + "\"on class " + view.getClass().getSimpleName() + " " + C0039b.d(view));
                    return;
                }
            }
            try {
                method.invoke(view, new Object[0]);
            } catch (Exception unused2) {
                Log.e("KeyTrigger", "Exception in call \"" + this.f606l + "\"on class " + view.getClass().getSimpleName() + " " + C0039b.d(view));
            }
        }
    }

    public void load(Context context, AttributeSet attributeSet) {
        C0051n.read(this, context.obtainStyledAttributes(attributeSet, h.f736k), context);
    }

    public void setValue(String str, Object obj) {
        boolean z2;
        str.getClass();
        char c3 = 65535;
        switch (str.hashCode()) {
            case -1594793529:
                if (str.equals("positiveCross")) {
                    c3 = 0;
                    break;
                }
                break;
            case -966421266:
                if (str.equals("viewTransitionOnPositiveCross")) {
                    c3 = 1;
                    break;
                }
                break;
            case -786670827:
                if (str.equals("triggerCollisionId")) {
                    c3 = 2;
                    break;
                }
                break;
            case -648752941:
                if (str.equals("triggerID")) {
                    c3 = 3;
                    break;
                }
                break;
            case -638126837:
                if (str.equals("negativeCross")) {
                    c3 = 4;
                    break;
                }
                break;
            case -76025313:
                if (str.equals("triggerCollisionView")) {
                    c3 = 5;
                    break;
                }
                break;
            case -9754574:
                if (str.equals("viewTransitionOnNegativeCross")) {
                    c3 = 6;
                    break;
                }
                break;
            case 64397344:
                if (str.equals("CROSS")) {
                    c3 = 7;
                    break;
                }
                break;
            case 364489912:
                if (str.equals("triggerSlack")) {
                    c3 = 8;
                    break;
                }
                break;
            case 1301930599:
                if (str.equals("viewTransitionOnCross")) {
                    c3 = 9;
                    break;
                }
                break;
            case 1401391082:
                if (str.equals("postLayout")) {
                    c3 = 10;
                    break;
                }
                break;
            case 1535404999:
                if (str.equals("triggerReceiver")) {
                    c3 = 11;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                this.f609o = obj.toString();
                return;
            case 1:
                this.f602g = C0041d.d(obj);
                return;
            case 2:
                this.f611q = C0041d.d(obj);
                return;
            case 3:
                this.f610p = C0041d.d(obj);
                return;
            case 4:
                this.f608n = obj.toString();
                return;
            case 5:
                this.f612r = (View) obj;
                return;
            case 6:
                this.f601f = C0041d.d(obj);
                return;
            case 7:
                this.f606l = obj.toString();
                return;
            case 8:
                this.f600e = C0041d.c(obj);
                return;
            case 9:
                this.h = C0041d.d(obj);
                return;
            case 10:
                if (obj instanceof Boolean) {
                    z2 = ((Boolean) obj).booleanValue();
                } else {
                    z2 = Boolean.parseBoolean(obj.toString());
                }
                this.f618x = z2;
                return;
            case 11:
                this.f607m = C0041d.d(obj);
                return;
            default:
                return;
        }
    }

    public void addValues(HashMap<String, q> hashMap) {
    }

    public void getAttributeNames(HashSet<String> hashSet) {
    }
}
