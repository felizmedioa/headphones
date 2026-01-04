package m;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.syrstore.buds3prosamsung.R;
import java.util.ArrayList;
import java.util.Iterator;
import n.C0529a1;
import n.G0;

/* renamed from: m.g  reason: case insensitive filesystem */
public final class C0515g extends v implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: A  reason: collision with root package name */
    public boolean f5754A;

    /* renamed from: b  reason: collision with root package name */
    public final Context f5755b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5756c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5757d;

    /* renamed from: e  reason: collision with root package name */
    public final int f5758e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f5759f;

    /* renamed from: g  reason: collision with root package name */
    public final Handler f5760g;
    public final ArrayList h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f5761i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    public final C0511c f5762j = new C0511c(this);

    /* renamed from: k  reason: collision with root package name */
    public final C0512d f5763k = new C0512d(this);

    /* renamed from: l  reason: collision with root package name */
    public final C0514f f5764l = new C0514f(this);

    /* renamed from: m  reason: collision with root package name */
    public int f5765m;

    /* renamed from: n  reason: collision with root package name */
    public int f5766n;

    /* renamed from: o  reason: collision with root package name */
    public View f5767o;

    /* renamed from: p  reason: collision with root package name */
    public View f5768p;

    /* renamed from: q  reason: collision with root package name */
    public int f5769q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f5770r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f5771s;

    /* renamed from: t  reason: collision with root package name */
    public int f5772t;

    /* renamed from: u  reason: collision with root package name */
    public int f5773u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f5774v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f5775w;

    /* renamed from: x  reason: collision with root package name */
    public y f5776x;

    /* renamed from: y  reason: collision with root package name */
    public ViewTreeObserver f5777y;

    /* renamed from: z  reason: collision with root package name */
    public PopupWindow.OnDismissListener f5778z;

    /* renamed from: m.g$a */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final C0529a1 f5779a;

        /* renamed from: b  reason: collision with root package name */
        public final l f5780b;

        /* renamed from: c  reason: collision with root package name */
        public final int f5781c;

        public a(C0529a1 a1Var, l lVar, int i2) {
            this.f5779a = a1Var;
            this.f5780b = lVar;
            this.f5781c = i2;
        }
    }

    public C0515g(Context context, View view, int i2, int i3, boolean z2) {
        int i4 = 0;
        this.f5765m = 0;
        this.f5766n = 0;
        this.f5755b = context;
        this.f5767o = view;
        this.f5757d = i2;
        this.f5758e = i3;
        this.f5759f = z2;
        this.f5774v = false;
        this.f5769q = view.getLayoutDirection() != 1 ? 1 : i4;
        Resources resources = context.getResources();
        this.f5756c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f5760g = new Handler();
    }

    public final boolean a() {
        ArrayList arrayList = this.f5761i;
        if (arrayList.size() <= 0 || !((a) arrayList.get(0)).f5779a.f6067F.isShowing()) {
            return false;
        }
        return true;
    }

    public void addMenu(l lVar) {
        lVar.addMenuPresenter(this, this.f5755b);
        if (a()) {
            j(lVar);
        } else {
            this.h.add(lVar);
        }
    }

    public final boolean c() {
        return false;
    }

    public final Parcelable d() {
        return null;
    }

    public void dismiss() {
        ArrayList arrayList = this.f5761i;
        int size = arrayList.size();
        if (size > 0) {
            a[] aVarArr = (a[]) arrayList.toArray(new a[size]);
            for (int i2 = size - 1; i2 >= 0; i2--) {
                a aVar = aVarArr[i2];
                if (aVar.f5779a.f6067F.isShowing()) {
                    aVar.f5779a.dismiss();
                }
            }
        }
    }

    public final boolean e(H h2) {
        Iterator it = this.f5761i.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (h2 == aVar.f5780b) {
                aVar.f5779a.f6070c.requestFocus();
                return true;
            }
        }
        if (!h2.hasVisibleItems()) {
            return false;
        }
        addMenu(h2);
        y yVar = this.f5776x;
        if (yVar != null) {
            yVar.a(h2);
        }
        return true;
    }

    public final G0 f() {
        ArrayList arrayList = this.f5761i;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((a) arrayList.get(arrayList.size() - 1)).f5779a.f6070c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0127, code lost:
        if (((r6.getWidth() + r11[0]) + r5) > r10.right) goto L_0x0129;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x012c, code lost:
        r6 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0131, code lost:
        if ((r11[0] - r5) < 0) goto L_0x012c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(m.l r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            android.content.Context r2 = r0.f5755b
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r2)
            m.i r4 = new m.i
            boolean r5 = r0.f5759f
            r6 = 2131427339(0x7f0b000b, float:1.8476291E38)
            r4.<init>(r1, r3, r5, r6)
            boolean r5 = r0.a()
            r6 = 1
            if (r5 != 0) goto L_0x0023
            boolean r5 = r0.f5774v
            if (r5 == 0) goto L_0x0023
            r4.setForceShowIcon(r6)
            goto L_0x0030
        L_0x0023:
            boolean r5 = r0.a()
            if (r5 == 0) goto L_0x0030
            boolean r5 = m.v.i(r1)
            r4.setForceShowIcon(r5)
        L_0x0030:
            int r5 = r0.f5756c
            int r5 = m.v.h(r4, r2, r5)
            n.a1 r7 = new n.a1
            int r8 = r0.f5757d
            int r9 = r0.f5758e
            r10 = 0
            r7.<init>(r2, r10, r8, r9)
            m.f r2 = r0.f5764l
            r7.setHoverListener(r2)
            r7.setOnItemClickListener(r0)
            r7.setOnDismissListener(r0)
            android.view.View r2 = r0.f5767o
            r7.setAnchorView(r2)
            int r2 = r0.f5766n
            r7.setDropDownGravity(r2)
            r7.setModal(r6)
            r2 = 2
            r7.setInputMethodMode(r2)
            r7.setAdapter(r4)
            r7.setContentWidth(r5)
            int r4 = r0.f5766n
            r7.setDropDownGravity(r4)
            java.util.ArrayList r4 = r0.f5761i
            int r8 = r4.size()
            r9 = 0
            if (r8 <= 0) goto L_0x00eb
            int r8 = r4.size()
            int r8 = r8 - r6
            java.lang.Object r8 = r4.get(r8)
            m.g$a r8 = (m.C0515g.a) r8
            m.l r11 = r8.f5780b
            java.util.ArrayList r12 = r11.f5805f
            int r12 = r12.size()
            r13 = 0
        L_0x0084:
            if (r13 >= r12) goto L_0x009a
            android.view.MenuItem r14 = r11.getItem(r13)
            boolean r15 = r14.hasSubMenu()
            if (r15 == 0) goto L_0x0097
            android.view.SubMenu r15 = r14.getSubMenu()
            if (r1 != r15) goto L_0x0097
            goto L_0x009b
        L_0x0097:
            int r13 = r13 + 1
            goto L_0x0084
        L_0x009a:
            r14 = r10
        L_0x009b:
            if (r14 != 0) goto L_0x00a1
            r2 = r10
            r16 = 1
            goto L_0x00ef
        L_0x00a1:
            n.a1 r11 = r8.f5779a
            n.G0 r11 = r11.f6070c
            android.widget.ListAdapter r12 = r11.getAdapter()
            boolean r13 = r12 instanceof android.widget.HeaderViewListAdapter
            if (r13 == 0) goto L_0x00ba
            android.widget.HeaderViewListAdapter r12 = (android.widget.HeaderViewListAdapter) r12
            int r13 = r12.getHeadersCount()
            android.widget.ListAdapter r12 = r12.getWrappedAdapter()
            m.i r12 = (m.i) r12
            goto L_0x00bd
        L_0x00ba:
            m.i r12 = (m.i) r12
            r13 = 0
        L_0x00bd:
            int r15 = r12.getCount()
            r6 = 0
            r16 = 1
        L_0x00c4:
            r2 = -1
            if (r6 >= r15) goto L_0x00d2
            m.p r10 = r12.getItem(r6)
            if (r14 != r10) goto L_0x00ce
            goto L_0x00d3
        L_0x00ce:
            int r6 = r6 + 1
            r10 = 0
            goto L_0x00c4
        L_0x00d2:
            r6 = -1
        L_0x00d3:
            if (r6 != r2) goto L_0x00d7
        L_0x00d5:
            r2 = 0
            goto L_0x00ef
        L_0x00d7:
            int r6 = r6 + r13
            int r2 = r11.getFirstVisiblePosition()
            int r6 = r6 - r2
            if (r6 < 0) goto L_0x00d5
            int r2 = r11.getChildCount()
            if (r6 < r2) goto L_0x00e6
            goto L_0x00d5
        L_0x00e6:
            android.view.View r2 = r11.getChildAt(r6)
            goto L_0x00ef
        L_0x00eb:
            r16 = 1
            r2 = 0
            r8 = 0
        L_0x00ef:
            if (r2 == 0) goto L_0x019e
            r7.setTouchModal(r9)
            r6 = 0
            r7.setEnterTransition(r6)
            int r6 = r4.size()
            int r6 = r6 + -1
            java.lang.Object r6 = r4.get(r6)
            m.g$a r6 = (m.C0515g.a) r6
            n.a1 r6 = r6.f5779a
            n.G0 r6 = r6.f6070c
            r10 = 2
            int[] r11 = new int[r10]
            r6.getLocationOnScreen(r11)
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>()
            android.view.View r12 = r0.f5768p
            r12.getWindowVisibleDisplayFrame(r10)
            int r12 = r0.f5769q
            r13 = 1
            if (r12 != r13) goto L_0x012e
            r11 = r11[r9]
            int r6 = r6.getWidth()
            int r6 = r6 + r11
            int r6 = r6 + r5
            int r10 = r10.right
            if (r6 <= r10) goto L_0x012c
        L_0x0129:
            r6 = 0
        L_0x012a:
            r13 = 1
            goto L_0x0134
        L_0x012c:
            r6 = 1
            goto L_0x012a
        L_0x012e:
            r6 = r11[r9]
            int r6 = r6 - r5
            if (r6 >= 0) goto L_0x0129
            goto L_0x012c
        L_0x0134:
            if (r6 != r13) goto L_0x0138
            r13 = 1
            goto L_0x0139
        L_0x0138:
            r13 = 0
        L_0x0139:
            r0.f5769q = r6
            int r6 = android.os.Build.VERSION.SDK_INT
            r10 = 26
            r11 = 5
            if (r6 < r10) goto L_0x0148
            r7.setAnchorView(r2)
            r10 = 0
            r12 = 0
            goto L_0x017b
        L_0x0148:
            r10 = 2
            int[] r6 = new int[r10]
            android.view.View r12 = r0.f5767o
            r12.getLocationOnScreen(r6)
            int[] r10 = new int[r10]
            r2.getLocationOnScreen(r10)
            int r12 = r0.f5766n
            r12 = r12 & 7
            if (r12 != r11) goto L_0x016f
            r12 = r6[r9]
            android.view.View r14 = r0.f5767o
            int r14 = r14.getWidth()
            int r14 = r14 + r12
            r6[r9] = r14
            r12 = r10[r9]
            int r14 = r2.getWidth()
            int r14 = r14 + r12
            r10[r9] = r14
        L_0x016f:
            r12 = r10[r9]
            r14 = r6[r9]
            int r12 = r12 - r14
            r16 = 1
            r10 = r10[r16]
            r6 = r6[r16]
            int r10 = r10 - r6
        L_0x017b:
            int r6 = r0.f5766n
            r6 = r6 & r11
            if (r6 != r11) goto L_0x018a
            if (r13 == 0) goto L_0x0184
            int r12 = r12 + r5
            goto L_0x0193
        L_0x0184:
            int r2 = r2.getWidth()
            int r12 = r12 - r2
            goto L_0x0193
        L_0x018a:
            if (r13 == 0) goto L_0x0192
            int r2 = r2.getWidth()
            int r12 = r12 + r2
            goto L_0x0193
        L_0x0192:
            int r12 = r12 - r5
        L_0x0193:
            r7.setHorizontalOffset(r12)
            r13 = 1
            r7.setOverlapAnchor(r13)
            r7.setVerticalOffset(r10)
            goto L_0x01b5
        L_0x019e:
            boolean r2 = r0.f5770r
            if (r2 == 0) goto L_0x01a7
            int r2 = r0.f5772t
            r7.setHorizontalOffset(r2)
        L_0x01a7:
            boolean r2 = r0.f5771s
            if (r2 == 0) goto L_0x01b0
            int r2 = r0.f5773u
            r7.setVerticalOffset(r2)
        L_0x01b0:
            android.graphics.Rect r2 = r0.f5869a
            r7.setEpicenterBounds(r2)
        L_0x01b5:
            m.g$a r2 = new m.g$a
            int r5 = r0.f5769q
            r2.<init>(r7, r1, r5)
            r4.add(r2)
            r7.show()
            n.G0 r2 = r7.f6070c
            r2.setOnKeyListener(r0)
            if (r8 != 0) goto L_0x01f2
            boolean r4 = r0.f5775w
            if (r4 == 0) goto L_0x01f2
            java.lang.CharSequence r4 = r1.f5812n
            if (r4 == 0) goto L_0x01f2
            r4 = 2131427346(0x7f0b0012, float:1.8476306E38)
            android.view.View r3 = r3.inflate(r4, r2, r9)
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            r4 = 16908310(0x1020016, float:2.387729E-38)
            android.view.View r4 = r3.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r3.setEnabled(r9)
            java.lang.CharSequence r1 = r1.f5812n
            r4.setText(r1)
            r6 = 0
            r2.addHeaderView(r3, r6, r9)
            r7.show()
        L_0x01f2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m.C0515g.j(m.l):void");
    }

    public void onCloseMenu(l lVar, boolean z2) {
        int i2;
        ArrayList arrayList = this.f5761i;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (lVar == ((a) arrayList.get(i3)).f5780b) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int i4 = i3 + 1;
            if (i4 < arrayList.size()) {
                ((a) arrayList.get(i4)).f5780b.close(false);
            }
            a aVar = (a) arrayList.remove(i3);
            aVar.f5780b.removeMenuPresenter(this);
            boolean z3 = this.f5754A;
            C0529a1 a1Var = aVar.f5779a;
            if (z3) {
                a1Var.setExitTransition((Object) null);
                a1Var.setAnimationStyle(0);
            }
            a1Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.f5769q = ((a) arrayList.get(size2 - 1)).f5781c;
            } else {
                if (this.f5767o.getLayoutDirection() == 1) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                this.f5769q = i2;
            }
            if (size2 == 0) {
                dismiss();
                y yVar = this.f5776x;
                if (yVar != null) {
                    yVar.onCloseMenu(lVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.f5777y;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f5777y.removeGlobalOnLayoutListener(this.f5762j);
                    }
                    this.f5777y = null;
                }
                this.f5768p.removeOnAttachStateChangeListener(this.f5763k);
                this.f5778z.onDismiss();
            } else if (z2) {
                ((a) arrayList.get(0)).f5780b.close(false);
            }
        }
    }

    public void onDismiss() {
        a aVar;
        ArrayList arrayList = this.f5761i;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                aVar = null;
                break;
            }
            aVar = (a) arrayList.get(i2);
            if (!aVar.f5779a.f6067F.isShowing()) {
                break;
            }
            i2++;
        }
        if (aVar != null) {
            aVar.f5780b.close(false);
        }
    }

    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    public void setAnchorView(View view) {
        if (this.f5767o != view) {
            this.f5767o = view;
            this.f5766n = Gravity.getAbsoluteGravity(this.f5765m, view.getLayoutDirection());
        }
    }

    public void setCallback(y yVar) {
        this.f5776x = yVar;
    }

    public void setForceShowIcon(boolean z2) {
        this.f5774v = z2;
    }

    public void setGravity(int i2) {
        if (this.f5765m != i2) {
            this.f5765m = i2;
            this.f5766n = Gravity.getAbsoluteGravity(i2, this.f5767o.getLayoutDirection());
        }
    }

    public void setHorizontalOffset(int i2) {
        this.f5770r = true;
        this.f5772t = i2;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f5778z = onDismissListener;
    }

    public void setShowTitle(boolean z2) {
        this.f5775w = z2;
    }

    public void setVerticalOffset(int i2) {
        this.f5771s = true;
        this.f5773u = i2;
    }

    public void show() {
        boolean z2;
        if (!a()) {
            ArrayList arrayList = this.h;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j((l) it.next());
            }
            arrayList.clear();
            View view = this.f5767o;
            this.f5768p = view;
            if (view != null) {
                if (this.f5777y == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.f5777y = viewTreeObserver;
                if (z2) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f5762j);
                }
                this.f5768p.addOnAttachStateChangeListener(this.f5763k);
            }
        }
    }

    public void updateMenuView(boolean z2) {
        Iterator it = this.f5761i.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((a) it.next()).f5779a.f6070c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((i) adapter).notifyDataSetChanged();
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
    }
}
