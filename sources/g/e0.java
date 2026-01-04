package g;

import S.C0167x0;
import S.F0;
import S.H0;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.g;
import androidx.appcompat.widget.m;
import androidx.appcompat.widget.o;
import androidx.fragment.app.C0248a;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.I;
import com.bumptech.glide.manager.s;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;
import g.C0427a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import l.C0496a;
import l.C0497b;
import l.C0502g;
import l.C0504i;
import m.H;
import m.j;
import m.l;
import n.C0557k;
import n.C0589w0;
import n.T;

public class e0 extends C0427a implements C0557k {

    /* renamed from: F  reason: collision with root package name */
    public static final AccelerateInterpolator f5379F = new AccelerateInterpolator();

    /* renamed from: G  reason: collision with root package name */
    public static final DecelerateInterpolator f5380G = new DecelerateInterpolator();

    /* renamed from: A  reason: collision with root package name */
    public boolean f5381A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f5382B;

    /* renamed from: C  reason: collision with root package name */
    public final b0 f5383C = new b0(this);

    /* renamed from: D  reason: collision with root package name */
    public final c0 f5384D = new c0(this);

    /* renamed from: E  reason: collision with root package name */
    public final d0 f5385E = new d0(this);

    /* renamed from: a  reason: collision with root package name */
    public Context f5386a;

    /* renamed from: b  reason: collision with root package name */
    public Context f5387b;

    /* renamed from: c  reason: collision with root package name */
    public final Activity f5388c;

    /* renamed from: d  reason: collision with root package name */
    public ActionBarOverlayLayout f5389d;

    /* renamed from: e  reason: collision with root package name */
    public ActionBarContainer f5390e;

    /* renamed from: f  reason: collision with root package name */
    public C0589w0 f5391f;

    /* renamed from: g  reason: collision with root package name */
    public ActionBarContextView f5392g;
    public final View h;

    /* renamed from: i  reason: collision with root package name */
    public g f5393i;

    /* renamed from: j  reason: collision with root package name */
    public final ArrayList f5394j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    public b f5395k;

    /* renamed from: l  reason: collision with root package name */
    public int f5396l = -1;

    /* renamed from: m  reason: collision with root package name */
    public boolean f5397m;

    /* renamed from: n  reason: collision with root package name */
    public a f5398n;

    /* renamed from: o  reason: collision with root package name */
    public a f5399o;

    /* renamed from: p  reason: collision with root package name */
    public C0496a f5400p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f5401q;

    /* renamed from: r  reason: collision with root package name */
    public final ArrayList f5402r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    public boolean f5403s;

    /* renamed from: t  reason: collision with root package name */
    public int f5404t = 0;

    /* renamed from: u  reason: collision with root package name */
    public boolean f5405u = true;

    /* renamed from: v  reason: collision with root package name */
    public boolean f5406v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f5407w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f5408x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f5409y = true;

    /* renamed from: z  reason: collision with root package name */
    public C0504i f5410z;

    public class a extends C0497b implements j {

        /* renamed from: c  reason: collision with root package name */
        public final Context f5411c;

        /* renamed from: d  reason: collision with root package name */
        public final l f5412d;

        /* renamed from: e  reason: collision with root package name */
        public C0496a f5413e;

        /* renamed from: f  reason: collision with root package name */
        public WeakReference f5414f;

        public a(Context context, C0496a aVar) {
            this.f5411c = context;
            this.f5413e = aVar;
            l lVar = new l(context);
            lVar.f5810l = 1;
            this.f5412d = lVar;
            lVar.setCallback(this);
        }

        public final boolean a(l lVar, MenuItem menuItem) {
            C0496a aVar = this.f5413e;
            if (aVar != null) {
                return aVar.c(this, menuItem);
            }
            return false;
        }

