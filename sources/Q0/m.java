package Q0;

import P0.d;
import P0.h;
import R0.c;
import T0.q;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

public abstract class m extends a {

    /* renamed from: d  reason: collision with root package name */
    public static boolean f1489d = false;

    /* renamed from: e  reason: collision with root package name */
    public static int f1490e = 2131230944;

    /* renamed from: b  reason: collision with root package name */
    public final View f1491b;

    /* renamed from: c  reason: collision with root package name */
    public final l f1492c;

    public m(View view) {
        q.b(view, "Argument must not be null");
        this.f1491b = view;
        this.f1492c = new l(view);
    }

    @Deprecated
    public static void setTagId(int i2) {
        if (!f1489d) {
            f1490e = i2;
            return;
        }
        throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
    }

    public final d a() {
        Object tag = this.f1491b.getTag(f1490e);
        if (tag == null) {
            return null;
        }
        if (tag instanceof d) {
            return (d) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public void getSize(j jVar) {
        int i2;
        l lVar = this.f1492c;
        View view = lVar.f1485a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i3 = 0;
        if (layoutParams != null) {
            i2 = layoutParams.width;
        } else {
            i2 = 0;
        }
        int a3 = lVar.a(view.getWidth(), i2, paddingRight);
        View view2 = lVar.f1485a;
        int paddingBottom = view2.getPaddingBottom() + view2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        if (layoutParams2 != null) {
            i3 = layoutParams2.height;
        }
        int a4 = lVar.a(view2.getHeight(), i3, paddingBottom);
        if ((a3 > 0 || a3 == Integer.MIN_VALUE) && (a4 > 0 || a4 == Integer.MIN_VALUE)) {
            ((h) jVar).onSizeReady(a3, a4);
            return;
        }
        ArrayList arrayList = lVar.f1486b;
        if (!arrayList.contains(jVar)) {
            arrayList.add(jVar);
        }
        if (lVar.f1488d == null) {
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            d dVar = new d(lVar);
            lVar.f1488d = dVar;
            viewTreeObserver.addOnPreDrawListener(dVar);
        }
    }

    public void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        l lVar = this.f1492c;
        ViewTreeObserver viewTreeObserver = lVar.f1485a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(lVar.f1488d);
        }
        lVar.f1488d = null;
        lVar.f1486b.clear();
    }

    public void onLoadStarted(Drawable drawable) {
        super.onLoadStarted(drawable);
    }

    public abstract /* synthetic */ void onResourceReady(Object obj, c cVar);

    public void removeCallback(j jVar) {
        this.f1492c.f1486b.remove(jVar);
    }

    public void setRequest(d dVar) {
        f1489d = true;
        this.f1491b.setTag(f1490e, dVar);
    }

    public final String toString() {
        return "Target for: " + this.f1491b;
    }

    @Deprecated
    public m(View view, boolean z2) {
        this(view);
        if (z2) {
            this.f1492c.f1487c = true;
        }
    }
}
