package m;

import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* renamed from: m.b  reason: case insensitive filesystem */
public abstract class C0510b implements z {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5739a;

    /* renamed from: b  reason: collision with root package name */
    public Context f5740b;

    /* renamed from: c  reason: collision with root package name */
    public l f5741c;

    /* renamed from: d  reason: collision with root package name */
    public final LayoutInflater f5742d;

    /* renamed from: e  reason: collision with root package name */
    public y f5743e;

    /* renamed from: f  reason: collision with root package name */
    public final int f5744f;

    /* renamed from: g  reason: collision with root package name */
    public final int f5745g;
    public C0508B h;

    /* renamed from: i  reason: collision with root package name */
    public int f5746i;

    public C0510b(Context context, int i2, int i3) {
        this.f5739a = context;
        this.f5742d = LayoutInflater.from(context);
        this.f5744f = i2;
        this.f5745g = i3;
    }

    public boolean a(ViewGroup viewGroup, int i2) {
        viewGroup.removeViewAt(i2);
        return true;
    }

    public final boolean b(p pVar) {
        return false;
    }

    public abstract void bindItemView(p pVar, C0507A a3);

    public boolean c() {
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000e, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean e(m.H r2) {
        /*
            r1 = this;
            m.y r0 = r1.f5743e
            if (r0 == 0) goto L_0x000e
            if (r2 == 0) goto L_0x0007
            goto L_0x0009
        L_0x0007:
            m.l r2 = r1.f5741c
        L_0x0009:
            boolean r2 = r0.a(r2)
            return r2
        L_0x000e:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: m.C0510b.e(m.H):boolean");
    }

    public View f(p pVar, View view, ViewGroup viewGroup) {
        C0507A a3;
        if (view instanceof C0507A) {
            a3 = (C0507A) view;
        } else {
            a3 = (C0507A) this.f5742d.inflate(this.f5745g, viewGroup, false);
        }
        bindItemView(pVar, a3);
        return (View) a3;
    }

    public final boolean g(p pVar) {
        return false;
    }

    public final int getId() {
        return this.f5746i;
    }

    public boolean h(p pVar) {
        return true;
    }

    public void initForMenu(Context context, l lVar) {
        this.f5740b = context;
        LayoutInflater.from(context);
        this.f5741c = lVar;
    }

    public void onCloseMenu(l lVar, boolean z2) {
        y yVar = this.f5743e;
        if (yVar != null) {
            yVar.onCloseMenu(lVar, z2);
        }
    }

    public abstract /* synthetic */ void onRestoreInstanceState(Parcelable parcelable);

    public void setCallback(y yVar) {
        this.f5743e = yVar;
    }

    public void setId(int i2) {
        this.f5746i = i2;
    }

    public void updateMenuView(boolean z2) {
        p pVar;
        ViewGroup viewGroup = (ViewGroup) this.h;
        if (viewGroup != null) {
            l lVar = this.f5741c;
            int i2 = 0;
            if (lVar != null) {
                lVar.flagActionItems();
                ArrayList i3 = this.f5741c.i();
                int size = i3.size();
                int i4 = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    p pVar2 = (p) i3.get(i5);
                    if (h(pVar2)) {
                        View childAt = viewGroup.getChildAt(i4);
                        if (childAt instanceof C0507A) {
                            pVar = ((C0507A) childAt).getItemData();
                        } else {
                            pVar = null;
                        }
                        View f2 = f(pVar2, childAt, viewGroup);
                        if (pVar2 != pVar) {
                            f2.setPressed(false);
                            f2.jumpDrawablesToCurrentState();
                        }
                        if (f2 != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) f2.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(f2);
                            }
                            ((ViewGroup) this.h).addView(f2, i4);
                        }
                        i4++;
                    }
                }
                i2 = i4;
            }
            while (i2 < viewGroup.getChildCount()) {
                if (!a(viewGroup, i2)) {
                    i2++;
                }
            }
        }
    }
}