        public final View b() {
            WeakReference weakReference = this.f5414f;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        public final l c() {
            return this.f5412d;
        }

        public final MenuInflater d() {
            return new C0502g(this.f5411c);
        }

        public final CharSequence e() {
            return e0.this.f5392g.getSubtitle();
        }

        public final CharSequence f() {
            return e0.this.f5392g.getTitle();
        }

        public void finish() {
            e0 e0Var = e0.this;
            if (e0Var.f5398n == this) {
                boolean z2 = e0Var.f5406v;
                boolean z3 = e0Var.f5407w;
                if (z2 || z3) {
                    e0Var.f5399o = this;
                    e0Var.f5400p = this.f5413e;
                } else {
                    this.f5413e.onDestroyActionMode(this);
                }
                this.f5413e = null;
                e0Var.animateToMode(false);
                e0Var.f5392g.closeMode();
                e0Var.f5389d.setHideOnContentScrollEnabled(e0Var.f5382B);
                e0Var.f5398n = null;
            }
        }

        public final boolean g() {
            return e0.this.f5392g.f2330s;
        }

        public void invalidate() {
            if (e0.this.f5398n == this) {
                l lVar = this.f5412d;
                lVar.stopDispatchingItemsChanged();
                try {
                    this.f5413e.b(this, lVar);
                } finally {
                    lVar.startDispatchingItemsChanged();
                }
            }
        }

        public void onMenuModeChange(l lVar) {
            if (this.f5413e != null) {
                invalidate();
                androidx.appcompat.widget.a aVar = e0.this.f5392g.f6122d;
                if (aVar != null) {
                    aVar.k();
                }
            }
        }

        public void setCustomView(View view) {
            e0.this.f5392g.setCustomView(view);
            this.f5414f = new WeakReference(view);
        }

        public void setSubtitle(CharSequence charSequence) {
            e0.this.f5392g.setSubtitle(charSequence);
        }

        public void setTitle(CharSequence charSequence) {
            e0.this.f5392g.setTitle(charSequence);
        }

        public void setTitleOptionalHint(boolean z2) {
            super.setTitleOptionalHint(z2);
            e0.this.f5392g.setTitleOptional(z2);
        }

        public void setSubtitle(int i2) {
            setSubtitle((CharSequence) e0.this.f5386a.getResources().getString(i2));
        }

        public void setTitle(int i2) {
            setTitle((CharSequence) e0.this.f5386a.getResources().getString(i2));
        }

        public void onCloseSubMenu(H h) {
        }

        public void onCloseMenu(l lVar, boolean z2) {
        }
    }

    public class b extends C0427a.b {

        /* renamed from: a  reason: collision with root package name */
        public int f5416a = -1;

        public b() {
        }

        public final int a() {
            return this.f5416a;
        }

        public void select() {
            e0.this.selectTab(this);
        }

        public void setPosition(int i2) {
            this.f5416a = i2;
        }
    }

    public e0(Activity activity, boolean z2) {
        this.f5388c = activity;
        View decorView = activity.getWindow().getDecorView();
        l(decorView);
        if (!z2) {
            this.h = decorView.findViewById(16908290);
        }
    }

    public void addOnMenuVisibilityListener(C0428b bVar) {
        this.f5402r.add(bVar);
    }

    public void addTab(C0427a.b bVar) {
        addTab(bVar, this.f5394j.isEmpty());
    }

    public void animateToMode(boolean z2) {
        H0 h02;
        H0 h03;
        long j2;
        if (z2) {
            if (!this.f5408x) {
                this.f5408x = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f5389d;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                n(false);
            }
        } else if (this.f5408x) {
            this.f5408x = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f5389d;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            n(false);
        }
        if (this.f5390e.isLaidOut()) {
            if (z2) {
                h02 = ((o) this.f5391f).b(100, 4);
                h03 = this.f5392g.e(200, 0);
            } else {
                h03 = ((o) this.f5391f).b(200, 0);
                h02 = this.f5392g.e(100, 8);
            }
            C0504i iVar = new C0504i();
            ArrayList arrayList = iVar.f5683a;
            arrayList.add(h02);
            View view = (View) h02.f1541a.get();
            if (view != null) {
                j2 = view.animate().getDuration();
            } else {
                j2 = 0;
            }
            View view2 = (View) h03.f1541a.get();
            if (view2 != null) {
                view2.animate().setStartDelay(j2);
            }
            arrayList.add(h03);
            iVar.start();
        } else if (z2) {
            this.f5391f.setVisibility(4);
            this.f5392g.setVisibility(0);
        } else {
            this.f5391f.setVisibility(0);
            this.f5392g.setVisibility(8);
        }
    }

