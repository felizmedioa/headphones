package androidx.fragment.app;

import H.N;
import I.c;
import S.C0166x;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.I;
import androidx.lifecycle.C0295j;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0308x;
import androidx.lifecycle.C0309y;
import androidx.lifecycle.E;
import androidx.lifecycle.P;
import androidx.lifecycle.T;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;
import c.C0358j;
import g0.C0456e;
import i0.f;
import j0.C0488c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import n0.C0598c;
import n0.C0599d;
import n0.C0600e;

public class D implements ComponentCallbacks, View.OnCreateContextMenuListener, C0308x, b0, C0295j, C0599d {

    /* renamed from: Z  reason: collision with root package name */
    public static final Object f3073Z = new Object();

    /* renamed from: A  reason: collision with root package name */
    public boolean f3074A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f3075B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f3076C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f3077D;

    /* renamed from: E  reason: collision with root package name */
    public boolean f3078E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f3079F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f3080G;

    /* renamed from: H  reason: collision with root package name */
    public ViewGroup f3081H;

    /* renamed from: I  reason: collision with root package name */
    public View f3082I;

    /* renamed from: J  reason: collision with root package name */
    public boolean f3083J;

    /* renamed from: K  reason: collision with root package name */
    public boolean f3084K;

    /* renamed from: L  reason: collision with root package name */
    public C f3085L;

    /* renamed from: M  reason: collision with root package name */
    public final C0283x f3086M;
    public boolean N;

    /* renamed from: O  reason: collision with root package name */
    public boolean f3087O;

    /* renamed from: P  reason: collision with root package name */
    public String f3088P;

    /* renamed from: Q  reason: collision with root package name */
    public C0301p f3089Q;

    /* renamed from: R  reason: collision with root package name */
    public C0309y f3090R;

    /* renamed from: S  reason: collision with root package name */
    public F0 f3091S;

    /* renamed from: T  reason: collision with root package name */
    public final E f3092T;

    /* renamed from: U  reason: collision with root package name */
    public T f3093U;

    /* renamed from: V  reason: collision with root package name */
    public C0598c f3094V;

    /* renamed from: W  reason: collision with root package name */
    public final int f3095W;

    /* renamed from: X  reason: collision with root package name */
    public final ArrayList f3096X;

    /* renamed from: Y  reason: collision with root package name */
    public final C0284y f3097Y;

    /* renamed from: a  reason: collision with root package name */
    public int f3098a;

    /* renamed from: b  reason: collision with root package name */
    public Bundle f3099b;

    /* renamed from: c  reason: collision with root package name */
    public SparseArray f3100c;

    /* renamed from: d  reason: collision with root package name */
    public Bundle f3101d;

    /* renamed from: e  reason: collision with root package name */
    public Boolean f3102e;

    /* renamed from: f  reason: collision with root package name */
    public String f3103f;

    /* renamed from: g  reason: collision with root package name */
    public Bundle f3104g;
    public D h;

    /* renamed from: i  reason: collision with root package name */
    public String f3105i;

    /* renamed from: j  reason: collision with root package name */
    public int f3106j;

    /* renamed from: k  reason: collision with root package name */
    public Boolean f3107k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f3108l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f3109m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f3110n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f3111o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f3112p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f3113q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f3114r;

    /* renamed from: s  reason: collision with root package name */
    public int f3115s;

    /* renamed from: t  reason: collision with root package name */
    public FragmentManager f3116t;

    /* renamed from: u  reason: collision with root package name */
    public I.a f3117u;

    /* renamed from: v  reason: collision with root package name */
    public C0267j0 f3118v;

    /* renamed from: w  reason: collision with root package name */
    public D f3119w;

    /* renamed from: x  reason: collision with root package name */
    public int f3120x;

    /* renamed from: y  reason: collision with root package name */
    public int f3121y;

    /* renamed from: z  reason: collision with root package name */
    public String f3122z;

