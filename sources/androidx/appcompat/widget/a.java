package androidx.appcompat.widget;

import S.C0125c;
import S.C0129e;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.bumptech.glide.manager.s;
import com.syrstore.buds3prosamsung.R;
import java.util.ArrayList;
import m.C0507A;
import m.C0508B;
import m.C0510b;
import m.H;
import m.l;
import m.p;
import m.x;
import n.C0563m;
import n.C0566n;
import n.C0569o;
import n.E;
import n.K1;

public class a extends C0510b implements C0125c {

    /* renamed from: A  reason: collision with root package name */
    public b f2538A;

    /* renamed from: B  reason: collision with root package name */
    public final C0563m f2539B = new C0563m(this);

    /* renamed from: C  reason: collision with root package name */
    public int f2540C;

    /* renamed from: j  reason: collision with root package name */
    public c f2541j;

    /* renamed from: k  reason: collision with root package name */
    public Drawable f2542k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f2543l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2544m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f2545n;

    /* renamed from: o  reason: collision with root package name */
    public int f2546o;

    /* renamed from: p  reason: collision with root package name */
    public int f2547p;

    /* renamed from: q  reason: collision with root package name */
    public int f2548q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f2549r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f2550s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f2551t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f2552u;

    /* renamed from: v  reason: collision with root package name */
    public int f2553v;

    /* renamed from: w  reason: collision with root package name */
    public final SparseBooleanArray f2554w = new SparseBooleanArray();

    /* renamed from: x  reason: collision with root package name */
    public d f2555x;

    /* renamed from: y  reason: collision with root package name */
    public C0006a f2556y;

    /* renamed from: z  reason: collision with root package name */
    public b f2557z;

