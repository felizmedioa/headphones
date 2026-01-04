package androidx.appcompat.widget;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import l.C0498c;
import m.H;
import m.l;
import m.p;
import m.y;
import m.z;

public final class m implements z {

    /* renamed from: a  reason: collision with root package name */
    public l f2599a;

    /* renamed from: b  reason: collision with root package name */
    public p f2600b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Toolbar f2601c;

    public m(Toolbar toolbar) {
        this.f2601c = toolbar;
    }

    public final boolean b(p pVar) {
        Toolbar toolbar = this.f2601c;
        toolbar.c();
        ViewParent parent = toolbar.h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.h);
            }
            toolbar.addView(toolbar.h);
        }
        View actionView = pVar.getActionView();
        toolbar.f2513i = actionView;
        this.f2600b = pVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f2513i);
            }
            Toolbar.a h = Toolbar.h();
            h.f5371a = (toolbar.f2518n & 112) | 8388611;
            h.f2531b = 2;
            toolbar.f2513i.setLayoutParams(h);
            toolbar.addView(toolbar.f2513i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (!(((Toolbar.a) childAt.getLayoutParams()).f2531b == 2 || childAt == toolbar.f2506a)) {
                toolbar.removeViewAt(childCount);
                toolbar.f2491E.add(childAt);
            }
        }
        toolbar.requestLayout();
        pVar.setActionViewExpanded(true);
        View view = toolbar.f2513i;
        if (view instanceof C0498c) {
            ((C0498c) view).onActionViewExpanded();
        }
        toolbar.u();
        return true;
    }

    public final boolean c() {
        return false;
    }

    public final Parcelable d() {
        return null;
    }

    public final boolean e(H h) {
        return false;
    }

    public final boolean g(p pVar) {
        Toolbar toolbar = this.f2601c;
        View view = toolbar.f2513i;
        if (view instanceof C0498c) {
            ((C0498c) view).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f2513i);
        toolbar.removeView(toolbar.h);
        toolbar.f2513i = null;
        ArrayList arrayList = toolbar.f2491E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f2600b = null;
        toolbar.requestLayout();
        pVar.setActionViewExpanded(false);
        toolbar.u();
        return true;
    }

    public final int getId() {
        return 0;
    }

    public void initForMenu(Context context, l lVar) {
        p pVar;
        l lVar2 = this.f2599a;
        if (!(lVar2 == null || (pVar = this.f2600b) == null)) {
            lVar2.b(pVar);
        }
        this.f2599a = lVar;
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    public void updateMenuView(boolean z2) {
        if (this.f2600b != null) {
            l lVar = this.f2599a;
            if (lVar != null) {
                int size = lVar.f5805f.size();
                int i2 = 0;
                while (i2 < size) {
                    if (this.f2599a.getItem(i2) != this.f2600b) {
                        i2++;
                    } else {
                        return;
                    }
                }
            }
            g(this.f2600b);
        }
    }

    public void setCallback(y yVar) {
    }

    public void onCloseMenu(l lVar, boolean z2) {
    }
}
