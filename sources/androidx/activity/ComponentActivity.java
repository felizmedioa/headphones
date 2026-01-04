package androidx.activity;

import A1.C0019d;
import F1.d;
import F1.e;
import H.H;
import H.I;
import H.J;
import H.K;
import H.L;
import H.s;
import H.t;
import I.j;
import I.k;
import Q1.g;
import Q1.l;
import S.A;
import S.C;
import S.E;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.C0295j;
import androidx.lifecycle.C0300o;
import androidx.lifecycle.C0301p;
import androidx.lifecycle.C0302q;
import androidx.lifecycle.C0306v;
import androidx.lifecycle.C0308x;
import androidx.lifecycle.C0309y;
import androidx.lifecycle.M;
import androidx.lifecycle.P;
import androidx.lifecycle.W;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.d0;
import b.C0336a;
import b.C0337b;
import b.C0338c;
import c.C0350b;
import c.C0351c;
import c.C0352d;
import c.C0353e;
import c.C0355g;
import c.C0357i;
import d.C0383a;
import i0.f;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import n0.C0598c;
import n0.C0599d;
import n0.C0600e;
import p0.C0633a;

public class ComponentActivity extends s implements C0336a, b0, C0295j, C0599d, D, C0357i, j, k, I, H, J, K, A, p {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final a Companion = new a((g) null);

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f2157a = 0;
    private a0 _viewModelStore;
    private final C0353e activityResultRegistry;
    private int contentLayoutId;
    private final C0337b contextAwareHelper;
    private final d defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final d fullyDrawnReporter$delegate;
    private final E menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;
    private final d onBackPressedDispatcher$delegate;
    private final CopyOnWriteArrayList<R.a> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<R.a> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<R.a> onNewIntentListeners;
    private final CopyOnWriteArrayList<R.a> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<R.a> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    /* access modifiers changed from: private */
    public final i reportFullyDrawnExecutor;
    private final C0598c savedStateRegistryController;

    public static final class a {
        public a(g gVar) {
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public Object f2159a;

        /* renamed from: b  reason: collision with root package name */
        public a0 f2160b;

        public final void setCustom(Object obj) {
            this.f2159a = obj;
        }

        public final void setViewModelStore(a0 a0Var) {
            this.f2160b = a0Var;
        }
    }

    public final class c implements i, ViewTreeObserver.OnDrawListener, Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final long f2161a = (SystemClock.uptimeMillis() + ((long) 10000));

        /* renamed from: b  reason: collision with root package name */
        public Runnable f2162b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f2163c;

        public c() {
        }

