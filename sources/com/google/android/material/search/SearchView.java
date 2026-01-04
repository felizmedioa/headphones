package com.google.android.material.search;

import L.c;
import S.C0167x0;
import S.Y0;
import Y1.H;
import a0.C0213b;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.activity.C0231b;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.syrstore.buds3prosamsung.R;
import i.n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import l1.C0506a;
import n.G1;
import o1.C0622j;
import o1.G;
import q1.C0676b;
import q1.C0681g;
import q1.C0685k;
import u1.d;
import u1.e;
import u1.j;
import u1.k;
import u1.m;
import u1.s;
import w1.C0762i;

public class SearchView extends FrameLayout implements androidx.coordinatorlayout.widget.a, C0676b {

    /* renamed from: D  reason: collision with root package name */
    public static final /* synthetic */ int f4732D = 0;

    /* renamed from: A  reason: collision with root package name */
    public boolean f4733A;

    /* renamed from: B  reason: collision with root package name */
    public k f4734B;

    /* renamed from: C  reason: collision with root package name */
    public HashMap f4735C;

    /* renamed from: a  reason: collision with root package name */
    public final View f4736a;

    /* renamed from: b  reason: collision with root package name */
    public final ClippableRoundedCornerLayout f4737b;

    /* renamed from: c  reason: collision with root package name */
    public final View f4738c;

    /* renamed from: d  reason: collision with root package name */
    public final View f4739d;

    /* renamed from: e  reason: collision with root package name */
    public final FrameLayout f4740e;

    /* renamed from: f  reason: collision with root package name */
    public final FrameLayout f4741f;

    /* renamed from: g  reason: collision with root package name */
    public final MaterialToolbar f4742g;
    public final Toolbar h;

    /* renamed from: i  reason: collision with root package name */
    public final TextView f4743i;

    /* renamed from: j  reason: collision with root package name */
    public final EditText f4744j;

    /* renamed from: k  reason: collision with root package name */
    public final ImageButton f4745k;

    /* renamed from: l  reason: collision with root package name */
    public final View f4746l;

    /* renamed from: m  reason: collision with root package name */
    public final TouchObserverFrameLayout f4747m;

    /* renamed from: n  reason: collision with root package name */
    public final boolean f4748n;

    /* renamed from: o  reason: collision with root package name */
    public final s f4749o;

    /* renamed from: p  reason: collision with root package name */
    public final C0681g f4750p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f4751q;

    /* renamed from: r  reason: collision with root package name */
    public final C0506a f4752r;

    /* renamed from: s  reason: collision with root package name */
    public final LinkedHashSet f4753s;

    /* renamed from: t  reason: collision with root package name */
    public SearchBar f4754t;

    /* renamed from: u  reason: collision with root package name */
    public int f4755u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f4756v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f4757w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f4758x;

    /* renamed from: y  reason: collision with root package name */
    public final int f4759y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f4760z;

    public static class Behavior extends CoordinatorLayout.a {
        public Behavior() {
        }

