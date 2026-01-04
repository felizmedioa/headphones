package androidx.fragment.app;

import B0.s;
import H.H;
import H.J;
import I.c;
import I.j;
import I.k;
import S.A;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.I;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0306v;
import androidx.lifecycle.C0308x;
import androidx.lifecycle.b0;
import c.C0356h;
import com.syrstore.buds3prosamsung.R;
import g0.C0455d;
import g0.C0456e;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class FragmentManager implements q0 {

    /* renamed from: R  reason: collision with root package name */
    public static boolean f3141R = false;

    /* renamed from: A  reason: collision with root package name */
    public final X f3142A = new X(this);

    /* renamed from: B  reason: collision with root package name */
    public final s f3143B = new s(8);

    /* renamed from: C  reason: collision with root package name */
    public C0356h f3144C;

    /* renamed from: D  reason: collision with root package name */
    public C0356h f3145D;

    /* renamed from: E  reason: collision with root package name */
    public C0356h f3146E;

    /* renamed from: F  reason: collision with root package name */
    public ArrayDeque f3147F = new ArrayDeque();

    /* renamed from: G  reason: collision with root package name */
    public boolean f3148G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f3149H;

    /* renamed from: I  reason: collision with root package name */
    public boolean f3150I;

    /* renamed from: J  reason: collision with root package name */
    public boolean f3151J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f3152K;

    /* renamed from: L  reason: collision with root package name */
    public ArrayList f3153L;

    /* renamed from: M  reason: collision with root package name */
    public ArrayList f3154M;
    public ArrayList N;

    /* renamed from: O  reason: collision with root package name */
    public n0 f3155O;

    /* renamed from: P  reason: collision with root package name */
    public C0455d f3156P;

    /* renamed from: Q  reason: collision with root package name */
    public final Y f3157Q = new Y(this);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3158a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public boolean f3159b;

    /* renamed from: c  reason: collision with root package name */
    public final u0 f3160c = new u0(0);

    /* renamed from: d  reason: collision with root package name */
    public ArrayList f3161d;

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f3162e;

    /* renamed from: f  reason: collision with root package name */
    public final P f3163f = new P(this);

    /* renamed from: g  reason: collision with root package name */
    public OnBackPressedDispatcher f3164g;
    public final V h = new V(this);

    /* renamed from: i  reason: collision with root package name */
    public final AtomicInteger f3165i = new AtomicInteger();

    /* renamed from: j  reason: collision with root package name */
    public final Map f3166j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k  reason: collision with root package name */
    public final Map f3167k = Collections.synchronizedMap(new HashMap());

    /* renamed from: l  reason: collision with root package name */
    public final Map f3168l = Collections.synchronizedMap(new HashMap());

    /* renamed from: m  reason: collision with root package name */
    public ArrayList f3169m;

    /* renamed from: n  reason: collision with root package name */
    public final S f3170n = new S(this);

    /* renamed from: o  reason: collision with root package name */
    public final CopyOnWriteArrayList f3171o = new CopyOnWriteArrayList();

    /* renamed from: p  reason: collision with root package name */
    public final T f3172p = new T(this, 0);

    /* renamed from: q  reason: collision with root package name */
    public final T f3173q = new T(this, 1);

    /* renamed from: r  reason: collision with root package name */
    public final T f3174r = new T(this, 2);

    /* renamed from: s  reason: collision with root package name */
    public final T f3175s = new T(this, 3);

    /* renamed from: t  reason: collision with root package name */
    public final W f3176t = new W(this);

    /* renamed from: u  reason: collision with root package name */
    public int f3177u = -1;

    /* renamed from: v  reason: collision with root package name */
    public I.a f3178v;

    /* renamed from: w  reason: collision with root package name */
    public K f3179w;

    /* renamed from: x  reason: collision with root package name */
    public D f3180x;

    /* renamed from: y  reason: collision with root package name */
    public D f3181y;

    /* renamed from: z  reason: collision with root package name */
    public M f3182z = null;

    public static abstract class a {
        @Deprecated
        public void onFragmentActivityCreated(FragmentManager fragmentManager, D d3, Bundle bundle) {
        }

        public void onFragmentAttached(FragmentManager fragmentManager, D d3, Context context) {
        }

        public void onFragmentCreated(FragmentManager fragmentManager, D d3, Bundle bundle) {
        }

        public void onFragmentDestroyed(FragmentManager fragmentManager, D d3) {
        }

        public void onFragmentDetached(FragmentManager fragmentManager, D d3) {
        }

        public void onFragmentPaused(FragmentManager fragmentManager, D d3) {
        }

        public void onFragmentPreAttached(FragmentManager fragmentManager, D d3, Context context) {
        }

        public void onFragmentPreCreated(FragmentManager fragmentManager, D d3, Bundle bundle) {
        }

        public void onFragmentResumed(FragmentManager fragmentManager, D d3) {
        }

        public void onFragmentSaveInstanceState(FragmentManager fragmentManager, D d3, Bundle bundle) {
        }

        public void onFragmentStarted(FragmentManager fragmentManager, D d3) {
        }

        public void onFragmentStopped(FragmentManager fragmentManager, D d3) {
        }

        public void onFragmentViewCreated(FragmentManager fragmentManager, D d3, View view, Bundle bundle) {
        }

        public void onFragmentViewDestroyed(FragmentManager fragmentManager, D d3) {
        }
    }

    public static boolean F(int i2) {
        if (f3141R || Log.isLoggable("FragmentManager", i2)) {
            return true;
        }
        return false;
    }

    public static boolean G(D d3) {
        if (d3.f3078E && d3.f3079F) {
            return true;
        }
        Iterator it = d3.f3118v.f3160c.e().iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            D d4 = (D) it.next();
            if (d4 != null) {
                z2 = G(d4);
                continue;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public static boolean I(D d3) {
        if (d3 == null) {
            return true;
        }
        FragmentManager fragmentManager = d3.f3116t;
        if (!d3.equals(fragmentManager.f3181y) || !I(fragmentManager.f3180x)) {
            return false;
        }
        return true;
    }

    public static void a0(D d3) {
        if (F(2)) {
            Log.v("FragmentManager", "show: " + d3);
        }
        if (d3.f3074A) {
            d3.f3074A = false;
            d3.N = !d3.N;
        }
    }

    @Deprecated
    public static void enableDebugLogging(boolean z2) {
        f3141R = z2;
    }

    public final D A(int i2) {
        u0 u0Var = this.f3160c;
        ArrayList arrayList = (ArrayList) u0Var.f3341a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            D d3 = (D) arrayList.get(size);
            if (d3 != null && d3.f3120x == i2) {
                return d3;
            }
        }
        for (t0 t0Var : ((HashMap) u0Var.f3342b).values()) {
            if (t0Var != null) {
                D d4 = t0Var.f3337c;
                if (d4.f3120x == i2) {
                    return d4;
                }
            }
        }
        return null;
    }

    public final ViewGroup B(D d3) {
        ViewGroup viewGroup = d3.f3081H;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (d3.f3121y <= 0 || !this.f3179w.b()) {
            return null;
        }
        View a3 = this.f3179w.a(d3.f3121y);
        if (a3 instanceof ViewGroup) {
            return (ViewGroup) a3;
        }
        return null;
    }

    public final M C() {
        M m2 = this.f3182z;
        if (m2 != null) {
            return m2;
        }
        D d3 = this.f3180x;
        if (d3 != null) {
            return d3.f3116t.C();
        }
        return this.f3142A;
    }

    public final s D() {
        D d3 = this.f3180x;
        if (d3 != null) {
            return d3.f3116t.D();
        }
        return this.f3143B;
    }

    public final void E(D d3) {
        if (F(2)) {
            Log.v("FragmentManager", "hide: " + d3);
        }
        if (!d3.f3074A) {
            d3.f3074A = true;
            d3.N = true ^ d3.N;
            Z(d3);
        }
    }

    public final boolean H() {
        D d3 = this.f3180x;
        if (d3 == null) {
            return true;
        }
        if (!d3.j() || !this.f3180x.g().H()) {
            return false;
        }
        return true;
    }

    public final boolean J() {
        if (this.f3149H || this.f3150I) {
            return true;
        }
        return false;
    }

    public final void K(int i2, boolean z2) {
        HashMap hashMap;
        I.a aVar;
        if (this.f3178v == null && i2 != -1) {
            throw new IllegalStateException("No activity");
        } else if (z2 || i2 != this.f3177u) {
            this.f3177u = i2;
            u0 u0Var = this.f3160c;
            Iterator it = ((ArrayList) u0Var.f3341a).iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                hashMap = (HashMap) u0Var.f3342b;
                if (!hasNext) {
                    break;
                }
                t0 t0Var = (t0) hashMap.get(((D) it.next()).f3103f);
                if (t0Var != null) {
                    t0Var.k();
                }
            }
            for (t0 t0Var2 : hashMap.values()) {
                if (t0Var2 != null) {
                    t0Var2.k();
                    D d3 = t0Var2.f3337c;
                    if (d3.f3109m && !d3.l()) {
                        if (d3.f3110n && !((HashMap) u0Var.f3343c).containsKey(d3.f3103f)) {
                            t0Var2.p();
                        }
                        u0Var.h(t0Var2);
                    }
                }
            }
            Iterator it2 = u0Var.d().iterator();
            while (it2.hasNext()) {
                t0 t0Var3 = (t0) it2.next();
                D d4 = t0Var3.f3337c;
                if (d4.f3083J) {
                    if (this.f3159b) {
                        this.f3152K = true;
                    } else {
                        d4.f3083J = false;
                        t0Var3.k();
                    }
                }
            }
            if (this.f3148G && (aVar = this.f3178v) != null && this.f3177u == 7) {
                aVar.onSupportInvalidateOptionsMenu();
                this.f3148G = false;
            }
        }
    }

    public final void L() {
        if (this.f3178v != null) {
            this.f3149H = false;
            this.f3150I = false;
            this.f3155O.f3308i = false;
            for (D d3 : this.f3160c.f()) {
                if (d3 != null) {
                    d3.f3118v.L();
                }
            }
        }
    }

    public final void M(int i2, int i3, boolean z2) {
        if (i2 >= 0) {
            u(new C0265i0(this, (String) null, i2, i3), z2);
            return;
        }
        throw new IllegalArgumentException(c.h(i2, "Bad id: "));
    }

    public final boolean N() {
        return O(-1, 0);
    }

    public final boolean O(int i2, int i3) {
        w(false);
        v(true);
        D d3 = this.f3181y;
        if (d3 != null && i2 < 0 && d3.d().N()) {
            return true;
        }
        boolean P2 = P(this.f3153L, this.f3154M, (String) null, i2, i3);
        if (P2) {
            this.f3159b = true;
            try {
                R(this.f3153L, this.f3154M);
                d();
            } catch (Throwable th) {
                Throwable th2 = th;
                d();
                throw th2;
            }
        }
        c0();
        boolean z2 = this.f3152K;
        u0 u0Var = this.f3160c;
        if (z2) {
            this.f3152K = false;
            Iterator it = u0Var.d().iterator();
            while (it.hasNext()) {
                t0 t0Var = (t0) it.next();
                D d4 = t0Var.f3337c;
                if (d4.f3083J) {
                    if (this.f3159b) {
                        this.f3152K = true;
                    } else {
                        d4.f3083J = false;
                        t0Var.k();
                    }
                }
            }
        }
        ((HashMap) u0Var.f3342b).values().removeAll(Collections.singleton((Object) null));
        return P2;
    }

    public final boolean P(ArrayList arrayList, ArrayList arrayList2, String str, int i2, int i3) {
        boolean z2;
        if ((i3 & 1) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int z3 = z(str, i2, z2);
        if (z3 < 0) {
            return false;
        }
        for (int size = this.f3161d.size() - 1; size >= z3; size--) {
            arrayList.add((C0248a) this.f3161d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void Q(D d3) {
        if (F(2)) {
            Log.v("FragmentManager", "remove: " + d3 + " nesting=" + d3.f3115s);
        }
        boolean l2 = d3.l();
        if (!d3.f3075B || !l2) {
            u0 u0Var = this.f3160c;
            synchronized (((ArrayList) u0Var.f3341a)) {
                ((ArrayList) u0Var.f3341a).remove(d3);
            }
            d3.f3108l = false;
            if (G(d3)) {
                this.f3148G = true;
            }
            d3.f3109m = true;
            Z(d3);
        }
    }

    public final void R(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i2 < size) {
                    if (!((C0248a) arrayList.get(i2)).f3384o) {
                        if (i3 != i2) {
                            y(arrayList, arrayList2, i3, i2);
                        }
                        i3 = i2 + 1;
                        if (((Boolean) arrayList2.get(i2)).booleanValue()) {
                            while (i3 < size && ((Boolean) arrayList2.get(i3)).booleanValue() && !((C0248a) arrayList.get(i3)).f3384o) {
                                i3++;
                            }
                        }
                        y(arrayList, arrayList2, i2, i3);
                        i2 = i3 - 1;
                    }
                    i2++;
                }
                if (i3 != size) {
                    y(arrayList, arrayList2, i3, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00f5, code lost:
        r1.add(r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean S(java.util.ArrayList r9, java.util.ArrayList r10, java.lang.String r11) {
        /*
            r8 = this;
            java.util.Map r0 = r8.f3166j
            java.lang.Object r11 = r0.remove(r11)
            androidx.fragment.app.c r11 = (androidx.fragment.app.C0252c) r11
            r0 = 0
            if (r11 != 0) goto L_0x000c
            return r0
        L_0x000c:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Iterator r2 = r9.iterator()
        L_0x0015:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0041
            java.lang.Object r3 = r2.next()
            androidx.fragment.app.a r3 = (androidx.fragment.app.C0248a) r3
            boolean r4 = r3.f3234s
            if (r4 == 0) goto L_0x0015
            java.util.ArrayList r3 = r3.f3371a
            java.util.Iterator r3 = r3.iterator()
        L_0x002b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0015
            java.lang.Object r4 = r3.next()
            androidx.fragment.app.v0 r4 = (androidx.fragment.app.v0) r4
            androidx.fragment.app.D r4 = r4.f3348b
            if (r4 == 0) goto L_0x002b
            java.lang.String r5 = r4.f3103f
            r1.put(r5, r4)
            goto L_0x002b
        L_0x0041:
            java.util.HashMap r2 = new java.util.HashMap
            java.util.ArrayList r3 = r11.f3250a
            int r4 = r3.size()
            r2.<init>(r4)
            java.util.Iterator r3 = r3.iterator()
        L_0x0050:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0089
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r1.get(r4)
            androidx.fragment.app.D r5 = (androidx.fragment.app.D) r5
            if (r5 == 0) goto L_0x006a
            java.lang.String r4 = r5.f3103f
            r2.put(r4, r5)
            goto L_0x0050
        L_0x006a:
            r5 = 0
            androidx.fragment.app.u0 r6 = r8.f3160c
            androidx.fragment.app.r0 r4 = r6.i(r4, r5)
            if (r4 == 0) goto L_0x0050
            androidx.fragment.app.M r5 = r8.C()
            androidx.fragment.app.I$a r6 = r8.f3178v
            android.content.Context r6 = r6.f3213b
            java.lang.ClassLoader r6 = r6.getClassLoader()
            androidx.fragment.app.D r4 = r4.a(r5, r6)
            java.lang.String r5 = r4.f3103f
            r2.put(r5, r4)
            goto L_0x0050
        L_0x0089:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r11 = r11.f3251b
            java.util.Iterator r11 = r11.iterator()
        L_0x0094:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto L_0x00f9
            java.lang.Object r3 = r11.next()
            androidx.fragment.app.b r3 = (androidx.fragment.app.C0250b) r3
            r3.getClass()
            androidx.fragment.app.a r4 = new androidx.fragment.app.a
            r4.<init>((androidx.fragment.app.FragmentManager) r8)
            r3.a(r4)
            r5 = 0
        L_0x00ac:
            java.util.ArrayList r6 = r3.f3237b
            int r7 = r6.size()
            if (r5 >= r7) goto L_0x00f5
            java.lang.Object r6 = r6.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L_0x00f2
            java.lang.Object r7 = r2.get(r6)
            androidx.fragment.app.D r7 = (androidx.fragment.app.D) r7
            if (r7 == 0) goto L_0x00cf
            java.util.ArrayList r6 = r4.f3371a
            java.lang.Object r6 = r6.get(r5)
            androidx.fragment.app.v0 r6 = (androidx.fragment.app.v0) r6
            r6.f3348b = r7
            goto L_0x00f2
        L_0x00cf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Restoring FragmentTransaction "
            r10.<init>(r11)
            java.lang.String r11 = r3.f3241f
            r10.append(r11)
            java.lang.String r11 = " failed due to missing saved state for Fragment ("
            r10.append(r11)
            r10.append(r6)
            java.lang.String r11 = ")"
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L_0x00f2:
            int r5 = r5 + 1
            goto L_0x00ac
        L_0x00f5:
            r1.add(r4)
            goto L_0x0094
        L_0x00f9:
            java.util.Iterator r11 = r1.iterator()
        L_0x00fd:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L_0x010e
            java.lang.Object r0 = r11.next()
            androidx.fragment.app.a r0 = (androidx.fragment.app.C0248a) r0
            r0.a(r9, r10)
            r0 = 1
            goto L_0x00fd
        L_0x010e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.S(java.util.ArrayList, java.util.ArrayList, java.lang.String):boolean");
    }

    public final void T(Parcelable parcelable) {
        S s2;
        t0 t0Var;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable != null) {
            Bundle bundle3 = (Bundle) parcelable;
            for (String next : bundle3.keySet()) {
                if (next.startsWith("result_") && (bundle2 = bundle3.getBundle(next)) != null) {
                    bundle2.setClassLoader(this.f3178v.f3213b.getClassLoader());
                    this.f3167k.put(next.substring(7), bundle2);
                }
            }
            ArrayList arrayList = new ArrayList();
            for (String next2 : bundle3.keySet()) {
                if (next2.startsWith("fragment_") && (bundle = bundle3.getBundle(next2)) != null) {
                    bundle.setClassLoader(this.f3178v.f3213b.getClassLoader());
                    arrayList.add((r0) bundle.getParcelable("state"));
                }
            }
            u0 u0Var = this.f3160c;
            HashMap hashMap = (HashMap) u0Var.f3343c;
            hashMap.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                r0 r0Var = (r0) it.next();
                hashMap.put(r0Var.f3321b, r0Var);
            }
            C0271l0 l0Var = (C0271l0) bundle3.getParcelable("state");
            if (l0Var != null) {
                HashMap hashMap2 = (HashMap) u0Var.f3342b;
                hashMap2.clear();
                Iterator it2 = l0Var.f3290a.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    s2 = this.f3170n;
                    if (!hasNext) {
                        break;
                    }
                    r0 i2 = u0Var.i((String) it2.next(), (r0) null);
                    if (i2 != null) {
                        D d3 = (D) this.f3155O.f3304d.get(i2.f3321b);
                        if (d3 != null) {
                            if (F(2)) {
                                Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + d3);
                            }
                            t0Var = new t0(s2, u0Var, d3, i2);
                        } else {
                            t0Var = new t0(this.f3170n, this.f3160c, this.f3178v.f3213b.getClassLoader(), C(), i2);
                        }
                        D d4 = t0Var.f3337c;
                        d4.f3116t = this;
                        if (F(2)) {
                            Log.v("FragmentManager", "restoreSaveState: active (" + d4.f3103f + "): " + d4);
                        }
                        t0Var.m(this.f3178v.f3213b.getClassLoader());
                        u0Var.g(t0Var);
                        t0Var.f3339e = this.f3177u;
                    }
                }
                n0 n0Var = this.f3155O;
                n0Var.getClass();
                Iterator it3 = new ArrayList(n0Var.f3304d.values()).iterator();
                while (it3.hasNext()) {
                    D d5 = (D) it3.next();
                    if (hashMap2.get(d5.f3103f) == null) {
                        if (F(2)) {
                            Log.v("FragmentManager", "Discarding retained Fragment " + d5 + " that was not found in the set of active Fragments " + l0Var.f3290a);
                        }
                        this.f3155O.f(d5);
                        d5.f3116t = this;
                        t0 t0Var2 = new t0(s2, u0Var, d5);
                        t0Var2.f3339e = 1;
                        t0Var2.k();
                        d5.f3109m = true;
                        t0Var2.k();
                    }
                }
                ArrayList<String> arrayList2 = l0Var.f3291b;
                ((ArrayList) u0Var.f3341a).clear();
                if (arrayList2 != null) {
                    for (String str : arrayList2) {
                        D b3 = u0Var.b(str);
                        if (b3 != null) {
                            if (F(2)) {
                                Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + b3);
                            }
                            u0Var.a(b3);
                        } else {
                            throw new IllegalStateException(c.l("No instantiated fragment for (", str, ")"));
                        }
                    }
                }
                if (l0Var.f3292c != null) {
                    this.f3161d = new ArrayList(l0Var.f3292c.length);
                    int i3 = 0;
                    while (true) {
                        C0250b[] bVarArr = l0Var.f3292c;
                        if (i3 >= bVarArr.length) {
                            break;
                        }
                        C0250b bVar = bVarArr[i3];
                        bVar.getClass();
                        C0248a aVar = new C0248a(this);
                        bVar.a(aVar);
                        aVar.f3233r = bVar.f3242g;
                        int i4 = 0;
                        while (true) {
                            ArrayList arrayList3 = bVar.f3237b;
                            if (i4 >= arrayList3.size()) {
                                break;
                            }
                            String str2 = (String) arrayList3.get(i4);
                            if (str2 != null) {
                                ((v0) aVar.f3371a.get(i4)).f3348b = u0Var.b(str2);
                            }
                            i4++;
                        }
                        aVar.d(1);
                        if (F(2)) {
                            Log.v("FragmentManager", "restoreAllState: back stack #" + i3 + " (index " + aVar.f3233r + "): " + aVar);
                            PrintWriter printWriter = new PrintWriter(new G0());
                            aVar.dump("  ", printWriter, false);
                            printWriter.close();
                        }
                        this.f3161d.add(aVar);
                        i3++;
                    }
                } else {
                    this.f3161d = null;
                }
                this.f3165i.set(l0Var.f3293d);
                String str3 = l0Var.f3294e;
                if (str3 != null) {
                    D b4 = u0Var.b(str3);
                    this.f3181y = b4;
                    q(b4);
                }
                ArrayList arrayList4 = l0Var.f3295f;
                if (arrayList4 != null) {
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        this.f3166j.put((String) arrayList4.get(i5), (C0252c) l0Var.f3296g.get(i5));
                    }
                }
                this.f3147F = new ArrayDeque(l0Var.h);
            }
        }
    }

    public final Bundle U() {
        int i2;
        C0250b[] bVarArr;
        ArrayList arrayList;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0277q qVar = (C0277q) it.next();
            if (qVar.f3318e) {
                if (F(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                qVar.f3318e = false;
                qVar.d();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((C0277q) it2.next()).g();
        }
        w(true);
        this.f3149H = true;
        this.f3155O.f3308i = true;
        u0 u0Var = this.f3160c;
        u0Var.getClass();
        HashMap hashMap = (HashMap) u0Var.f3342b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        for (t0 t0Var : hashMap.values()) {
            if (t0Var != null) {
                t0Var.p();
                D d3 = t0Var.f3337c;
                arrayList2.add(d3.f3103f);
                if (F(2)) {
                    Log.v("FragmentManager", "Saved state of " + d3 + ": " + d3.f3099b);
                }
            }
        }
        u0 u0Var2 = this.f3160c;
        u0Var2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) u0Var2.f3343c).values());
        if (!arrayList3.isEmpty()) {
            u0 u0Var3 = this.f3160c;
            synchronized (((ArrayList) u0Var3.f3341a)) {
                try {
                    bVarArr = null;
                    if (((ArrayList) u0Var3.f3341a).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) u0Var3.f3341a).size());
                        Iterator it3 = ((ArrayList) u0Var3.f3341a).iterator();
                        while (it3.hasNext()) {
                            D d4 = (D) it3.next();
                            arrayList.add(d4.f3103f);
                            if (F(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + d4.f3103f + "): " + d4);
                            }
                        }
                    }
                } finally {
                    while (true) {
                    }
                }
            }
            ArrayList arrayList4 = this.f3161d;
            if (arrayList4 != null && (size = arrayList4.size()) > 0) {
                bVarArr = new C0250b[size];
                for (i2 = 0; i2 < size; i2++) {
                    bVarArr[i2] = new C0250b((C0248a) this.f3161d.get(i2));
                    if (F(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + this.f3161d.get(i2));
                    }
                }
            }
            C0271l0 l0Var = new C0271l0();
            l0Var.f3290a = arrayList2;
            l0Var.f3291b = arrayList;
            l0Var.f3292c = bVarArr;
            l0Var.f3293d = this.f3165i.get();
            D d5 = this.f3181y;
            if (d5 != null) {
                l0Var.f3294e = d5.f3103f;
            }
            l0Var.f3295f.addAll(this.f3166j.keySet());
            l0Var.f3296g.addAll(this.f3166j.values());
            l0Var.h = new ArrayList(this.f3147F);
            bundle.putParcelable("state", l0Var);
            for (String str : this.f3167k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f3167k.get(str));
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                r0 r0Var = (r0) it4.next();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", r0Var);
                bundle.putBundle("fragment_" + r0Var.f3321b, bundle2);
            }
        } else if (F(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void V() {
        synchronized (this.f3158a) {
            try {
                if (this.f3158a.size() == 1) {
                    this.f3178v.f3214c.removeCallbacks(this.f3157Q);
                    this.f3178v.f3214c.post(this.f3157Q);
                    c0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void W(D d3, boolean z2) {
        ViewGroup B2 = B(d3);
        if (B2 != null && (B2 instanceof FragmentContainerView)) {
            ((FragmentContainerView) B2).setDrawDisappearingViewsLast(!z2);
        }
    }

    public final void X(D d3, C0301p pVar) {
        if (!d3.equals(this.f3160c.b(d3.f3103f)) || !(d3.f3117u == null || d3.f3116t == this)) {
            throw new IllegalArgumentException("Fragment " + d3 + " is not an active fragment of FragmentManager " + this);
        }
        d3.f3089Q = pVar;
    }

    public final void Y(D d3) {
        if (d3 != null) {
            if (!d3.equals(this.f3160c.b(d3.f3103f)) || !(d3.f3117u == null || d3.f3116t == this)) {
                throw new IllegalArgumentException("Fragment " + d3 + " is not an active fragment of FragmentManager " + this);
            }
        }
        D d4 = this.f3181y;
        this.f3181y = d3;
        q(d4);
        q(this.f3181y);
    }

    public final void Z(D d3) {
        int i2;
        int i3;
        int i4;
        int i5;
        ViewGroup B2 = B(d3);
        if (B2 != null) {
            C c3 = d3.f3085L;
            boolean z2 = false;
            if (c3 == null) {
                i2 = 0;
            } else {
                i2 = c3.f3054b;
            }
            if (c3 == null) {
                i3 = 0;
            } else {
                i3 = c3.f3055c;
            }
            int i6 = i3 + i2;
            if (c3 == null) {
                i4 = 0;
            } else {
                i4 = c3.f3056d;
            }
            int i7 = i4 + i6;
            if (c3 == null) {
                i5 = 0;
            } else {
                i5 = c3.f3057e;
            }
            if (i5 + i7 > 0) {
                if (B2.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    B2.setTag(R.id.visible_removing_fragment_view_tag, d3);
                }
                D d4 = (D) B2.getTag(R.id.visible_removing_fragment_view_tag);
                C c4 = d3.f3085L;
                if (c4 != null) {
                    z2 = c4.f3053a;
                }
                if (d4.f3085L != null) {
                    d4.c().f3053a = z2;
                }
            }
        }
    }

    public final t0 a(D d3) {
        String str = d3.f3088P;
        if (str != null) {
            C0456e.onFragmentReuse(d3, str);
        }
        if (F(2)) {
            Log.v("FragmentManager", "add: " + d3);
        }
        t0 f2 = f(d3);
        d3.f3116t = this;
        u0 u0Var = this.f3160c;
        u0Var.g(f2);
        if (!d3.f3075B) {
            u0Var.a(d3);
            d3.f3109m = false;
            if (d3.f3082I == null) {
                d3.N = false;
            }
            if (G(d3)) {
                this.f3148G = true;
            }
        }
        return f2;
    }

    public void addFragmentOnAttachListener(o0 o0Var) {
        this.f3171o.add(o0Var);
    }

    public void addOnBackStackChangedListener(C0261g0 g0Var) {
        if (this.f3169m == null) {
            this.f3169m = new ArrayList();
        }
        this.f3169m.add(g0Var);
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [androidx.fragment.app.D] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(androidx.fragment.app.I.a r5, androidx.fragment.app.K r6, androidx.fragment.app.D r7) {
        /*
            r4 = this;
            androidx.fragment.app.I$a r0 = r4.f3178v
            if (r0 != 0) goto L_0x016d
            r4.f3178v = r5
            r4.f3179w = r6
            r4.f3180x = r7
            if (r7 == 0) goto L_0x0015
            androidx.fragment.app.Z r6 = new androidx.fragment.app.Z
            r6.<init>(r7)
            r4.addFragmentOnAttachListener(r6)
            goto L_0x001c
        L_0x0015:
            boolean r6 = r5 instanceof androidx.fragment.app.o0
            if (r6 == 0) goto L_0x001c
            r4.addFragmentOnAttachListener(r5)
        L_0x001c:
            androidx.fragment.app.D r6 = r4.f3180x
            if (r6 == 0) goto L_0x0023
            r4.c0()
        L_0x0023:
            boolean r6 = r5 instanceof androidx.activity.D
            if (r6 == 0) goto L_0x0037
            androidx.activity.OnBackPressedDispatcher r6 = r5.getOnBackPressedDispatcher()
            r4.f3164g = r6
            if (r7 == 0) goto L_0x0031
            r0 = r7
            goto L_0x0032
        L_0x0031:
            r0 = r5
        L_0x0032:
            androidx.fragment.app.V r1 = r4.h
            r6.addCallback(r0, r1)
        L_0x0037:
            if (r7 == 0) goto L_0x0058
            androidx.fragment.app.FragmentManager r5 = r7.f3116t
            androidx.fragment.app.n0 r5 = r5.f3155O
            java.util.HashMap r6 = r5.f3305e
            java.lang.String r0 = r7.f3103f
            java.lang.Object r0 = r6.get(r0)
            androidx.fragment.app.n0 r0 = (androidx.fragment.app.n0) r0
            if (r0 != 0) goto L_0x0055
            androidx.fragment.app.n0 r0 = new androidx.fragment.app.n0
            boolean r5 = r5.f3307g
            r0.<init>(r5)
            java.lang.String r5 = r7.f3103f
            r6.put(r5, r0)
        L_0x0055:
            r4.f3155O = r0
            goto L_0x0093
        L_0x0058:
            boolean r6 = r5 instanceof androidx.lifecycle.b0
            if (r6 == 0) goto L_0x008b
            androidx.lifecycle.a0 r5 = r5.getViewModelStore()
            androidx.lifecycle.X r6 = new androidx.lifecycle.X
            androidx.fragment.app.m0 r0 = androidx.fragment.app.n0.f3303j
            r6.<init>((androidx.lifecycle.a0) r5, (androidx.lifecycle.Y) r0)
            java.lang.String r5 = "modelClass"
            java.lang.Class<androidx.fragment.app.n0> r0 = androidx.fragment.app.n0.class
            Q1.l.checkNotNullParameter(r0, r5)
            java.lang.String r5 = r0.getCanonicalName()
            if (r5 == 0) goto L_0x0083
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r5 = r1.concat(r5)
            androidx.lifecycle.V r5 = r6.a(r0, r5)
            androidx.fragment.app.n0 r5 = (androidx.fragment.app.n0) r5
            r4.f3155O = r5
            goto L_0x0093
        L_0x0083:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Local and anonymous classes can not be ViewModels"
            r5.<init>(r6)
            throw r5
        L_0x008b:
            androidx.fragment.app.n0 r5 = new androidx.fragment.app.n0
            r6 = 0
            r5.<init>(r6)
            r4.f3155O = r5
        L_0x0093:
            androidx.fragment.app.n0 r5 = r4.f3155O
            boolean r6 = r4.J()
            r5.f3308i = r6
            androidx.fragment.app.n0 r5 = r4.f3155O
            androidx.fragment.app.u0 r6 = r4.f3160c
            r6.f3344d = r5
            androidx.fragment.app.I$a r5 = r4.f3178v
            boolean r6 = r5 instanceof n0.C0599d
            if (r6 == 0) goto L_0x00c4
            if (r7 != 0) goto L_0x00c4
            androidx.savedstate.a r5 = r5.getSavedStateRegistry()
            androidx.fragment.app.F r6 = new androidx.fragment.app.F
            r0 = r4
            androidx.fragment.app.j0 r0 = (androidx.fragment.app.C0267j0) r0
            r1 = 1
            r6.<init>(r1, r0)
            java.lang.String r0 = "android:support:fragments"
            r5.registerSavedStateProvider(r0, r6)
            android.os.Bundle r5 = r5.a(r0)
            if (r5 == 0) goto L_0x00c4
            r4.T(r5)
        L_0x00c4:
            androidx.fragment.app.I$a r5 = r4.f3178v
            boolean r6 = r5 instanceof c.C0357i
            if (r6 == 0) goto L_0x0133
            c.e r5 = r5.getActivityResultRegistry()
            if (r7 == 0) goto L_0x00de
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = r7.f3103f
            java.lang.String r1 = ":"
            java.lang.String r6 = I.c.m(r6, r0, r1)
            goto L_0x00e0
        L_0x00de:
            java.lang.String r6 = ""
        L_0x00e0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FragmentManager:"
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "StartActivityForResult"
            java.lang.String r0 = I.c.k(r6, r0)
            d.c r1 = new d.c
            r1.<init>()
            androidx.fragment.app.a0 r2 = new androidx.fragment.app.a0
            r3 = r4
            androidx.fragment.app.j0 r3 = (androidx.fragment.app.C0267j0) r3
            r2.<init>(r3)
            c.h r0 = r5.b(r0, r1, r2)
            r4.f3144C = r0
            java.lang.String r0 = "StartIntentSenderForResult"
            java.lang.String r0 = I.c.k(r6, r0)
            androidx.fragment.app.d0 r1 = new androidx.fragment.app.d0
            r1.<init>()
            androidx.fragment.app.b0 r2 = new androidx.fragment.app.b0
            r2.<init>(r3)
            c.h r0 = r5.b(r0, r1, r2)
            r4.f3145D = r0
            java.lang.String r0 = "RequestPermissions"
            java.lang.String r6 = I.c.k(r6, r0)
            d.b r0 = new d.b
            r0.<init>()
            androidx.fragment.app.U r1 = new androidx.fragment.app.U
            r1.<init>(r3)
            c.h r5 = r5.b(r6, r0, r1)
            r4.f3146E = r5
        L_0x0133:
            androidx.fragment.app.I$a r5 = r4.f3178v
            boolean r6 = r5 instanceof I.j
            if (r6 == 0) goto L_0x013e
            androidx.fragment.app.T r6 = r4.f3172p
            r5.addOnConfigurationChangedListener(r6)
        L_0x013e:
            androidx.fragment.app.I$a r5 = r4.f3178v
            boolean r6 = r5 instanceof I.k
            if (r6 == 0) goto L_0x0149
            androidx.fragment.app.T r6 = r4.f3173q
            r5.addOnTrimMemoryListener(r6)
        L_0x0149:
            androidx.fragment.app.I$a r5 = r4.f3178v
            boolean r6 = r5 instanceof H.H
            if (r6 == 0) goto L_0x0154
            androidx.fragment.app.T r6 = r4.f3174r
            r5.addOnMultiWindowModeChangedListener(r6)
        L_0x0154:
            androidx.fragment.app.I$a r5 = r4.f3178v
            boolean r6 = r5 instanceof H.J
            if (r6 == 0) goto L_0x015f
            androidx.fragment.app.T r6 = r4.f3175s
            r5.addOnPictureInPictureModeChangedListener(r6)
        L_0x015f:
            androidx.fragment.app.I$a r5 = r4.f3178v
            boolean r6 = r5 instanceof S.A
            if (r6 == 0) goto L_0x016c
            if (r7 != 0) goto L_0x016c
            androidx.fragment.app.W r6 = r4.f3176t
            r5.addMenuProvider(r6)
        L_0x016c:
            return
        L_0x016d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Already attached"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.b(androidx.fragment.app.I$a, androidx.fragment.app.K, androidx.fragment.app.D):void");
    }

    public final void b0(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new G0());
        I.a aVar = this.f3178v;
        if (aVar != null) {
            try {
                aVar.onDump("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
            }
        } else {
            try {
                dump("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e3) {
                Log.e("FragmentManager", "Failed dumping state", e3);
            }
        }
        throw runtimeException;
    }

    public final void c(D d3) {
        if (F(2)) {
            Log.v("FragmentManager", "attach: " + d3);
        }
        if (d3.f3075B) {
            d3.f3075B = false;
            if (!d3.f3108l) {
                this.f3160c.a(d3);
                if (F(2)) {
                    Log.v("FragmentManager", "add from attach: " + d3);
                }
                if (G(d3)) {
                    this.f3148G = true;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0016, code lost:
        r0 = r4.h;
        r1 = r4.f3161d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        if (r1 == null) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001d, code lost:
        r1 = r1.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        r1 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0023, code lost:
        if (r1 <= 0) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002b, code lost:
        if (I(r4.f3180x) == false) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002e, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002f, code lost:
        r0.setEnabled(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0032, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c0() {
        /*
            r4 = this;
            java.util.ArrayList r0 = r4.f3158a
            monitor-enter(r0)
            java.util.ArrayList r1 = r4.f3158a     // Catch:{ all -> 0x0013 }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x0013 }
            r2 = 1
            if (r1 != 0) goto L_0x0015
            androidx.fragment.app.V r1 = r4.h     // Catch:{ all -> 0x0013 }
            r1.setEnabled(r2)     // Catch:{ all -> 0x0013 }
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            return
        L_0x0013:
            r1 = move-exception
            goto L_0x0033
        L_0x0015:
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            androidx.fragment.app.V r0 = r4.h
            java.util.ArrayList r1 = r4.f3161d
            r3 = 0
            if (r1 == 0) goto L_0x0022
            int r1 = r1.size()
            goto L_0x0023
        L_0x0022:
            r1 = 0
        L_0x0023:
            if (r1 <= 0) goto L_0x002e
            androidx.fragment.app.D r1 = r4.f3180x
            boolean r1 = I(r1)
            if (r1 == 0) goto L_0x002e
            goto L_0x002f
        L_0x002e:
            r2 = 0
        L_0x002f:
            r0.setEnabled(r2)
            return
        L_0x0033:
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.c0():void");
    }

    public void clearBackStack(String str) {
        u(new C0253c0(this, str, 0), false);
    }

    public final void clearFragmentResult(String str) {
        this.f3167k.remove(str);
        if (F(2)) {
            Log.v("FragmentManager", "Clearing fragment result with key " + str);
        }
    }

    public final void clearFragmentResultListener(String str) {
        C0259f0 f0Var = (C0259f0) this.f3168l.remove(str);
        if (f0Var != null) {
            f0Var.removeObserver();
        }
        if (F(2)) {
            Log.v("FragmentManager", "Clearing FragmentResultListener for key " + str);
        }
    }

    public final void d() {
        this.f3159b = false;
        this.f3154M.clear();
        this.f3153L.clear();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String k2 = c.k(str, "    ");
        u0 u0Var = this.f3160c;
        u0Var.getClass();
        String str2 = str + "    ";
        HashMap hashMap = (HashMap) u0Var.f3342b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (t0 t0Var : hashMap.values()) {
                printWriter.print(str);
                if (t0Var != null) {
                    D d3 = t0Var.f3337c;
                    printWriter.println(d3);
                    d3.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) u0Var.f3341a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size3; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(((D) arrayList.get(i2)).toString());
            }
        }
        ArrayList arrayList2 = this.f3162e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size2; i3++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(((D) this.f3162e.get(i3)).toString());
            }
        }
        ArrayList arrayList3 = this.f3161d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size; i4++) {
                C0248a aVar = (C0248a) this.f3161d.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.dump(k2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f3165i.get());
        synchronized (this.f3158a) {
            try {
                int size4 = this.f3158a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i5 = 0; i5 < size4; i5++) {
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i5);
                        printWriter.print(": ");
                        printWriter.println((C0263h0) this.f3158a.get(i5));
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f3178v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f3179w);
        if (this.f3180x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f3180x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f3177u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f3149H);
        printWriter.print(" mStopped=");
        printWriter.print(this.f3150I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f3151J);
        if (this.f3148G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f3148G);
        }
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f3160c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((t0) it.next()).f3337c.f3081H;
            if (viewGroup != null) {
                hashSet.add(C0277q.h(viewGroup, D()));
            }
        }
        return hashSet;
    }

    public final t0 f(D d3) {
        String str = d3.f3103f;
        u0 u0Var = this.f3160c;
        t0 t0Var = (t0) ((HashMap) u0Var.f3342b).get(str);
        if (t0Var != null) {
            return t0Var;
        }
        t0 t0Var2 = new t0(this.f3170n, u0Var, d3);
        t0Var2.m(this.f3178v.f3213b.getClassLoader());
        t0Var2.f3339e = this.f3177u;
        return t0Var2;
    }

    public final void g(D d3) {
        if (F(2)) {
            Log.v("FragmentManager", "detach: " + d3);
        }
        if (!d3.f3075B) {
            d3.f3075B = true;
            if (d3.f3108l) {
                if (F(2)) {
                    Log.v("FragmentManager", "remove from detach: " + d3);
                }
                u0 u0Var = this.f3160c;
                synchronized (((ArrayList) u0Var.f3341a)) {
                    ((ArrayList) u0Var.f3341a).remove(d3);
                }
                d3.f3108l = false;
                if (G(d3)) {
                    this.f3148G = true;
                }
                Z(d3);
            }
        }
    }

    public final void h(boolean z2, Configuration configuration) {
        if (!z2 || !(this.f3178v instanceof j)) {
            for (D d3 : this.f3160c.f()) {
                if (d3 != null) {
                    d3.onConfigurationChanged(configuration);
                    if (z2) {
                        d3.f3118v.h(true, configuration);
                    }
                }
            }
            return;
        }
        b0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        throw null;
    }

    public final boolean i() {
        boolean z2;
        if (this.f3177u >= 1) {
            for (D d3 : this.f3160c.f()) {
                if (d3 != null) {
                    if (!d3.f3074A) {
                        z2 = d3.f3118v.i();
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean j(Menu menu, MenuInflater menuInflater) {
        if (this.f3177u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (D d3 : this.f3160c.f()) {
            if (d3 != null && d3.m()) {
                boolean z3 = false;
                if (!d3.f3074A) {
                    if (d3.f3078E && d3.f3079F) {
                        d3.onCreateOptionsMenu(menu, menuInflater);
                        z3 = true;
                    }
                    z3 |= d3.f3118v.j(menu, menuInflater);
                }
                if (z3) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(d3);
                    z2 = true;
                }
            }
        }
        if (this.f3162e != null) {
            for (int i2 = 0; i2 < this.f3162e.size(); i2++) {
                D d4 = (D) this.f3162e.get(i2);
                if (arrayList == null || !arrayList.contains(d4)) {
                    d4.onDestroyOptionsMenu();
                }
            }
        }
        this.f3162e = arrayList;
        return z2;
    }

    public final void k() {
        boolean z2 = true;
        this.f3151J = true;
        w(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((C0277q) it.next()).g();
        }
        I.a aVar = this.f3178v;
        boolean z3 = aVar instanceof b0;
        u0 u0Var = this.f3160c;
        if (z3) {
            z2 = ((n0) u0Var.f3344d).h;
        } else {
            Context context = aVar.f3213b;
            if (context instanceof Activity) {
                z2 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z2) {
            for (C0252c cVar : this.f3166j.values()) {
                for (String str : cVar.f3250a) {
                    n0 n0Var = (n0) u0Var.f3344d;
                    n0Var.getClass();
                    if (F(3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    n0Var.e(str);
                }
            }
        }
        t(-1);
        I.a aVar2 = this.f3178v;
        if (aVar2 instanceof k) {
            aVar2.removeOnTrimMemoryListener(this.f3173q);
        }
        I.a aVar3 = this.f3178v;
        if (aVar3 instanceof j) {
            aVar3.removeOnConfigurationChangedListener(this.f3172p);
        }
        I.a aVar4 = this.f3178v;
        if (aVar4 instanceof H) {
            aVar4.removeOnMultiWindowModeChangedListener(this.f3174r);
        }
        I.a aVar5 = this.f3178v;
        if (aVar5 instanceof J) {
            aVar5.removeOnPictureInPictureModeChangedListener(this.f3175s);
        }
        I.a aVar6 = this.f3178v;
        if (aVar6 instanceof A) {
            aVar6.removeMenuProvider(this.f3176t);
        }
        this.f3178v = null;
        this.f3179w = null;
        this.f3180x = null;
        if (this.f3164g != null) {
            this.h.remove();
            this.f3164g = null;
        }
        C0356h hVar = this.f3144C;
        if (hVar != null) {
            hVar.unregister();
            this.f3145D.unregister();
            this.f3146E.unregister();
        }
    }

    public final void l(boolean z2) {
        if (!z2 || !(this.f3178v instanceof k)) {
            for (D d3 : this.f3160c.f()) {
                if (d3 != null) {
                    d3.onLowMemory();
                    if (z2) {
                        d3.f3118v.l(true);
                    }
                }
            }
            return;
        }
        b0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        throw null;
    }

    public final void m(boolean z2, boolean z3) {
        if (!z3 || !(this.f3178v instanceof H)) {
            for (D d3 : this.f3160c.f()) {
                if (d3 != null) {
                    d3.onMultiWindowModeChanged(z2);
                    if (z3) {
                        d3.f3118v.m(z2, true);
                    }
                }
            }
            return;
        }
        b0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        throw null;
    }

    public final void n() {
        Iterator it = this.f3160c.e().iterator();
        while (it.hasNext()) {
            D d3 = (D) it.next();
            if (d3 != null) {
                d3.onHiddenChanged(d3.k());
                d3.f3118v.n();
            }
        }
    }

    public final boolean o() {
        boolean z2;
        if (this.f3177u >= 1) {
            for (D d3 : this.f3160c.f()) {
                if (d3 != null) {
                    if (!d3.f3074A) {
                        z2 = d3.f3118v.o();
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void p(Menu menu) {
        if (this.f3177u >= 1) {
            for (D d3 : this.f3160c.f()) {
                if (d3 != null && !d3.f3074A) {
                    if (d3.f3078E && d3.f3079F) {
                        d3.onOptionsMenuClosed(menu);
                    }
                    d3.f3118v.p(menu);
                }
            }
        }
    }

    public void popBackStack() {
        u(new C0265i0(this, (String) null, -1, 0), false);
    }

    public void putFragment(Bundle bundle, String str, D d3) {
        if (d3.f3116t == this) {
            bundle.putString(str, d3.f3103f);
        } else {
            b0(new IllegalStateException(c.j("Fragment ", d3, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void q(D d3) {
        if (d3 != null) {
            if (d3.equals(this.f3160c.b(d3.f3103f))) {
                d3.f3116t.getClass();
                boolean I2 = I(d3);
                Boolean bool = d3.f3107k;
                if (bool == null || bool.booleanValue() != I2) {
                    d3.f3107k = Boolean.valueOf(I2);
                    d3.onPrimaryNavigationFragmentChanged(I2);
                    C0267j0 j0Var = d3.f3118v;
                    j0Var.c0();
                    j0Var.q(j0Var.f3181y);
                }
            }
        }
    }

    public final void r(boolean z2, boolean z3) {
        if (!z3 || !(this.f3178v instanceof J)) {
            for (D d3 : this.f3160c.f()) {
                if (d3 != null) {
                    d3.onPictureInPictureModeChanged(z2);
                    if (z3) {
                        d3.f3118v.r(z2, true);
                    }
                }
            }
            return;
        }
        b0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        throw null;
    }

    public void registerFragmentLifecycleCallbacks(a aVar, boolean z2) {
        this.f3170n.registerFragmentLifecycleCallbacks(aVar, z2);
    }

    public void removeFragmentOnAttachListener(o0 o0Var) {
        this.f3171o.remove(o0Var);
    }

    public void removeOnBackStackChangedListener(C0261g0 g0Var) {
        ArrayList arrayList = this.f3169m;
        if (arrayList != null) {
            arrayList.remove(g0Var);
        }
    }

    public void restoreBackStack(String str) {
        u(new C0253c0(this, str, 1), false);
    }

    public final boolean s(Menu menu) {
        boolean z2 = false;
        if (this.f3177u < 1) {
            return false;
        }
        for (D d3 : this.f3160c.f()) {
            if (d3 != null && d3.m()) {
                boolean z3 = false;
                if (!d3.f3074A) {
                    if (d3.f3078E && d3.f3079F) {
                        d3.onPrepareOptionsMenu(menu);
                        z3 = true;
                    }
                    z3 |= d3.f3118v.s(menu);
                }
                if (z3) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public void saveBackStack(String str) {
        u(new C0253c0(this, str, 2), false);
    }

    public void setFragmentFactory(M m2) {
        this.f3182z = m2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setFragmentResult(java.lang.String r4, android.os.Bundle r5) {
        /*
            r3 = this;
            java.util.Map r0 = r3.f3168l
            java.lang.Object r0 = r0.get(r4)
            androidx.fragment.app.f0 r0 = (androidx.fragment.app.C0259f0) r0
            if (r0 == 0) goto L_0x001c
            androidx.lifecycle.p r1 = androidx.lifecycle.C0301p.f3487d
            androidx.lifecycle.q r2 = r0.f3267a
            androidx.lifecycle.p r2 = r2.a()
            boolean r1 = r2.a(r1)
            if (r1 == 0) goto L_0x001c
            r0.onFragmentResult(r4, r5)
            goto L_0x0021
        L_0x001c:
            java.util.Map r0 = r3.f3167k
            r0.put(r4, r5)
        L_0x0021:
            r0 = 2
            boolean r0 = F(r0)
            if (r0 == 0) goto L_0x0043
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Setting fragment result with key "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " and result "
            r0.append(r4)
            r0.append(r5)
            java.lang.String r4 = r0.toString()
            java.lang.String r5 = "FragmentManager"
            android.util.Log.v(r5, r4)
        L_0x0043:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.setFragmentResult(java.lang.String, android.os.Bundle):void");
    }

    @SuppressLint({"SyntheticAccessor"})
    public final void setFragmentResultListener(final String str, C0308x xVar, final p0 p0Var) {
        final C0302q lifecycle = xVar.getLifecycle();
        if (lifecycle.a() != C0301p.f3484a) {
            AnonymousClass6 r02 = new C0306v() {
                public void onStateChanged(C0308x xVar, C0300o oVar) {
                    Bundle bundle;
                    C0300o oVar2 = C0300o.ON_START;
                    FragmentManager fragmentManager = FragmentManager.this;
                    String str = str;
                    if (oVar == oVar2 && (bundle = (Bundle) fragmentManager.f3167k.get(str)) != null) {
                        ((C0259f0) p0Var).onFragmentResult(str, bundle);
                        fragmentManager.clearFragmentResult(str);
                    }
                    if (oVar == C0300o.ON_DESTROY) {
                        lifecycle.removeObserver(this);
                        fragmentManager.f3168l.remove(str);
                    }
                }
            };
            lifecycle.addObserver(r02);
            C0259f0 f0Var = (C0259f0) this.f3168l.put(str, new C0259f0(lifecycle, p0Var, r02));
            if (f0Var != null) {
                f0Var.removeObserver();
            }
            if (F(2)) {
                Log.v("FragmentManager", "Setting FragmentResultListener with key " + str + " lifecycleOwner " + lifecycle + " and listener " + p0Var);
            }
        }
    }

    public void setStrictModePolicy(C0455d dVar) {
        this.f3156P = dVar;
    }

    /* JADX INFO: finally extract failed */
    public final void t(int i2) {
        try {
            this.f3159b = true;
            for (t0 t0Var : ((HashMap) this.f3160c.f3342b).values()) {
                if (t0Var != null) {
                    t0Var.f3339e = i2;
                }
            }
            K(i2, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((C0277q) it.next()).g();
            }
            this.f3159b = false;
            w(true);
        } catch (Throwable th) {
            this.f3159b = false;
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        D d3 = this.f3180x;
        if (d3 != null) {
            sb.append(d3.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f3180x)));
            sb.append("}");
        } else {
            I.a aVar = this.f3178v;
            if (aVar != null) {
                sb.append(aVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f3178v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(C0263h0 h0Var, boolean z2) {
        if (!z2) {
            if (this.f3178v == null) {
                if (this.f3151J) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            } else if (J()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f3158a) {
            try {
                if (this.f3178v != null) {
                    this.f3158a.add(h0Var);
                    V();
                } else if (!z2) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unregisterFragmentLifecycleCallbacks(a aVar) {
        this.f3170n.unregisterFragmentLifecycleCallbacks(aVar);
    }

    public final void v(boolean z2) {
        if (this.f3159b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.f3178v == null) {
            if (this.f3151J) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        } else if (Looper.myLooper() != this.f3178v.f3214c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        } else if (!z2 && J()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        } else if (this.f3153L == null) {
            this.f3153L = new ArrayList();
            this.f3154M = new ArrayList();
        }
    }

    /* JADX INFO: finally extract failed */
    public final boolean w(boolean z2) {
        boolean z3;
        v(z2);
        boolean z4 = false;
        while (true) {
            ArrayList arrayList = this.f3153L;
            ArrayList arrayList2 = this.f3154M;
            synchronized (this.f3158a) {
                if (this.f3158a.isEmpty()) {
                    z3 = false;
                } else {
                    try {
                        int size = this.f3158a.size();
                        z3 = false;
                        for (int i2 = 0; i2 < size; i2++) {
                            z3 |= ((C0263h0) this.f3158a.get(i2)).a(arrayList, arrayList2);
                        }
                    } finally {
                        this.f3158a.clear();
                        this.f3178v.f3214c.removeCallbacks(this.f3157Q);
                    }
                }
            }
            if (z3) {
                this.f3159b = true;
                try {
                    R(this.f3153L, this.f3154M);
                    d();
                    z4 = true;
                } catch (Throwable th) {
                    d();
                    throw th;
                }
            } else {
                c0();
                if (this.f3152K) {
                    this.f3152K = false;
                    Iterator it = this.f3160c.d().iterator();
                    while (it.hasNext()) {
                        t0 t0Var = (t0) it.next();
                        D d3 = t0Var.f3337c;
                        if (d3.f3083J) {
                            if (this.f3159b) {
                                this.f3152K = true;
                            } else {
                                d3.f3083J = false;
                                t0Var.k();
                            }
                        }
                    }
                }
                ((HashMap) this.f3160c.f3342b).values().removeAll(Collections.singleton((Object) null));
                return z4;
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public final void x(C0248a aVar, boolean z2) {
        if (!z2 || (this.f3178v != null && !this.f3151J)) {
            v(z2);
            aVar.a(this.f3153L, this.f3154M);
            this.f3159b = true;
            try {
                R(this.f3153L, this.f3154M);
                d();
                c0();
                boolean z3 = this.f3152K;
                u0 u0Var = this.f3160c;
                if (z3) {
                    this.f3152K = false;
                    Iterator it = u0Var.d().iterator();
                    while (it.hasNext()) {
                        t0 t0Var = (t0) it.next();
                        D d3 = t0Var.f3337c;
                        if (d3.f3083J) {
                            if (this.f3159b) {
                                this.f3152K = true;
                            } else {
                                d3.f3083J = false;
                                t0Var.k();
                            }
                        }
                    }
                }
                ((HashMap) u0Var.f3342b).values().removeAll(Collections.singleton((Object) null));
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v26, resolved type: androidx.fragment.app.D} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void y(java.util.ArrayList r24, java.util.ArrayList r25, int r26, int r27) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            java.lang.Object r5 = r1.get(r3)
            androidx.fragment.app.a r5 = (androidx.fragment.app.C0248a) r5
            boolean r5 = r5.f3384o
            java.util.ArrayList r6 = r0.N
            if (r6 != 0) goto L_0x001e
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r0.N = r6
            goto L_0x0021
        L_0x001e:
            r6.clear()
        L_0x0021:
            java.util.ArrayList r6 = r0.N
            androidx.fragment.app.u0 r7 = r0.f3160c
            java.util.List r8 = r7.f()
            r6.addAll(r8)
            androidx.fragment.app.D r6 = r0.f3181y
            r9 = r3
            r10 = 0
        L_0x0030:
            r11 = 1
            if (r9 >= r4) goto L_0x0199
            java.lang.Object r13 = r1.get(r9)
            androidx.fragment.app.a r13 = (androidx.fragment.app.C0248a) r13
            java.lang.Object r14 = r2.get(r9)
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 != 0) goto L_0x014a
            java.util.ArrayList r14 = r0.N
            r12 = 0
        L_0x0048:
            java.util.ArrayList r8 = r13.f3371a
            int r15 = r8.size()
            if (r12 >= r15) goto L_0x0143
            java.lang.Object r15 = r8.get(r12)
            androidx.fragment.app.v0 r15 = (androidx.fragment.app.v0) r15
            int r3 = r15.f3347a
            if (r3 == r11) goto L_0x012e
            r11 = 2
            r17 = r5
            r5 = 9
            if (r3 == r11) goto L_0x00a9
            r11 = 3
            if (r3 == r11) goto L_0x008e
            r11 = 6
            if (r3 == r11) goto L_0x008e
            r11 = 7
            if (r3 == r11) goto L_0x0087
            r11 = 8
            if (r3 == r11) goto L_0x006f
            goto L_0x0080
        L_0x006f:
            androidx.fragment.app.v0 r3 = new androidx.fragment.app.v0
            r11 = 0
            r3.<init>(r5, r6, r11)
            r8.add(r12, r3)
            r3 = 1
            r15.f3349c = r3
            int r12 = r12 + 1
            androidx.fragment.app.D r3 = r15.f3348b
            r6 = r3
        L_0x0080:
            r20 = r9
            r19 = r10
            r5 = 1
            goto L_0x0137
        L_0x0087:
            r20 = r9
            r19 = r10
            r5 = 1
            goto L_0x0132
        L_0x008e:
            androidx.fragment.app.D r3 = r15.f3348b
            r14.remove(r3)
            androidx.fragment.app.D r3 = r15.f3348b
            if (r3 != r6) goto L_0x0080
            androidx.fragment.app.v0 r6 = new androidx.fragment.app.v0
            r6.<init>(r3, r5)
            r8.add(r12, r6)
            int r12 = r12 + 1
            r20 = r9
            r19 = r10
            r5 = 1
            r6 = 0
            goto L_0x0137
        L_0x00a9:
            androidx.fragment.app.D r3 = r15.f3348b
            int r11 = r3.f3121y
            int r18 = r14.size()
            r16 = 1
            int r18 = r18 + -1
            r5 = r18
            r18 = 0
        L_0x00b9:
            if (r5 < 0) goto L_0x0119
            java.lang.Object r20 = r14.get(r5)
            r21 = r5
            r5 = r20
            androidx.fragment.app.D r5 = (androidx.fragment.app.D) r5
            r20 = r9
            int r9 = r5.f3121y
            if (r9 != r11) goto L_0x010e
            if (r5 != r3) goto L_0x00d3
            r19 = r10
            r5 = 1
            r18 = 1
            goto L_0x0111
        L_0x00d3:
            if (r5 != r6) goto L_0x00e6
            androidx.fragment.app.v0 r6 = new androidx.fragment.app.v0
            r19 = r10
            r9 = 0
            r10 = 9
            r6.<init>(r10, r5, r9)
            r8.add(r12, r6)
            int r12 = r12 + 1
            r6 = 0
            goto L_0x00eb
        L_0x00e6:
            r19 = r10
            r9 = 0
            r10 = 9
        L_0x00eb:
            androidx.fragment.app.v0 r10 = new androidx.fragment.app.v0
            r22 = r6
            r6 = 3
            r10.<init>(r6, r5, r9)
            int r6 = r15.f3350d
            r10.f3350d = r6
            int r6 = r15.f3352f
            r10.f3352f = r6
            int r6 = r15.f3351e
            r10.f3351e = r6
            int r6 = r15.f3353g
            r10.f3353g = r6
            r8.add(r12, r10)
            r14.remove(r5)
            r5 = 1
            int r12 = r12 + r5
            r6 = r22
            goto L_0x0111
        L_0x010e:
            r19 = r10
            r5 = 1
        L_0x0111:
            int r9 = r21 + -1
            r5 = r9
            r10 = r19
            r9 = r20
            goto L_0x00b9
        L_0x0119:
            r20 = r9
            r19 = r10
            r5 = 1
            if (r18 == 0) goto L_0x0126
            r8.remove(r12)
            int r12 = r12 + -1
            goto L_0x0137
        L_0x0126:
            r15.f3347a = r5
            r15.f3349c = r5
            r14.add(r3)
            goto L_0x0137
        L_0x012e:
            r17 = r5
            goto L_0x0087
        L_0x0132:
            androidx.fragment.app.D r3 = r15.f3348b
            r14.add(r3)
        L_0x0137:
            int r12 = r12 + r5
            r3 = r26
            r5 = r17
            r10 = r19
            r9 = r20
            r11 = 1
            goto L_0x0048
        L_0x0143:
            r17 = r5
            r20 = r9
            r19 = r10
            goto L_0x0187
        L_0x014a:
            r17 = r5
            r20 = r9
            r19 = r10
            r5 = 1
            java.util.ArrayList r3 = r0.N
            java.util.ArrayList r8 = r13.f3371a
            int r9 = r8.size()
            int r9 = r9 - r5
        L_0x015a:
            if (r9 < 0) goto L_0x0187
            java.lang.Object r10 = r8.get(r9)
            androidx.fragment.app.v0 r10 = (androidx.fragment.app.v0) r10
            int r11 = r10.f3347a
            if (r11 == r5) goto L_0x017d
            r5 = 3
            if (r11 == r5) goto L_0x0177
            switch(r11) {
                case 6: goto L_0x0177;
                case 7: goto L_0x017e;
                case 8: goto L_0x0175;
                case 9: goto L_0x0172;
                case 10: goto L_0x016d;
                default: goto L_0x016c;
            }
        L_0x016c:
            goto L_0x0183
        L_0x016d:
            androidx.lifecycle.p r11 = r10.h
            r10.f3354i = r11
            goto L_0x0183
        L_0x0172:
            androidx.fragment.app.D r6 = r10.f3348b
            goto L_0x0183
        L_0x0175:
            r6 = 0
            goto L_0x0183
        L_0x0177:
            androidx.fragment.app.D r10 = r10.f3348b
            r3.add(r10)
            goto L_0x0183
        L_0x017d:
            r5 = 3
        L_0x017e:
            androidx.fragment.app.D r10 = r10.f3348b
            r3.remove(r10)
        L_0x0183:
            int r9 = r9 + -1
            r5 = 1
            goto L_0x015a
        L_0x0187:
            if (r19 != 0) goto L_0x0190
            boolean r3 = r13.f3377g
            if (r3 == 0) goto L_0x018e
            goto L_0x0190
        L_0x018e:
            r10 = 0
            goto L_0x0191
        L_0x0190:
            r10 = 1
        L_0x0191:
            int r9 = r20 + 1
            r3 = r26
            r5 = r17
            goto L_0x0030
        L_0x0199:
            r17 = r5
            r19 = r10
            java.util.ArrayList r3 = r0.N
            r3.clear()
            if (r17 != 0) goto L_0x01d8
            int r3 = r0.f3177u
            r5 = 1
            if (r3 < r5) goto L_0x01d8
            r3 = r26
        L_0x01ab:
            if (r3 >= r4) goto L_0x01d8
            java.lang.Object r5 = r1.get(r3)
            androidx.fragment.app.a r5 = (androidx.fragment.app.C0248a) r5
            java.util.ArrayList r5 = r5.f3371a
            java.util.Iterator r5 = r5.iterator()
        L_0x01b9:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x01d5
            java.lang.Object r6 = r5.next()
            androidx.fragment.app.v0 r6 = (androidx.fragment.app.v0) r6
            androidx.fragment.app.D r6 = r6.f3348b
            if (r6 == 0) goto L_0x01b9
            androidx.fragment.app.FragmentManager r8 = r6.f3116t
            if (r8 == 0) goto L_0x01b9
            androidx.fragment.app.t0 r6 = r0.f(r6)
            r7.g(r6)
            goto L_0x01b9
        L_0x01d5:
            int r3 = r3 + 1
            goto L_0x01ab
        L_0x01d8:
            r3 = r26
        L_0x01da:
            r5 = -1
            if (r3 >= r4) goto L_0x03cb
            java.lang.Object r6 = r1.get(r3)
            androidx.fragment.app.a r6 = (androidx.fragment.app.C0248a) r6
            java.lang.Object r7 = r2.get(r3)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            java.lang.String r8 = "Unknown cmd: "
            if (r7 == 0) goto L_0x02ed
            r6.d(r5)
            java.util.ArrayList r5 = r6.f3371a
            int r7 = r5.size()
            r16 = 1
            int r7 = r7 + -1
        L_0x01fe:
            if (r7 < 0) goto L_0x03c7
            java.lang.Object r9 = r5.get(r7)
            androidx.fragment.app.v0 r9 = (androidx.fragment.app.v0) r9
            androidx.fragment.app.D r10 = r9.f3348b
            if (r10 == 0) goto L_0x0255
            boolean r11 = r6.f3234s
            r10.f3110n = r11
            androidx.fragment.app.C r11 = r10.f3085L
            if (r11 != 0) goto L_0x0213
            goto L_0x021a
        L_0x0213:
            androidx.fragment.app.C r11 = r10.c()
            r12 = 1
            r11.f3053a = r12
        L_0x021a:
            int r11 = r6.f3376f
            r12 = 8194(0x2002, float:1.1482E-41)
            r13 = 4097(0x1001, float:5.741E-42)
            if (r11 == r13) goto L_0x023a
            if (r11 == r12) goto L_0x0238
            r12 = 4100(0x1004, float:5.745E-42)
            r13 = 8197(0x2005, float:1.1486E-41)
            if (r11 == r13) goto L_0x023a
            r14 = 4099(0x1003, float:5.744E-42)
            if (r11 == r14) goto L_0x0235
            if (r11 == r12) goto L_0x0232
            r12 = 0
            goto L_0x023a
        L_0x0232:
            r12 = 8197(0x2005, float:1.1486E-41)
            goto L_0x023a
        L_0x0235:
            r12 = 4099(0x1003, float:5.744E-42)
            goto L_0x023a
        L_0x0238:
            r12 = 4097(0x1001, float:5.741E-42)
        L_0x023a:
            androidx.fragment.app.C r11 = r10.f3085L
            if (r11 != 0) goto L_0x0241
            if (r12 != 0) goto L_0x0241
            goto L_0x0248
        L_0x0241:
            r10.c()
            androidx.fragment.app.C r11 = r10.f3085L
            r11.f3058f = r12
        L_0x0248:
            java.util.ArrayList r11 = r6.f3383n
            java.util.ArrayList r12 = r6.f3382m
            r10.c()
            androidx.fragment.app.C r13 = r10.f3085L
            r13.f3059g = r11
            r13.h = r12
        L_0x0255:
            int r11 = r9.f3347a
            androidx.fragment.app.FragmentManager r12 = r6.f3231p
            switch(r11) {
                case 1: goto L_0x02d7;
                case 2: goto L_0x025c;
                case 3: goto L_0x02c8;
                case 4: goto L_0x02b6;
                case 5: goto L_0x02a3;
                case 6: goto L_0x0294;
                case 7: goto L_0x0281;
                case 8: goto L_0x027c;
                case 9: goto L_0x0278;
                case 10: goto L_0x0270;
                default: goto L_0x025c;
            }
        L_0x025c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r8)
            int r3 = r9.f3347a
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0270:
            androidx.lifecycle.p r9 = r9.h
            r12.X(r10, r9)
        L_0x0275:
            r9 = 1
            goto L_0x02e9
        L_0x0278:
            r12.Y(r10)
            goto L_0x0275
        L_0x027c:
            r9 = 0
            r12.Y(r9)
            goto L_0x0275
        L_0x0281:
            int r11 = r9.f3350d
            int r13 = r9.f3351e
            int r14 = r9.f3352f
            int r9 = r9.f3353g
            r10.s(r11, r13, r14, r9)
            r9 = 1
            r12.W(r10, r9)
            r12.g(r10)
            goto L_0x0275
        L_0x0294:
            int r11 = r9.f3350d
            int r13 = r9.f3351e
            int r14 = r9.f3352f
            int r9 = r9.f3353g
            r10.s(r11, r13, r14, r9)
            r12.c(r10)
            goto L_0x0275
        L_0x02a3:
            int r11 = r9.f3350d
            int r13 = r9.f3351e
            int r14 = r9.f3352f
            int r9 = r9.f3353g
            r10.s(r11, r13, r14, r9)
            r9 = 1
            r12.W(r10, r9)
            r12.E(r10)
            goto L_0x0275
        L_0x02b6:
            int r11 = r9.f3350d
            int r13 = r9.f3351e
            int r14 = r9.f3352f
            int r9 = r9.f3353g
            r10.s(r11, r13, r14, r9)
            r12.getClass()
            a0(r10)
            goto L_0x0275
        L_0x02c8:
            int r11 = r9.f3350d
            int r13 = r9.f3351e
            int r14 = r9.f3352f
            int r9 = r9.f3353g
            r10.s(r11, r13, r14, r9)
            r12.a(r10)
            goto L_0x0275
        L_0x02d7:
            int r11 = r9.f3350d
            int r13 = r9.f3351e
            int r14 = r9.f3352f
            int r9 = r9.f3353g
            r10.s(r11, r13, r14, r9)
            r9 = 1
            r12.W(r10, r9)
            r12.Q(r10)
        L_0x02e9:
            int r7 = r7 + -1
            goto L_0x01fe
        L_0x02ed:
            r9 = 1
            r6.d(r9)
            java.util.ArrayList r5 = r6.f3371a
            int r7 = r5.size()
            r11 = 0
        L_0x02f8:
            if (r11 >= r7) goto L_0x03c7
            java.lang.Object r9 = r5.get(r11)
            androidx.fragment.app.v0 r9 = (androidx.fragment.app.v0) r9
            androidx.fragment.app.D r10 = r9.f3348b
            if (r10 == 0) goto L_0x0331
            boolean r12 = r6.f3234s
            r10.f3110n = r12
            androidx.fragment.app.C r12 = r10.f3085L
            if (r12 != 0) goto L_0x030d
            goto L_0x0314
        L_0x030d:
            androidx.fragment.app.C r12 = r10.c()
            r13 = 0
            r12.f3053a = r13
        L_0x0314:
            int r12 = r6.f3376f
            androidx.fragment.app.C r13 = r10.f3085L
            if (r13 != 0) goto L_0x031d
            if (r12 != 0) goto L_0x031d
            goto L_0x0324
        L_0x031d:
            r10.c()
            androidx.fragment.app.C r13 = r10.f3085L
            r13.f3058f = r12
        L_0x0324:
            java.util.ArrayList r12 = r6.f3382m
            java.util.ArrayList r13 = r6.f3383n
            r10.c()
            androidx.fragment.app.C r14 = r10.f3085L
            r14.f3059g = r12
            r14.h = r13
        L_0x0331:
            int r12 = r9.f3347a
            androidx.fragment.app.FragmentManager r13 = r6.f3231p
            switch(r12) {
                case 1: goto L_0x03b1;
                case 2: goto L_0x0338;
                case 3: goto L_0x03a2;
                case 4: goto L_0x0393;
                case 5: goto L_0x0380;
                case 6: goto L_0x0371;
                case 7: goto L_0x035d;
                case 8: goto L_0x0358;
                case 9: goto L_0x0353;
                case 10: goto L_0x034c;
                default: goto L_0x0338;
            }
        L_0x0338:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r8)
            int r3 = r9.f3347a
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x034c:
            androidx.lifecycle.p r9 = r9.f3354i
            r13.X(r10, r9)
            goto L_0x03c3
        L_0x0353:
            r12 = 0
            r13.Y(r12)
            goto L_0x03c3
        L_0x0358:
            r12 = 0
            r13.Y(r10)
            goto L_0x03c3
        L_0x035d:
            r12 = 0
            int r14 = r9.f3350d
            int r15 = r9.f3351e
            int r12 = r9.f3352f
            int r9 = r9.f3353g
            r10.s(r14, r15, r12, r9)
            r9 = 0
            r13.W(r10, r9)
            r13.c(r10)
            goto L_0x03c3
        L_0x0371:
            int r12 = r9.f3350d
            int r14 = r9.f3351e
            int r15 = r9.f3352f
            int r9 = r9.f3353g
            r10.s(r12, r14, r15, r9)
            r13.g(r10)
            goto L_0x03c3
        L_0x0380:
            int r12 = r9.f3350d
            int r14 = r9.f3351e
            int r15 = r9.f3352f
            int r9 = r9.f3353g
            r10.s(r12, r14, r15, r9)
            r9 = 0
            r13.W(r10, r9)
            a0(r10)
            goto L_0x03c3
        L_0x0393:
            int r12 = r9.f3350d
            int r14 = r9.f3351e
            int r15 = r9.f3352f
            int r9 = r9.f3353g
            r10.s(r12, r14, r15, r9)
            r13.E(r10)
            goto L_0x03c3
        L_0x03a2:
            int r12 = r9.f3350d
            int r14 = r9.f3351e
            int r15 = r9.f3352f
            int r9 = r9.f3353g
            r10.s(r12, r14, r15, r9)
            r13.Q(r10)
            goto L_0x03c3
        L_0x03b1:
            int r12 = r9.f3350d
            int r14 = r9.f3351e
            int r15 = r9.f3352f
            int r9 = r9.f3353g
            r10.s(r12, r14, r15, r9)
            r9 = 0
            r13.W(r10, r9)
            r13.a(r10)
        L_0x03c3:
            int r11 = r11 + 1
            goto L_0x02f8
        L_0x03c7:
            int r3 = r3 + 1
            goto L_0x01da
        L_0x03cb:
            int r3 = r4 + -1
            java.lang.Object r3 = r2.get(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r6 = r26
        L_0x03d9:
            if (r6 >= r4) goto L_0x0426
            java.lang.Object r7 = r1.get(r6)
            androidx.fragment.app.a r7 = (androidx.fragment.app.C0248a) r7
            if (r3 == 0) goto L_0x0405
            java.util.ArrayList r8 = r7.f3371a
            int r8 = r8.size()
            r16 = 1
            int r8 = r8 + -1
        L_0x03ed:
            if (r8 < 0) goto L_0x0423
            java.util.ArrayList r9 = r7.f3371a
            java.lang.Object r9 = r9.get(r8)
            androidx.fragment.app.v0 r9 = (androidx.fragment.app.v0) r9
            androidx.fragment.app.D r9 = r9.f3348b
            if (r9 == 0) goto L_0x0402
            androidx.fragment.app.t0 r9 = r0.f(r9)
            r9.k()
        L_0x0402:
            int r8 = r8 + -1
            goto L_0x03ed
        L_0x0405:
            java.util.ArrayList r7 = r7.f3371a
            java.util.Iterator r7 = r7.iterator()
        L_0x040b:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x0423
            java.lang.Object r8 = r7.next()
            androidx.fragment.app.v0 r8 = (androidx.fragment.app.v0) r8
            androidx.fragment.app.D r8 = r8.f3348b
            if (r8 == 0) goto L_0x040b
            androidx.fragment.app.t0 r8 = r0.f(r8)
            r8.k()
            goto L_0x040b
        L_0x0423:
            int r6 = r6 + 1
            goto L_0x03d9
        L_0x0426:
            int r6 = r0.f3177u
            r9 = 1
            r0.K(r6, r9)
            java.util.HashSet r6 = new java.util.HashSet
            r6.<init>()
            r7 = r26
        L_0x0433:
            if (r7 >= r4) goto L_0x0464
            java.lang.Object r8 = r1.get(r7)
            androidx.fragment.app.a r8 = (androidx.fragment.app.C0248a) r8
            java.util.ArrayList r8 = r8.f3371a
            java.util.Iterator r8 = r8.iterator()
        L_0x0441:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0461
            java.lang.Object r9 = r8.next()
            androidx.fragment.app.v0 r9 = (androidx.fragment.app.v0) r9
            androidx.fragment.app.D r9 = r9.f3348b
            if (r9 == 0) goto L_0x0441
            android.view.ViewGroup r9 = r9.f3081H
            if (r9 == 0) goto L_0x0441
            B0.s r10 = r0.D()
            androidx.fragment.app.q r9 = androidx.fragment.app.C0277q.h(r9, r10)
            r6.add(r9)
            goto L_0x0441
        L_0x0461:
            int r7 = r7 + 1
            goto L_0x0433
        L_0x0464:
            java.util.Iterator r6 = r6.iterator()
        L_0x0468:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x047d
            java.lang.Object r7 = r6.next()
            androidx.fragment.app.q r7 = (androidx.fragment.app.C0277q) r7
            r7.f3317d = r3
            r7.i()
            r7.d()
            goto L_0x0468
        L_0x047d:
            r3 = r26
        L_0x047f:
            if (r3 >= r4) goto L_0x049f
            java.lang.Object r6 = r1.get(r3)
            androidx.fragment.app.a r6 = (androidx.fragment.app.C0248a) r6
            java.lang.Object r7 = r2.get(r3)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x0499
            int r7 = r6.f3233r
            if (r7 < 0) goto L_0x0499
            r6.f3233r = r5
        L_0x0499:
            r6.runOnCommitRunnables()
            int r3 = r3 + 1
            goto L_0x047f
        L_0x049f:
            if (r19 == 0) goto L_0x04bc
            java.util.ArrayList r1 = r0.f3169m
            if (r1 == 0) goto L_0x04bc
            int r1 = r1.size()
            if (r1 > 0) goto L_0x04ac
            goto L_0x04bc
        L_0x04ac:
            java.util.ArrayList r1 = r0.f3169m
            r9 = 0
            java.lang.Object r1 = r1.get(r9)
            r1.getClass()
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
        L_0x04bc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.y(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    public final int z(String str, int i2, boolean z2) {
        ArrayList arrayList = this.f3161d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str != null || i2 >= 0) {
            int size = this.f3161d.size() - 1;
            while (size >= 0) {
                C0248a aVar = (C0248a) this.f3161d.get(size);
                if ((str != null && str.equals(aVar.h)) || (i2 >= 0 && i2 == aVar.f3233r)) {
                    break;
                }
                size--;
            }
            if (size < 0) {
                return size;
            }
            if (z2) {
                while (size > 0) {
                    C0248a aVar2 = (C0248a) this.f3161d.get(size - 1);
                    if ((str == null || !str.equals(aVar2.h)) && (i2 < 0 || i2 != aVar2.f3233r)) {
                        break;
                    }
                    size--;
                }
                return size;
            } else if (size == this.f3161d.size() - 1) {
                return -1;
            } else {
                return size + 1;
            }
        } else if (z2) {
            return 0;
        } else {
            return this.f3161d.size() - 1;
        }
    }

    public void popBackStack(String str, int i2) {
        u(new C0265i0(this, str, -1, i2), false);
    }

    public void popBackStack(int i2, int i3) {
        M(i2, i3, false);
    }
}