        public void activityDestroyed() {
            ComponentActivity componentActivity = ComponentActivity.this;
            componentActivity.getWindow().getDecorView().removeCallbacks(this);
            componentActivity.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        public void execute(Runnable runnable) {
            l.checkNotNullParameter(runnable, "runnable");
            this.f2162b = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            l.checkNotNullExpressionValue(decorView, "window.decorView");
            if (!this.f2163c) {
                decorView.postOnAnimation(new C0019d(4, this));
            } else if (l.a(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        public void onDraw() {
            boolean z2;
            Runnable runnable = this.f2162b;
            if (runnable != null) {
                runnable.run();
                this.f2162b = null;
                o fullyDrawnReporter = ComponentActivity.this.getFullyDrawnReporter();
                synchronized (fullyDrawnReporter.f2208c) {
                    z2 = fullyDrawnReporter.f2211f;
                }
                if (z2) {
                    this.f2163c = false;
                    ComponentActivity.this.getWindow().getDecorView().post(this);
                }
            } else if (SystemClock.uptimeMillis() > this.f2161a) {
                this.f2163c = false;
                ComponentActivity.this.getWindow().getDecorView().post(this);
            }
        }

        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        public final void setCurrentRunnable(Runnable runnable) {
            this.f2162b = runnable;
        }

        public final void setOnDrawScheduled(boolean z2) {
            this.f2163c = z2;
        }

        public void viewCreated(View view) {
            l.checkNotNullParameter(view, "view");
            if (!this.f2163c) {
                this.f2163c = true;
                view.getViewTreeObserver().addOnDrawListener(this);
            }
        }
    }

    public ComponentActivity() {
        this.contextAwareHelper = new C0337b();
        this.menuHostHelper = new E(new C0233d(this, 0));
        C0598c.f6273d.getClass();
        C0598c a3 = C0598c.a.a(this);
        this.savedStateRegistryController = a3;
        this.reportFullyDrawnExecutor = new c();
        this.fullyDrawnReporter$delegate = e.a(new l(this, 1));
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new k(this);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        if (getLifecycle() != null) {
            getLifecycle().addObserver(new C0234e(0, this));
            getLifecycle().addObserver(new C0234e(1, this));
            getLifecycle().addObserver(new C0306v(this) {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ ComponentActivity f2158a;

                {
                    this.f2158a = r1;
                }

                public void onStateChanged(C0308x xVar, C0300o oVar) {
                    l.checkNotNullParameter(xVar, "source");
                    l.checkNotNullParameter(oVar, "event");
                    ComponentActivity componentActivity = this.f2158a;
                    ComponentActivity.access$ensureViewModelStore(componentActivity);
                    componentActivity.getLifecycle().removeObserver(this);
                }
            });
            a3.performAttach();
            P.enableSavedStateHandles(this);
            if (Build.VERSION.SDK_INT <= 23) {
                getLifecycle().addObserver(new ImmLeaksCleaner(this));
            }
            getSavedStateRegistry().registerSavedStateProvider(ACTIVITY_RESULT_TAG, new C0235f(0, this));
            addOnContextAvailableListener(new g(this));
            this.defaultViewModelProviderFactory$delegate = e.a(new l(this, 0));
            this.onBackPressedDispatcher$delegate = e.a(new l(this, 2));
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    public static void a(ComponentActivity componentActivity, Context context) {
        l.checkNotNullParameter(context, "it");
        Bundle a3 = componentActivity.getSavedStateRegistry().a(ACTIVITY_RESULT_TAG);
        if (a3 != null) {
            componentActivity.activityResultRegistry.onRestoreInstanceState(a3);
        }
    }

    public static final void access$addObserverForBackInvoker(ComponentActivity componentActivity, OnBackPressedDispatcher onBackPressedDispatcher) {
        componentActivity.getLifecycle().addObserver(new C(1, onBackPressedDispatcher, componentActivity));
    }

    public static final void access$ensureViewModelStore(ComponentActivity componentActivity) {
        if (componentActivity._viewModelStore == null) {
            b bVar = (b) componentActivity.getLastNonConfigurationInstance();
            if (bVar != null) {
                componentActivity._viewModelStore = bVar.f2160b;
            }
            if (componentActivity._viewModelStore == null) {
                componentActivity._viewModelStore = new a0();
            }
        }
    }

    public static void b(ComponentActivity componentActivity, C0308x xVar, C0300o oVar) {
        l.checkNotNullParameter(xVar, "<anonymous parameter 0>");
        l.checkNotNullParameter(oVar, "event");
        if (oVar == C0300o.ON_DESTROY) {
            componentActivity.contextAwareHelper.clearAvailableContext();
            if (!componentActivity.isChangingConfigurations()) {
                componentActivity.getViewModelStore().clear();
            }
            componentActivity.reportFullyDrawnExecutor.activityDestroyed();
        }
    }

    public static Bundle c(ComponentActivity componentActivity) {
        Bundle bundle = new Bundle();
        componentActivity.activityResultRegistry.onSaveInstanceState(bundle);
        return bundle;
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        i iVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        l.checkNotNullExpressionValue(decorView, "window.decorView");
        iVar.viewCreated(decorView);
        super.addContentView(view, layoutParams);
    }

    public void addMenuProvider(S.I i2) {
        l.checkNotNullParameter(i2, "provider");
        this.menuHostHelper.addMenuProvider(i2);
    }

    public final void addOnConfigurationChangedListener(R.a aVar) {
        l.checkNotNullParameter(aVar, "listener");
        this.onConfigurationChangedListeners.add(aVar);
    }

    public final void addOnContextAvailableListener(C0338c cVar) {
        l.checkNotNullParameter(cVar, "listener");
        this.contextAwareHelper.addOnContextAvailableListener(cVar);
    }

    public final void addOnMultiWindowModeChangedListener(R.a aVar) {
        l.checkNotNullParameter(aVar, "listener");
        this.onMultiWindowModeChangedListeners.add(aVar);
    }

    public final void addOnNewIntentListener(R.a aVar) {
        l.checkNotNullParameter(aVar, "listener");
        this.onNewIntentListeners.add(aVar);
    }

    public final void addOnPictureInPictureModeChangedListener(R.a aVar) {
        l.checkNotNullParameter(aVar, "listener");
        this.onPictureInPictureModeChangedListeners.add(aVar);
    }

    public final void addOnTrimMemoryListener(R.a aVar) {
        l.checkNotNullParameter(aVar, "listener");
        this.onTrimMemoryListeners.add(aVar);
    }

    public final void addOnUserLeaveHintListener(Runnable runnable) {
        l.checkNotNullParameter(runnable, "listener");
        this.onUserLeaveHintListeners.add(runnable);
    }

    public final C0353e getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    public i0.c getDefaultViewModelCreationExtras() {
        Bundle bundle = null;
        f fVar = new f((i0.c) null, 1, (g) null);
        if (getApplication() != null) {
            W w2 = X.a.f3468g;
            Application application = getApplication();
            l.checkNotNullExpressionValue(application, "application");
            fVar.set(w2, application);
        }
        fVar.set(P.f3438a, this);
        fVar.set(P.f3439b, this);
        Intent intent = getIntent();
        if (intent != null) {
            bundle = intent.getExtras();
        }
        if (bundle != null) {
            fVar.set(P.f3440c, bundle);
        }
        return fVar;
    }

    public Y getDefaultViewModelProviderFactory() {
        return (Y) ((F1.l) this.defaultViewModelProviderFactory$delegate).a();
    }

    public o getFullyDrawnReporter() {
        return (o) ((F1.l) this.fullyDrawnReporter$delegate).a();
    }

    public Object getLastCustomNonConfigurationInstance() {
        b bVar = (b) getLastNonConfigurationInstance();
        if (bVar != null) {
            return bVar.f2159a;
        }
        return null;
    }

    public C0302q getLifecycle() {
        return super.getLifecycle();
    }

    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return (OnBackPressedDispatcher) ((F1.l) this.onBackPressedDispatcher$delegate).a();
    }

    public final androidx.savedstate.a getSavedStateRegistry() {
        return this.savedStateRegistryController.f6275b;
    }

    public a0 getViewModelStore() {
        if (getApplication() != null) {
            if (this._viewModelStore == null) {
                b bVar = (b) getLastNonConfigurationInstance();
                if (bVar != null) {
                    this._viewModelStore = bVar.f2160b;
                }
                if (this._viewModelStore == null) {
                    this._viewModelStore = new a0();
                }
            }
            a0 a0Var = this._viewModelStore;
            l.checkNotNull(a0Var);
            return a0Var;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        l.checkNotNullExpressionValue(decorView, "window.decorView");
        c0.set(decorView, this);
        View decorView2 = getWindow().getDecorView();
        l.checkNotNullExpressionValue(decorView2, "window.decorView");
        d0.set(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        l.checkNotNullExpressionValue(decorView3, "window.decorView");
        C0600e.set(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        l.checkNotNullExpressionValue(decorView4, "window.decorView");
        F.set(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        l.checkNotNullExpressionValue(decorView5, "window.decorView");
        E.set(decorView5, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    public void onActivityResult(int i2, int i3, Intent intent) {
        if (!this.activityResultRegistry.a(i2, i3, intent)) {
            super.onActivityResult(i2, i3, intent);
        }
    }

    public void onBackPressed() {
        getOnBackPressedDispatcher().onBackPressed();
    }

    public void onConfigurationChanged(Configuration configuration) {
        l.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator<R.a> it = this.onConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.performRestore(bundle);
        this.contextAwareHelper.dispatchOnContextAvailable(this);
        super.onCreate(bundle);
        M.f3428b.injectIfNeededIn(this);
        int i2 = this.contentLayoutId;
        if (i2 != 0) {
            setContentView(i2);
        }
    }

    public boolean onCreatePanelMenu(int i2, Menu menu) {
        l.checkNotNullParameter(menu, "menu");
        if (i2 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i2, menu);
        this.menuHostHelper.onCreateMenu(menu, getMenuInflater());
        return true;
    }

    public boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        l.checkNotNullParameter(menuItem, "item");
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 0) {
            return this.menuHostHelper.a();
        }
        return false;
    }

    public void onMultiWindowModeChanged(boolean z2) {
        if (!this.dispatchingOnMultiWindowModeChanged) {
            Iterator<R.a> it = this.onMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new t(z2));
            }
        }
    }

    public void onNewIntent(Intent intent) {
        l.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Iterator<R.a> it = this.onNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    public void onPanelClosed(int i2, Menu menu) {
        l.checkNotNullParameter(menu, "menu");
        this.menuHostHelper.onMenuClosed(menu);
        super.onPanelClosed(i2, menu);
    }

    public void onPictureInPictureModeChanged(boolean z2) {
        if (!this.dispatchingOnPictureInPictureModeChanged) {
            Iterator<R.a> it = this.onPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new L(z2));
            }
        }
    }

    public boolean onPreparePanel(int i2, View view, Menu menu) {
        l.checkNotNullParameter(menu, "menu");
        if (i2 != 0) {
            return true;
        }
        super.onPreparePanel(i2, view, menu);
        this.menuHostHelper.onPrepareMenu(menu);
        return true;
    }

    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        l.checkNotNullParameter(strArr, "permissions");
        l.checkNotNullParameter(iArr, "grantResults");
        if (!this.activityResultRegistry.a(i2, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) && Build.VERSION.SDK_INT >= 23) {
            super.onRequestPermissionsResult(i2, strArr, iArr);
        }
    }

    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    public final Object onRetainNonConfigurationInstance() {
        b bVar;
        Object onRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        a0 a0Var = this._viewModelStore;
        if (a0Var == null && (bVar = (b) getLastNonConfigurationInstance()) != null) {
            a0Var = bVar.f2160b;
        }
        if (a0Var == null && onRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        b bVar2 = new b();
        bVar2.setCustom(onRetainCustomNonConfigurationInstance);
        bVar2.setViewModelStore(a0Var);
        return bVar2;
    }

    public void onSaveInstanceState(Bundle bundle) {
        l.checkNotNullParameter(bundle, "outState");
        if (getLifecycle() instanceof C0309y) {
            C0302q lifecycle = getLifecycle();
            l.checkNotNull(lifecycle, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((C0309y) lifecycle).setCurrentState(C0301p.f3486c);
        }
        super.onSaveInstanceState(bundle);
        this.savedStateRegistryController.performSave(bundle);
    }

    public void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        Iterator<R.a> it = this.onTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i2));
        }
    }

    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.f3954b;
    }

    public final <I, O> C0351c registerForActivityResult(C0383a aVar, C0353e eVar, C0350b bVar) {
        l.checkNotNullParameter(aVar, "contract");
        l.checkNotNullParameter(eVar, "registry");
        l.checkNotNullParameter(bVar, "callback");
        String str = "activity_rq#" + this.nextLocalRequestCode.getAndIncrement();
        eVar.getClass();
        l.checkNotNullParameter(str, "key");
        l.checkNotNullParameter(this, "lifecycleOwner");
        l.checkNotNullParameter(aVar, "contract");
        l.checkNotNullParameter(bVar, "callback");
        C0302q lifecycle = getLifecycle();
        if (!lifecycle.a().a(C0301p.f3487d)) {
            eVar.c(str);
            LinkedHashMap linkedHashMap = eVar.f4034c;
            C0353e.c cVar = (C0353e.c) linkedHashMap.get(str);
            if (cVar == null) {
                cVar = new C0353e.c(lifecycle);
            }
            cVar.addObserver(new C0352d(eVar, str, bVar, aVar));
            linkedHashMap.put(str, cVar);
            return new C0355g(eVar, str, aVar);
        }
        throw new IllegalStateException(("LifecycleOwner " + this + " is attempting to register while current state is " + lifecycle.a() + ". LifecycleOwners must call register before they are STARTED.").toString());
    }

    public void removeMenuProvider(S.I i2) {
        l.checkNotNullParameter(i2, "provider");
        this.menuHostHelper.removeMenuProvider(i2);
    }

    public final void removeOnConfigurationChangedListener(R.a aVar) {
        l.checkNotNullParameter(aVar, "listener");
        this.onConfigurationChangedListeners.remove(aVar);
    }

    public final void removeOnContextAvailableListener(C0338c cVar) {
        l.checkNotNullParameter(cVar, "listener");
        this.contextAwareHelper.removeOnContextAvailableListener(cVar);
    }

    public final void removeOnMultiWindowModeChangedListener(R.a aVar) {
        l.checkNotNullParameter(aVar, "listener");
        this.onMultiWindowModeChangedListeners.remove(aVar);
    }

    public final void removeOnNewIntentListener(R.a aVar) {
        l.checkNotNullParameter(aVar, "listener");
        this.onNewIntentListeners.remove(aVar);
    }

    public final void removeOnPictureInPictureModeChangedListener(R.a aVar) {
        l.checkNotNullParameter(aVar, "listener");
        this.onPictureInPictureModeChangedListeners.remove(aVar);
    }

    public final void removeOnTrimMemoryListener(R.a aVar) {
        l.checkNotNullParameter(aVar, "listener");
        this.onTrimMemoryListeners.remove(aVar);
    }

    public final void removeOnUserLeaveHintListener(Runnable runnable) {
        l.checkNotNullParameter(runnable, "listener");
        this.onUserLeaveHintListeners.remove(runnable);
    }

    public void reportFullyDrawn() {
        try {
            if (C0633a.b()) {
                C0633a.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            getFullyDrawnReporter().fullyDrawnReported();
            C0633a.endSection();
        } catch (Throwable th) {
            C0633a.endSection();
            throw th;
        }
    }

    public void setContentView(int i2) {
        initializeViewTreeOwners();
        i iVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        l.checkNotNullExpressionValue(decorView, "window.decorView");
        iVar.viewCreated(decorView);
        super.setContentView(i2);
    }

    public void startActivityForResult(Intent intent, int i2) {
        l.checkNotNullParameter(intent, "intent");
        super.startActivityForResult(intent, i2);
    }

    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5) {
        l.checkNotNullParameter(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
    }

    public void addMenuProvider(S.I i2, C0308x xVar) {
        l.checkNotNullParameter(i2, "provider");
        l.checkNotNullParameter(xVar, "owner");
        this.menuHostHelper.addMenuProvider(i2, xVar);
    }

    public void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        l.checkNotNullParameter(intent, "intent");
        super.startActivityForResult(intent, i2, bundle);
    }

    public void startIntentSenderForResult(IntentSender intentSender, int i2, Intent intent, int i3, int i4, int i5, Bundle bundle) {
        l.checkNotNullParameter(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(S.I i2, C0308x xVar, C0301p pVar) {
        l.checkNotNullParameter(i2, "provider");
        l.checkNotNullParameter(xVar, "owner");
        l.checkNotNullParameter(pVar, "state");
        this.menuHostHelper.addMenuProvider(i2, xVar, pVar);
    }

    /* JADX INFO: finally extract failed */
    public void onMultiWindowModeChanged(boolean z2, Configuration configuration) {
        l.checkNotNullParameter(configuration, "newConfig");
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z2, configuration);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<R.a> it = this.onMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new t(z2, configuration));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public void onPictureInPictureModeChanged(boolean z2, Configuration configuration) {
        l.checkNotNullParameter(configuration, "newConfig");
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z2, configuration);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<R.a> it = this.onPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new L(z2, configuration));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    public void setContentView(View view) {
        initializeViewTreeOwners();
        i iVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        l.checkNotNullExpressionValue(decorView, "window.decorView");
        iVar.viewCreated(decorView);
        super.setContentView(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        i iVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        l.checkNotNullExpressionValue(decorView, "window.decorView");
        iVar.viewCreated(decorView);
        super.setContentView(view, layoutParams);
    }

    public final <I, O> C0351c registerForActivityResult(C0383a aVar, C0350b bVar) {
        l.checkNotNullParameter(aVar, "contract");
        l.checkNotNullParameter(bVar, "callback");
        return registerForActivityResult(aVar, this.activityResultRegistry, bVar);
    }

    public ComponentActivity(int i2) {
        this();
        this.contentLayoutId = i2;
    }
}
