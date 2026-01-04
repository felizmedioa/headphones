package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.d;
import com.bumptech.glide.manager.s;
import com.syrstore.buds3prosamsung.R;
import g.C0427a;
import n.A1;
import n.C0547g1;
import n.C0550h1;
import n.C0564m0;
import n.K1;
import n.T;

public class g extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: l  reason: collision with root package name */
    public static final DecelerateInterpolator f2581l = new DecelerateInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public C0547g1 f2582a;

    /* renamed from: b  reason: collision with root package name */
    public f f2583b;

    /* renamed from: c  reason: collision with root package name */
    public final d f2584c;

    /* renamed from: d  reason: collision with root package name */
    public T f2585d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2586e;

    /* renamed from: f  reason: collision with root package name */
    public int f2587f;

    /* renamed from: g  reason: collision with root package name */
    public int f2588g;
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public int f2589i;

    /* renamed from: j  reason: collision with root package name */
    public ViewPropertyAnimator f2590j;

    /* renamed from: k  reason: collision with root package name */
    public final C0550h1 f2591k = new C0550h1(this);

    public class a extends LinearLayout {

        /* renamed from: a  reason: collision with root package name */
        public C0427a.b f2592a;

        /* renamed from: b  reason: collision with root package name */
        public C0564m0 f2593b;

        /* renamed from: c  reason: collision with root package name */
        public View f2594c;

        public a(Context context, C0427a.b bVar, boolean z2) {
            super(context, (AttributeSet) null, R.attr.actionBarTabStyle);
            this.f2592a = bVar;
            A1 e2 = A1.e(context, (AttributeSet) null, new int[]{16842964}, R.attr.actionBarTabStyle, 0);
            if (e2.f5931b.hasValue(0)) {
                setBackgroundDrawable(e2.b(0));
            }
            e2.recycle();
            if (z2) {
                setGravity(8388627);
            }
            update();
        }

        public void bindTab(C0427a.b bVar) {
            this.f2592a = bVar;
            update();
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        public void onMeasure(int i2, int i3) {
            int i4;
            super.onMeasure(i2, i3);
            g gVar = g.this;
            if (gVar.f2587f > 0 && getMeasuredWidth() > (i4 = gVar.f2587f)) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), i3);
            }
        }

        public void setSelected(boolean z2) {
            boolean z3;
            if (isSelected() != z2) {
                z3 = true;
            } else {
                z3 = false;
            }
            super.setSelected(z2);
            if (z3 && z2) {
                sendAccessibilityEvent(4);
            }
        }

        public void update() {
            this.f2592a.getClass();
            View view = this.f2594c;
            if (view != null) {
                removeView(view);
                this.f2594c = null;
            }
            if (!TextUtils.isEmpty((CharSequence) null)) {
                if (this.f2593b == null) {
                    C0564m0 m0Var = new C0564m0(getContext(), (AttributeSet) null, R.attr.actionBarTabTextStyle);
                    m0Var.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    m0Var.setLayoutParams(layoutParams);
                    addView(m0Var);
                    this.f2593b = m0Var;
                }
                this.f2593b.setText((CharSequence) null);
                this.f2593b.setVisibility(0);
            } else {
                C0564m0 m0Var2 = this.f2593b;
                if (m0Var2 != null) {
                    m0Var2.setVisibility(8);
                    this.f2593b.setText((CharSequence) null);
                }
            }
            K1.setTooltipText(this, (CharSequence) null);
        }
    }

    public g(Context context) {
        super(context);
        setHorizontalScrollBarEnabled(false);
        s a3 = s.a(context);
        setContentHeight(a3.c());
        this.f2588g = a3.f4268a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
        d dVar = new d(getContext(), (AttributeSet) null, R.attr.actionBarTabBarStyle);
        dVar.setMeasureWithLargestChildEnabled(true);
        dVar.setGravity(17);
        dVar.setLayoutParams(new d.a(-2, -1));
        this.f2584c = dVar;
        addView(dVar, new ViewGroup.LayoutParams(-2, -1));
    }

    public final a a(C0427a.b bVar, boolean z2) {
        a aVar = new a(getContext(), bVar, z2);
        if (z2) {
            aVar.setBackgroundDrawable((Drawable) null);
            aVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.h));
            return aVar;
        }
        aVar.setFocusable(true);
        if (this.f2583b == null) {
            this.f2583b = new f(this);
        }
        aVar.setOnClickListener(this.f2583b);
        return aVar;
    }

    public void addTab(C0427a.b bVar, boolean z2) {
        a a3 = a(bVar, false);
        this.f2584c.addView(a3, new d.a(0, -1, 1.0f));
        T t2 = this.f2585d;
        if (t2 != null) {
            ((e) t2.getAdapter()).notifyDataSetChanged();
        }
        if (z2) {
            a3.setSelected(true);
        }
        if (this.f2586e) {
            requestLayout();
        }
    }

    public void animateToTab(int i2) {
        View childAt = this.f2584c.getChildAt(i2);
        C0547g1 g1Var = this.f2582a;
        if (g1Var != null) {
            removeCallbacks(g1Var);
        }
        C0547g1 g1Var2 = new C0547g1(this, childAt);
        this.f2582a = g1Var2;
        post(g1Var2);
    }

    public void animateToVisibility(int i2) {
        ViewPropertyAnimator viewPropertyAnimator = this.f2590j;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        DecelerateInterpolator decelerateInterpolator = f2581l;
        C0550h1 h1Var = this.f2591k;
        if (i2 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            ViewPropertyAnimator alpha = animate().alpha(1.0f);
            alpha.setDuration(200);
            alpha.setInterpolator(decelerateInterpolator);
            h1Var.f6156b = i2;
            h1Var.f6157c.f2590j = alpha;
            alpha.setListener(h1Var);
            alpha.start();
            return;
        }
        ViewPropertyAnimator alpha2 = animate().alpha(0.0f);
        alpha2.setDuration(200);
        alpha2.setInterpolator(decelerateInterpolator);
        h1Var.f6156b = i2;
        h1Var.f6157c.f2590j = alpha2;
        alpha2.setListener(h1Var);
        alpha2.start();
    }

    public final void b() {
        boolean z2;
        T t2 = this.f2585d;
        if (t2 == null || t2.getParent() != this) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            removeView(this.f2585d);
            addView(this.f2584c, new ViewGroup.LayoutParams(-2, -1));
            setTabSelected(this.f2585d.getSelectedItemPosition());
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0547g1 g1Var = this.f2582a;
        if (g1Var != null) {
            post(g1Var);
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        s a3 = s.a(getContext());
        setContentHeight(a3.c());
        this.f2588g = a3.f4268a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0547g1 g1Var = this.f2582a;
        if (g1Var != null) {
            removeCallbacks(g1Var);
        }
    }

    public void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j2) {
        ((a) view).f2592a.select();
    }

    public void onMeasure(int i2, int i3) {
        boolean z2;
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == 1073741824) {
            z2 = true;
        } else {
            z2 = false;
        }
        setFillViewport(z2);
        d dVar = this.f2584c;
        int childCount = dVar.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f2587f = -1;
        } else {
            if (childCount > 2) {
                this.f2587f = (int) (((float) View.MeasureSpec.getSize(i2)) * 0.4f);
            } else {
                this.f2587f = View.MeasureSpec.getSize(i2) / 2;
            }
            this.f2587f = Math.min(this.f2587f, this.f2588g);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.h, 1073741824);
        if (z2 || !this.f2586e) {
            b();
        } else {
            dVar.measure(0, makeMeasureSpec);
            if (dVar.getMeasuredWidth() > View.MeasureSpec.getSize(i2)) {
                T t2 = this.f2585d;
                if (t2 == null || t2.getParent() != this) {
                    if (this.f2585d == null) {
                        T t3 = new T(getContext(), (AttributeSet) null, R.attr.actionDropDownStyle);
                        t3.setLayoutParams(new d.a(-2, -1));
                        t3.setOnItemSelectedListener(this);
                        this.f2585d = t3;
                    }
                    removeView(dVar);
                    addView(this.f2585d, new ViewGroup.LayoutParams(-2, -1));
                    if (this.f2585d.getAdapter() == null) {
                        this.f2585d.setAdapter((SpinnerAdapter) new e(this));
                    }
                    C0547g1 g1Var = this.f2582a;
                    if (g1Var != null) {
                        removeCallbacks(g1Var);
                        this.f2582a = null;
                    }
                    this.f2585d.setSelection(this.f2589i);
                }
            } else {
                b();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i2, makeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (z2 && measuredWidth != measuredWidth2) {
            setTabSelected(this.f2589i);
        }
    }

    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void removeAllTabs() {
        this.f2584c.removeAllViews();
        T t2 = this.f2585d;
        if (t2 != null) {
            ((e) t2.getAdapter()).notifyDataSetChanged();
        }
        if (this.f2586e) {
            requestLayout();
        }
    }

    public void removeTabAt(int i2) {
        this.f2584c.removeViewAt(i2);
        T t2 = this.f2585d;
        if (t2 != null) {
            ((e) t2.getAdapter()).notifyDataSetChanged();
        }
        if (this.f2586e) {
            requestLayout();
        }
    }

    public void setAllowCollapse(boolean z2) {
        this.f2586e = z2;
    }

    public void setContentHeight(int i2) {
        this.h = i2;
        requestLayout();
    }

    public void setTabSelected(int i2) {
        boolean z2;
        this.f2589i = i2;
        d dVar = this.f2584c;
        int childCount = dVar.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = dVar.getChildAt(i3);
            if (i3 == i2) {
                z2 = true;
            } else {
                z2 = false;
            }
            childAt.setSelected(z2);
            if (z2) {
                animateToTab(i2);
            }
        }
        T t2 = this.f2585d;
        if (t2 != null && i2 >= 0) {
            t2.setSelection(i2);
        }
    }

    public void updateTab(int i2) {
        ((a) this.f2584c.getChildAt(i2)).update();
        T t2 = this.f2585d;
        if (t2 != null) {
            ((e) t2.getAdapter()).notifyDataSetChanged();
        }
        if (this.f2586e) {
            requestLayout();
        }
    }

    public void addTab(C0427a.b bVar, int i2, boolean z2) {
        a a3 = a(bVar, false);
        this.f2584c.addView(a3, i2, new d.a(0, -1, 1.0f));
        T t2 = this.f2585d;
        if (t2 != null) {
            ((e) t2.getAdapter()).notifyDataSetChanged();
        }
        if (z2) {
            a3.setSelected(true);
        }
        if (this.f2586e) {
            requestLayout();
        }
    }
}
