package m;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.syrstore.buds3prosamsung.R;

public class x implements n {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5871a;

    /* renamed from: b  reason: collision with root package name */
    public final l f5872b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5873c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5874d;

    /* renamed from: e  reason: collision with root package name */
    public final int f5875e;

    /* renamed from: f  reason: collision with root package name */
    public View f5876f;

    /* renamed from: g  reason: collision with root package name */
    public int f5877g;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public y f5878i;

    /* renamed from: j  reason: collision with root package name */
    public v f5879j;

    /* renamed from: k  reason: collision with root package name */
    public PopupWindow.OnDismissListener f5880k;

    /* renamed from: l  reason: collision with root package name */
    public final w f5881l;

    public x(Context context, l lVar) {
        this(context, lVar, (View) null, false, R.attr.popupMenuStyle, 0);
    }

    public final v a() {
        v vVar;
        if (this.f5879j == null) {
            Context context = this.f5871a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                vVar = new C0515g(this.f5871a, this.f5876f, this.f5874d, this.f5875e, this.f5873c);
            } else {
                vVar = new G(this.f5871a, this.f5872b, this.f5876f, this.f5874d, this.f5875e, this.f5873c);
            }
            vVar.addMenu(this.f5872b);
            vVar.setOnDismissListener(this.f5881l);
            vVar.setAnchorView(this.f5876f);
            vVar.setCallback(this.f5878i);
            vVar.setForceShowIcon(this.h);
            vVar.setGravity(this.f5877g);
            this.f5879j = vVar;
        }
        return this.f5879j;
    }

    public final boolean b() {
        v vVar = this.f5879j;
        if (vVar == null || !vVar.a()) {
            return false;
        }
        return true;
    }

    public void c() {
        this.f5879j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f5880k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i2, int i3, boolean z2, boolean z3) {
        v a3 = a();
        a3.setShowTitle(z3);
        if (z2) {
            if ((Gravity.getAbsoluteGravity(this.f5877g, this.f5876f.getLayoutDirection()) & 7) == 5) {
                i2 -= this.f5876f.getWidth();
            }
            a3.setHorizontalOffset(i2);
            a3.setVerticalOffset(i3);
            int i4 = (int) ((this.f5871a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a3.setEpicenterBounds(new Rect(i2 - i4, i3 - i4, i2 + i4, i3 + i4));
        }
        a3.show();
    }

    public void dismiss() {
        if (b()) {
            this.f5879j.dismiss();
        }
    }

    public void setAnchorView(View view) {
        this.f5876f = view;
    }

    public void setForceShowIcon(boolean z2) {
        this.h = z2;
        v vVar = this.f5879j;
        if (vVar != null) {
            vVar.setForceShowIcon(z2);
        }
    }

    public void setGravity(int i2) {
        this.f5877g = i2;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f5880k = onDismissListener;
    }

    public void setPresenterCallback(y yVar) {
        this.f5878i = yVar;
        v vVar = this.f5879j;
        if (vVar != null) {
            vVar.setCallback(yVar);
        }
    }

    public void show() {
        if (!b()) {
            if (this.f5876f != null) {
                d(0, 0, false, false);
                return;
            }
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public x(Context context, l lVar, View view) {
        this(context, lVar, view, false, R.attr.popupMenuStyle, 0);
    }

    public x(Context context, l lVar, View view, boolean z2, int i2) {
        this(context, lVar, view, z2, i2, 0);
    }

    public x(Context context, l lVar, View view, boolean z2, int i2, int i3) {
        this.f5877g = 8388611;
        this.f5881l = new w(this);
        this.f5871a = context;
        this.f5872b = lVar;
        this.f5876f = view;
        this.f5873c = z2;
        this.f5874d = i2;
        this.f5875e = i3;
    }

    public void show(int i2, int i3) {
        if (!b()) {
            if (this.f5876f != null) {
                d(i2, i3, true, true);
                return;
            }
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }
}