    public final boolean b() {
        m mVar;
        C0589w0 w0Var = this.f5391f;
        if (w0Var == null || (mVar = ((o) w0Var).f2602a.f2499M) == null || mVar.f2600b == null) {
            return false;
        }
        w0Var.collapseActionView();
        return true;
    }

    public final int c() {
        return ((o) this.f5391f).f2603b;
    }

    public final Context d() {
        if (this.f5387b == null) {
            TypedValue typedValue = new TypedValue();
            this.f5386a.getTheme().resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                this.f5387b = new ContextThemeWrapper(this.f5386a, i2);
            } else {
                this.f5387b = this.f5386a;
            }
        }
        return this.f5387b;
    }

    public void dispatchMenuVisibilityChanged(boolean z2) {
        if (z2 != this.f5401q) {
            this.f5401q = z2;
            ArrayList arrayList = this.f5402r;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
    }

    public void doHide(boolean z2) {
        View view;
        C0504i iVar = this.f5410z;
        if (iVar != null) {
            iVar.cancel();
        }
        int i2 = this.f5404t;
        F0 f02 = null;
        b0 b0Var = this.f5383C;
        if (i2 != 0 || (!this.f5381A && !z2)) {
            b0Var.onAnimationEnd((View) null);
            return;
        }
        this.f5390e.setAlpha(1.0f);
        this.f5390e.setTransitioning(true);
        C0504i iVar2 = new C0504i();
        float f2 = (float) (-this.f5390e.getHeight());
        if (z2) {
            int[] iArr = {0, 0};
            this.f5390e.getLocationInWindow(iArr);
            f2 -= (float) iArr[1];
        }
        H0 a3 = C0167x0.a(this.f5390e);
        a3.d(f2);
        View view2 = (View) a3.f1541a.get();
        if (view2 != null) {
            d0 d0Var = this.f5385E;
            if (d0Var != null) {
                f02 = new F0(0, d0Var, view2);
            }
            view2.animate().setUpdateListener(f02);
        }
        boolean z3 = iVar2.f5687e;
        ArrayList arrayList = iVar2.f5683a;
        if (!z3) {
            arrayList.add(a3);
        }
        if (this.f5405u && (view = this.h) != null) {
            H0 a4 = C0167x0.a(view);
            a4.d(f2);
            if (!iVar2.f5687e) {
                arrayList.add(a4);
            }
        }
        AccelerateInterpolator accelerateInterpolator = f5379F;
        boolean z4 = iVar2.f5687e;
        if (!z4) {
            iVar2.f5685c = accelerateInterpolator;
        }
        if (!z4) {
            iVar2.f5684b = 250;
        }
        if (!z4) {
            iVar2.f5686d = b0Var;
        }
        this.f5410z = iVar2;
        iVar2.start();
    }

    public void doShow(boolean z2) {
        C0504i iVar = this.f5410z;
        if (iVar != null) {
            iVar.cancel();
        }
        this.f5390e.setVisibility(0);
        int i2 = this.f5404t;
        View view = this.h;
        F0 f02 = null;
        c0 c0Var = this.f5384D;
        if (i2 != 0 || (!this.f5381A && !z2)) {
            this.f5390e.setAlpha(1.0f);
            this.f5390e.setTranslationY(0.0f);
            if (this.f5405u && view != null) {
                view.setTranslationY(0.0f);
            }
            c0Var.onAnimationEnd((View) null);
        } else {
            this.f5390e.setTranslationY(0.0f);
            float f2 = (float) (-this.f5390e.getHeight());
            if (z2) {
                int[] iArr = {0, 0};
                this.f5390e.getLocationInWindow(iArr);
                f2 -= (float) iArr[1];
            }
            this.f5390e.setTranslationY(f2);
            C0504i iVar2 = new C0504i();
            H0 a3 = C0167x0.a(this.f5390e);
            a3.d(0.0f);
            View view2 = (View) a3.f1541a.get();
            if (view2 != null) {
                d0 d0Var = this.f5385E;
                if (d0Var != null) {
                    f02 = new F0(0, d0Var, view2);
                }
                view2.animate().setUpdateListener(f02);
            }
            boolean z3 = iVar2.f5687e;
            ArrayList arrayList = iVar2.f5683a;
            if (!z3) {
                arrayList.add(a3);
            }
            if (this.f5405u && view != null) {
                view.setTranslationY(f2);
                H0 a4 = C0167x0.a(view);
                a4.d(0.0f);
                if (!iVar2.f5687e) {
                    arrayList.add(a4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = f5380G;
            boolean z4 = iVar2.f5687e;
            if (!z4) {
                iVar2.f5685c = decelerateInterpolator;
            }
            if (!z4) {
                iVar2.f5684b = 250;
            }
            if (!z4) {
                iVar2.f5686d = c0Var;
            }
            this.f5410z = iVar2;
            iVar2.start();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f5389d;
        if (actionBarOverlayLayout != null) {
            C0167x0.requestApplyInsets(actionBarOverlayLayout);
        }
    }

    public void enableContentAnimations(boolean z2) {
        this.f5405u = z2;
    }

    public final boolean g(int i2, KeyEvent keyEvent) {
        l lVar;
        a aVar = this.f5398n;
        if (aVar == null || (lVar = aVar.f5412d) == null) {
            return false;
        }
        boolean z2 = true;
        if (KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() == 1) {
            z2 = false;
        }
        lVar.setQwertyMode(z2);
        return lVar.performShortcut(i2, keyEvent, 0);
    }

    public void hide() {
        if (!this.f5406v) {
            this.f5406v = true;
            n(false);
        }
    }

    public void hideForSystem() {
        if (!this.f5407w) {
            this.f5407w = true;
            n(true);
        }
    }

    public final C0497b j(B b3) {
        a aVar = this.f5398n;
        if (aVar != null) {
            aVar.finish();
        }
        this.f5389d.setHideOnContentScrollEnabled(false);
        this.f5392g.killMode();
        a aVar2 = new a(this.f5392g.getContext(), b3);
        l lVar = aVar2.f5412d;
        lVar.stopDispatchingItemsChanged();
        try {
            if (!aVar2.f5413e.a(aVar2, lVar)) {
                return null;
            }
            this.f5398n = aVar2;
            aVar2.invalidate();
            this.f5392g.initForMode(aVar2);
            animateToMode(true);
            return aVar2;
        } finally {
            lVar.startDispatchingItemsChanged();
        }
    }

    public final void k() {
        if (this.f5393i == null) {
            g gVar = new g(this.f5386a);
            if (this.f5403s) {
                gVar.setVisibility(0);
                this.f5391f.setEmbeddedTabView(gVar);
            } else {
                if (((o) this.f5391f).f2616p == 2) {
                    gVar.setVisibility(0);
                    ActionBarOverlayLayout actionBarOverlayLayout = this.f5389d;
                    if (actionBarOverlayLayout != null) {
                        C0167x0.requestApplyInsets(actionBarOverlayLayout);
                    }
                } else {
                    gVar.setVisibility(8);
                }
                this.f5390e.setTabContainer(gVar);
            }
            this.f5393i = gVar;
        }
    }

    public final void l(View view) {
        C0589w0 w0Var;
        boolean z2;
        boolean z3;
        String str;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R.id.decor_content_parent);
        this.f5389d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        View findViewById = view.findViewById(R.id.action_bar);
        if (findViewById instanceof C0589w0) {
            w0Var = (C0589w0) findViewById;
        } else if (findViewById instanceof Toolbar) {
            w0Var = ((Toolbar) findViewById).getWrapper();
        } else {
            if (findViewById != null) {
                str = findViewById.getClass().getSimpleName();
            } else {
                str = "null";
            }
            throw new IllegalStateException("Can't make a decor toolbar out of ".concat(str));
        }
        this.f5391f = w0Var;
        this.f5392g = (ActionBarContextView) view.findViewById(R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R.id.action_bar_container);
        this.f5390e = actionBarContainer;
        C0589w0 w0Var2 = this.f5391f;
        if (w0Var2 == null || this.f5392g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((o) w0Var2).f2602a.getContext();
        this.f5386a = context;
        if ((((o) this.f5391f).f2603b & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.f5397m = true;
        }
        s a3 = s.a(context);
        if (a3.f4268a.getApplicationInfo().targetSdkVersion >= 14 && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        setHomeButtonEnabled(z3);
        m(a3.f4268a.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs));
        TypedArray obtainStyledAttributes = this.f5386a.obtainStyledAttributes((AttributeSet) null, C0412a.f5155a, R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            setElevation((float) dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void m(boolean z2) {
        boolean z3;
        boolean z4;
        this.f5403s = z2;
        if (!z2) {
            this.f5391f.setEmbeddedTabView((g) null);
            this.f5390e.setTabContainer(this.f5393i);
        } else {
            this.f5390e.setTabContainer((g) null);
            this.f5391f.setEmbeddedTabView(this.f5393i);
        }
        boolean z5 = true;
        if (((o) this.f5391f).f2616p == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        g gVar = this.f5393i;
        if (gVar != null) {
            if (z3) {
                gVar.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f5389d;
                if (actionBarOverlayLayout != null) {
                    C0167x0.requestApplyInsets(actionBarOverlayLayout);
                }
            } else {
                gVar.setVisibility(8);
            }
        }
        C0589w0 w0Var = this.f5391f;
        if (this.f5403s || !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        w0Var.setCollapsible(z4);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f5389d;
        if (this.f5403s || !z3) {
            z5 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z5);
    }

    public final void n(boolean z2) {
        boolean z3 = this.f5406v;
        boolean z4 = this.f5407w;
        if (!this.f5408x && (z3 || z4)) {
            if (this.f5409y) {
                this.f5409y = false;
                doHide(z2);
            }
        } else if (!this.f5409y) {
            this.f5409y = true;
            doShow(z2);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        m(s.a(this.f5386a).f4268a.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs));
    }

    public void onContentScrollStarted() {
        C0504i iVar = this.f5410z;
        if (iVar != null) {
            iVar.cancel();
            this.f5410z = null;
        }
    }

    public void onWindowVisibilityChanged(int i2) {
        this.f5404t = i2;
    }

    public void removeAllTabs() {
        if (this.f5395k != null) {
            selectTab((C0427a.b) null);
        }
        this.f5394j.clear();
        g gVar = this.f5393i;
        if (gVar != null) {
            gVar.removeAllTabs();
        }
        this.f5396l = -1;
    }

    public void removeOnMenuVisibilityListener(C0428b bVar) {
        this.f5402r.remove(bVar);
    }

    public void removeTab(C0427a.b bVar) {
        removeTabAt(bVar.a());
    }

    public void removeTabAt(int i2) {
        int i3;
        C0427a.b bVar;
        g gVar = this.f5393i;
        if (gVar != null) {
            b bVar2 = this.f5395k;
            if (bVar2 != null) {
                i3 = bVar2.f5416a;
            } else {
                i3 = this.f5396l;
            }
            gVar.removeTabAt(i2);
            ArrayList arrayList = this.f5394j;
            b bVar3 = (b) arrayList.remove(i2);
            if (bVar3 != null) {
                bVar3.setPosition(-1);
            }
            int size = arrayList.size();
            for (int i4 = i2; i4 < size; i4++) {
                ((b) arrayList.get(i4)).setPosition(i4);
            }
            if (i3 == i2) {
                if (arrayList.isEmpty()) {
                    bVar = null;
                } else {
                    bVar = (C0427a.b) arrayList.get(Math.max(0, i2 - 1));
                }
                selectTab(bVar);
            }
        }
    }

    public void selectTab(C0427a.b bVar) {
        C0248a aVar;
        C0589w0 w0Var = this.f5391f;
        int i2 = -1;
        if (((o) w0Var).f2616p != 2) {
            if (bVar != null) {
                i2 = bVar.a();
            }
            this.f5396l = i2;
            return;
        }
        Activity activity = this.f5388c;
        if (!(activity instanceof I) || ((o) w0Var).f2602a.isInEditMode()) {
            aVar = null;
        } else {
            FragmentManager supportFragmentManager = ((I) activity).getSupportFragmentManager();
            supportFragmentManager.getClass();
            aVar = new C0248a(supportFragmentManager);
            if (aVar.f3377g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        b bVar2 = this.f5395k;
        if (bVar2 != bVar) {
            g gVar = this.f5393i;
            if (bVar != null) {
                i2 = bVar.a();
            }
            gVar.setTabSelected(i2);
            if (this.f5395k == null) {
                b bVar3 = (b) bVar;
                this.f5395k = bVar3;
                if (bVar3 != null) {
                    throw null;
                }
            } else {
                throw null;
            }
        } else if (bVar2 != null) {
            throw null;
        }
        if (aVar != null && !aVar.f3371a.isEmpty()) {
            aVar.e(false);
        }
    }

    public void setBackgroundDrawable(Drawable drawable) {
        this.f5390e.setPrimaryBackground(drawable);
    }

    public void setCustomView(int i2) {
        setCustomView(LayoutInflater.from(d()).inflate(i2, ((o) this.f5391f).f2602a, false));
    }

    public void setDefaultDisplayHomeAsUpEnabled(boolean z2) {
        if (!this.f5397m) {
            setDisplayHomeAsUpEnabled(z2);
        }
    }

    public void setDisplayHomeAsUpEnabled(boolean z2) {
        int i2;
        if (z2) {
            i2 = 4;
        } else {
            i2 = 0;
        }
        setDisplayOptions(i2, 4);
    }

    public void setDisplayOptions(int i2) {
        if ((i2 & 4) != 0) {
            this.f5397m = true;
        }
        this.f5391f.setDisplayOptions(i2);
    }

    public void setDisplayShowCustomEnabled(boolean z2) {
        int i2;
        if (z2) {
            i2 = 16;
        } else {
            i2 = 0;
        }
        setDisplayOptions(i2, 16);
    }

    public void setDisplayShowHomeEnabled(boolean z2) {
        int i2;
        if (z2) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        setDisplayOptions(i2, 2);
    }

    public void setDisplayShowTitleEnabled(boolean z2) {
        int i2;
        if (z2) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        setDisplayOptions(i2, 8);
    }

    public void setDisplayUseLogoEnabled(boolean z2) {
        setDisplayOptions(z2 ? 1 : 0, 1);
    }

    public void setElevation(float f2) {
        C0167x0.setElevation(this.f5390e, f2);
    }

    public void setHideOffset(int i2) {
        if (i2 == 0 || this.f5389d.f2343g) {
            this.f5389d.setActionBarHideOffset(i2);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to set a non-zero hide offset");
    }

    public void setHideOnContentScrollEnabled(boolean z2) {
        if (!z2 || this.f5389d.f2343g) {
            this.f5382B = z2;
            this.f5389d.setHideOnContentScrollEnabled(z2);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    public void setHomeActionContentDescription(CharSequence charSequence) {
        this.f5391f.setNavigationContentDescription(charSequence);
    }

    public void setHomeAsUpIndicator(Drawable drawable) {
        this.f5391f.setNavigationIcon(drawable);
    }

    public void setHomeButtonEnabled(boolean z2) {
        this.f5391f.setHomeButtonEnabled(z2);
    }

    public void setIcon(int i2) {
        this.f5391f.setIcon(i2);
    }

    public void setListNavigationCallbacks(SpinnerAdapter spinnerAdapter, C0429c cVar) {
        this.f5391f.setDropdownParams(spinnerAdapter, new T(cVar));
    }

    public void setLogo(int i2) {
        this.f5391f.setLogo(i2);
    }

    public void setNavigationMode(int i2) {
        boolean z2;
        ActionBarOverlayLayout actionBarOverlayLayout;
        int i3;
        b bVar;
        o oVar = (o) this.f5391f;
        int i4 = oVar.f2616p;
        boolean z3 = true;
        if (i4 == 2) {
            if (i4 == 1) {
                T t2 = oVar.f2605d;
                if (t2 != null) {
                    i3 = t2.getSelectedItemPosition();
                } else {
                    i3 = 0;
                }
            } else if (i4 == 2 && (bVar = this.f5395k) != null) {
                i3 = bVar.f5416a;
            } else {
                i3 = -1;
            }
            this.f5396l = i3;
            selectTab((C0427a.b) null);
            this.f5393i.setVisibility(8);
        }
        if (!(i4 == i2 || this.f5403s || (actionBarOverlayLayout = this.f5389d) == null)) {
            C0167x0.requestApplyInsets(actionBarOverlayLayout);
        }
        this.f5391f.setNavigationMode(i2);
        if (i2 == 2) {
            k();
            this.f5393i.setVisibility(0);
            int i5 = this.f5396l;
            if (i5 != -1) {
                setSelectedNavigationItem(i5);
                this.f5396l = -1;
            }
        }
        C0589w0 w0Var = this.f5391f;
        if (i2 != 2 || this.f5403s) {
            z2 = false;
        } else {
            z2 = true;
        }
        w0Var.setCollapsible(z2);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f5389d;
        if (i2 != 2 || this.f5403s) {
            z3 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z3);
    }

    public void setSelectedNavigationItem(int i2) {
        C0589w0 w0Var = this.f5391f;
        int i3 = ((o) w0Var).f2616p;
        if (i3 == 1) {
            w0Var.setDropdownSelectedPosition(i2);
        } else if (i3 == 2) {
            selectTab((C0427a.b) this.f5394j.get(i2));
        } else {
            throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
        }
    }

    public void setShowHideAnimationEnabled(boolean z2) {
        C0504i iVar;
        this.f5381A = z2;
        if (!z2 && (iVar = this.f5410z) != null) {
            iVar.cancel();
        }
    }

    public void setStackedBackgroundDrawable(Drawable drawable) {
        this.f5390e.setStackedBackground(drawable);
    }

    public void setSubtitle(int i2) {
        setSubtitle((CharSequence) this.f5386a.getString(i2));
    }

    public void setTitle(int i2) {
        setTitle((CharSequence) this.f5386a.getString(i2));
    }

    public void setWindowTitle(CharSequence charSequence) {
        this.f5391f.setWindowTitle(charSequence);
    }

    public void show() {
        if (this.f5406v) {
            this.f5406v = false;
            n(false);
        }
    }

    public void showForSystem() {
        if (this.f5407w) {
            this.f5407w = false;
            n(true);
        }
    }

    public void addTab(C0427a.b bVar, int i2) {
        addTab(bVar, i2, this.f5394j.isEmpty());
    }

    public void setHomeActionContentDescription(int i2) {
        this.f5391f.setNavigationContentDescription(i2);
    }

    public void setHomeAsUpIndicator(int i2) {
        this.f5391f.setNavigationIcon(i2);
    }

    public void setIcon(Drawable drawable) {
        this.f5391f.setIcon(drawable);
    }

    public void setLogo(Drawable drawable) {
        this.f5391f.setLogo(drawable);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f5391f.setSubtitle(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.f5391f.setTitle(charSequence);
    }

    public void addTab(C0427a.b bVar, boolean z2) {
        k();
        this.f5393i.addTab(bVar, z2);
        this.f5394j.size();
        ((b) bVar).getClass();
        throw new IllegalStateException("Action Bar Tab must have a Callback");
    }

    public void setDisplayOptions(int i2, int i3) {
        C0589w0 w0Var = this.f5391f;
        int i4 = ((o) w0Var).f2603b;
        if ((i3 & 4) != 0) {
            this.f5397m = true;
        }
        w0Var.setDisplayOptions((i2 & i3) | ((~i3) & i4));
    }

    public void setCustomView(View view) {
        this.f5391f.setCustomView(view);
    }

    public void setCustomView(View view, C0427a.C0014a aVar) {
        view.setLayoutParams(aVar);
        this.f5391f.setCustomView(view);
    }

    public void addTab(C0427a.b bVar, int i2, boolean z2) {
        k();
        this.f5393i.addTab(bVar, i2, z2);
        ((b) bVar).getClass();
        throw new IllegalStateException("Action Bar Tab must have a Callback");
    }

    public e0(Dialog dialog) {
        l(dialog.getWindow().getDecorView());
    }

    public e0(View view) {
        l(view);
    }

    public void setSplitBackgroundDrawable(Drawable drawable) {
    }

    public void onContentScrollStopped() {
    }
}