        public final boolean c(CoordinatorLayout coordinatorLayout, View view, View view2) {
            SearchView searchView = (SearchView) view;
            if (searchView.f4754t != null || !(view2 instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view2);
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class a extends C0213b {
        public static final Parcelable.Creator<a> CREATOR = new Object();

        /* renamed from: c  reason: collision with root package name */
        public String f4761c;

        /* renamed from: d  reason: collision with root package name */
        public int f4762d;

        public a(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeString(this.f4761c);
            parcel.writeInt(this.f4762d);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4761c = parcel.readString();
            this.f4762d = parcel.readInt();
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public SearchView(Context context) {
        this(context, (AttributeSet) null);
    }

    public static /* synthetic */ void a(SearchView searchView, Y0 y02) {
        boolean z2;
        int d3 = y02.d();
        searchView.setUpStatusBarSpacer(d3);
        if (!searchView.f4733A) {
            if (d3 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            searchView.setStatusBarSpacerEnabledInternal(z2);
        }
    }

    private Window getActivityWindow() {
        Activity activity;
        Context context = getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else if (context instanceof Activity) {
                activity = (Activity) context;
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f4754t;
        if (searchBar != null) {
            return searchBar.getCompatElevation();
        }
        return getResources().getDimension(R.dimen.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z2) {
        int i2;
        if (z2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.f4739d.setVisibility(i2);
    }

    private void setUpBackgroundViewElevationOverlay(float f2) {
        View view;
        C0506a aVar = this.f4752r;
        if (aVar != null && (view = this.f4738c) != null) {
            view.setBackgroundColor(aVar.a(this.f4759y, f2));
        }
    }

    private void setUpHeaderLayout(int i2) {
        if (i2 != -1) {
            addHeaderView(LayoutInflater.from(getContext()).inflate(i2, this.f4740e, false));
        }
    }

    private void setUpStatusBarSpacer(int i2) {
        View view = this.f4739d;
        if (view.getLayoutParams().height != i2) {
            view.getLayoutParams().height = i2;
            view.requestLayout();
        }
    }

    public void addHeaderView(View view) {
        FrameLayout frameLayout = this.f4740e;
        frameLayout.addView(view);
        frameLayout.setVisibility(0);
    }

    public void addTransitionListener(j jVar) {
        this.f4753s.add(jVar);
    }

    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (this.f4748n) {
            this.f4747m.addView(view, i2, layoutParams);
        } else {
            super.addView(view, i2, layoutParams);
        }
    }

    public final boolean b() {
        if (this.f4755u == 48) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        if (this.f4734B.equals(k.f7063b) || this.f4734B.equals(k.f7062a)) {
            return true;
        }
        return false;
    }

    public void cancelBackProgress() {
        if (!c() && this.f4754t != null && Build.VERSION.SDK_INT >= 34) {
            this.f4749o.cancelBackProgress();
        }
    }

    public void clearFocusAndHideKeyboard() {
        this.f4744j.post(new e(this, 0));
    }

    public void clearText() {
        this.f4744j.setText("");
    }

    public final void d(k kVar, boolean z2) {
        if (!this.f4734B.equals(kVar)) {
            if (z2) {
                if (kVar == k.f7065d) {
                    setModalForAccessibility(true);
                } else if (kVar == k.f7063b) {
                    setModalForAccessibility(false);
                }
            }
            this.f4734B = kVar;
            Iterator it = new LinkedHashSet(this.f4753s).iterator();
            if (!it.hasNext()) {
                f(kVar);
            } else {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
    }

    public final void e(ViewGroup viewGroup, boolean z2) {
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt != this) {
                if (childAt.findViewById(this.f4737b.getId()) != null) {
                    e((ViewGroup) childAt, z2);
                } else if (!z2) {
                    HashMap hashMap = this.f4735C;
                    if (hashMap != null && hashMap.containsKey(childAt)) {
                        C0167x0.setImportantForAccessibility(childAt, ((Integer) this.f4735C.get(childAt)).intValue());
                    }
                } else {
                    this.f4735C.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    C0167x0.setImportantForAccessibility(childAt, 4);
                }
            }
        }
    }

    public final void f(k kVar) {
        if (this.f4754t != null && this.f4751q) {
            boolean equals = kVar.equals(k.f7065d);
            C0681g gVar = this.f4750p;
            if (equals) {
                gVar.startListeningForBackCallbacks();
            } else if (kVar.equals(k.f7063b)) {
                gVar.stopListeningForBackCallbacks();
            }
        }
    }

    public final void g() {
        int i2;
        ImageButton c3 = G.c(this.f4742g);
        if (c3 != null) {
            if (this.f4737b.getVisibility() == 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            Drawable c4 = c.c(c3.getDrawable());
            if (c4 instanceof n) {
                ((n) c4).setProgress((float) i2);
            }
            if (c4 instanceof C0622j) {
                ((C0622j) c4).setProgress((float) i2);
            }
        }
    }

    public C0685k getBackHelper() {
        return this.f4749o.f7090m;
    }

    public CoordinatorLayout.a getBehavior() {
        return new Behavior();
    }

    public k getCurrentTransitionState() {
        return this.f4734B;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_arrow_back_black_24;
    }

    public EditText getEditText() {
        return this.f4744j;
    }

    public CharSequence getHint() {
        return this.f4744j.getHint();
    }

    public TextView getSearchPrefix() {
        return this.f4743i;
    }

    public CharSequence getSearchPrefixText() {
        return this.f4743i.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f4755u;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f4744j.getText();
    }

    public Toolbar getToolbar() {
        return this.f4742g;
    }

    public void handleBackInvoked() {
        if (!c()) {
            s sVar = this.f4749o;
            C0685k kVar = sVar.f7090m;
            C0231b bVar = kVar.f6695f;
            kVar.f6695f = null;
            if (Build.VERSION.SDK_INT < 34 || this.f4754t == null || bVar == null) {
                hide();
            } else {
                sVar.finishBackProgress();
            }
        }
    }

    public void hide() {
        if (!this.f4734B.equals(k.f7063b) && !this.f4734B.equals(k.f7062a)) {
            this.f4749o.j();
        }
    }

    public void inflateMenu(int i2) {
        this.f4742g.inflateMenu(i2);
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0762i.setParentAbsoluteElevation(this);
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        updateSoftInputMode();
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        boolean z2;
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f2075a);
        setText((CharSequence) aVar.f4761c);
        if (aVar.f4762d == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setVisible(z2);
    }

    public final Parcelable onSaveInstanceState() {
        String str;
        a aVar = new a(super.onSaveInstanceState());
        Editable text = getText();
        if (text == null) {
            str = null;
        } else {
            str = text.toString();
        }
        aVar.f4761c = str;
        aVar.f4762d = this.f4737b.getVisibility();
        return aVar;
    }

    public void removeAllHeaderViews() {
        FrameLayout frameLayout = this.f4740e;
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
    }

    public void removeHeaderView(View view) {
        FrameLayout frameLayout = this.f4740e;
        frameLayout.removeView(view);
        if (frameLayout.getChildCount() == 0) {
            frameLayout.setVisibility(8);
        }
    }

    public void removeTransitionListener(j jVar) {
        this.f4753s.remove(jVar);
    }

    public void requestFocusAndShowKeyboard() {
        this.f4744j.postDelayed(new e(this, 1), 100);
    }

    public void setAnimatedNavigationIcon(boolean z2) {
        this.f4756v = z2;
    }

    public void setAutoShowKeyboard(boolean z2) {
        this.f4758x = z2;
    }

    public void setElevation(float f2) {
        super.setElevation(f2);
        setUpBackgroundViewElevationOverlay(f2);
    }

    public void setHint(CharSequence charSequence) {
        this.f4744j.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z2) {
        this.f4757w = z2;
    }

    public void setModalForAccessibility(boolean z2) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z2) {
            this.f4735C = new HashMap(viewGroup.getChildCount());
        }
        e(viewGroup, z2);
        if (!z2) {
            this.f4735C = null;
        }
    }

    public void setOnMenuItemClickListener(G1 g12) {
        this.f4742g.setOnMenuItemClickListener(g12);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        int i2;
        TextView textView = this.f4743i;
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
    }

    public void setStatusBarSpacerEnabled(boolean z2) {
        this.f4733A = true;
        setStatusBarSpacerEnabledInternal(z2);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.f4744j.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z2) {
        this.f4742g.setTouchscreenBlocksFocus(z2);
    }

    public void setTransitionState(k kVar) {
        d(kVar, true);
    }

    public void setUseWindowInsetsController(boolean z2) {
        this.f4760z = z2;
    }

    public void setVisible(boolean z2) {
        boolean z3;
        int i2;
        k kVar;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f4737b;
        boolean z4 = true;
        if (clippableRoundedCornerLayout.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        clippableRoundedCornerLayout.setVisibility(i2);
        g();
        if (z2) {
            kVar = k.f7065d;
        } else {
            kVar = k.f7063b;
        }
        if (z3 == z2) {
            z4 = false;
        }
        d(kVar, z4);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f4754t = searchBar;
        this.f4749o.f7092o = searchBar;
        if (searchBar != null) {
            searchBar.setOnClickListener(new d(this, 2));
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new e(this, 2));
                    this.f4744j.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        MaterialToolbar materialToolbar = this.f4742g;
        if (materialToolbar != null && !(c.c(materialToolbar.getNavigationIcon()) instanceof n)) {
            int defaultNavigationIconResource = getDefaultNavigationIconResource();
            if (this.f4754t == null) {
                materialToolbar.setNavigationIcon(defaultNavigationIconResource);
            } else {
                Drawable d3 = c.d(H.q(getContext(), defaultNavigationIconResource).mutate());
                if (materialToolbar.getNavigationIconTint() != null) {
                    c.setTint(d3, materialToolbar.getNavigationIconTint().intValue());
                }
                materialToolbar.setNavigationIcon(new C0622j(this.f4754t.getNavigationIcon(), d3));
                g();
            }
        }
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        f(getCurrentTransitionState());
    }

    public void show() {
        if (!this.f4734B.equals(k.f7065d)) {
            k kVar = this.f4734B;
            k kVar2 = k.f7064c;
            if (!kVar.equals(kVar2)) {
                s sVar = this.f4749o;
                SearchBar searchBar = sVar.f7092o;
                SearchView searchView = sVar.f7079a;
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = sVar.f7081c;
                if (searchBar != null) {
                    if (searchView.b() && searchView.f4758x) {
                        searchView.requestFocusAndShowKeyboard();
                    }
                    searchView.setTransitionState(kVar2);
                    Toolbar toolbar = sVar.f7085g;
                    Menu menu = toolbar.getMenu();
                    if (menu != null) {
                        menu.clear();
                    }
                    if (sVar.f7092o.getMenuResId() == -1 || !searchView.f4757w) {
                        toolbar.setVisibility(8);
                    } else {
                        toolbar.inflateMenu(sVar.f7092o.getMenuResId());
                        ActionMenuView b3 = G.b(toolbar);
                        if (b3 != null) {
                            for (int i2 = 0; i2 < b3.getChildCount(); i2++) {
                                View childAt = b3.getChildAt(i2);
                                childAt.setClickable(false);
                                childAt.setFocusable(false);
                                childAt.setFocusableInTouchMode(false);
                            }
                        }
                        toolbar.setVisibility(0);
                    }
                    CharSequence text = sVar.f7092o.getText();
                    EditText editText = sVar.f7086i;
                    editText.setText(text);
                    editText.setSelection(editText.getText().length());
                    clippableRoundedCornerLayout.setVisibility(4);
                    clippableRoundedCornerLayout.post(new m(sVar, 0));
                    return;
                }
                if (searchView.b()) {
                    searchView.postDelayed(new e(searchView, 3), 150);
                }
                clippableRoundedCornerLayout.setVisibility(4);
                clippableRoundedCornerLayout.post(new m(sVar, 1));
            }
        }
    }

    public void startBackProgress(C0231b bVar) {
        if (!c() && this.f4754t != null) {
            s sVar = this.f4749o;
            sVar.f7090m.startBackProgress(bVar, (View) sVar.f7092o);
        }
    }

    public void updateBackProgress(C0231b bVar) {
        if (!c() && this.f4754t != null && Build.VERSION.SDK_INT >= 34) {
            this.f4749o.updateBackProgress(bVar);
        }
    }

    public void updateSoftInputMode() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f4755u = activityWindow.getAttributes().softInputMode;
        }
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchViewStyle);
    }

    public void setHint(int i2) {
        this.f4744j.setHint(i2);
    }

    public void setText(int i2) {
        this.f4744j.setText(i2);
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [java.lang.Object, android.view.View$OnTouchListener] */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SearchView(android.content.Context r17, android.util.AttributeSet r18, int r19) {
        /*
            r16 = this;
            r0 = r16
            r2 = r18
            r4 = r19
            r1 = 2131821516(0x7f1103cc, float:1.9275777E38)
            r3 = r17
            android.content.Context r1 = C1.a.a(r3, r2, r4, r1)
            r0.<init>(r1, r2, r4)
            q1.g r1 = new q1.g
            r1.<init>(r0)
            r0.f4750p = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.f4753s = r1
            r7 = 16
            r0.f4755u = r7
            u1.k r1 = u1.k.f7063b
            r0.f4734B = r1
            android.content.Context r1 = r0.getContext()
            int[] r3 = V0.a.f1770G
            r8 = 0
            int[] r6 = new int[r8]
            r5 = 2131821516(0x7f1103cc, float:1.9275777E38)
            android.content.res.TypedArray r2 = o1.F.d(r1, r2, r3, r4, r5, r6)
            r3 = 11
            int r3 = r2.getColor(r3, r8)
            r0.f4759y = r3
            r3 = -1
            int r4 = r2.getResourceId(r7, r3)
            int r5 = r2.getResourceId(r8, r3)
            r6 = 3
            java.lang.String r6 = r2.getString(r6)
            r7 = 4
            java.lang.String r7 = r2.getString(r7)
            r9 = 24
            java.lang.String r9 = r2.getString(r9)
            r10 = 27
            boolean r10 = r2.getBoolean(r10, r8)
            r11 = 8
            r12 = 1
            boolean r11 = r2.getBoolean(r11, r12)
            r0.f4756v = r11
            r11 = 7
            boolean r11 = r2.getBoolean(r11, r12)
            r0.f4757w = r11
            r11 = 17
            boolean r8 = r2.getBoolean(r11, r8)
            r11 = 9
            boolean r11 = r2.getBoolean(r11, r12)
            r0.f4758x = r11
            r11 = 10
            boolean r11 = r2.getBoolean(r11, r12)
            r0.f4751q = r11
            r2.recycle()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r1)
            r11 = 2131427431(0x7f0b0067, float:1.8476478E38)
            r2.inflate(r11, r0)
            r0.f4748n = r12
            r2 = 2131231083(0x7f08016b, float:1.8078237E38)
            android.view.View r2 = r0.findViewById(r2)
            r0.f4736a = r2
            r2 = 2131231082(0x7f08016a, float:1.8078235E38)
            android.view.View r2 = r0.findViewById(r2)
            com.google.android.material.internal.ClippableRoundedCornerLayout r2 = (com.google.android.material.internal.ClippableRoundedCornerLayout) r2
            r0.f4737b = r2
            r11 = 2131231075(0x7f080163, float:1.807822E38)
            android.view.View r11 = r0.findViewById(r11)
            r0.f4738c = r11
            r11 = 2131231085(0x7f08016d, float:1.8078241E38)
            android.view.View r11 = r0.findViewById(r11)
            r0.f4739d = r11
            r12 = 2131231081(0x7f080169, float:1.8078233E38)
            android.view.View r12 = r0.findViewById(r12)
            android.widget.FrameLayout r12 = (android.widget.FrameLayout) r12
            r0.f4740e = r12
            r12 = 2131231087(0x7f08016f, float:1.8078245E38)
            android.view.View r12 = r0.findViewById(r12)
            android.widget.FrameLayout r12 = (android.widget.FrameLayout) r12
            r0.f4741f = r12
            r12 = 2131231086(0x7f08016e, float:1.8078243E38)
            android.view.View r12 = r0.findViewById(r12)
            com.google.android.material.appbar.MaterialToolbar r12 = (com.google.android.material.appbar.MaterialToolbar) r12
            r0.f4742g = r12
            r13 = 2131231079(0x7f080167, float:1.8078229E38)
            android.view.View r13 = r0.findViewById(r13)
            androidx.appcompat.widget.Toolbar r13 = (androidx.appcompat.widget.Toolbar) r13
            r0.h = r13
            r13 = 2131231084(0x7f08016c, float:1.807824E38)
            android.view.View r13 = r0.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r0.f4743i = r13
            r13 = 2131231080(0x7f080168, float:1.807823E38)
            android.view.View r13 = r0.findViewById(r13)
            android.widget.EditText r13 = (android.widget.EditText) r13
            r0.f4744j = r13
            r14 = 2131231076(0x7f080164, float:1.8078223E38)
            android.view.View r14 = r0.findViewById(r14)
            android.widget.ImageButton r14 = (android.widget.ImageButton) r14
            r0.f4745k = r14
            r15 = 2131231078(0x7f080166, float:1.8078227E38)
            android.view.View r15 = r0.findViewById(r15)
            r0.f4746l = r15
            r3 = 2131231077(0x7f080165, float:1.8078225E38)
            android.view.View r3 = r0.findViewById(r3)
            com.google.android.material.internal.TouchObserverFrameLayout r3 = (com.google.android.material.internal.TouchObserverFrameLayout) r3
            r0.f4747m = r3
            r18 = r8
            u1.s r8 = new u1.s
            r8.<init>(r0)
            r0.f4749o = r8
            l1.a r8 = new l1.a
            r8.<init>(r1)
            r0.f4752r = r8
            u1.h r1 = new u1.h
            r1.<init>()
            r2.setOnTouchListener(r1)
            float r1 = r0.getOverlayElevation()
            r0.setUpBackgroundViewElevationOverlay(r1)
            r0.setUpHeaderLayout(r4)
            r0.setSearchPrefixText(r9)
            r1 = -1
            if (r5 == r1) goto L_0x0146
            Y.C.setTextAppearance(r13, r5)
        L_0x0146:
            r13.setText(r6)
            r13.setHint(r7)
            if (r18 == 0) goto L_0x0153
            r1 = 0
            r12.setNavigationIcon(r1)
            goto L_0x0174
        L_0x0153:
            u1.d r1 = new u1.d
            r2 = 0
            r1.<init>(r0, r2)
            r12.setNavigationOnClickListener(r1)
            if (r10 == 0) goto L_0x0174
            i.n r1 = new i.n
            android.content.Context r2 = r0.getContext()
            r1.<init>(r2)
            r2 = 2130903306(0x7f03010a, float:1.7413426E38)
            int r2 = com.bumptech.glide.d.r(r0, r2)
            r1.setColor(r2)
            r12.setNavigationIcon(r1)
        L_0x0174:
            u1.d r1 = new u1.d
            r2 = 1
            r1.<init>(r0, r2)
            r14.setOnClickListener(r1)
            u1.i r1 = new u1.i
            r1.<init>(r0)
            r13.addTextChangedListener(r1)
            A1.m r1 = new A1.m
            r2 = 1
            r1.<init>(r2, r0)
            r3.setOnTouchListener(r1)
            u1.g r1 = new u1.g
            r1.<init>(r0)
            o1.M.doOnApplyWindowInsets(r12, r1)
            android.view.ViewGroup$LayoutParams r1 = r15.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            int r2 = r1.leftMargin
            int r3 = r1.rightMargin
            u1.f r4 = new u1.f
            r4.<init>(r1, r2, r3)
            S.C0167x0.setOnApplyWindowInsetsListener(r15, r4)
            int r1 = r0.getStatusBarHeight()
            r0.setUpStatusBarSpacer(r1)
            u1.g r1 = new u1.g
            r1.<init>(r0)
            S.C0167x0.setOnApplyWindowInsetsListener(r11, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.search.SearchView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}
