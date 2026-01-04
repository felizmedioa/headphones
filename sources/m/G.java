package m;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.syrstore.buds3prosamsung.R;
import n.C0529a1;
import n.G0;

public final class G extends v implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, View.OnKeyListener {

    /* renamed from: b  reason: collision with root package name */
    public final Context f5700b;

    /* renamed from: c  reason: collision with root package name */
    public final l f5701c;

    /* renamed from: d  reason: collision with root package name */
    public final i f5702d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f5703e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5704f;

    /* renamed from: g  reason: collision with root package name */
    public final int f5705g;
    public final int h;

    /* renamed from: i  reason: collision with root package name */
    public final C0529a1 f5706i;

    /* renamed from: j  reason: collision with root package name */
    public final E f5707j = new E(this);

    /* renamed from: k  reason: collision with root package name */
    public final F f5708k = new F(this);

    /* renamed from: l  reason: collision with root package name */
    public PopupWindow.OnDismissListener f5709l;

    /* renamed from: m  reason: collision with root package name */
    public View f5710m;

    /* renamed from: n  reason: collision with root package name */
    public View f5711n;

    /* renamed from: o  reason: collision with root package name */
    public y f5712o;

    /* renamed from: p  reason: collision with root package name */
    public ViewTreeObserver f5713p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f5714q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f5715r;

    /* renamed from: s  reason: collision with root package name */
    public int f5716s;

    /* renamed from: t  reason: collision with root package name */
    public int f5717t = 0;

    /* renamed from: u  reason: collision with root package name */
    public boolean f5718u;

    public G(Context context, l lVar, View view, int i2, int i3, boolean z2) {
        this.f5700b = context;
        this.f5701c = lVar;
        this.f5703e = z2;
        this.f5702d = new i(lVar, LayoutInflater.from(context), z2, R.layout.abc_popup_menu_item_layout);
        this.f5705g = i2;
        this.h = i3;
        Resources resources = context.getResources();
        this.f5704f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f5710m = view;
        this.f5706i = new C0529a1(context, (AttributeSet) null, i2, i3);
        lVar.addMenuPresenter(this, context);
    }

    public final boolean a() {
        if (this.f5714q || !this.f5706i.f6067F.isShowing()) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        return false;
    }

    public final Parcelable d() {
        return null;
    }

    public void dismiss() {
        if (a()) {
            this.f5706i.dismiss();
        }
    }

    public final boolean e(H h2) {
        if (!h2.hasVisibleItems()) {
            return false;
        }
        H h3 = h2;
        x xVar = new x(this.f5700b, h3, this.f5711n, this.f5703e, this.f5705g, this.h);
        xVar.setPresenterCallback(this.f5712o);
        xVar.setForceShowIcon(v.i(h3));
        xVar.setOnDismissListener(this.f5709l);
        this.f5709l = null;
        this.f5701c.close(false);
        C0529a1 a1Var = this.f5706i;
        int i2 = a1Var.f6073f;
        int c3 = a1Var.c();
        if ((Gravity.getAbsoluteGravity(this.f5717t, this.f5710m.getLayoutDirection()) & 7) == 5) {
            i2 += this.f5710m.getWidth();
        }
        if (!xVar.b()) {
            if (xVar.f5876f == null) {
                return false;
            }
            xVar.d(i2, c3, true, true);
        }
        y yVar = this.f5712o;
        if (yVar != null) {
            yVar.a(h3);
        }
        return true;
    }

    public final G0 f() {
        return this.f5706i.f6070c;
    }

    public void onCloseMenu(l lVar, boolean z2) {
        if (lVar == this.f5701c) {
            dismiss();
            y yVar = this.f5712o;
            if (yVar != null) {
                yVar.onCloseMenu(lVar, z2);
            }
        }
    }

    public void onDismiss() {
        this.f5714q = true;
        this.f5701c.close();
        ViewTreeObserver viewTreeObserver = this.f5713p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f5713p = this.f5711n.getViewTreeObserver();
            }
            this.f5713p.removeGlobalOnLayoutListener(this.f5707j);
            this.f5713p = null;
        }
        this.f5711n.removeOnAttachStateChangeListener(this.f5708k);
        PopupWindow.OnDismissListener onDismissListener = this.f5709l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
        this.f5710m = view;
    }

    public void setCallback(y yVar) {
        this.f5712o = yVar;
    }

    public void setForceShowIcon(boolean z2) {
        this.f5702d.setForceShowIcon(z2);
    }

    public void setGravity(int i2) {
        this.f5717t = i2;
    }

    public void setHorizontalOffset(int i2) {
        this.f5706i.setHorizontalOffset(i2);
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f5709l = onDismissListener;
    }

    public void setShowTitle(boolean z2) {
        this.f5718u = z2;
    }

    public void setVerticalOffset(int i2) {
        this.f5706i.setVerticalOffset(i2);
    }

    public void show() {
        View view;
        boolean z2;
        if (!a()) {
            if (this.f5714q || (view = this.f5710m) == null) {
                throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
            }
            this.f5711n = view;
            C0529a1 a1Var = this.f5706i;
            a1Var.setOnDismissListener(this);
            a1Var.setOnItemClickListener(this);
            a1Var.setModal(true);
            View view2 = this.f5711n;
            if (this.f5713p == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.f5713p = viewTreeObserver;
            if (z2) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f5707j);
            }
            view2.addOnAttachStateChangeListener(this.f5708k);
            a1Var.setAnchorView(view2);
            a1Var.setDropDownGravity(this.f5717t);
            boolean z3 = this.f5715r;
            Context context = this.f5700b;
            i iVar = this.f5702d;
            if (!z3) {
                this.f5716s = v.h(iVar, context, this.f5704f);
                this.f5715r = true;
            }
            a1Var.setContentWidth(this.f5716s);
            a1Var.setInputMethodMode(2);
            a1Var.setEpicenterBounds(this.f5869a);
            a1Var.show();
            G0 g02 = a1Var.f6070c;
            g02.setOnKeyListener(this);
            if (this.f5718u) {
                l lVar = this.f5701c;
                if (lVar.f5812n != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, g02, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(lVar.f5812n);
                    }
                    frameLayout.setEnabled(false);
                    g02.addHeaderView(frameLayout, (Object) null, false);
                }
            }
            a1Var.setAdapter(iVar);
            a1Var.show();
        }
    }

    public void updateMenuView(boolean z2) {
        this.f5715r = false;
        i iVar = this.f5702d;
        if (iVar != null) {
            iVar.notifyDataSetChanged();
        }
    }

    public void addMenu(l lVar) {
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
    }
}