    public static class a extends RuntimeException {
        public a(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [androidx.fragment.app.j0, androidx.fragment.app.FragmentManager] */
    public D() {
        this.f3098a = -1;
        this.f3103f = UUID.randomUUID().toString();
        this.f3105i = null;
        this.f3107k = null;
        this.f3118v = new FragmentManager();
        this.f3079F = true;
        this.f3084K = true;
        this.f3086M = new C0283x(this);
        this.f3089Q = C0301p.f3488e;
        this.f3092T = new E();
        new AtomicInteger();
        this.f3096X = new ArrayList();
        this.f3097Y = new C0284y(this);
        h();
    }

    public final void a(boolean z2) {
        ViewGroup viewGroup;
        FragmentManager fragmentManager;
        C c3 = this.f3085L;
        if (c3 != null) {
            c3.f3072u = false;
        }
        if (this.f3082I != null && (viewGroup = this.f3081H) != null && (fragmentManager = this.f3116t) != null) {
            C0277q h2 = C0277q.h(viewGroup, fragmentManager.D());
            h2.i();
            if (z2) {
                this.f3117u.f3214c.post(new A(h2));
            } else {
                h2.d();
            }
        }
    }

    public K b() {
        return new B(this);
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [androidx.fragment.app.C, java.lang.Object] */
    public final C c() {
        if (this.f3085L == null) {
            ? obj = new Object();
            obj.f3060i = null;
            Object obj2 = f3073Z;
            obj.f3061j = obj2;
            obj.f3062k = null;
            obj.f3063l = obj2;
            obj.f3064m = null;
            obj.f3065n = obj2;
            obj.f3068q = null;
            obj.f3069r = null;
            obj.f3070s = 1.0f;
            obj.f3071t = null;
            this.f3085L = obj;
        }
        return this.f3085L;
    }

    public final FragmentManager d() {
        if (this.f3117u != null) {
            return this.f3118v;
        }
        throw new IllegalStateException(c.j("Fragment ", this, " has not been attached yet."));
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f3120x));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f3121y));
        printWriter.print(" mTag=");
        printWriter.println(this.f3122z);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f3098a);
        printWriter.print(" mWho=");
        printWriter.print(this.f3103f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f3115s);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f3108l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f3109m);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f3111o);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f3112p);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f3074A);
        printWriter.print(" mDetached=");
        printWriter.print(this.f3075B);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f3079F);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f3078E);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f3076C);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f3084K);
        if (this.f3116t != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f3116t);
        }
        if (this.f3117u != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f3117u);
        }
        if (this.f3119w != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f3119w);
        }
        if (this.f3104g != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f3104g);
        }
        if (this.f3099b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f3099b);
        }
        if (this.f3100c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f3100c);
        }
        if (this.f3101d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f3101d);
        }
        D d3 = this.h;
        if (d3 == null) {
            FragmentManager fragmentManager = this.f3116t;
            if (fragmentManager == null || (str2 = this.f3105i) == null) {
                d3 = null;
            } else {
                d3 = fragmentManager.f3160c.b(str2);
            }
        }
        if (d3 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(d3);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f3106j);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        C c3 = this.f3085L;
        int i9 = 0;
        if (c3 == null) {
            z2 = false;
        } else {
            z2 = c3.f3053a;
        }
        printWriter.println(z2);
        C c4 = this.f3085L;
        if (c4 == null) {
            i2 = 0;
        } else {
            i2 = c4.f3054b;
        }
        if (i2 != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            C c5 = this.f3085L;
            if (c5 == null) {
                i8 = 0;
            } else {
                i8 = c5.f3054b;
            }
            printWriter.println(i8);
        }
        C c6 = this.f3085L;
        if (c6 == null) {
            i3 = 0;
        } else {
            i3 = c6.f3055c;
        }
        if (i3 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            C c7 = this.f3085L;
            if (c7 == null) {
                i7 = 0;
            } else {
                i7 = c7.f3055c;
            }
            printWriter.println(i7);
        }
        C c8 = this.f3085L;
        if (c8 == null) {
            i4 = 0;
        } else {
            i4 = c8.f3056d;
        }
        if (i4 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            C c9 = this.f3085L;
            if (c9 == null) {
                i6 = 0;
            } else {
                i6 = c9.f3056d;
            }
            printWriter.println(i6);
        }
        C c10 = this.f3085L;
        if (c10 == null) {
            i5 = 0;
        } else {
            i5 = c10.f3057e;
        }
        if (i5 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            C c11 = this.f3085L;
            if (c11 != null) {
                i9 = c11.f3057e;
            }
            printWriter.println(i9);
        }
        if (this.f3081H != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f3081H);
        }
        if (this.f3082I != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f3082I);
        }
        if (e() != null) {
            new C0488c(this, getViewModelStore()).dump(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f3118v + ":");
        this.f3118v.dump(c.k(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final Context e() {
        I.a aVar = this.f3117u;
        if (aVar == null) {
            return null;
        }
        return aVar.f3213b;
    }

    public final int f() {
        C0301p pVar = this.f3089Q;
        if (pVar == C0301p.f3485b || this.f3119w == null) {
            return pVar.ordinal();
        }
        return Math.min(pVar.ordinal(), this.f3119w.f());
    }

    public final FragmentManager g() {
        FragmentManager fragmentManager = this.f3116t;
        if (fragmentManager != null) {
            return fragmentManager;
        }
        throw new IllegalStateException(c.j("Fragment ", this, " not associated with a fragment manager."));
    }

    public final i0.c getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = q().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            } else if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            } else {
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
        }
        if (application == null && FragmentManager.F(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + q().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        f fVar = new f();
        if (application != null) {
            fVar.set(X.a.f3468g, application);
        }
        fVar.set(P.f3438a, this);
        fVar.set(P.f3439b, this);
        Bundle bundle = this.f3104g;
        if (bundle != null) {
            fVar.set(P.f3440c, bundle);
        }
        return fVar;
    }

    public final Y getDefaultViewModelProviderFactory() {
        Application application;
        if (this.f3116t != null) {
            if (this.f3093U == null) {
                Context applicationContext = q().getApplicationContext();
                while (true) {
                    if (!(applicationContext instanceof ContextWrapper)) {
                        application = null;
                        break;
                    } else if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                        break;
                    } else {
                        applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                    }
                }
                if (application == null && FragmentManager.F(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + q().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                this.f3093U = new T(application, this, this.f3104g);
            }
            return this.f3093U;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public final C0302q getLifecycle() {
        return this.f3090R;
    }

    public final androidx.savedstate.a getSavedStateRegistry() {
        return this.f3094V.f6275b;
    }

    public final a0 getViewModelStore() {
        if (this.f3116t == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        } else if (f() != 1) {
            HashMap hashMap = this.f3116t.f3155O.f3306f;
            a0 a0Var = (a0) hashMap.get(this.f3103f);
            if (a0Var != null) {
                return a0Var;
            }
            a0 a0Var2 = new a0();
            hashMap.put(this.f3103f, a0Var2);
            return a0Var2;
        } else {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
    }

    public final void h() {
        this.f3090R = new C0309y(this);
        C0598c.f6273d.getClass();
        this.f3094V = C0598c.a.a(this);
        this.f3093U = null;
        ArrayList arrayList = this.f3096X;
        C0284y yVar = this.f3097Y;
        if (arrayList.contains(yVar)) {
            return;
        }
        if (this.f3098a >= 0) {
            D d3 = yVar.f3388a;
            d3.f3094V.performAttach();
            P.enableSavedStateHandles(d3);
            return;
        }
        arrayList.add(yVar);
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [androidx.fragment.app.j0, androidx.fragment.app.FragmentManager] */
    public final void i() {
        h();
        this.f3088P = this.f3103f;
        this.f3103f = UUID.randomUUID().toString();
        this.f3108l = false;
        this.f3109m = false;
        this.f3111o = false;
        this.f3112p = false;
        this.f3113q = false;
        this.f3115s = 0;
        this.f3116t = null;
        this.f3118v = new FragmentManager();
        this.f3117u = null;
        this.f3120x = 0;
        this.f3121y = 0;
        this.f3122z = null;
        this.f3074A = false;
        this.f3075B = false;
    }

    public final boolean j() {
        if (this.f3117u == null || !this.f3108l) {
            return false;
        }
        return true;
    }

    public final boolean k() {
        boolean z2;
        if (this.f3074A) {
            return true;
        }
        FragmentManager fragmentManager = this.f3116t;
        if (fragmentManager != null) {
            D d3 = this.f3119w;
            fragmentManager.getClass();
            if (d3 == null) {
                z2 = false;
            } else {
                z2 = d3.k();
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public final boolean l() {
        if (this.f3115s > 0) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        boolean z2;
        if (!this.f3079F) {
            return false;
        }
        if (this.f3116t != null) {
            D d3 = this.f3119w;
            if (d3 == null) {
                z2 = true;
            } else {
                z2 = d3.m();
            }
            if (z2) {
                return true;
            }
            return false;
        }
        return true;
    }

    public View n(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i2 = this.f3095W;
        if (i2 != 0) {
            return layoutInflater.inflate(i2, viewGroup, false);
        }
        return null;
    }

    public LayoutInflater o(Bundle bundle) {
        I.a aVar = this.f3117u;
        if (aVar != null) {
            I i2 = I.this;
            LayoutInflater cloneInContext = i2.getLayoutInflater().cloneInContext(i2);
            C0166x.setFactory2(cloneInContext, this.f3118v.f3163f);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.f3080G = true;
    }

    @Deprecated
    public void onActivityResult(int i2, int i3, Intent intent) {
        if (FragmentManager.F(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i2 + " resultCode: " + i3 + " data: " + intent);
        }
    }

    public void onAttach(Context context) {
        this.f3080G = true;
        I.a aVar = this.f3117u;
        Activity activity = aVar == null ? null : aVar.f3212a;
        if (activity != null) {
            this.f3080G = false;
            onAttach(activity);
        }
    }

    @Deprecated
    public void onAttachFragment(D d3) {
    }

    public void onConfigurationChanged(Configuration configuration) {
        this.f3080G = true;
    }

    public void onCreate(Bundle bundle) {
        Parcelable parcelable;
        this.f3080G = true;
        if (!(bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null)) {
            this.f3118v.T(parcelable);
            C0267j0 j0Var = this.f3118v;
            j0Var.f3149H = false;
            j0Var.f3150I = false;
            j0Var.f3155O.f3308i = false;
            j0Var.t(1);
        }
        C0267j0 j0Var2 = this.f3118v;
        if (j0Var2.f3177u < 1) {
            j0Var2.f3149H = false;
            j0Var2.f3150I = false;
            j0Var2.f3155O.f3308i = false;
            j0Var2.t(1);
        }
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        I i2;
        I.a aVar = this.f3117u;
        if (aVar == null) {
            i2 = null;
        } else {
            i2 = (I) aVar.f3212a;
        }
        if (i2 != null) {
            i2.onCreateContextMenu(contextMenu, view, contextMenuInfo);
            return;
        }
        throw new IllegalStateException(c.j("Fragment ", this, " not attached to an activity."));
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public void onDestroy() {
        this.f3080G = true;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    public void onDestroyView() {
        this.f3080G = true;
    }

    public void onDetach() {
        this.f3080G = true;
    }

    public void onHiddenChanged(boolean z2) {
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.f3080G = true;
        I.a aVar = this.f3117u;
        Activity activity = aVar == null ? null : aVar.f3212a;
        if (activity != null) {
            this.f3080G = false;
            onInflate(activity, attributeSet, bundle);
        }
    }

    public void onLowMemory() {
        this.f3080G = true;
    }

    public void onMultiWindowModeChanged(boolean z2) {
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPause() {
        this.f3080G = true;
    }

    public void onPictureInPictureModeChanged(boolean z2) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z2) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
    }

    public void onResume() {
        this.f3080G = true;
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
        this.f3080G = true;
    }

    public void onStop() {
        this.f3080G = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void onViewStateRestored(Bundle bundle) {
        this.f3080G = true;
    }

    public void p(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f3118v.L();
        this.f3114r = true;
        this.f3091S = new F0(this, getViewModelStore());
        View n2 = n(layoutInflater, viewGroup);
        this.f3082I = n2;
        if (n2 != null) {
            this.f3091S.b();
            c0.set(this.f3082I, this.f3091S);
            d0.set(this.f3082I, this.f3091S);
            C0600e.set(this.f3082I, this.f3091S);
            this.f3092T.setValue(this.f3091S);
        } else if (this.f3091S.f3134d == null) {
            this.f3091S = null;
        } else {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
    }

    public void postponeEnterTransition() {
        c().f3072u = true;
    }

    public final Context q() {
        Context e2 = e();
        if (e2 != null) {
            return e2;
        }
        throw new IllegalStateException(c.j("Fragment ", this, " not attached to a context."));
    }

    public final View r() {
        View view = this.f3082I;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(c.j("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i2) {
        if (this.f3117u != null) {
            FragmentManager g2 = g();
            if (g2.f3146E != null) {
                g2.f3147F.addLast(new C0257e0(this.f3103f, i2));
                g2.f3146E.launch(strArr);
                return;
            }
            g2.f3178v.onRequestPermissionsFromFragment(this, strArr, i2);
            return;
        }
        throw new IllegalStateException(c.j("Fragment ", this, " not attached to Activity"));
    }

    public final void s(int i2, int i3, int i4, int i5) {
        if (this.f3085L != null || i2 != 0 || i3 != 0 || i4 != 0 || i5 != 0) {
            c().f3054b = i2;
            c().f3055c = i3;
            c().f3056d = i4;
            c().f3057e = i5;
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z2) {
        c().f3067p = Boolean.valueOf(z2);
    }

    public void setAllowReturnTransitionOverlap(boolean z2) {
        c().f3066o = Boolean.valueOf(z2);
    }

    public void setArguments(Bundle bundle) {
        boolean z2;
        FragmentManager fragmentManager = this.f3116t;
        if (fragmentManager != null) {
            if (fragmentManager == null) {
                z2 = false;
            } else {
                z2 = fragmentManager.J();
            }
            if (z2) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
        }
        this.f3104g = bundle;
    }

    public void setEnterSharedElementCallback(N n2) {
        c().f3068q = n2;
    }

    public void setEnterTransition(Object obj) {
        c().f3060i = obj;
    }

    public void setExitSharedElementCallback(N n2) {
        c().f3069r = n2;
    }

    public void setExitTransition(Object obj) {
        c().f3062k = obj;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z2) {
        if (this.f3078E != z2) {
            this.f3078E = z2;
            if (j() && !k()) {
                this.f3117u.onSupportInvalidateOptionsMenu();
            }
        }
    }

    public void setInitialSavedState(E e2) {
        Bundle bundle;
        if (this.f3116t == null) {
            if (e2 == null || (bundle = e2.f3128a) == null) {
                bundle = null;
            }
            this.f3099b = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added");
    }

    public void setMenuVisibility(boolean z2) {
        if (this.f3079F != z2) {
            this.f3079F = z2;
            if (this.f3078E && j() && !k()) {
                this.f3117u.onSupportInvalidateOptionsMenu();
            }
        }
    }

    public void setReenterTransition(Object obj) {
        c().f3063l = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z2) {
        C0456e.onSetRetainInstanceUsage(this);
        this.f3076C = z2;
        FragmentManager fragmentManager = this.f3116t;
        if (fragmentManager == null) {
            this.f3077D = true;
        } else if (z2) {
            fragmentManager.f3155O.c(this);
        } else {
            fragmentManager.f3155O.f(this);
        }
    }

    public void setReturnTransition(Object obj) {
        c().f3061j = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        c().f3064m = obj;
    }

    public void setSharedElementReturnTransition(Object obj) {
        c().f3065n = obj;
    }

    @Deprecated
    public void setTargetFragment(D d3, int i2) {
        FragmentManager fragmentManager;
        String str;
        if (d3 != null) {
            C0456e.onSetTargetFragmentUsage(this, d3, i2);
        }
        FragmentManager fragmentManager2 = this.f3116t;
        if (d3 != null) {
            fragmentManager = d3.f3116t;
        } else {
            fragmentManager = null;
        }
        if (fragmentManager2 == null || fragmentManager == null || fragmentManager2 == fragmentManager) {
            D d4 = d3;
            while (d4 != null) {
                if (!super.equals(this)) {
                    D d5 = d4.h;
                    if (d5 != null) {
                        d4 = d5;
                    } else {
                        FragmentManager fragmentManager3 = d4.f3116t;
                        if (fragmentManager3 == null || (str = d4.f3105i) == null) {
                            d4 = null;
                        } else {
                            d4 = fragmentManager3.f3160c.b(str);
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Setting " + d3 + " as the target of " + this + " would create a target cycle");
                }
            }
            if (d3 == null) {
                this.f3105i = null;
                this.h = null;
            } else if (this.f3116t == null || d3.f3116t == null) {
                this.f3105i = null;
                this.h = d3;
            } else {
                this.f3105i = d3.f3103f;
                this.h = null;
            }
            this.f3106j = i2;
            return;
        }
        throw new IllegalArgumentException(c.j("Fragment ", d3, " must share the same FragmentManager to be set as a target fragment"));
    }

    @Deprecated
    public void setUserVisibleHint(boolean z2) {
        C0456e.onSetUserVisibleHint(this, z2);
        boolean z3 = false;
        if (!this.f3084K && z2 && this.f3098a < 5 && this.f3116t != null && j() && this.f3087O) {
            FragmentManager fragmentManager = this.f3116t;
            t0 f2 = fragmentManager.f(this);
            D d3 = f2.f3337c;
            if (d3.f3083J) {
                if (fragmentManager.f3159b) {
                    fragmentManager.f3152K = true;
                } else {
                    d3.f3083J = false;
                    f2.k();
                }
            }
        }
        this.f3084K = z2;
        if (this.f3098a < 5 && !z2) {
            z3 = true;
        }
        this.f3083J = z3;
        if (this.f3099b != null) {
            this.f3102e = Boolean.valueOf(z2);
        }
    }

    public void startActivity(@SuppressLint({"UnknownNullness"}) Intent intent) {
        startActivity(intent, (Bundle) null);
    }

    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i2) {
        startActivityForResult(intent, i2, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        Bundle bundle2 = bundle;
        if (this.f3117u != null) {
            if (FragmentManager.F(2)) {
                Log.v("FragmentManager", "Fragment " + this + " received the following in startIntentSenderForResult() requestCode: " + i2 + " IntentSender: " + intentSender + " fillInIntent: " + intent + " options: " + bundle2);
            }
            FragmentManager g2 = g();
            if (g2.f3145D != null) {
                if (bundle2 != null) {
                    if (intent == null) {
                        intent = new Intent();
                        intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
                    }
                    if (FragmentManager.F(2)) {
                        Log.v("FragmentManager", "ActivityOptions " + bundle2 + " were added to fillInIntent " + intent + " for fragment " + this);
                    }
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle2);
                }
                C0358j.a aVar = new C0358j.a(intentSender);
                aVar.f4055b = intent;
                aVar.f4057d = i4;
                aVar.f4056c = i3;
                C0358j jVar = new C0358j(aVar.f4054a, aVar.f4055b, aVar.f4056c, aVar.f4057d);
                g2.f3147F.addLast(new C0257e0(this.f3103f, i2));
                if (FragmentManager.F(2)) {
                    Log.v("FragmentManager", "Fragment " + this + "is launching an IntentSender for result ");
                }
                g2.f3145D.launch(jVar);
                return;
            }
            g2.f3178v.onStartIntentSenderFromFragment(this, intentSender, i2, intent, i3, i4, i5, bundle2);
            return;
        }
        throw new IllegalStateException(c.j("Fragment ", this, " not attached to Activity"));
    }

    public void startPostponedEnterTransition() {
        if (this.f3085L != null && c().f3072u) {
            if (this.f3117u == null) {
                c().f3072u = false;
            } else if (Looper.myLooper() != this.f3117u.f3214c.getLooper()) {
                this.f3117u.f3214c.postAtFrontOfQueue(new C0285z(this));
            } else {
                a(true);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f3103f);
        if (this.f3120x != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f3120x));
        }
        if (this.f3122z != null) {
            sb.append(" tag=");
            sb.append(this.f3122z);
        }
        sb.append(")");
        return sb.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener((View.OnCreateContextMenuListener) null);
    }

    public final void postponeEnterTransition(long j2, TimeUnit timeUnit) {
        Handler handler;
        c().f3072u = true;
        FragmentManager fragmentManager = this.f3116t;
        if (fragmentManager != null) {
            handler = fragmentManager.f3178v.f3214c;
        } else {
            handler = new Handler(Looper.getMainLooper());
        }
        C0283x xVar = this.f3086M;
        handler.removeCallbacks(xVar);
        handler.postDelayed(xVar, timeUnit.toMillis(j2));
    }

    public void startActivity(@SuppressLint({"UnknownNullness"}) Intent intent, Bundle bundle) {
        I.a aVar = this.f3117u;
        if (aVar != null) {
            aVar.onStartActivityFromFragment(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException(c.j("Fragment ", this, " not attached to Activity"));
    }

    @Deprecated
    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i2, Bundle bundle) {
        if (this.f3117u != null) {
            FragmentManager g2 = g();
            if (g2.f3144C != null) {
                g2.f3147F.addLast(new C0257e0(this.f3103f, i2));
                if (!(intent == null || bundle == null)) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
                }
                g2.f3144C.launch(intent);
                return;
            }
            g2.f3178v.onStartActivityFromFragment(this, intent, i2, bundle);
            return;
        }
        throw new IllegalStateException(c.j("Fragment ", this, " not attached to Activity"));
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.f3080G = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.f3080G = true;
    }

    public D(int i2) {
        this();
        this.f3095W = i2;
    }
}
