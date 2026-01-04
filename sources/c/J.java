package C;

import D.h;
import D.m;
import I.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import x.C0779f;

public class J {

    /* renamed from: a  reason: collision with root package name */
    public final H f409a;

    /* renamed from: b  reason: collision with root package name */
    public final m f410b;

    /* renamed from: c  reason: collision with root package name */
    public a f411c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f412d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f413e;

    /* renamed from: f  reason: collision with root package name */
    public final a f414f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f415g;
    public final SparseArray h;

    /* renamed from: i  reason: collision with root package name */
    public final HashMap f416i;

    /* renamed from: j  reason: collision with root package name */
    public final SparseIntArray f417j;

    /* renamed from: k  reason: collision with root package name */
    public int f418k;

    /* renamed from: l  reason: collision with root package name */
    public int f419l;

    /* renamed from: m  reason: collision with root package name */
    public MotionEvent f420m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f421n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f422o;

    /* renamed from: p  reason: collision with root package name */
    public D f423p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f424q;

    /* renamed from: r  reason: collision with root package name */
    public final T f425r;

    /* renamed from: s  reason: collision with root package name */
    public float f426s;

    /* renamed from: t  reason: collision with root package name */
    public float f427t;

    public J(H h2) {
        this.f410b = null;
        this.f411c = null;
        this.f412d = false;
        this.f413e = new ArrayList();
        this.f414f = null;
        this.f415g = new ArrayList();
        this.h = new SparseArray();
        this.f416i = new HashMap();
        this.f417j = new SparseIntArray();
        this.f418k = 400;
        this.f419l = 0;
        this.f421n = false;
        this.f422o = false;
        this.f409a = h2;
        this.f425r = new T(h2);
    }

    public static int d(Context context, String str) {
        int i2;
        if (str.contains("/")) {
            i2 = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            i2 = -1;
        }
        if (i2 == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
        }
        return i2;
    }

    public final boolean a(H h2, int i2) {
        a aVar;
        if (this.f423p != null || this.f412d) {
            return false;
        }
        Iterator it = this.f413e.iterator();
        while (it.hasNext()) {
            a aVar2 = (a) it.next();
            int i3 = aVar2.f440n;
            if (i3 != 0 && ((aVar = this.f411c) != aVar2 || (aVar.f444r & 2) == 0)) {
                int i4 = aVar2.f431d;
                G g2 = G.f318d;
                G g3 = G.f317c;
                G g4 = G.f316b;
                if (i2 == i4 && (i3 == 4 || i3 == 2)) {
                    h2.setState(g2);
                    h2.setTransition(aVar2);
                    if (aVar2.f440n == 4) {
                        h2.transitionToEnd();
                        h2.setState(g4);
                        h2.setState(g3);
                        return true;
                    }
                    h2.setProgress(1.0f);
                    h2.n(true);
                    h2.setState(g4);
                    h2.setState(g3);
                    h2.setState(g2);
                    h2.v();
                    return true;
                } else if (i2 == aVar2.f430c && (i3 == 3 || i3 == 1)) {
                    h2.setState(g2);
                    h2.setTransition(aVar2);
                    if (aVar2.f440n == 3) {
                        h2.transitionToStart();
                        h2.setState(g4);
                        h2.setState(g3);
                        return true;
                    }
                    h2.setProgress(0.0f);
                    h2.n(true);
                    h2.setState(g4);
                    h2.setState(g3);
                    h2.setState(g2);
                    h2.v();
                    return true;
                }
            }
        }
        return false;
    }

