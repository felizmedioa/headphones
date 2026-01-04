package u0;

import B0.q;
import S.C0167x0;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.fragment.app.D;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.h;
import androidx.viewpager2.adapter.j;
import java.lang.reflect.Method;
import s.C0702e;
import t0.C0727a;

public final class m extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f7017a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    public final Rect f7018b = new Rect();

    /* renamed from: c  reason: collision with root package name */
    public final C0731b f7019c = new C0731b();

    /* renamed from: d  reason: collision with root package name */
    public int f7020d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7021e = false;

    /* renamed from: f  reason: collision with root package name */
    public final C0735f f7022f = new C0735f(this);

    /* renamed from: g  reason: collision with root package name */
    public l f7023g;
    public int h = -1;

    /* renamed from: i  reason: collision with root package name */
    public Parcelable f7024i;

    /* renamed from: j  reason: collision with root package name */
    public s f7025j;

    /* renamed from: k  reason: collision with root package name */
    public r f7026k;

    /* renamed from: l  reason: collision with root package name */
    public C0734e f7027l;

    /* renamed from: m  reason: collision with root package name */
    public C0731b f7028m;

    /* renamed from: n  reason: collision with root package name */
    public q f7029n;

    /* renamed from: o  reason: collision with root package name */
    public C0732c f7030o;

    /* renamed from: p  reason: collision with root package name */
    public RecyclerView.d f7031p = null;

    /* renamed from: q  reason: collision with root package name */
    public boolean f7032q = false;

    /* renamed from: r  reason: collision with root package name */
    public boolean f7033r = true;

    /* renamed from: s  reason: collision with root package name */
    public int f7034s = -1;

    /* renamed from: t  reason: collision with root package name */
    public p f7035t;

    public m(Context context) {
        super(context);
        a(context, (AttributeSet) null);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r0v7, types: [m0.m, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v14, types: [u0.c, u0.m$a, java.lang.Object] */
    public final void a(Context context, AttributeSet attributeSet) {
        this.f7035t = new p(this);
        s sVar = new s(this, context);
        this.f7025j = sVar;
        Method method = C0167x0.f1675a;
        sVar.setId(View.generateViewId());
        this.f7025j.setDescendantFocusability(131072);
        l lVar = new l(this, context);
        this.f7023g = lVar;
        this.f7025j.setLayoutManager(lVar);
        this.f7025j.setScrollingTouchSlop(1);
        int[] iArr = C0727a.f6922a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
            this.f7025j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f7025j.addOnChildAttachStateChangeListener(new Object());
            C0734e eVar = new C0734e(this);
            this.f7027l = eVar;
            this.f7029n = new q(12, eVar);
            r rVar = new r(this);
            this.f7026k = rVar;
            rVar.attachToRecyclerView(this.f7025j);
            this.f7025j.addOnScrollListener(this.f7027l);
            C0731b bVar = new C0731b();
            this.f7028m = bVar;
            this.f7027l.f7002a = bVar;
            C0736g gVar = new C0736g(this);
            C0737h hVar = new C0737h(this);
            this.f7028m.f6998a.add(gVar);
            this.f7028m.f6998a.add(hVar);
            this.f7035t.onInitialize(this.f7028m, this.f7025j);
            C0731b bVar2 = this.f7028m;
            bVar2.f6998a.add(this.f7019c);
            ? aVar = new a();
            this.f7030o = aVar;
            this.f7028m.f6998a.add(aVar);
            s sVar2 = this.f7025j;
            attachViewToParent(sVar2, 0, sVar2.getLayoutParams());
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void addItemDecoration(RecyclerView.e eVar) {
        this.f7025j.addItemDecoration(eVar);
    }

    public final void b() {
        RecyclerView.a adapter;
        if (this.h != -1 && (adapter = getAdapter()) != null) {
            Parcelable parcelable = this.f7024i;
            if (parcelable != null) {
                if (adapter instanceof j) {
                    ((j) adapter).restoreState(parcelable);
                }
                this.f7024i = null;
            }
            int max = Math.max(0, Math.min(this.h, adapter.a() - 1));
            this.f7020d = max;
            this.h = -1;
            this.f7025j.scrollToPosition(max);
            this.f7035t.onRestorePendingState();
        }
    }

    public final void c(int i2, boolean z2) {
        int i3;
        int i4;
        C0731b bVar;
        RecyclerView.a adapter = getAdapter();
        boolean z3 = false;
        if (adapter == null) {
            if (this.h != -1) {
                this.h = Math.max(i2, 0);
            }
        } else if (adapter.a() > 0) {
            int min = Math.min(Math.max(i2, 0), adapter.a() - 1);
            int i5 = this.f7020d;
            if (min != i5 || this.f7027l.f7007f != 0) {
                if (min != i5 || !z2) {
                    double d3 = (double) i5;
                    this.f7020d = min;
                    this.f7035t.onSetNewCurrentItem();
                    C0734e eVar = this.f7027l;
                    if (eVar.f7007f != 0) {
                        eVar.c();
                        C0733d dVar = eVar.f7008g;
                        d3 = ((double) dVar.f6999a) + ((double) dVar.f7000b);
                    }
                    C0734e eVar2 = this.f7027l;
                    eVar2.getClass();
                    if (z2) {
                        i3 = 2;
                    } else {
                        i3 = 3;
                    }
                    eVar2.f7006e = i3;
                    if (eVar2.f7009i != min) {
                        z3 = true;
                    }
                    eVar2.f7009i = min;
                    eVar2.a(2);
                    if (z3 && (bVar = eVar2.f7002a) != null) {
                        bVar.onPageSelected(min);
                    }
                    if (!z2) {
                        this.f7025j.scrollToPosition(min);
                        return;
                    }
                    double d4 = (double) min;
                    if (Math.abs(d4 - d3) > 3.0d) {
                        s sVar = this.f7025j;
                        if (d4 > d3) {
                            i4 = min - 3;
                        } else {
                            i4 = min + 3;
                        }
                        sVar.scrollToPosition(i4);
                        s sVar2 = this.f7025j;
                        sVar2.post(new u(min, sVar2));
                        return;
                    }
                    this.f7025j.smoothScrollToPosition(min);
                }
            }
        }
    }

    public final boolean canScrollHorizontally(int i2) {
        return this.f7025j.canScrollHorizontally(i2);
    }

    public final boolean canScrollVertically(int i2) {
        return this.f7025j.canScrollVertically(i2);
    }

    public final void d() {
        r rVar = this.f7026k;
        if (rVar != null) {
            View d3 = rVar.d(this.f7023g);
            if (d3 != null) {
                this.f7023g.getClass();
                int C2 = RecyclerView.f.C(d3);
                if (C2 != this.f7020d && getScrollState() == 0) {
                    this.f7028m.onPageSelected(C2);
                }
                this.f7021e = false;
                return;
            }
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof t) {
            int i2 = ((t) parcelable).f7045a;
            sparseArray.put(this.f7025j.getId(), sparseArray.get(i2));
            sparseArray.remove(i2);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    public CharSequence getAccessibilityClassName() {
        this.f7035t.getClass();
        this.f7035t.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public RecyclerView.a getAdapter() {
        return this.f7025j.getAdapter();
    }

    public int getCurrentItem() {
        return this.f7020d;
    }

    public int getItemDecorationCount() {
        return this.f7025j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f7034s;
    }

    public int getOrientation() {
        return this.f7023g.f3535q;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        s sVar = this.f7025j;
        if (getOrientation() == 0) {
            height = sVar.getWidth() - sVar.getPaddingLeft();
            paddingBottom = sVar.getPaddingRight();
        } else {
            height = sVar.getHeight() - sVar.getPaddingTop();
            paddingBottom = sVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f7027l.f7007f;
    }

    public void invalidateItemDecorations() {
        this.f7025j.invalidateItemDecorations();
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f7035t.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int measuredWidth = this.f7025j.getMeasuredWidth();
        int measuredHeight = this.f7025j.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f7017a;
        rect.left = paddingLeft;
        rect.right = (i4 - i2) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i5 - i3) - getPaddingBottom();
        Rect rect2 = this.f7018b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f7025j.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f7021e) {
            d();
        }
    }

    public final void onMeasure(int i2, int i3) {
        measureChild(this.f7025j, i2, i3);
        int measuredWidth = this.f7025j.getMeasuredWidth();
        int measuredHeight = this.f7025j.getMeasuredHeight();
        int measuredState = this.f7025j.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingTop = getPaddingTop();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i2, measuredState), View.resolveSizeAndState(Math.max(getPaddingBottom() + paddingTop + measuredHeight, getSuggestedMinimumHeight()), i3, measuredState << 16));
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof t)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        t tVar = (t) parcelable;
        super.onRestoreInstanceState(tVar.getSuperState());
        this.h = tVar.f7046b;
        this.f7024i = tVar.f7047c;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, u0.t] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f7045a = this.f7025j.getId();
        int i2 = this.h;
        if (i2 == -1) {
            i2 = this.f7020d;
        }
        baseSavedState.f7046b = i2;
        Parcelable parcelable = this.f7024i;
        if (parcelable != null) {
            baseSavedState.f7047c = parcelable;
            return baseSavedState;
        }
        RecyclerView.a adapter = this.f7025j.getAdapter();
        if (adapter instanceof j) {
            h hVar = (h) ((j) adapter);
            hVar.getClass();
            C0702e eVar = hVar.f3947e;
            int e2 = eVar.e();
            C0702e eVar2 = hVar.f3948f;
            Bundle bundle = new Bundle(eVar2.e() + e2);
            for (int i3 = 0; i3 < eVar.e(); i3++) {
                long d3 = eVar.d(i3);
                D d4 = (D) eVar.c(d3, (Long) null);
                if (d4 != null && d4.j()) {
                    hVar.f3946d.putFragment(bundle, "f#" + d3, d4);
                }
            }
            for (int i4 = 0; i4 < eVar2.e(); i4++) {
                long d5 = eVar2.d(i4);
                if (hVar.f(d5)) {
                    bundle.putParcelable("s#" + d5, (Parcelable) eVar2.c(d5, (Long) null));
                }
            }
            baseSavedState.f7047c = bundle;
        }
        return baseSavedState;
    }

    public void onViewAdded(View view) {
        throw new IllegalStateException(m.class.getSimpleName().concat(" does not support direct child views"));
    }

    public final boolean performAccessibilityAction(int i2, Bundle bundle) {
        int i3;
        this.f7035t.getClass();
        if (i2 != 8192 && i2 != 4096) {
            return super.performAccessibilityAction(i2, bundle);
        }
        p pVar = this.f7035t;
        pVar.getClass();
        if (i2 == 8192 || i2 == 4096) {
            m mVar = pVar.f7042d;
            if (i2 == 8192) {
                i3 = mVar.getCurrentItem() - 1;
            } else {
                i3 = mVar.getCurrentItem() + 1;
            }
            if (mVar.f7033r) {
                mVar.c(i3, true);
            }
            return true;
        }
        throw new IllegalStateException();
    }

    public void registerOnPageChangeCallback(a aVar) {
        this.f7019c.f6998a.add(aVar);
    }

    public void removeItemDecoration(RecyclerView.e eVar) {
        this.f7025j.removeItemDecoration(eVar);
    }

    public void removeItemDecorationAt(int i2) {
        this.f7025j.removeItemDecorationAt(i2);
    }

    public void requestTransform() {
        this.f7030o.getClass();
    }

    public void setAdapter(RecyclerView.a aVar) {
        RecyclerView.a adapter = this.f7025j.getAdapter();
        this.f7035t.onDetachAdapter(adapter);
        C0735f fVar = this.f7022f;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(fVar);
        }
        this.f7025j.setAdapter(aVar);
        this.f7020d = 0;
        b();
        this.f7035t.onAttachAdapter(aVar);
        if (aVar != null) {
            aVar.registerAdapterDataObserver(fVar);
        }
    }

    public void setCurrentItem(int i2) {
        setCurrentItem(i2, true);
    }

    public void setLayoutDirection(int i2) {
        super.setLayoutDirection(i2);
        this.f7035t.onSetLayoutDirection();
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 >= 1 || i2 == -1) {
            this.f7034s = i2;
            this.f7025j.requestLayout();
            return;
        }
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setOrientation(int i2) {
        this.f7023g.setOrientation(i2);
        this.f7035t.onSetOrientation();
    }

    public void setPageTransformer(q qVar) {
        if (qVar != null) {
            if (!this.f7032q) {
                this.f7031p = this.f7025j.getItemAnimator();
                this.f7032q = true;
            }
            this.f7025j.setItemAnimator((RecyclerView.d) null);
        } else if (this.f7032q) {
            this.f7025j.setItemAnimator(this.f7031p);
            this.f7031p = null;
            this.f7032q = false;
        }
        this.f7030o.getClass();
        if (qVar != null) {
            this.f7030o.getClass();
            requestTransform();
        }
    }

    public void setUserInputEnabled(boolean z2) {
        this.f7033r = z2;
        this.f7035t.onSetUserInputEnabled();
    }

    public void unregisterOnPageChangeCallback(a aVar) {
        this.f7019c.f6998a.remove(aVar);
    }

    public void addItemDecoration(RecyclerView.e eVar, int i2) {
        this.f7025j.addItemDecoration(eVar, i2);
    }

    public void setCurrentItem(int i2, boolean z2) {
        Object obj = this.f7029n.f279b;
        c(i2, z2);
    }

    public m(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public m(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context, attributeSet);
    }

    public m(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        a(context, attributeSet);
    }

    public static abstract class a {
        public void onPageScrollStateChanged(int i2) {
        }

        public void onPageSelected(int i2) {
        }

        public void onPageScrolled(int i2, float f2, int i3) {
        }
    }
}