    /* renamed from: androidx.appcompat.widget.a$a  reason: collision with other inner class name */
    public class C0006a extends x {
        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public C0006a(android.content.Context r8, m.H r9, android.view.View r10) {
            /*
                r6 = this;
                androidx.appcompat.widget.a.this = r7
                r4 = 0
                r5 = 2130903074(0x7f030022, float:1.7412956E38)
                r0 = r6
                r1 = r8
                r2 = r9
                r3 = r10
                r0.<init>(r1, r2, r3, r4, r5)
                m.p r8 = r2.f5720C
                int r8 = r8.f5856x
                r9 = 32
                r8 = r8 & r9
                if (r8 != r9) goto L_0x0017
                goto L_0x0022
            L_0x0017:
                androidx.appcompat.widget.a$c r8 = r7.f2541j
                if (r8 != 0) goto L_0x001f
                m.B r8 = r7.h
                android.view.View r8 = (android.view.View) r8
            L_0x001f:
                r6.setAnchorView(r8)
            L_0x0022:
                n.m r7 = r7.f2539B
                r6.setPresenterCallback(r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.a.C0006a.<init>(androidx.appcompat.widget.a, android.content.Context, m.H, android.view.View):void");
        }

        public final void c() {
            a aVar = a.this;
            aVar.f2556y = null;
            aVar.f2540C = 0;
            super.c();
        }
    }

    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final d f2559a;

        public b(d dVar) {
            this.f2559a = dVar;
        }

        public void run() {
            a aVar = a.this;
            l lVar = aVar.f5741c;
            if (lVar != null) {
                lVar.changeMenuMode();
            }
            View view = (View) aVar.h;
            if (!(view == null || view.getWindowToken() == null)) {
                d dVar = this.f2559a;
                if (!dVar.b()) {
                    if (dVar.f5876f != null) {
                        dVar.d(0, 0, false, false);
                    }
                }
                aVar.f2555x = dVar;
            }
            aVar.f2557z = null;
        }
    }

    public class c extends E implements C0569o {
        public c(Context context) {
            super(context, (AttributeSet) null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            K1.setTooltipText(this, getContentDescription());
            setOnTouchListener(new c(this, this));
        }

        public final boolean a() {
            return false;
        }

        public final boolean b() {
            return false;
        }

        public final boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            a.this.k();
            return true;
        }

        public final boolean setFrame(int i2, int i3, int i4, int i5) {
            boolean frame = super.setFrame(i2, i3, i4, i5);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (!(drawable == null || background == null)) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                L.c.setHotspotBounds(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    public class d extends x {
        public d(Context context, l lVar, View view, boolean z2) {
            super(context, lVar, view, z2, R.attr.actionOverflowMenuStyle);
            setGravity(8388613);
            setPresenterCallback(a.this.f2539B);
        }

        public final void c() {
            a aVar = a.this;
            l lVar = aVar.f5741c;
            if (lVar != null) {
                lVar.close();
            }
            aVar.f2555x = null;
            super.c();
        }
    }

    public a(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
    }

    public final boolean a(ViewGroup viewGroup, int i2) {
        if (viewGroup.getChildAt(i2) == this.f2541j) {
            return false;
        }
        viewGroup.removeViewAt(i2);
        return true;
    }

    public void bindItemView(p pVar, C0507A a3) {
        a3.initialize(pVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) a3;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.h);
        if (this.f2538A == null) {
            this.f2538A = new b(this);
        }
        actionMenuItemView.setPopupCallback(this.f2538A);
    }

    /* JADX WARNING: Removed duplicated region for block: B:98:0x013d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c() {
        /*
            r20 = this;
            r0 = r20
            m.l r1 = r0.f5741c
            r3 = 0
            if (r1 == 0) goto L_0x0010
            java.util.ArrayList r1 = r1.i()
            int r4 = r1.size()
            goto L_0x0012
        L_0x0010:
            r1 = 0
            r4 = 0
        L_0x0012:
            int r5 = r0.f2548q
            int r6 = r0.f2547p
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
            m.B r8 = r0.h
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
        L_0x0022:
            r13 = 2
            r14 = 1
            if (r9 >= r4) goto L_0x004a
            java.lang.Object r15 = r1.get(r9)
            m.p r15 = (m.p) r15
            int r3 = r15.f5857y
            r2 = r3 & 2
            if (r2 != r13) goto L_0x0035
            int r11 = r11 + 1
            goto L_0x003d
        L_0x0035:
            r2 = r3 & 1
            if (r2 != r14) goto L_0x003c
            int r12 = r12 + 1
            goto L_0x003d
        L_0x003c:
            r10 = 1
        L_0x003d:
            boolean r2 = r0.f2552u
            if (r2 == 0) goto L_0x0046
            boolean r2 = r15.f5832C
            if (r2 == 0) goto L_0x0046
            r5 = 0
        L_0x0046:
            int r9 = r9 + 1
            r3 = 0
            goto L_0x0022
        L_0x004a:
            boolean r2 = r0.f2544m
            if (r2 == 0) goto L_0x0055
            if (r10 != 0) goto L_0x0053
            int r12 = r12 + r11
            if (r12 <= r5) goto L_0x0055
        L_0x0053:
            int r5 = r5 + -1
        L_0x0055:
            int r5 = r5 - r11
            android.util.SparseBooleanArray r2 = r0.f2554w
            r2.clear()
            boolean r3 = r0.f2550s
            if (r3 == 0) goto L_0x0068
            int r3 = r0.f2553v
            int r9 = r6 / r3
            int r10 = r6 % r3
            int r10 = r10 / r9
            int r3 = r3 + r10
            goto L_0x006a
        L_0x0068:
            r3 = 0
            r9 = 0
        L_0x006a:
            r10 = 0
            r11 = 0
        L_0x006c:
            if (r10 >= r4) goto L_0x015a
            java.lang.Object r12 = r1.get(r10)
            m.p r12 = (m.p) r12
            int r15 = r12.f5857y
            r14 = r15 & 2
            if (r14 != r13) goto L_0x007c
            r14 = 1
            goto L_0x007d
        L_0x007c:
            r14 = 0
        L_0x007d:
            int r13 = r12.f5835b
            if (r14 == 0) goto L_0x00ad
            r14 = 0
            android.view.View r15 = r0.f(r12, r14, r8)
            boolean r14 = r0.f2550s
            if (r14 == 0) goto L_0x0092
            r14 = 0
            int r18 = androidx.appcompat.widget.ActionMenuView.j(r15, r3, r9, r7, r14)
            int r9 = r9 - r18
            goto L_0x0095
        L_0x0092:
            r15.measure(r7, r7)
        L_0x0095:
            int r14 = r15.getMeasuredWidth()
            int r6 = r6 - r14
            if (r11 != 0) goto L_0x009d
            r11 = r14
        L_0x009d:
            r14 = 1
            if (r13 == 0) goto L_0x00a3
            r2.put(r13, r14)
        L_0x00a3:
            r12.setIsActionButton(r14)
            r19 = r1
            r18 = r4
        L_0x00aa:
            r4 = 0
            goto L_0x014e
        L_0x00ad:
            r14 = 1
            r15 = r15 & 1
            if (r15 != r14) goto L_0x0144
            boolean r14 = r2.get(r13)
            if (r5 > 0) goto L_0x00ba
            if (r14 == 0) goto L_0x00c4
        L_0x00ba:
            if (r6 <= 0) goto L_0x00c4
            boolean r15 = r0.f2550s
            if (r15 == 0) goto L_0x00c2
            if (r9 <= 0) goto L_0x00c4
        L_0x00c2:
            r15 = 1
            goto L_0x00c5
        L_0x00c4:
            r15 = 0
        L_0x00c5:
            r18 = r4
            r16 = r5
            if (r15 == 0) goto L_0x00fa
            r4 = 0
            android.view.View r5 = r0.f(r12, r4, r8)
            boolean r4 = r0.f2550s
            if (r4 == 0) goto L_0x00df
            r4 = 0
            int r19 = androidx.appcompat.widget.ActionMenuView.j(r5, r3, r9, r7, r4)
            int r9 = r9 - r19
            if (r19 != 0) goto L_0x00e2
            r15 = 0
            goto L_0x00e2
        L_0x00df:
            r5.measure(r7, r7)
        L_0x00e2:
            int r4 = r5.getMeasuredWidth()
            int r6 = r6 - r4
            if (r11 != 0) goto L_0x00ea
            r11 = r4
        L_0x00ea:
            boolean r4 = r0.f2550s
            if (r4 == 0) goto L_0x00f5
            if (r6 < 0) goto L_0x00f2
        L_0x00f0:
            r4 = 1
            goto L_0x00f3
        L_0x00f2:
            r4 = 0
        L_0x00f3:
            r15 = r15 & r4
            goto L_0x00fa
        L_0x00f5:
            int r4 = r6 + r11
            if (r4 <= 0) goto L_0x00f2
            goto L_0x00f0
        L_0x00fa:
            if (r15 == 0) goto L_0x0105
            if (r13 == 0) goto L_0x0105
            r4 = 1
            r2.put(r13, r4)
        L_0x0102:
            r19 = r1
            goto L_0x0139
        L_0x0105:
            if (r14 == 0) goto L_0x0102
            r4 = 0
            r2.put(r13, r4)
            r5 = r16
            r14 = 0
        L_0x010e:
            if (r14 >= r10) goto L_0x0136
            java.lang.Object r4 = r1.get(r14)
            m.p r4 = (m.p) r4
            int r0 = r4.f5835b
            if (r0 != r13) goto L_0x012d
            int r0 = r4.f5856x
            r16 = r0
            r0 = 32
            r19 = r1
            r1 = r16 & 32
            if (r1 != r0) goto L_0x0128
            int r5 = r5 + 1
        L_0x0128:
            r0 = 0
            r4.setIsActionButton(r0)
            goto L_0x012f
        L_0x012d:
            r19 = r1
        L_0x012f:
            int r14 = r14 + 1
            r0 = r20
            r1 = r19
            goto L_0x010e
        L_0x0136:
            r19 = r1
            goto L_0x013b
        L_0x0139:
            r5 = r16
        L_0x013b:
            if (r15 == 0) goto L_0x013f
            int r5 = r5 + -1
        L_0x013f:
            r12.setIsActionButton(r15)
            goto L_0x00aa
        L_0x0144:
            r19 = r1
            r18 = r4
            r16 = r5
            r4 = 0
            r12.setIsActionButton(r4)
        L_0x014e:
            int r10 = r10 + 1
            r0 = r20
            r4 = r18
            r1 = r19
            r13 = 2
            r14 = 1
            goto L_0x006c
        L_0x015a:
            r17 = 1
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.a.c():boolean");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, java.lang.Object, n.n] */
    public final Parcelable d() {
        ? obj = new Object();
        obj.f6176a = this.f2540C;
        return obj;
    }

    public final boolean e(H h) {
        boolean z2 = false;
        if (!h.hasVisibleItems()) {
            return false;
        }
        H h2 = h;
        while (true) {
            l lVar = h2.f5719B;
            if (lVar == this.f5741c) {
                break;
            }
            h2 = lVar;
        }
        ViewGroup viewGroup = (ViewGroup) this.h;
        View view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i2);
                if ((childAt instanceof C0507A) && ((C0507A) childAt).getItemData() == h2.f5720C) {
                    view = childAt;
                    break;
                }
                i2++;
            }
        }
        if (view == null) {
            return false;
        }
        this.f2540C = h.f5720C.f5834a;
        int size = h.f5805f.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            MenuItem item = h.getItem(i3);
            if (item.isVisible() && item.getIcon() != null) {
                z2 = true;
                break;
            }
            i3++;
        }
        C0006a aVar = new C0006a(this.f5740b, h, view);
        this.f2556y = aVar;
        aVar.setForceShowIcon(z2);
        this.f2556y.show();
        super.e(h);
        return true;
    }

    public final View f(p pVar, View view, ViewGroup viewGroup) {
        int i2;
        View actionView = pVar.getActionView();
        if (actionView == null || pVar.e()) {
            actionView = super.f(pVar, view, viewGroup);
        }
        if (pVar.f5832C) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        actionView.setVisibility(i2);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof ActionMenuView.a)) {
            actionView.setLayoutParams(ActionMenuView.h(layoutParams));
        }
        return actionView;
    }

    public final boolean h(p pVar) {
        if ((pVar.f5856x & 32) == 32) {
            return true;
        }
        return false;
    }

    public final boolean i() {
        C0508B b3;
        b bVar = this.f2557z;
        if (bVar == null || (b3 = this.h) == null) {
            d dVar = this.f2555x;
            if (dVar == null) {
                return false;
            }
            dVar.dismiss();
            return true;
        }
        ((View) b3).removeCallbacks(bVar);
        this.f2557z = null;
        return true;
    }

    public void initForMenu(Context context, l lVar) {
        super.initForMenu(context, lVar);
        Resources resources = context.getResources();
        s a3 = s.a(context);
        if (!this.f2545n) {
            this.f2544m = true;
        }
        if (!this.f2551t) {
            this.f2546o = a3.f4268a.getResources().getDisplayMetrics().widthPixels / 2;
        }
        if (!this.f2549r) {
            this.f2548q = a3.b();
        }
        int i2 = this.f2546o;
        if (this.f2544m) {
            if (this.f2541j == null) {
                c cVar = new c(this.f5739a);
                this.f2541j = cVar;
                if (this.f2543l) {
                    cVar.setImageDrawable(this.f2542k);
                    this.f2542k = null;
                    this.f2543l = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f2541j.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i2 -= this.f2541j.getMeasuredWidth();
        } else {
            this.f2541j = null;
        }
        this.f2547p = i2;
        this.f2553v = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    public final boolean j() {
        d dVar = this.f2555x;
        if (dVar == null || !dVar.b()) {
            return false;
        }
        return true;
    }

    public final boolean k() {
        l lVar;
        if (this.f2544m && !j() && (lVar = this.f5741c) != null && this.h != null && this.f2557z == null) {
            lVar.flagActionItems();
            if (!lVar.f5808j.isEmpty()) {
                b bVar = new b(new d(this.f5740b, this.f5741c, this.f2541j, true));
                this.f2557z = bVar;
                ((View) this.h).post(bVar);
                return true;
            }
        }
        return false;
    }

    public void onCloseMenu(l lVar, boolean z2) {
        i();
        C0006a aVar = this.f2556y;
        if (aVar != null) {
            aVar.dismiss();
        }
        super.onCloseMenu(lVar, z2);
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (!this.f2549r) {
            this.f2548q = s.a(this.f5740b).b();
        }
        l lVar = this.f5741c;
        if (lVar != null) {
            lVar.onItemsChanged(true);
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        int i2;
        MenuItem findItem;
        if ((parcelable instanceof C0566n) && (i2 = ((C0566n) parcelable).f6176a) > 0 && (findItem = this.f5741c.findItem(i2)) != null) {
            e((H) findItem.getSubMenu());
        }
    }

    public void onSubUiVisibilityChanged(boolean z2) {
        if (z2) {
            super.e((H) null);
            return;
        }
        l lVar = this.f5741c;
        if (lVar != null) {
            lVar.close(false);
        }
    }

    public void setExpandedActionViewsExclusive(boolean z2) {
        this.f2552u = z2;
    }

    public void setItemLimit(int i2) {
        this.f2548q = i2;
        this.f2549r = true;
    }

    public void setMenuView(ActionMenuView actionMenuView) {
        this.h = actionMenuView;
        actionMenuView.initialize(this.f5741c);
    }

    public void setOverflowIcon(Drawable drawable) {
        c cVar = this.f2541j;
        if (cVar != null) {
            cVar.setImageDrawable(drawable);
            return;
        }
        this.f2543l = true;
        this.f2542k = drawable;
    }

    public void setReserveOverflow(boolean z2) {
        this.f2544m = z2;
        this.f2545n = true;
    }

    public void setWidthLimit(int i2, boolean z2) {
        this.f2546o = i2;
        this.f2550s = z2;
        this.f2551t = true;
    }

    public void updateMenuView(boolean z2) {
        ArrayList arrayList;
        C0508B b3;
        super.updateMenuView(z2);
        ((View) this.h).requestLayout();
        l lVar = this.f5741c;
        boolean z3 = false;
        if (lVar != null) {
            lVar.flagActionItems();
            ArrayList arrayList2 = lVar.f5807i;
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0129e eVar = ((p) arrayList2.get(i2)).f5830A;
                if (eVar != null) {
                    eVar.setSubUiVisibilityListener(this);
                }
            }
        }
        l lVar2 = this.f5741c;
        if (lVar2 != null) {
            lVar2.flagActionItems();
            arrayList = lVar2.f5808j;
        } else {
            arrayList = null;
        }
        if (this.f2544m && arrayList != null) {
            int size2 = arrayList.size();
            if (size2 == 1) {
                z3 = !((p) arrayList.get(0)).f5832C;
            } else if (size2 > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if (this.f2541j == null) {
                this.f2541j = new c(this.f5739a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f2541j.getParent();
            if (viewGroup != this.h) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f2541j);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.h;
                c cVar = this.f2541j;
                actionMenuView.getClass();
                ActionMenuView.a aVar = new ActionMenuView.a(-2, -2);
                aVar.gravity = 16;
                aVar.f2374a = true;
                actionMenuView.addView(cVar, aVar);
            }
        } else {
            c cVar2 = this.f2541j;
            if (cVar2 != null && cVar2.getParent() == (b3 = this.h)) {
                ((ViewGroup) b3).removeView(this.f2541j);
            }
        }
        ((ActionMenuView) this.h).setOverflowReserved(this.f2544m);
    }
}
