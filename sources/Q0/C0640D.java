package q0;

import I.c;
import J.b;
import S.C0144l0;
import S.C0167x0;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.fragment.app.u0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.StringTokenizer;
import s.C0699b;
import s.C0701d;
import s.C0702e;
import s.C0709l;

/* renamed from: q0.D  reason: case insensitive filesystem */
public abstract class C0640D implements Cloneable {

    /* renamed from: A  reason: collision with root package name */
    public static final int[] f6551A = {2, 1, 3, 4};

    /* renamed from: B  reason: collision with root package name */
    public static final C0674z f6552B = new C0670v();

    /* renamed from: C  reason: collision with root package name */
    public static final ThreadLocal f6553C = new ThreadLocal();

    /* renamed from: z  reason: collision with root package name */
    public static final Animator[] f6554z = new Animator[0];

    /* renamed from: a  reason: collision with root package name */
    public final String f6555a = getClass().getName();

    /* renamed from: b  reason: collision with root package name */
    public long f6556b = -1;

    /* renamed from: c  reason: collision with root package name */
    public long f6557c = -1;

    /* renamed from: d  reason: collision with root package name */
    public TimeInterpolator f6558d = null;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f6559e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f6560f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public u0 f6561g = new u0(1);
    public u0 h = new u0(1);

    /* renamed from: i  reason: collision with root package name */
    public O f6562i = null;

    /* renamed from: j  reason: collision with root package name */
    public int[] f6563j = f6551A;

    /* renamed from: k  reason: collision with root package name */
    public ArrayList f6564k;

    /* renamed from: l  reason: collision with root package name */
    public ArrayList f6565l;

    /* renamed from: m  reason: collision with root package name */
    public C0642F[] f6566m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f6567n = false;

    /* renamed from: o  reason: collision with root package name */
    public final ArrayList f6568o = new ArrayList();

    /* renamed from: p  reason: collision with root package name */
    public Animator[] f6569p = f6554z;

    /* renamed from: q  reason: collision with root package name */
    public int f6570q = 0;

    /* renamed from: r  reason: collision with root package name */
    public boolean f6571r = false;

    /* renamed from: s  reason: collision with root package name */
    public boolean f6572s = false;

    /* renamed from: t  reason: collision with root package name */
    public C0640D f6573t = null;

    /* renamed from: u  reason: collision with root package name */
    public ArrayList f6574u = null;

    /* renamed from: v  reason: collision with root package name */
    public ArrayList f6575v = new ArrayList();

    /* renamed from: w  reason: collision with root package name */
    public C0648L f6576w;

    /* renamed from: x  reason: collision with root package name */
    public a f6577x;

    /* renamed from: y  reason: collision with root package name */
    public C0670v f6578y = f6552B;

    /* renamed from: q0.D$a */
    public static abstract class a {
    }

    public C0640D() {
    }

