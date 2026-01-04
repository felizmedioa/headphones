package androidx.fragment.app;

import I.c;
import S.C0167x0;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.I;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0309y;
import androidx.lifecycle.b0;
import com.syrstore.buds3prosamsung.R;
import g0.C0456e;
import j0.C0488c;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public final class t0 {

    /* renamed from: a  reason: collision with root package name */
    public final S f3335a;

    /* renamed from: b  reason: collision with root package name */
    public final u0 f3336b;

    /* renamed from: c  reason: collision with root package name */
    public final D f3337c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3338d = false;

    /* renamed from: e  reason: collision with root package name */
    public int f3339e = -1;

    public t0(S s2, u0 u0Var, D d3) {
        this.f3335a = s2;
        this.f3336b = u0Var;
        this.f3337c = d3;
    }

    public final void a() {
        boolean F2 = FragmentManager.F(3);
        D d3 = this.f3337c;
        if (F2) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + d3);
        }
        Bundle bundle = d3.f3099b;
        d3.f3118v.L();
        d3.f3098a = 3;
        d3.f3080G = false;
        d3.onActivityCreated(bundle);
        if (d3.f3080G) {
            if (FragmentManager.F(3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + d3);
            }
            View view = d3.f3082I;
            if (view != null) {
                Bundle bundle2 = d3.f3099b;
                SparseArray sparseArray = d3.f3100c;
                if (sparseArray != null) {
                    view.restoreHierarchyState(sparseArray);
                    d3.f3100c = null;
                }
                if (d3.f3082I != null) {
                    F0 f02 = d3.f3091S;
                    f02.f3135e.performRestore(d3.f3101d);
                    d3.f3101d = null;
                }
                d3.f3080G = false;
                d3.onViewStateRestored(bundle2);
                if (!d3.f3080G) {
                    throw new M0(c.j("Fragment ", d3, " did not call through to super.onViewStateRestored()"));
                } else if (d3.f3082I != null) {
                    d3.f3091S.a(C0300o.ON_CREATE);
                }
            }
            d3.f3099b = null;
            C0267j0 j0Var = d3.f3118v;
            j0Var.f3149H = false;
            j0Var.f3150I = false;
            j0Var.f3155O.f3308i = false;
            j0Var.t(4);
            this.f3335a.a(d3, d3.f3099b, false);
            return;
        }
        throw new M0(c.j("Fragment ", d3, " did not call through to super.onActivityCreated()"));
    }

    public final void b() {
        View view;
        View view2;
        u0 u0Var = this.f3336b;
        u0Var.getClass();
        D d3 = this.f3337c;
        ViewGroup viewGroup = d3.f3081H;
        int i2 = -1;
        if (viewGroup != null) {
            ArrayList arrayList = (ArrayList) u0Var.f3341a;
            int indexOf = arrayList.indexOf(d3);
            int i3 = indexOf - 1;
            while (true) {
                if (i3 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        D d4 = (D) arrayList.get(indexOf);
                        if (d4.f3081H == viewGroup && (view = d4.f3082I) != null) {
                            i2 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    D d5 = (D) arrayList.get(i3);
                    if (d5.f3081H == viewGroup && (view2 = d5.f3082I) != null) {
                        i2 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i3--;
                }
            }
        }
        d3.f3081H.addView(d3.f3082I, i2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: androidx.fragment.app.t0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r8 = this;
            r0 = 3
            boolean r0 = androidx.fragment.app.FragmentManager.F(r0)
            androidx.fragment.app.D r1 = r8.f3337c
            if (r0 == 0) goto L_0x001c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "moveto ATTACHED: "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "FragmentManager"
            android.util.Log.d(r2, r0)
        L_0x001c:
            androidx.fragment.app.D r0 = r1.h
            r2 = 0
            java.lang.String r3 = " that does not belong to this FragmentManager!"
            java.lang.String r4 = " declared target fragment "
            androidx.fragment.app.u0 r5 = r8.f3336b
            java.lang.String r6 = "Fragment "
            if (r0 == 0) goto L_0x005e
            java.lang.String r0 = r0.f3103f
            java.lang.Cloneable r5 = r5.f3342b
            java.util.HashMap r5 = (java.util.HashMap) r5
            java.lang.Object r0 = r5.get(r0)
            androidx.fragment.app.t0 r0 = (androidx.fragment.app.t0) r0
            if (r0 == 0) goto L_0x0041
            androidx.fragment.app.D r3 = r1.h
            java.lang.String r3 = r3.f3103f
            r1.f3105i = r3
            r1.h = r2
            r2 = r0
            goto L_0x0087
        L_0x0041:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            r2.append(r1)
            r2.append(r4)
            androidx.fragment.app.D r1 = r1.h
            r2.append(r1)
            r2.append(r3)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L_0x005e:
            java.lang.String r0 = r1.f3105i
            if (r0 == 0) goto L_0x0087
            java.lang.Cloneable r2 = r5.f3342b
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.Object r0 = r2.get(r0)
            r2 = r0
            androidx.fragment.app.t0 r2 = (androidx.fragment.app.t0) r2
            if (r2 == 0) goto L_0x0070
            goto L_0x0087
        L_0x0070:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            r2.append(r1)
            r2.append(r4)
            java.lang.String r1 = r1.f3105i
            java.lang.String r1 = I.c.m(r2, r1, r3)
            r0.<init>(r1)
            throw r0
        L_0x0087:
            if (r2 == 0) goto L_0x008c
            r2.k()
        L_0x008c:
            androidx.fragment.app.FragmentManager r0 = r1.f3116t
            androidx.fragment.app.I$a r2 = r0.f3178v
            r1.f3117u = r2
            androidx.fragment.app.D r0 = r0.f3180x
            r1.f3119w = r0
            androidx.fragment.app.S r0 = r8.f3335a
            r2 = 0
            r0.g(r1, r2)
            java.util.ArrayList r3 = r1.f3096X
            java.util.Iterator r4 = r3.iterator()
        L_0x00a2:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x00b9
            java.lang.Object r5 = r4.next()
            androidx.fragment.app.y r5 = (androidx.fragment.app.C0284y) r5
            androidx.fragment.app.D r5 = r5.f3388a
            n0.c r7 = r5.f3094V
            r7.performAttach()
            androidx.lifecycle.P.enableSavedStateHandles(r5)
            goto L_0x00a2
        L_0x00b9:
            r3.clear()
            androidx.fragment.app.j0 r3 = r1.f3118v
            androidx.fragment.app.I$a r4 = r1.f3117u
            androidx.fragment.app.K r5 = r1.b()
            r3.b(r4, r5, r1)
            r1.f3098a = r2
            r1.f3080G = r2
            androidx.fragment.app.I$a r3 = r1.f3117u
            android.content.Context r3 = r3.f3213b
            r1.onAttach((android.content.Context) r3)
            boolean r3 = r1.f3080G
            if (r3 == 0) goto L_0x00ff
            androidx.fragment.app.FragmentManager r3 = r1.f3116t
            java.util.concurrent.CopyOnWriteArrayList r4 = r3.f3171o
            java.util.Iterator r4 = r4.iterator()
        L_0x00de:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x00ee
            java.lang.Object r5 = r4.next()
            androidx.fragment.app.o0 r5 = (androidx.fragment.app.o0) r5
            r5.onAttachFragment(r3, r1)
            goto L_0x00de
        L_0x00ee:
            androidx.fragment.app.j0 r3 = r1.f3118v
            r3.f3149H = r2
            r3.f3150I = r2
            androidx.fragment.app.n0 r4 = r3.f3155O
            r4.f3308i = r2
            r3.t(r2)
            r0.b(r1, r2)
            return
        L_0x00ff:
            androidx.fragment.app.M0 r0 = new androidx.fragment.app.M0
            java.lang.String r2 = " did not call through to super.onAttach()"
            java.lang.String r1 = I.c.j(r6, r1, r2)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.t0.c():void");
    }

    public final int d() {
        L0 l02;
        D d3 = this.f3337c;
        if (d3.f3116t == null) {
            return d3.f3098a;
        }
        int i2 = this.f3339e;
        int ordinal = d3.f3089Q.ordinal();
        int i3 = 0;
        if (ordinal == 1) {
            i2 = Math.min(i2, 0);
        } else if (ordinal == 2) {
            i2 = Math.min(i2, 1);
        } else if (ordinal == 3) {
            i2 = Math.min(i2, 5);
        } else if (ordinal != 4) {
            i2 = Math.min(i2, -1);
        }
        if (d3.f3111o) {
            if (d3.f3112p) {
                i2 = Math.max(this.f3339e, 2);
                View view = d3.f3082I;
                if (view != null && view.getParent() == null) {
                    i2 = Math.min(i2, 2);
                }
            } else {
                i2 = this.f3339e < 4 ? Math.min(i2, d3.f3098a) : Math.min(i2, 1);
            }
        }
        if (!d3.f3108l) {
            i2 = Math.min(i2, 1);
        }
        ViewGroup viewGroup = d3.f3081H;
        if (viewGroup != null) {
            C0277q h = C0277q.h(viewGroup, d3.g().D());
            h.getClass();
            L0 f2 = h.f(d3);
            if (f2 != null) {
                i3 = f2.f3205b;
            }
            Iterator it = h.f3316c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    l02 = null;
                    break;
                }
                l02 = (L0) it.next();
                if (l02.f3206c.equals(d3) && !l02.f3209f) {
                    break;
                }
            }
            if (l02 != null && (i3 == 0 || i3 == 1)) {
                i3 = l02.f3205b;
            }
        }
        if (i3 == 2) {
            i2 = Math.min(i2, 6);
        } else if (i3 == 3) {
            i2 = Math.max(i2, 3);
        } else if (d3.f3109m) {
            if (d3.l()) {
                i2 = Math.min(i2, 1);
            } else {
                i2 = Math.min(i2, -1);
            }
        }
        if (d3.f3083J && d3.f3098a < 5) {
            i2 = Math.min(i2, 4);
        }
        if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i2 + " for " + d3);
        }
        return i2;
    }

    public final void e() {
        Parcelable parcelable;
        boolean F2 = FragmentManager.F(3);
        D d3 = this.f3337c;
        if (F2) {
            Log.d("FragmentManager", "moveto CREATED: " + d3);
        }
        if (!d3.f3087O) {
            Bundle bundle = d3.f3099b;
            S s2 = this.f3335a;
            s2.h(d3, bundle, false);
            Bundle bundle2 = d3.f3099b;
            d3.f3118v.L();
            d3.f3098a = 1;
            d3.f3080G = false;
            d3.f3090R.addObserver(new Fragment$6(d3));
            d3.f3094V.performRestore(bundle2);
            d3.onCreate(bundle2);
            d3.f3087O = true;
            if (d3.f3080G) {
                d3.f3090R.handleLifecycleEvent(C0300o.ON_CREATE);
                s2.c(d3, d3.f3099b, false);
                return;
            }
            throw new M0(c.j("Fragment ", d3, " did not call through to super.onCreate()"));
        }
        Bundle bundle3 = d3.f3099b;
        if (!(bundle3 == null || (parcelable = bundle3.getParcelable("android:support:fragments")) == null)) {
            d3.f3118v.T(parcelable);
            C0267j0 j0Var = d3.f3118v;
            j0Var.f3149H = false;
            j0Var.f3150I = false;
            j0Var.f3155O.f3308i = false;
            j0Var.t(1);
        }
        d3.f3098a = 1;
    }

    public final void f() {
        String str;
        D d3 = this.f3337c;
        if (!d3.f3111o) {
            if (FragmentManager.F(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + d3);
            }
            LayoutInflater o2 = d3.o(d3.f3099b);
            ViewGroup viewGroup = d3.f3081H;
            if (viewGroup == null) {
                int i2 = d3.f3121y;
                if (i2 == 0) {
                    viewGroup = null;
                } else if (i2 != -1) {
                    viewGroup = (ViewGroup) d3.f3116t.f3179w.a(i2);
                    if (viewGroup == null) {
                        if (!d3.f3113q) {
                            try {
                                str = d3.q().getResources().getResourceName(d3.f3121y);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(d3.f3121y) + " (" + str + ") for fragment " + d3);
                        }
                    } else if (!(viewGroup instanceof FragmentContainerView)) {
                        C0456e.onWrongFragmentContainer(d3, viewGroup);
                    }
                } else {
                    throw new IllegalArgumentException(c.j("Cannot create fragment ", d3, " for a container view with no id"));
                }
            }
            d3.f3081H = viewGroup;
            d3.p(o2, viewGroup, d3.f3099b);
            View view = d3.f3082I;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                d3.f3082I.setTag(R.id.fragment_container_view_tag, d3);
                if (viewGroup != null) {
                    b();
                }
                if (d3.f3074A) {
                    d3.f3082I.setVisibility(8);
                }
                View view2 = d3.f3082I;
                Method method = C0167x0.f1675a;
                if (view2.isAttachedToWindow()) {
                    C0167x0.requestApplyInsets(d3.f3082I);
                } else {
                    View view3 = d3.f3082I;
                    view3.addOnAttachStateChangeListener(new s0(view3));
                }
                d3.onViewCreated(d3.f3082I, d3.f3099b);
                d3.f3118v.t(2);
                this.f3335a.m(d3, d3.f3082I, d3.f3099b, false);
                int visibility = d3.f3082I.getVisibility();
                d3.c().f3070s = d3.f3082I.getAlpha();
                if (d3.f3081H != null && visibility == 0) {
                    View findFocus = d3.f3082I.findFocus();
                    if (findFocus != null) {
                        d3.c().f3071t = findFocus;
                        if (FragmentManager.F(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + d3);
                        }
                    }
                    d3.f3082I.setAlpha(0.0f);
                }
            }
            d3.f3098a = 2;
        }
    }

    public final void g() {
        boolean z2;
        boolean z3;
        D b3;
        boolean F2 = FragmentManager.F(3);
        D d3 = this.f3337c;
        if (F2) {
            Log.d("FragmentManager", "movefrom CREATED: " + d3);
        }
        boolean z4 = true;
        if (!d3.f3109m || d3.l()) {
            z2 = false;
        } else {
            z2 = true;
        }
        u0 u0Var = this.f3336b;
        if (z2 && !d3.f3110n) {
            u0Var.i(d3.f3103f, (r0) null);
        }
        if (!z2) {
            n0 n0Var = (n0) u0Var.f3344d;
            if (n0Var.f3304d.containsKey(d3.f3103f) && n0Var.f3307g) {
                z3 = n0Var.h;
            } else {
                z3 = true;
            }
            if (!z3) {
                String str = d3.f3105i;
                if (!(str == null || (b3 = u0Var.b(str)) == null || !b3.f3076C)) {
                    d3.h = b3;
                }
                d3.f3098a = 0;
                return;
            }
        }
        I.a aVar = d3.f3117u;
        if (aVar instanceof b0) {
            z4 = ((n0) u0Var.f3344d).h;
        } else {
            Context context = aVar.f3213b;
            if (context instanceof Activity) {
                z4 = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if ((z2 && !d3.f3110n) || z4) {
            ((n0) u0Var.f3344d).d(d3);
        }
        d3.f3118v.k();
        d3.f3090R.handleLifecycleEvent(C0300o.ON_DESTROY);
        d3.f3098a = 0;
        d3.f3080G = false;
        d3.f3087O = false;
        d3.onDestroy();
        if (d3.f3080G) {
            this.f3335a.d(d3, false);
            Iterator it = u0Var.d().iterator();
            while (it.hasNext()) {
                t0 t0Var = (t0) it.next();
                if (t0Var != null) {
                    String str2 = d3.f3103f;
                    D d4 = t0Var.f3337c;
                    if (str2.equals(d4.f3105i)) {
                        d4.h = d3;
                        d4.f3105i = null;
                    }
                }
            }
            String str3 = d3.f3105i;
            if (str3 != null) {
                d3.h = u0Var.b(str3);
            }
            u0Var.h(this);
            return;
        }
        throw new M0(c.j("Fragment ", d3, " did not call through to super.onDestroy()"));
    }

    public final void h() {
        View view;
        boolean F2 = FragmentManager.F(3);
        D d3 = this.f3337c;
        if (F2) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + d3);
        }
        ViewGroup viewGroup = d3.f3081H;
        if (!(viewGroup == null || (view = d3.f3082I) == null)) {
            viewGroup.removeView(view);
        }
        d3.f3118v.t(1);
        if (d3.f3082I != null) {
            F0 f02 = d3.f3091S;
            f02.b();
            if (f02.f3134d.f3496c.a(C0301p.f3486c)) {
                d3.f3091S.a(C0300o.ON_DESTROY);
            }
        }
        d3.f3098a = 1;
        d3.f3080G = false;
        d3.onDestroyView();
        if (d3.f3080G) {
            new C0488c(d3, d3.getViewModelStore()).markForRedelivery();
            d3.f3114r = false;
            this.f3335a.n(d3, false);
            d3.f3081H = null;
            d3.f3082I = null;
            d3.f3091S = null;
            d3.f3092T.setValue((Object) null);
            d3.f3112p = false;
            return;
        }
        throw new M0(c.j("Fragment ", d3, " did not call through to super.onDestroyView()"));
    }

    /* JADX WARNING: type inference failed for: r5v7, types: [androidx.fragment.app.j0, androidx.fragment.app.FragmentManager] */
    public final void i() {
        boolean F2 = FragmentManager.F(3);
        D d3 = this.f3337c;
        if (F2) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + d3);
        }
        d3.f3098a = -1;
        d3.f3080G = false;
        d3.onDetach();
        if (d3.f3080G) {
            C0267j0 j0Var = d3.f3118v;
            if (!j0Var.f3151J) {
                j0Var.k();
                d3.f3118v = new FragmentManager();
            }
            this.f3335a.e(d3, false);
            d3.f3098a = -1;
            d3.f3117u = null;
            d3.f3119w = null;
            d3.f3116t = null;
            if (!d3.f3109m || d3.l()) {
                n0 n0Var = (n0) this.f3336b.f3344d;
                boolean z2 = true;
                if (n0Var.f3304d.containsKey(d3.f3103f) && n0Var.f3307g) {
                    z2 = n0Var.h;
                }
                if (!z2) {
                    return;
                }
            }
            if (FragmentManager.F(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + d3);
            }
            d3.i();
            return;
        }
        throw new M0(c.j("Fragment ", d3, " did not call through to super.onDetach()"));
    }

    public final void j() {
        D d3 = this.f3337c;
        if (d3.f3111o && d3.f3112p && !d3.f3114r) {
            if (FragmentManager.F(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + d3);
            }
            d3.p(d3.o(d3.f3099b), (ViewGroup) null, d3.f3099b);
            View view = d3.f3082I;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                d3.f3082I.setTag(R.id.fragment_container_view_tag, d3);
                if (d3.f3074A) {
                    d3.f3082I.setVisibility(8);
                }
                d3.onViewCreated(d3.f3082I, d3.f3099b);
                d3.f3118v.t(2);
                this.f3335a.m(d3, d3.f3082I, d3.f3099b, false);
                d3.f3098a = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z2 = this.f3338d;
        D d3 = this.f3337c;
        if (!z2) {
            try {
                this.f3338d = true;
                boolean z3 = false;
                while (true) {
                    int d4 = d();
                    int i2 = d3.f3098a;
                    u0 u0Var = this.f3336b;
                    if (d4 != i2) {
                        if (d4 <= i2) {
                            switch (i2 - 1) {
                                case -1:
                                    i();
                                    break;
                                case 0:
                                    if (d3.f3110n) {
                                        if (((r0) ((HashMap) u0Var.f3343c).get(d3.f3103f)) == null) {
                                            p();
                                        }
                                    }
                                    g();
                                    break;
                                case 1:
                                    h();
                                    d3.f3098a = 1;
                                    break;
                                case 2:
                                    d3.f3112p = false;
                                    d3.f3098a = 2;
                                    break;
                                case 3:
                                    if (FragmentManager.F(3)) {
                                        Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + d3);
                                    }
                                    if (d3.f3110n) {
                                        p();
                                    } else if (d3.f3082I != null && d3.f3100c == null) {
                                        q();
                                    }
                                    if (!(d3.f3082I == null || (viewGroup2 = d3.f3081H) == null)) {
                                        C0277q h = C0277q.h(viewGroup2, d3.g().D());
                                        h.getClass();
                                        if (FragmentManager.F(2)) {
                                            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + d3);
                                        }
                                        h.b(1, 3, this);
                                    }
                                    d3.f3098a = 3;
                                    break;
                                case 4:
                                    s();
                                    break;
                                case 5:
                                    d3.f3098a = 5;
                                    break;
                                case 6:
                                    l();
                                    break;
                            }
                        } else {
                            switch (i2 + 1) {
                                case 0:
                                    c();
                                    break;
                                case 1:
                                    e();
                                    break;
                                case 2:
                                    j();
                                    f();
                                    break;
                                case 3:
                                    a();
                                    break;
                                case 4:
                                    if (!(d3.f3082I == null || (viewGroup3 = d3.f3081H) == null)) {
                                        C0277q h2 = C0277q.h(viewGroup3, d3.g().D());
                                        int b3 = c.b(d3.f3082I.getVisibility());
                                        h2.getClass();
                                        if (FragmentManager.F(2)) {
                                            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + d3);
                                        }
                                        h2.b(b3, 2, this);
                                    }
                                    d3.f3098a = 4;
                                    break;
                                case 5:
                                    r();
                                    break;
                                case 6:
                                    d3.f3098a = 6;
                                    break;
                                case 7:
                                    n();
                                    break;
                            }
                        }
                        z3 = true;
                    } else {
                        if (!z3 && i2 == -1 && d3.f3109m && !d3.l() && !d3.f3110n) {
                            if (FragmentManager.F(3)) {
                                Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + d3);
                            }
                            ((n0) u0Var.f3344d).d(d3);
                            u0Var.h(this);
                            if (FragmentManager.F(3)) {
                                Log.d("FragmentManager", "initState called for fragment: " + d3);
                            }
                            d3.i();
                        }
                        if (d3.N) {
                            if (!(d3.f3082I == null || (viewGroup = d3.f3081H) == null)) {
                                C0277q h3 = C0277q.h(viewGroup, d3.g().D());
                                if (d3.f3074A) {
                                    h3.getClass();
                                    if (FragmentManager.F(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + d3);
                                    }
                                    h3.b(3, 1, this);
                                } else {
                                    h3.getClass();
                                    if (FragmentManager.F(2)) {
                                        Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + d3);
                                    }
                                    h3.b(2, 1, this);
                                }
                            }
                            FragmentManager fragmentManager = d3.f3116t;
                            if (fragmentManager != null && d3.f3108l && FragmentManager.G(d3)) {
                                fragmentManager.f3148G = true;
                            }
                            d3.N = false;
                            d3.onHiddenChanged(d3.f3074A);
                            d3.f3118v.n();
                        }
                        this.f3338d = false;
                        return;
                    }
                }
            } catch (Throwable th) {
                this.f3338d = false;
                throw th;
            }
        } else if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + d3);
        }
    }

    public final void l() {
        boolean F2 = FragmentManager.F(3);
        D d3 = this.f3337c;
        if (F2) {
            Log.d("FragmentManager", "movefrom RESUMED: " + d3);
        }
        d3.f3118v.t(5);
        if (d3.f3082I != null) {
            d3.f3091S.a(C0300o.ON_PAUSE);
        }
        d3.f3090R.handleLifecycleEvent(C0300o.ON_PAUSE);
        d3.f3098a = 6;
        d3.f3080G = false;
        d3.onPause();
        if (d3.f3080G) {
            this.f3335a.f(d3, false);
            return;
        }
        throw new M0(c.j("Fragment ", d3, " did not call through to super.onPause()"));
    }

    public final void m(ClassLoader classLoader) {
        D d3 = this.f3337c;
        Bundle bundle = d3.f3099b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            d3.f3100c = d3.f3099b.getSparseParcelableArray("android:view_state");
            d3.f3101d = d3.f3099b.getBundle("android:view_registry_state");
            d3.f3105i = d3.f3099b.getString("android:target_state");
            if (d3.f3105i != null) {
                d3.f3106j = d3.f3099b.getInt("android:target_req_state", 0);
            }
            Boolean bool = d3.f3102e;
            if (bool != null) {
                d3.f3084K = bool.booleanValue();
                d3.f3102e = null;
            } else {
                d3.f3084K = d3.f3099b.getBoolean("android:user_visible_hint", true);
            }
            if (!d3.f3084K) {
                d3.f3083J = true;
            }
        }
    }

    public final void n() {
        View view;
        String str;
        boolean F2 = FragmentManager.F(3);
        D d3 = this.f3337c;
        if (F2) {
            Log.d("FragmentManager", "moveto RESUMED: " + d3);
        }
        C c3 = d3.f3085L;
        if (c3 == null) {
            view = null;
        } else {
            view = c3.f3071t;
        }
        if (view != null) {
            if (view != d3.f3082I) {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent == null) {
                        break;
                    } else if (parent == d3.f3082I) {
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
            }
            boolean requestFocus = view.requestFocus();
            if (FragmentManager.F(2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(view);
                sb.append(" ");
                if (requestFocus) {
                    str = "succeeded";
                } else {
                    str = "failed";
                }
                sb.append(str);
                sb.append(" on Fragment ");
                sb.append(d3);
                sb.append(" resulting in focused view ");
                sb.append(d3.f3082I.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        d3.c().f3071t = null;
        d3.f3118v.L();
        d3.f3118v.w(true);
        d3.f3098a = 7;
        d3.f3080G = false;
        d3.onResume();
        if (d3.f3080G) {
            C0309y yVar = d3.f3090R;
            C0300o oVar = C0300o.ON_RESUME;
            yVar.handleLifecycleEvent(oVar);
            if (d3.f3082I != null) {
                d3.f3091S.a(oVar);
            }
            C0267j0 j0Var = d3.f3118v;
            j0Var.f3149H = false;
            j0Var.f3150I = false;
            j0Var.f3155O.f3308i = false;
            j0Var.t(7);
            this.f3335a.i(d3, false);
            d3.f3099b = null;
            d3.f3100c = null;
            d3.f3101d = null;
            return;
        }
        throw new M0(c.j("Fragment ", d3, " did not call through to super.onResume()"));
    }

    public final Bundle o() {
        Bundle bundle = new Bundle();
        D d3 = this.f3337c;
        d3.onSaveInstanceState(bundle);
        d3.f3094V.performSave(bundle);
        bundle.putParcelable("android:support:fragments", d3.f3118v.U());
        this.f3335a.j(d3, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (d3.f3082I != null) {
            q();
        }
        if (d3.f3100c != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", d3.f3100c);
        }
        if (d3.f3101d != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", d3.f3101d);
        }
        if (!d3.f3084K) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", d3.f3084K);
        }
        return bundle;
    }

    public final void p() {
        D d3 = this.f3337c;
        r0 r0Var = new r0(d3);
        if (d3.f3098a <= -1 || r0Var.f3331m != null) {
            r0Var.f3331m = d3.f3099b;
        } else {
            Bundle o2 = o();
            r0Var.f3331m = o2;
            if (d3.f3105i != null) {
                if (o2 == null) {
                    r0Var.f3331m = new Bundle();
                }
                r0Var.f3331m.putString("android:target_state", d3.f3105i);
                int i2 = d3.f3106j;
                if (i2 != 0) {
                    r0Var.f3331m.putInt("android:target_req_state", i2);
                }
            }
        }
        this.f3336b.i(d3.f3103f, r0Var);
    }

    public final void q() {
        D d3 = this.f3337c;
        if (d3.f3082I != null) {
            if (FragmentManager.F(2)) {
                Log.v("FragmentManager", "Saving view state for fragment " + d3 + " with view " + d3.f3082I);
            }
            SparseArray sparseArray = new SparseArray();
            d3.f3082I.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                d3.f3100c = sparseArray;
            }
            Bundle bundle = new Bundle();
            d3.f3091S.f3135e.performSave(bundle);
            if (!bundle.isEmpty()) {
                d3.f3101d = bundle;
            }
        }
    }

    public final void r() {
        boolean F2 = FragmentManager.F(3);
        D d3 = this.f3337c;
        if (F2) {
            Log.d("FragmentManager", "moveto STARTED: " + d3);
        }
        d3.f3118v.L();
        d3.f3118v.w(true);
        d3.f3098a = 5;
        d3.f3080G = false;
        d3.onStart();
        if (d3.f3080G) {
            C0309y yVar = d3.f3090R;
            C0300o oVar = C0300o.ON_START;
            yVar.handleLifecycleEvent(oVar);
            if (d3.f3082I != null) {
                d3.f3091S.a(oVar);
            }
            C0267j0 j0Var = d3.f3118v;
            j0Var.f3149H = false;
            j0Var.f3150I = false;
            j0Var.f3155O.f3308i = false;
            j0Var.t(5);
            this.f3335a.k(d3, false);
            return;
        }
        throw new M0(c.j("Fragment ", d3, " did not call through to super.onStart()"));
    }

    public final void s() {
        boolean F2 = FragmentManager.F(3);
        D d3 = this.f3337c;
        if (F2) {
            Log.d("FragmentManager", "movefrom STARTED: " + d3);
        }
        C0267j0 j0Var = d3.f3118v;
        j0Var.f3150I = true;
        j0Var.f3155O.f3308i = true;
        j0Var.t(4);
        if (d3.f3082I != null) {
            d3.f3091S.a(C0300o.ON_STOP);
        }
        d3.f3090R.handleLifecycleEvent(C0300o.ON_STOP);
        d3.f3098a = 4;
        d3.f3080G = false;
        d3.onStop();
        if (d3.f3080G) {
            this.f3335a.l(d3, false);
            return;
        }
        throw new M0(c.j("Fragment ", d3, " did not call through to super.onStop()"));
    }

    public t0(S s2, u0 u0Var, ClassLoader classLoader, M m2, r0 r0Var) {
        this.f3335a = s2;
        this.f3336b = u0Var;
        D a3 = r0Var.a(m2, classLoader);
        this.f3337c = a3;
        if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a3);
        }
    }

    public t0(S s2, u0 u0Var, D d3, r0 r0Var) {
        this.f3335a = s2;
        this.f3336b = u0Var;
        this.f3337c = d3;
        d3.f3100c = null;
        d3.f3101d = null;
        d3.f3115s = 0;
        d3.f3112p = false;
        d3.f3108l = false;
        D d4 = d3.h;
        d3.f3105i = d4 != null ? d4.f3103f : null;
        d3.h = null;
        Bundle bundle = r0Var.f3331m;
        if (bundle != null) {
            d3.f3099b = bundle;
        } else {
            d3.f3099b = new Bundle();
        }
    }
}