    public void addOnClickListeners(H h2, int i2) {
        ArrayList arrayList = this.f413e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.f439m.size() > 0) {
                Iterator it2 = aVar.f439m.iterator();
                while (it2.hasNext()) {
                    ((a.C0000a) it2.next()).removeOnClickListeners(h2);
                }
            }
        }
        ArrayList arrayList2 = this.f415g;
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            a aVar2 = (a) it3.next();
            if (aVar2.f439m.size() > 0) {
                Iterator it4 = aVar2.f439m.iterator();
                while (it4.hasNext()) {
                    ((a.C0000a) it4.next()).removeOnClickListeners(h2);
                }
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            a aVar3 = (a) it5.next();
            if (aVar3.f439m.size() > 0) {
                Iterator it6 = aVar3.f439m.iterator();
                while (it6.hasNext()) {
                    ((a.C0000a) it6.next()).addOnClickListeners(h2, i2, aVar3);
                }
            }
        }
        Iterator it7 = arrayList2.iterator();
        while (it7.hasNext()) {
            a aVar4 = (a) it7.next();
            if (aVar4.f439m.size() > 0) {
                Iterator it8 = aVar4.f439m.iterator();
                while (it8.hasNext()) {
                    ((a.C0000a) it8.next()).addOnClickListeners(h2, i2, aVar4);
                }
            }
        }
    }

    public void addTransition(a aVar) {
        int e2 = e(aVar);
        ArrayList arrayList = this.f413e;
        if (e2 == -1) {
            arrayList.add(aVar);
        } else {
            arrayList.set(e2, aVar);
        }
    }

    public final g b(int i2) {
        int a3;
        m mVar = this.f410b;
        if (!(mVar == null || (a3 = mVar.a(i2)) == -1)) {
            i2 = a3;
        }
        SparseArray sparseArray = this.h;
        if (sparseArray.get(i2) != null) {
            return (g) sparseArray.get(i2);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + C0039b.c(this.f409a.getContext(), i2) + " In MotionScene");
        return (g) sparseArray.get(sparseArray.keyAt(0));
    }

    public final int c() {
        a aVar = this.f411c;
        if (aVar != null) {
            return aVar.h;
        }
        return this.f418k;
    }

    public void disableAutoTransition(boolean z2) {
        this.f412d = z2;
    }

    public final int e(a aVar) {
        int i2 = aVar.f428a;
        if (i2 != -1) {
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.f413e;
                if (i3 >= arrayList.size()) {
                    return -1;
                }
                if (((a) arrayList.get(i3)).f428a == i2) {
                    return i3;
                }
                i3++;
            }
        } else {
            throw new IllegalArgumentException("The transition must have an id");
        }
    }

    public void enableViewTransition(int i2, boolean z2) {
        Iterator it = this.f425r.f523b.iterator();
        while (it.hasNext()) {
            Q q2 = (Q) it.next();
            if (q2.f496a == i2) {
                q2.f498c = !z2;
                return;
            }
        }
    }

    public final Interpolator f() {
        a aVar = this.f411c;
        int i2 = aVar.f432e;
        if (i2 == -2) {
            return AnimationUtils.loadInterpolator(this.f409a.getContext(), this.f411c.f434g);
        }
        if (i2 == -1) {
            return new C0054q(C0779f.c(aVar.f433f), 1);
        }
        if (i2 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i2 == 1) {
            return new AccelerateInterpolator();
        }
        if (i2 == 2) {
            return new DecelerateInterpolator();
        }
        if (i2 == 4) {
            return new BounceInterpolator();
        }
        if (i2 == 5) {
            return new OvershootInterpolator();
        }
        if (i2 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public final float g() {
        N n2;
        a aVar = this.f411c;
        if (aVar == null || (n2 = aVar.f438l) == null) {
            return 0.0f;
        }
        return n2.f474t;
    }

    public void getKeyFrames(r rVar) {
        a aVar = this.f411c;
        if (aVar == null) {
            a aVar2 = this.f414f;
            if (aVar2 != null) {
                Iterator it = aVar2.f437k.iterator();
                while (it.hasNext()) {
                    ((C0046i) it.next()).addFrames(rVar);
                }
                return;
            }
            return;
        }
        Iterator it2 = aVar.f437k.iterator();
        while (it2.hasNext()) {
            ((C0046i) it2.next()).addFrames(rVar);
        }
    }

    public final int h() {
        a aVar = this.f411c;
        if (aVar == null) {
            return -1;
        }
        return aVar.f431d;
    }

    public final ArrayList i(int i2) {
        int a3;
        m mVar = this.f410b;
        if (!(mVar == null || (a3 = mVar.a(i2)) == -1)) {
            i2 = a3;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f413e.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.f431d == i2 || aVar.f430c == i2) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int j(android.content.Context r18, android.content.res.XmlResourceParser r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            androidx.constraintlayout.widget.g r7 = new androidx.constraintlayout.widget.g
            r7.<init>()
            r8 = 0
            r7.setForceId(r8)
            int r9 = r2.getAttributeCount()
            r11 = 0
            r12 = -1
            r13 = -1
        L_0x001a:
            if (r11 >= r9) goto L_0x00ed
            java.lang.String r14 = r2.getAttributeName(r11)
            java.lang.String r15 = r2.getAttributeValue(r11)
            r14.getClass()
            int r16 = r14.hashCode()
            switch(r16) {
                case -1496482599: goto L_0x0051;
                case -1153153640: goto L_0x0046;
                case 3355: goto L_0x003b;
                case 973381616: goto L_0x0030;
                default: goto L_0x002e;
            }
        L_0x002e:
            r10 = -1
            goto L_0x005b
        L_0x0030:
            java.lang.String r10 = "stateLabels"
            boolean r10 = r14.equals(r10)
            if (r10 != 0) goto L_0x0039
            goto L_0x002e
        L_0x0039:
            r10 = 3
            goto L_0x005b
        L_0x003b:
            java.lang.String r10 = "id"
            boolean r10 = r14.equals(r10)
            if (r10 != 0) goto L_0x0044
            goto L_0x002e
        L_0x0044:
            r10 = 2
            goto L_0x005b
        L_0x0046:
            java.lang.String r10 = "constraintRotate"
            boolean r10 = r14.equals(r10)
            if (r10 != 0) goto L_0x004f
            goto L_0x002e
        L_0x004f:
            r10 = 1
            goto L_0x005b
        L_0x0051:
            java.lang.String r10 = "deriveConstraintsFrom"
            boolean r10 = r14.equals(r10)
            if (r10 != 0) goto L_0x005a
            goto L_0x002e
        L_0x005a:
            r10 = 0
        L_0x005b:
            switch(r10) {
                case 0: goto L_0x00e6;
                case 1: goto L_0x0088;
                case 2: goto L_0x0065;
                case 3: goto L_0x0060;
                default: goto L_0x005e;
            }
        L_0x005e:
            goto L_0x00ea
        L_0x0060:
            r7.setStateLabels(r15)
            goto L_0x00ea
        L_0x0065:
            int r12 = d(r1, r15)
            r10 = 47
            int r10 = r15.indexOf(r10)
            if (r10 >= 0) goto L_0x0072
            goto L_0x0077
        L_0x0072:
            int r10 = r10 + r6
            java.lang.String r15 = r15.substring(r10)
        L_0x0077:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
            java.util.HashMap r14 = r0.f416i
            r14.put(r15, r10)
            java.lang.String r10 = C.C0039b.c(r1, r12)
            r7.f2743a = r10
            goto L_0x00ea
        L_0x0088:
            int r10 = java.lang.Integer.parseInt(r15)     // Catch:{ NumberFormatException -> 0x0090 }
            r7.f2746d = r10     // Catch:{ NumberFormatException -> 0x0090 }
            goto L_0x00ea
        L_0x0090:
            r15.getClass()
            int r10 = r15.hashCode()
            switch(r10) {
                case -768416914: goto L_0x00c9;
                case 3317767: goto L_0x00be;
                case 3387192: goto L_0x00b3;
                case 108511772: goto L_0x00a8;
                case 1954540437: goto L_0x009d;
                default: goto L_0x009b;
            }
        L_0x009b:
            r10 = -1
            goto L_0x00d3
        L_0x009d:
            java.lang.String r10 = "x_right"
            boolean r10 = r15.equals(r10)
            if (r10 != 0) goto L_0x00a6
            goto L_0x009b
        L_0x00a6:
            r10 = 4
            goto L_0x00d3
        L_0x00a8:
            java.lang.String r10 = "right"
            boolean r10 = r15.equals(r10)
            if (r10 != 0) goto L_0x00b1
            goto L_0x009b
        L_0x00b1:
            r10 = 3
            goto L_0x00d3
        L_0x00b3:
            java.lang.String r10 = "none"
            boolean r10 = r15.equals(r10)
            if (r10 != 0) goto L_0x00bc
            goto L_0x009b
        L_0x00bc:
            r10 = 2
            goto L_0x00d3
        L_0x00be:
            java.lang.String r10 = "left"
            boolean r10 = r15.equals(r10)
            if (r10 != 0) goto L_0x00c7
            goto L_0x009b
        L_0x00c7:
            r10 = 1
            goto L_0x00d3
        L_0x00c9:
            java.lang.String r10 = "x_left"
            boolean r10 = r15.equals(r10)
            if (r10 != 0) goto L_0x00d2
            goto L_0x009b
        L_0x00d2:
            r10 = 0
        L_0x00d3:
            switch(r10) {
                case 0: goto L_0x00e3;
                case 1: goto L_0x00e0;
                case 2: goto L_0x00dd;
                case 3: goto L_0x00da;
                case 4: goto L_0x00d7;
                default: goto L_0x00d6;
            }
        L_0x00d6:
            goto L_0x00ea
        L_0x00d7:
            r7.f2746d = r4
            goto L_0x00ea
        L_0x00da:
            r7.f2746d = r6
            goto L_0x00ea
        L_0x00dd:
            r7.f2746d = r8
            goto L_0x00ea
        L_0x00e0:
            r7.f2746d = r5
            goto L_0x00ea
        L_0x00e3:
            r7.f2746d = r3
            goto L_0x00ea
        L_0x00e6:
            int r13 = d(r1, r15)
        L_0x00ea:
            int r11 = r11 + r6
            goto L_0x001a
        L_0x00ed:
            r10 = -1
            if (r12 == r10) goto L_0x0108
            C.H r3 = r0.f409a
            int r3 = r3.f345M
            if (r3 == 0) goto L_0x00f9
            r7.setValidateOnParse(r6)
        L_0x00f9:
            r7.load((android.content.Context) r1, (org.xmlpull.v1.XmlPullParser) r2)
            if (r13 == r10) goto L_0x0103
            android.util.SparseIntArray r1 = r0.f417j
            r1.put(r12, r13)
        L_0x0103:
            android.util.SparseArray r1 = r0.h
            r1.put(r12, r7)
        L_0x0108:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: C.J.j(android.content.Context, android.content.res.XmlResourceParser):int");
    }

    public final int k(Context context, int i2) {
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return j(context, xml);
                }
            }
            return -1;
        } catch (XmlPullParserException e2) {
            Log.e("MotionScene", "Error parsing resource: " + i2, e2);
            return -1;
        } catch (IOException e3) {
            Log.e("MotionScene", "Error parsing resource: " + i2, e3);
            return -1;
        }
    }

    public final void l(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), h.f751z);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                k(context, obtainStyledAttributes.getResourceId(index, -1));
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final void m(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), h.f741p);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                int i3 = obtainStyledAttributes.getInt(index, this.f418k);
                this.f418k = i3;
                if (i3 < 8) {
                    this.f418k = 8;
                }
            } else if (index == 1) {
                this.f419l = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final void n(H h2, int i2) {
        SparseArray sparseArray = this.h;
        g gVar = (g) sparseArray.get(i2);
        gVar.f2744b = gVar.f2743a;
        int i3 = this.f417j.get(i2);
        if (i3 > 0) {
            n(h2, i3);
            g gVar2 = (g) sparseArray.get(i3);
            if (gVar2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + C0039b.c(this.f409a.getContext(), i3));
                return;
            }
            gVar.f2744b += "/" + gVar2.f2744b;
            gVar.readFallback(gVar2);
        } else {
            gVar.f2744b = c.m(new StringBuilder(), gVar.f2744b, "  layout");
            gVar.readFallback((ConstraintLayout) h2);
        }
        gVar.applyDeltaFrom(gVar);
    }

    public final void o(H h2) {
        int i2 = 0;
        loop0:
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                int keyAt = sparseArray.keyAt(i2);
                SparseIntArray sparseIntArray = this.f417j;
                int i3 = sparseIntArray.get(keyAt);
                int size = sparseIntArray.size();
                while (i3 > 0) {
                    if (i3 == keyAt) {
                        break loop0;
                    }
                    int i4 = size - 1;
                    if (size < 0) {
                        break loop0;
                    }
                    i3 = sparseIntArray.get(i3);
                    size = i4;
                }
                n(h2, keyAt);
                i2++;
            } else {
                return;
            }
        }
        Log.e("MotionScene", "Cannot be derived from yourself");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
        if (r2 != -1) goto L_0x001a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p(int r9, int r10) {
        /*
            r8 = this;
            D.m r0 = r8.f410b
            r1 = -1
            if (r0 == 0) goto L_0x0018
            int r0 = r0.a(r9)
            if (r0 == r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r0 = r9
        L_0x000d:
            D.m r2 = r8.f410b
            int r2 = r2.a(r10)
            if (r2 == r1) goto L_0x0016
            goto L_0x001a
        L_0x0016:
            r2 = r10
            goto L_0x001a
        L_0x0018:
            r0 = r9
            goto L_0x0016
        L_0x001a:
            C.J$a r3 = r8.f411c
            if (r3 == 0) goto L_0x0027
            int r4 = r3.f430c
            if (r4 != r10) goto L_0x0027
            int r3 = r3.f431d
            if (r3 != r9) goto L_0x0027
            goto L_0x0052
        L_0x0027:
            java.util.ArrayList r3 = r8.f413e
            java.util.Iterator r4 = r3.iterator()
        L_0x002d:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0053
            java.lang.Object r5 = r4.next()
            C.J$a r5 = (C.J.a) r5
            int r6 = r5.f430c
            if (r6 != r2) goto L_0x0041
            int r7 = r5.f431d
            if (r7 == r0) goto L_0x0047
        L_0x0041:
            if (r6 != r10) goto L_0x002d
            int r6 = r5.f431d
            if (r6 != r9) goto L_0x002d
        L_0x0047:
            r8.f411c = r5
            C.N r9 = r5.f438l
            if (r9 == 0) goto L_0x0052
            boolean r10 = r8.f424q
            r9.setRTL(r10)
        L_0x0052:
            return
        L_0x0053:
            C.J$a r9 = r8.f414f
            java.util.ArrayList r4 = r8.f415g
            java.util.Iterator r4 = r4.iterator()
        L_0x005b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x006d
            java.lang.Object r5 = r4.next()
            C.J$a r5 = (C.J.a) r5
            int r6 = r5.f430c
            if (r6 != r10) goto L_0x005b
            r9 = r5
            goto L_0x005b
        L_0x006d:
            C.J$a r10 = new C.J$a
            r10.<init>(r8, r9)
            r10.f431d = r0
            r10.f430c = r2
            if (r0 == r1) goto L_0x007b
            r3.add(r10)
        L_0x007b:
            r8.f411c = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.J.p(int, int):void");
    }

    public final boolean q() {
        Iterator it = this.f413e.iterator();
        while (it.hasNext()) {
            if (((a) it.next()).f438l != null) {
                return true;
            }
        }
        a aVar = this.f411c;
        if (aVar == null || aVar.f438l == null) {
            return false;
        }
        return true;
    }

    public void removeTransition(a aVar) {
        int e2 = e(aVar);
        if (e2 != -1) {
            this.f413e.remove(e2);
        }
    }

    public void setConstraintSet(int i2, g gVar) {
        this.h.put(i2, gVar);
    }

    public void setDuration(int i2) {
        a aVar = this.f411c;
        if (aVar != null) {
            aVar.setDuration(i2);
        } else {
            this.f418k = i2;
        }
    }

    public void setKeyframe(View view, int i2, String str, Object obj) {
        a aVar = this.f411c;
        if (aVar != null) {
            Iterator it = aVar.f437k.iterator();
            while (it.hasNext()) {
                Iterator it2 = ((ArrayList) ((C0046i) it.next()).f571a.get(Integer.valueOf(view.getId()))).iterator();
                while (it2.hasNext()) {
                    if (((C0041d) it2.next()).f532a == i2 && obj != null) {
                        Float f2 = (Float) obj;
                    }
                }
            }
        }
    }

    public void setRtl(boolean z2) {
        N n2;
        this.f424q = z2;
        a aVar = this.f411c;
        if (aVar != null && (n2 = aVar.f438l) != null) {
            n2.setRTL(z2);
        }
    }

    public void setTransition(a aVar) {
        N n2;
        this.f411c = aVar;
        if (aVar != null && (n2 = aVar.f438l) != null) {
            n2.setRTL(this.f424q);
        }
    }

    public void viewTransition(int i2, View... viewArr) {
        String str;
        T t2 = this.f425r;
        t2.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = t2.f523b.iterator();
        Q q2 = null;
        while (true) {
            boolean hasNext = it.hasNext();
            str = t2.f525d;
            if (!hasNext) {
                break;
            }
            Q q3 = (Q) it.next();
            if (q3.f496a == i2) {
                for (View view : viewArr) {
                    if (q3.b(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    View[] viewArr2 = (View[]) arrayList.toArray(new View[0]);
                    H h2 = t2.f522a;
                    String str2 = str;
                    int currentState = h2.getCurrentState();
                    if (q3.f500e != 2) {
                        if (currentState == -1) {
                            Log.w(str2, "No support for ViewTransition within transition yet. Currently: " + h2.toString());
                        } else {
                            g r2 = h2.r(currentState);
                            if (r2 != null) {
                                q2 = q3;
                                q2.a(t2, t2.f522a, currentState, r2, viewArr2);
                            }
                        }
                        q2 = q3;
                    } else {
                        q2 = q3;
                        q2.a(t2, t2.f522a, currentState, (g) null, viewArr2);
                    }
                    arrayList.clear();
                } else {
                    q2 = q3;
                }
            }
        }
        String str3 = str;
        if (q2 == null) {
            Log.e(str3, " Could not find ViewTransition");
        }
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f428a = -1;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f429b = false;

        /* renamed from: c  reason: collision with root package name */
        public int f430c = -1;

        /* renamed from: d  reason: collision with root package name */
        public int f431d = -1;

        /* renamed from: e  reason: collision with root package name */
        public int f432e = 0;

        /* renamed from: f  reason: collision with root package name */
        public String f433f = null;

        /* renamed from: g  reason: collision with root package name */
        public int f434g = -1;
        public int h = 400;

        /* renamed from: i  reason: collision with root package name */
        public float f435i = 0.0f;

        /* renamed from: j  reason: collision with root package name */
        public final J f436j;

        /* renamed from: k  reason: collision with root package name */
        public final ArrayList f437k = new ArrayList();

        /* renamed from: l  reason: collision with root package name */
        public N f438l = null;

        /* renamed from: m  reason: collision with root package name */
        public final ArrayList f439m = new ArrayList();

        /* renamed from: n  reason: collision with root package name */
        public int f440n = 0;

        /* renamed from: o  reason: collision with root package name */
        public boolean f441o = false;

        /* renamed from: p  reason: collision with root package name */
        public int f442p = -1;

        /* renamed from: q  reason: collision with root package name */
        public int f443q = 0;

        /* renamed from: r  reason: collision with root package name */
        public int f444r = 0;

        public a(J j2, a aVar) {
            this.f436j = j2;
            this.h = j2.f418k;
            if (aVar != null) {
                this.f442p = aVar.f442p;
                this.f432e = aVar.f432e;
                this.f433f = aVar.f433f;
                this.f434g = aVar.f434g;
                this.h = aVar.h;
                this.f437k = aVar.f437k;
                this.f435i = aVar.f435i;
                this.f443q = aVar.f443q;
            }
        }

        public void addKeyFrame(C0046i iVar) {
            this.f437k.add(iVar);
        }

        public void addOnClick(int i2, int i3) {
            ArrayList arrayList = this.f439m;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C0000a aVar = (C0000a) it.next();
                if (aVar.f446b == i2) {
                    aVar.f447c = i3;
                    return;
                }
            }
            arrayList.add(new C0000a(this, i2, i3));
        }

        public void removeOnClick(int i2) {
            C0000a aVar;
            ArrayList arrayList = this.f439m;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    aVar = null;
                    break;
                }
                aVar = (C0000a) it.next();
                if (aVar.f446b == i2) {
                    break;
                }
            }
            if (aVar != null) {
                arrayList.remove(aVar);
            }
        }

        public void setAutoTransition(int i2) {
            this.f440n = i2;
        }

        public void setDuration(int i2) {
            this.h = Math.max(i2, 8);
        }

        public void setEnabled(boolean z2) {
            this.f441o = !z2;
        }

        public void setInterpolatorInfo(int i2, String str, int i3) {
            this.f432e = i2;
            this.f433f = str;
            this.f434g = i3;
        }

        public void setLayoutDuringTransition(int i2) {
            this.f443q = i2;
        }

        public void setOnSwipe(K k2) {
            N n2;
            if (k2 == null) {
                n2 = null;
            } else {
                n2 = new N(this.f436j.f409a, k2);
            }
            this.f438l = n2;
        }

        public void setOnTouchUp(int i2) {
            N n2 = this.f438l;
            if (n2 != null) {
                n2.setTouchUpMode(i2);
            }
        }

        public void setPathMotionArc(int i2) {
            this.f442p = i2;
        }

        public void setStagger(float f2) {
            this.f435i = f2;
        }

        public void setTransitionFlag(int i2) {
            this.f444r = i2;
        }

        public void addOnClick(Context context, XmlPullParser xmlPullParser) {
            this.f439m.add(new C0000a(context, this, xmlPullParser));
        }

        /* renamed from: C.J$a$a  reason: collision with other inner class name */
        public static class C0000a implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            public final a f445a;

            /* renamed from: b  reason: collision with root package name */
            public final int f446b;

            /* renamed from: c  reason: collision with root package name */
            public int f447c;

            public C0000a(Context context, a aVar, XmlPullParser xmlPullParser) {
                this.f446b = -1;
                this.f447c = 17;
                this.f445a = aVar;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.f742q);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i2 = 0; i2 < indexCount; i2++) {
                    int index = obtainStyledAttributes.getIndex(i2);
                    if (index == 1) {
                        this.f446b = obtainStyledAttributes.getResourceId(index, this.f446b);
                    } else if (index == 0) {
                        this.f447c = obtainStyledAttributes.getInt(index, this.f447c);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            public void addOnClickListeners(H h, int i2, a aVar) {
                boolean z2;
                boolean z3;
                boolean z4;
                boolean z5;
                int i3 = this.f446b;
                View view = h;
                if (i3 != -1) {
                    view = h.findViewById(i3);
                }
                if (view == null) {
                    Log.e("MotionScene", "OnClick could not find id " + i3);
                    return;
                }
                int i4 = aVar.f431d;
                int i5 = aVar.f430c;
                if (i4 == -1) {
                    view.setOnClickListener(this);
                    return;
                }
                int i6 = this.f447c;
                boolean z6 = false;
                if ((i6 & 1) == 0 || i2 != i4) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if ((i6 & 256) == 0 || i2 != i4) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                boolean z7 = z2 | z3;
                if ((i6 & 1) == 0 || i2 != i4) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                boolean z8 = z4 | z7;
                if ((i6 & 16) == 0 || i2 != i5) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                boolean z9 = z8 | z5;
                if ((i6 & 4096) != 0 && i2 == i5) {
                    z6 = true;
                }
                if (z9 || z6) {
                    view.setOnClickListener(this);
                }
            }

            public void onClick(View view) {
                boolean z2;
                boolean z3;
                a aVar = this.f445a;
                J j2 = aVar.f436j;
                H h = j2.f409a;
                if (h.f323B) {
                    if (aVar.f431d == -1) {
                        int currentState = h.getCurrentState();
                        if (currentState == -1) {
                            h.transitionToState(aVar.f430c);
                            return;
                        }
                        a aVar2 = new a(aVar.f436j, aVar);
                        aVar2.f431d = currentState;
                        aVar2.f430c = aVar.f430c;
                        h.setTransition(aVar2);
                        h.transitionToEnd();
                        return;
                    }
                    a aVar3 = j2.f411c;
                    int i2 = this.f447c;
                    boolean z4 = false;
                    if ((i2 & 1) == 0 && (i2 & 256) == 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if ((i2 & 16) == 0 && (i2 & 4096) == 0) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (!z2 || !z3) {
                        z4 = z2;
                    } else {
                        if (aVar3 != aVar) {
                            h.setTransition(aVar);
                        }
                        if (h.getCurrentState() != h.getEndState() && h.getProgress() <= 0.5f) {
                            z4 = z2;
                            z3 = false;
                        }
                    }
                    if (aVar != aVar3) {
                        int i3 = aVar.f430c;
                        int i4 = aVar.f431d;
                        if (i4 != -1) {
                            int i5 = h.f385x;
                            if (!(i5 == i4 || i5 == i3)) {
                                return;
                            }
                        } else if (h.f385x == i3) {
                            return;
                        }
                    }
                    if (z4 && (this.f447c & 1) != 0) {
                        h.setTransition(aVar);
                        h.transitionToEnd();
                    } else if (z3 && (this.f447c & 16) != 0) {
                        h.setTransition(aVar);
                        h.transitionToStart();
                    } else if (z4 && (this.f447c & 256) != 0) {
                        h.setTransition(aVar);
                        h.setProgress(1.0f);
                    } else if (z3 && (this.f447c & 4096) != 0) {
                        h.setTransition(aVar);
                        h.setProgress(0.0f);
                    }
                }
            }

            public void removeOnClickListeners(H h) {
                int i2 = this.f446b;
                if (i2 != -1) {
                    View findViewById = h.findViewById(i2);
                    if (findViewById == null) {
                        Log.e("MotionScene", " (*)  could not find id " + i2);
                        return;
                    }
                    findViewById.setOnClickListener((View.OnClickListener) null);
                }
            }

            public C0000a(a aVar, int i2, int i3) {
                this.f445a = aVar;
                this.f446b = i2;
                this.f447c = i3;
            }
        }

        public a(int i2, J j2, int i3, int i4) {
            this.f428a = i2;
            this.f436j = j2;
            this.f431d = i3;
            this.f430c = i4;
            this.h = j2.f418k;
            this.f443q = j2.f419l;
        }

        public a(J j2, Context context, XmlResourceParser xmlResourceParser) {
            this.h = j2.f418k;
            this.f443q = j2.f419l;
            this.f436j = j2;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), h.f748w);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                SparseArray sparseArray = j2.h;
                if (index == 2) {
                    this.f430c = obtainStyledAttributes.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f430c);
                    if ("layout".equals(resourceTypeName)) {
                        g gVar = new g();
                        gVar.load(context, this.f430c);
                        sparseArray.append(this.f430c, gVar);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.f430c = j2.k(context, this.f430c);
                    }
                } else if (index == 3) {
                    this.f431d = obtainStyledAttributes.getResourceId(index, this.f431d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.f431d);
                    if ("layout".equals(resourceTypeName2)) {
                        g gVar2 = new g();
                        gVar2.load(context, this.f431d);
                        sparseArray.append(this.f431d, gVar2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.f431d = j2.k(context, this.f431d);
                    }
                } else if (index == 6) {
                    int i3 = obtainStyledAttributes.peekValue(index).type;
                    if (i3 == 1) {
                        int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                        this.f434g = resourceId;
                        if (resourceId != -1) {
                            this.f432e = -2;
                        }
                    } else if (i3 == 3) {
                        String string = obtainStyledAttributes.getString(index);
                        this.f433f = string;
                        if (string != null) {
                            if (string.indexOf("/") > 0) {
                                this.f434g = obtainStyledAttributes.getResourceId(index, -1);
                                this.f432e = -2;
                            } else {
                                this.f432e = -1;
                            }
                        }
                    } else {
                        this.f432e = obtainStyledAttributes.getInteger(index, this.f432e);
                    }
                } else if (index == 4) {
                    int i4 = obtainStyledAttributes.getInt(index, this.h);
                    this.h = i4;
                    if (i4 < 8) {
                        this.h = 8;
                    }
                } else if (index == 8) {
                    this.f435i = obtainStyledAttributes.getFloat(index, this.f435i);
                } else if (index == 1) {
                    this.f440n = obtainStyledAttributes.getInteger(index, this.f440n);
                } else if (index == 0) {
                    this.f428a = obtainStyledAttributes.getResourceId(index, this.f428a);
                } else if (index == 9) {
                    this.f441o = obtainStyledAttributes.getBoolean(index, this.f441o);
                } else if (index == 7) {
                    this.f442p = obtainStyledAttributes.getInteger(index, -1);
                } else if (index == 5) {
                    this.f443q = obtainStyledAttributes.getInteger(index, 0);
                } else if (index == 10) {
                    this.f444r = obtainStyledAttributes.getInteger(index, 0);
                }
            }
            if (this.f431d == -1) {
                this.f429b = true;
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public J(android.content.Context r11, C.H r12, int r13) {
        /*
            r10 = this;
            r10.<init>()
            r0 = 0
            r10.f410b = r0
            r10.f411c = r0
            r1 = 0
            r10.f412d = r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r10.f413e = r2
            r10.f414f = r0
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r10.f415g = r3
            android.util.SparseArray r3 = new android.util.SparseArray
            r3.<init>()
            r10.h = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r10.f416i = r3
            android.util.SparseIntArray r3 = new android.util.SparseIntArray
            r3.<init>()
            r10.f417j = r3
            r3 = 400(0x190, float:5.6E-43)
            r10.f418k = r3
            r10.f419l = r1
            r10.f421n = r1
            r10.f422o = r1
            r10.f409a = r12
            C.T r3 = new C.T
            r3.<init>(r12)
            r10.f425r = r3
            java.lang.String r12 = "Error parsing resource: "
            java.lang.String r3 = "MotionScene"
            android.content.res.Resources r4 = r11.getResources()
            android.content.res.XmlResourceParser r4 = r4.getXml(r13)
            int r5 = r4.getEventType()     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
        L_0x0053:
            r6 = 1
            if (r5 == r6) goto L_0x01a4
            r7 = 2
            if (r5 == r7) goto L_0x005b
            goto L_0x017f
        L_0x005b:
            java.lang.String r5 = r4.getName()     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            int r8 = r5.hashCode()     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r9 = -1
            switch(r8) {
                case -1349929691: goto L_0x00c9;
                case -1239391468: goto L_0x00be;
                case -687739768: goto L_0x00b4;
                case 61998586: goto L_0x00a9;
                case 269306229: goto L_0x00a0;
                case 312750793: goto L_0x0096;
                case 327855227: goto L_0x008c;
                case 793277014: goto L_0x0084;
                case 1382829617: goto L_0x007a;
                case 1942574248: goto L_0x0069;
                default: goto L_0x0067;
            }     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
        L_0x0067:
            goto L_0x00d3
        L_0x0069:
            java.lang.String r6 = "include"
            boolean r5 = r5.equals(r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 == 0) goto L_0x00d3
            r6 = 6
            goto L_0x00d4
        L_0x0074:
            r11 = move-exception
            goto L_0x0185
        L_0x0077:
            r11 = move-exception
            goto L_0x0195
        L_0x007a:
            java.lang.String r6 = "StateSet"
            boolean r5 = r5.equals(r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 == 0) goto L_0x00d3
            r6 = 4
            goto L_0x00d4
        L_0x0084:
            boolean r5 = r5.equals(r3)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 == 0) goto L_0x00d3
            r6 = 0
            goto L_0x00d4
        L_0x008c:
            java.lang.String r6 = "OnSwipe"
            boolean r5 = r5.equals(r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 == 0) goto L_0x00d3
            r6 = 2
            goto L_0x00d4
        L_0x0096:
            java.lang.String r6 = "OnClick"
            boolean r5 = r5.equals(r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 == 0) goto L_0x00d3
            r6 = 3
            goto L_0x00d4
        L_0x00a0:
            java.lang.String r7 = "Transition"
            boolean r5 = r5.equals(r7)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 == 0) goto L_0x00d3
            goto L_0x00d4
        L_0x00a9:
            java.lang.String r6 = "ViewTransition"
            boolean r5 = r5.equals(r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 == 0) goto L_0x00d3
            r6 = 9
            goto L_0x00d4
        L_0x00b4:
            java.lang.String r6 = "Include"
            boolean r5 = r5.equals(r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 == 0) goto L_0x00d3
            r6 = 7
            goto L_0x00d4
        L_0x00be:
            java.lang.String r6 = "KeyFrameSet"
            boolean r5 = r5.equals(r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 == 0) goto L_0x00d3
            r6 = 8
            goto L_0x00d4
        L_0x00c9:
            java.lang.String r6 = "ConstraintSet"
            boolean r5 = r5.equals(r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 == 0) goto L_0x00d3
            r6 = 5
            goto L_0x00d4
        L_0x00d3:
            r6 = -1
        L_0x00d4:
            C.H r5 = r10.f409a
            switch(r6) {
                case 0: goto L_0x017c;
                case 1: goto L_0x014d;
                case 2: goto L_0x0114;
                case 3: goto L_0x0108;
                case 4: goto L_0x00ff;
                case 5: goto L_0x00fa;
                case 6: goto L_0x00f5;
                case 7: goto L_0x00f5;
                case 8: goto L_0x00e7;
                case 9: goto L_0x00db;
                default: goto L_0x00d9;
            }
        L_0x00d9:
            goto L_0x017f
        L_0x00db:
            C.Q r5 = new C.Q     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r5.<init>(r11, r4)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            C.T r6 = r10.f425r     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r6.add(r5)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            goto L_0x017f
        L_0x00e7:
            C.i r5 = new C.i     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r5.<init>(r11, r4)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r0 == 0) goto L_0x017f
            java.util.ArrayList r6 = r0.f437k     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r6.add(r5)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            goto L_0x017f
        L_0x00f5:
            r10.l(r11, r4)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            goto L_0x017f
        L_0x00fa:
            r10.j(r11, r4)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            goto L_0x017f
        L_0x00ff:
            D.m r5 = new D.m     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r5.<init>(r11, r4)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r10.f410b = r5     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            goto L_0x017f
        L_0x0108:
            if (r0 == 0) goto L_0x017f
            boolean r5 = r5.isInEditMode()     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 != 0) goto L_0x017f
            r0.addOnClick((android.content.Context) r11, (org.xmlpull.v1.XmlPullParser) r4)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            goto L_0x017f
        L_0x0114:
            if (r0 != 0) goto L_0x0143
            android.content.res.Resources r6 = r11.getResources()     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            java.lang.String r6 = r6.getResourceEntryName(r13)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            int r7 = r4.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r8.<init>()     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            java.lang.String r9 = " OnSwipe ("
            r8.append(r9)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r8.append(r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            java.lang.String r6 = ".xml:"
            r8.append(r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r8.append(r7)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            java.lang.String r6 = ")"
            r8.append(r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            java.lang.String r6 = r8.toString()     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            android.util.Log.v(r3, r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
        L_0x0143:
            if (r0 == 0) goto L_0x017f
            C.N r6 = new C.N     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r6.<init>(r11, r5, r4)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r0.f438l = r6     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            goto L_0x017f
        L_0x014d:
            C.J$a r0 = new C.J$a     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r0.<init>(r10, r11, r4)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r2.add(r0)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            C.J$a r5 = r10.f411c     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 != 0) goto L_0x0168
            boolean r5 = r0.f429b     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 != 0) goto L_0x0168
            r10.f411c = r0     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            C.N r5 = r0.f438l     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 == 0) goto L_0x0168
            boolean r6 = r10.f424q     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r5.setRTL(r6)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
        L_0x0168:
            boolean r5 = r0.f429b     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 == 0) goto L_0x017f
            int r5 = r0.f430c     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            if (r5 != r9) goto L_0x0173
            r10.f414f = r0     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            goto L_0x0178
        L_0x0173:
            java.util.ArrayList r5 = r10.f415g     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            r5.add(r0)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
        L_0x0178:
            r2.remove(r0)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            goto L_0x017f
        L_0x017c:
            r10.m(r11, r4)     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
        L_0x017f:
            int r5 = r4.next()     // Catch:{ XmlPullParserException -> 0x0077, IOException -> 0x0074 }
            goto L_0x0053
        L_0x0185:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r12)
            r0.append(r13)
            java.lang.String r12 = r0.toString()
            android.util.Log.e(r3, r12, r11)
            goto L_0x01a4
        L_0x0195:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r12)
            r0.append(r13)
            java.lang.String r12 = r0.toString()
            android.util.Log.e(r3, r12, r11)
        L_0x01a4:
            android.util.SparseArray r11 = r10.h
            androidx.constraintlayout.widget.g r12 = new androidx.constraintlayout.widget.g
            r12.<init>()
            r13 = 2131231028(0x7f080134, float:1.8078125E38)
            r11.put(r13, r12)
            java.util.HashMap r11 = r10.f416i
            java.lang.Integer r12 = java.lang.Integer.valueOf(r13)
            java.lang.String r13 = "motion_base"
            r11.put(r13, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.J.<init>(android.content.Context, C.H, int):void");
    }
}