    public static void c(u0 u0Var, View view, S s2) {
        ((C0699b) u0Var.f3341a).put(view, s2);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = (SparseArray) u0Var.f3342b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, (Object) null);
            } else {
                sparseArray.put(id, view);
            }
        }
        Method method = C0167x0.f1675a;
        String k2 = C0144l0.k(view);
        if (k2 != null) {
            C0699b bVar = (C0699b) u0Var.f3344d;
            if (bVar.containsKey(k2)) {
                bVar.put(k2, (Object) null);
            } else {
                bVar.put(k2, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                C0702e eVar = (C0702e) u0Var.f3343c;
                if (eVar.f6834a) {
                    eVar.b();
                }
                if (C0701d.b(eVar.f6835b, eVar.f6837d, itemIdAtPosition) >= 0) {
                    View view2 = (View) eVar.c(itemIdAtPosition, (Long) null);
                    if (view2 != null) {
                        view2.setHasTransientState(false);
                        eVar.put(itemIdAtPosition, (Object) null);
                        return;
                    }
                    return;
                }
                view.setHasTransientState(true);
                eVar.put(itemIdAtPosition, view);
            }
        }
    }

    public static C0699b p() {
        ThreadLocal threadLocal = f6553C;
        C0699b bVar = (C0699b) threadLocal.get();
        if (bVar != null) {
            return bVar;
        }
        C0699b bVar2 = new C0699b();
        threadLocal.set(bVar2);
        return bVar2;
    }

    public void A(long j2) {
        this.f6556b = j2;
    }

    public final void B() {
        if (this.f6570q == 0) {
            u(this, C0643G.f6579a);
            this.f6572s = false;
        }
        this.f6570q++;
    }

    public String C(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f6557c != -1) {
            sb.append("dur(");
            sb.append(this.f6557c);
            sb.append(") ");
        }
        if (this.f6556b != -1) {
            sb.append("dly(");
            sb.append(this.f6556b);
            sb.append(") ");
        }
        if (this.f6558d != null) {
            sb.append("interp(");
            sb.append(this.f6558d);
            sb.append(") ");
        }
        ArrayList arrayList = this.f6559e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6560f;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i2));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i3));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(C0642F f2) {
        if (this.f6574u == null) {
            this.f6574u = new ArrayList();
        }
        this.f6574u.add(f2);
    }

    public void b(View view) {
        this.f6560f.add(view);
    }

    public abstract void captureEndValues(S s2);

    public abstract void captureStartValues(S s2);

    public void d() {
        ArrayList arrayList = this.f6568o;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6569p);
        this.f6569p = f6554z;
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            animator.cancel();
        }
        this.f6569p = animatorArr;
        u(this, C0643G.f6581c);
    }

    public final void e(View view, boolean z2) {
        if (view != null) {
            view.getId();
            if (view.getParent() instanceof ViewGroup) {
                S s2 = new S(view);
                if (z2) {
                    captureStartValues(s2);
                } else {
                    captureEndValues(s2);
                }
                s2.f6603c.add(this);
                f(s2);
                if (z2) {
                    c(this.f6561g, view, s2);
                } else {
                    c(this.h, view, s2);
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    e(viewGroup.getChildAt(i2), z2);
                }
            }
        }
    }

    public void f(S s2) {
        String[] a3;
        if (this.f6576w != null) {
            HashMap hashMap = s2.f6601a;
            if (!hashMap.isEmpty() && (a3 = this.f6576w.a()) != null) {
                for (String containsKey : a3) {
                    if (!hashMap.containsKey(containsKey)) {
                        this.f6576w.captureValues(s2);
                        return;
                    }
                }
            }
        }
    }

    public final void g(ViewGroup viewGroup, boolean z2) {
        h(z2);
        ArrayList arrayList = this.f6559e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6560f;
        if (size > 0 || arrayList2.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                View findViewById = viewGroup.findViewById(((Integer) arrayList.get(i2)).intValue());
                if (findViewById != null) {
                    S s2 = new S(findViewById);
                    if (z2) {
                        captureStartValues(s2);
                    } else {
                        captureEndValues(s2);
                    }
                    s2.f6603c.add(this);
                    f(s2);
                    if (z2) {
                        c(this.f6561g, findViewById, s2);
                    } else {
                        c(this.h, findViewById, s2);
                    }
                }
            }
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                View view = (View) arrayList2.get(i3);
                S s3 = new S(view);
                if (z2) {
                    captureStartValues(s3);
                } else {
                    captureEndValues(s3);
                }
                s3.f6603c.add(this);
                f(s3);
                if (z2) {
                    c(this.f6561g, view, s3);
                } else {
                    c(this.h, view, s3);
                }
            }
            return;
        }
        e(viewGroup, z2);
    }

    public final void h(boolean z2) {
        if (z2) {
            ((C0699b) this.f6561g.f3341a).clear();
            ((SparseArray) this.f6561g.f3342b).clear();
            ((C0702e) this.f6561g.f3343c).clear();
            return;
        }
        ((C0699b) this.h.f3341a).clear();
        ((SparseArray) this.h.f3342b).clear();
        ((C0702e) this.h.f3343c).clear();
    }

    /* renamed from: i */
    public C0640D clone() {
        try {
            C0640D d3 = (C0640D) super.clone();
            d3.f6575v = new ArrayList();
            d3.f6561g = new u0(1);
            d3.h = new u0(1);
            d3.f6564k = null;
            d3.f6565l = null;
            d3.f6573t = this;
            d3.f6574u = null;
            return d3;
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public Animator j(ViewGroup viewGroup, S s2, S s3) {
        return null;
    }

    /* JADX WARNING: type inference failed for: r3v12, types: [q0.C, java.lang.Object] */
    public void k(ViewGroup viewGroup, u0 u0Var, u0 u0Var2, ArrayList arrayList, ArrayList arrayList2) {
        int i2;
        int i3;
        View view;
        S s2;
        Animator animator;
        S s3;
        C0699b p2 = p();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        o().getClass();
        long j2 = Long.MAX_VALUE;
        int i4 = 0;
        while (i4 < size) {
            S s4 = (S) arrayList.get(i4);
            S s5 = (S) arrayList2.get(i4);
            if (s4 != null && !s4.f6603c.contains(this)) {
                s4 = null;
            }
            if (s5 != null && !s5.f6603c.contains(this)) {
                s5 = null;
            }
            if (!(s4 == null && s5 == null) && (s4 == null || s5 == null || s(s4, s5))) {
                ViewGroup viewGroup2 = viewGroup;
                Animator j3 = j(viewGroup2, s4, s5);
                if (j3 != null) {
                    String str = this.f6555a;
                    if (s5 != null) {
                        String[] q2 = q();
                        view = s5.f6602b;
                        if (q2 != null && q2.length > 0) {
                            s3 = new S(view);
                            i3 = size;
                            i2 = i4;
                            S s6 = (S) ((C0699b) u0Var2.f3341a).getOrDefault(view, (Object) null);
                            if (s6 != null) {
                                int i5 = 0;
                                while (i5 < q2.length) {
                                    HashMap hashMap = s3.f6601a;
                                    int i6 = i5;
                                    String str2 = q2[i6];
                                    hashMap.put(str2, s6.f6601a.get(str2));
                                    i5 = i6 + 1;
                                    ArrayList arrayList3 = arrayList;
                                }
                            }
                            int i7 = p2.f6861c;
                            int i8 = 0;
                            while (true) {
                                if (i8 >= i7) {
                                    animator = j3;
                                    break;
                                }
                                C0639C c3 = (C0639C) p2.getOrDefault((Animator) p2.g(i8), (Object) null);
                                if (c3.f6547c != null && c3.f6545a == view && c3.f6546b.equals(str) && c3.f6547c.equals(s3)) {
                                    animator = null;
                                    break;
                                }
                                i8++;
                            }
                        } else {
                            i3 = size;
                            i2 = i4;
                            animator = j3;
                            s3 = null;
                        }
                        j3 = animator;
                        s2 = s3;
                    } else {
                        i3 = size;
                        i2 = i4;
                        view = s4.f6602b;
                        s2 = null;
                    }
                    if (j3 != null) {
                        C0648L l2 = this.f6576w;
                        if (l2 != null) {
                            long b3 = l2.b();
                            sparseIntArray.put(this.f6575v.size(), (int) b3);
                            j2 = Math.min(b3, j2);
                        }
                        WindowId windowId = viewGroup2.getWindowId();
                        ? obj = new Object();
                        obj.f6545a = view;
                        obj.f6546b = str;
                        obj.f6547c = s2;
                        obj.f6548d = windowId;
                        obj.f6549e = this;
                        obj.f6550f = j3;
                        p2.put(j3, obj);
                        this.f6575v.add(j3);
                    }
                    i4 = i2 + 1;
                    size = i3;
                }
            } else {
                ViewGroup viewGroup3 = viewGroup;
            }
            i3 = size;
            i2 = i4;
            i4 = i2 + 1;
            size = i3;
        }
        if (sparseIntArray.size() != 0) {
            for (int i9 = 0; i9 < sparseIntArray.size(); i9++) {
                C0639C c4 = (C0639C) p2.getOrDefault((Animator) this.f6575v.get(sparseIntArray.keyAt(i9)), (Object) null);
                long startDelay = c4.f6550f.getStartDelay();
                c4.f6550f.setStartDelay(startDelay + (((long) sparseIntArray.valueAt(i9)) - j2));
            }
        }
    }

    public final void l() {
        int i2 = this.f6570q - 1;
        this.f6570q = i2;
        if (i2 == 0) {
            u(this, C0643G.f6580b);
            for (int i3 = 0; i3 < ((C0702e) this.f6561g.f3343c).e(); i3++) {
                View view = (View) ((C0702e) this.f6561g.f3343c).f(i3);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i4 = 0; i4 < ((C0702e) this.h.f3343c).e(); i4++) {
                View view2 = (View) ((C0702e) this.h.f3343c).f(i4);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f6572s = true;
        }
    }

    public void m(ViewGroup viewGroup) {
        C0699b p2 = p();
        int i2 = p2.f6861c;
        if (viewGroup != null && i2 != 0) {
            WindowId windowId = viewGroup.getWindowId();
            C0699b bVar = new C0699b((C0709l) p2);
            p2.clear();
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                C0639C c3 = (C0639C) bVar.j(i3);
                if (c3.f6545a != null && windowId.equals(c3.f6548d)) {
                    ((Animator) bVar.g(i3)).end();
                }
            }
        }
    }

    public final S n(View view, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        O o2 = this.f6562i;
        if (o2 != null) {
            return o2.n(view, z2);
        }
        if (z2) {
            arrayList = this.f6564k;
        } else {
            arrayList = this.f6565l;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            }
            S s2 = (S) arrayList.get(i2);
            if (s2 == null) {
                return null;
            }
            if (s2.f6602b == view) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return null;
        }
        if (z2) {
            arrayList2 = this.f6565l;
        } else {
            arrayList2 = this.f6564k;
        }
        return (S) arrayList2.get(i2);
    }

    public final C0640D o() {
        O o2 = this.f6562i;
        if (o2 != null) {
            return o2.o();
        }
        return this;
    }

    public void pause(View view) {
        if (!this.f6572s) {
            ArrayList arrayList = this.f6568o;
            int size = arrayList.size();
            Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6569p);
            this.f6569p = f6554z;
            for (int i2 = size - 1; i2 >= 0; i2--) {
                Animator animator = animatorArr[i2];
                animatorArr[i2] = null;
                animator.pause();
            }
            this.f6569p = animatorArr;
            u(this, C0643G.f6582d);
            this.f6571r = true;
        }
    }

    public String[] q() {
        return null;
    }

    public final S r(View view, boolean z2) {
        u0 u0Var;
        O o2 = this.f6562i;
        if (o2 != null) {
            return o2.r(view, z2);
        }
        if (z2) {
            u0Var = this.f6561g;
        } else {
            u0Var = this.h;
        }
        return (S) ((C0699b) u0Var.f3341a).getOrDefault(view, (Object) null);
    }

    public void resume(View view) {
        if (this.f6571r) {
            if (!this.f6572s) {
                ArrayList arrayList = this.f6568o;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.f6569p);
                this.f6569p = f6554z;
                for (int i2 = size - 1; i2 >= 0; i2--) {
                    Animator animator = animatorArr[i2];
                    animatorArr[i2] = null;
                    animator.resume();
                }
                this.f6569p = animatorArr;
                u(this, C0643G.f6583e);
            }
            this.f6571r = false;
        }
    }

    public boolean s(S s2, S s3) {
        boolean z2;
        boolean z3;
        if (!(s2 == null || s3 == null)) {
            String[] q2 = q();
            HashMap hashMap = s2.f6601a;
            HashMap hashMap2 = s3.f6601a;
            if (q2 != null) {
                int length = q2.length;
                int i2 = 0;
                while (i2 < length) {
                    String str = q2[i2];
                    Object obj = hashMap.get(str);
                    Object obj2 = hashMap2.get(str);
                    if (obj == null && obj2 == null) {
                        z3 = false;
                    } else if (obj == null || obj2 == null) {
                        z3 = true;
                    } else {
                        z3 = !obj.equals(obj2);
                    }
                    if (!z3) {
                        i2++;
                    }
                }
            } else {
                for (String str2 : hashMap.keySet()) {
                    Object obj3 = hashMap.get(str2);
                    Object obj4 = hashMap2.get(str2);
                    if (obj3 == null && obj4 == null) {
                        z2 = false;
                        continue;
                    } else if (obj3 == null || obj4 == null) {
                        z2 = true;
                        continue;
                    } else {
                        z2 = !obj3.equals(obj4);
                        continue;
                    }
                    if (z2) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public void setEpicenterCallback(a aVar) {
        this.f6577x = aVar;
    }

    public void setMatchOrder(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            this.f6563j = f6551A;
            return;
        }
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            if (i3 < 1 || i3 > 4) {
                throw new IllegalArgumentException("matches contains invalid value");
            }
            int i4 = 0;
            while (i4 < i2) {
                if (iArr[i4] != i3) {
                    i4++;
                } else {
                    throw new IllegalArgumentException("matches contains a duplicate value");
                }
            }
        }
        this.f6563j = (int[]) iArr.clone();
    }

    public void setPathMotion(C0670v vVar) {
        if (vVar == null) {
            this.f6578y = f6552B;
        } else {
            this.f6578y = vVar;
        }
    }

    public void setPropagation(C0648L l2) {
        this.f6576w = l2;
    }

    public final boolean t(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f6559e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f6560f;
        if ((size != 0 || arrayList2.size() != 0) && !arrayList.contains(Integer.valueOf(id)) && !arrayList2.contains(view)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        return C("");
    }

    public final void u(C0640D d3, C0643G g2) {
        C0640D d4 = this.f6573t;
        if (d4 != null) {
            d4.u(d3, g2);
        }
        ArrayList arrayList = this.f6574u;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.f6574u.size();
            C0642F[] fArr = this.f6566m;
            if (fArr == null) {
                fArr = new C0642F[size];
            }
            this.f6566m = null;
            C0642F[] fArr2 = (C0642F[]) this.f6574u.toArray(fArr);
            for (int i2 = 0; i2 < size; i2++) {
                g2.notifyListener(fArr2[i2], d3, false);
                fArr2[i2] = null;
            }
            this.f6566m = fArr2;
        }
    }

    public C0640D v(C0642F f2) {
        C0640D d3;
        ArrayList arrayList = this.f6574u;
        if (arrayList != null) {
            if (!arrayList.remove(f2) && (d3 = this.f6573t) != null) {
                d3.v(f2);
            }
            if (this.f6574u.size() == 0) {
                this.f6574u = null;
            }
        }
        return this;
    }

    public void w(View view) {
        this.f6560f.remove(view);
    }

    public void x() {
        B();
        C0699b p2 = p();
        Iterator it = this.f6575v.iterator();
        while (it.hasNext()) {
            Animator animator = (Animator) it.next();
            if (p2.containsKey(animator)) {
                B();
                if (animator != null) {
                    animator.addListener(new C0637A(this, p2));
                    long j2 = this.f6557c;
                    if (j2 >= 0) {
                        animator.setDuration(j2);
                    }
                    long j3 = this.f6556b;
                    if (j3 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j3);
                    }
                    TimeInterpolator timeInterpolator = this.f6558d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new C0638B(this));
                    animator.start();
                }
            }
        }
        this.f6575v.clear();
        l();
    }

    public void y(long j2) {
        this.f6557c = j2;
    }

    public void z(TimeInterpolator timeInterpolator) {
        this.f6558d = timeInterpolator;
    }

    public C0640D(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0673y.f6684a);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        int i2 = -1;
        long b3 = (long) b.b(obtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (b3 >= 0) {
            y(b3);
        }
        long j2 = (long) (xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startDelay") != null ? obtainStyledAttributes.getInt(2, -1) : i2);
        if (j2 > 0) {
            A(j2);
        }
        int resourceId = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "interpolator") != null ? obtainStyledAttributes.getResourceId(0, 0) : 0;
        if (resourceId > 0) {
            z(AnimationUtils.loadInterpolator(context, resourceId));
        }
        String c3 = b.c(obtainStyledAttributes, xmlResourceParser, "matchOrder", 3);
        if (c3 != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(c3, ",");
            int[] iArr = new int[stringTokenizer.countTokens()];
            int i3 = 0;
            while (stringTokenizer.hasMoreTokens()) {
                String trim = stringTokenizer.nextToken().trim();
                if ("id".equalsIgnoreCase(trim)) {
                    iArr[i3] = 3;
                } else if ("instance".equalsIgnoreCase(trim)) {
                    iArr[i3] = 1;
                } else if ("name".equalsIgnoreCase(trim)) {
                    iArr[i3] = 2;
                } else if ("itemId".equalsIgnoreCase(trim)) {
                    iArr[i3] = 4;
                } else if (trim.isEmpty()) {
                    int[] iArr2 = new int[(iArr.length - 1)];
                    System.arraycopy(iArr, 0, iArr2, 0, i3);
                    i3--;
                    iArr = iArr2;
                } else {
                    throw new InflateException(c.l("Unknown match type in matchOrder: '", trim, "'"));
                }
                i3++;
            }
            setMatchOrder(iArr);
        }
        obtainStyledAttributes.recycle();
    }
}
