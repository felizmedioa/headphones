package Q0;

import P0.d;
import P0.h;
import R0.c;
import T0.q;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.syrstore.buds3prosamsung.R;
import java.util.ArrayList;

public abstract class f implements k {

    /* renamed from: a  reason: collision with root package name */
    public final e f1481a;

    /* renamed from: b  reason: collision with root package name */
    public final View f1482b;

    public f(View view) {
        q.b(view, "Argument must not be null");
        this.f1482b = view;
        this.f1481a = new e(view);
    }

    public final d a() {
        Object tag = this.f1482b.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof d) {
            return (d) tag;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    public final void getSize(j jVar) {
        int i2;
        e eVar = this.f1481a;
        View view = eVar.f1478a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i3 = 0;
        if (layoutParams != null) {
            i2 = layoutParams.width;
        } else {
            i2 = 0;
        }
        int a3 = eVar.a(view.getWidth(), i2, paddingRight);
        View view2 = eVar.f1478a;
        int paddingBottom = view2.getPaddingBottom() + view2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        if (layoutParams2 != null) {
            i3 = layoutParams2.height;
        }
        int a4 = eVar.a(view2.getHeight(), i3, paddingBottom);
        if ((a3 > 0 || a3 == Integer.MIN_VALUE) && (a4 > 0 || a4 == Integer.MIN_VALUE)) {
            ((h) jVar).onSizeReady(a3, a4);
            return;
        }
        ArrayList arrayList = eVar.f1479b;
        if (!arrayList.contains(jVar)) {
            arrayList.add(jVar);
        }
        if (eVar.f1480c == null) {
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            d dVar = new d(eVar);
            eVar.f1480c = dVar;
            viewTreeObserver.addOnPreDrawListener(dVar);
        }
    }

    public final void onLoadCleared(Drawable drawable) {
        e eVar = this.f1481a;
        ViewTreeObserver viewTreeObserver = eVar.f1478a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(eVar.f1480c);
        }
        eVar.f1480c = null;
        eVar.f1479b.clear();
    }

    public abstract /* synthetic */ void onLoadFailed(Drawable drawable);

    public abstract /* synthetic */ void onResourceReady(Object obj, c cVar);

    public final void removeCallback(j jVar) {
        this.f1481a.f1479b.remove(jVar);
    }

    public final void setRequest(d dVar) {
        this.f1482b.setTag(R.id.glide_custom_view_target_tag, dVar);
    }

    public final String toString() {
        return "Target for: " + this.f1482b;
    }

    public final void onLoadStarted(Drawable drawable) {
    }

    public void onDestroy() {
    }

    public void onStart() {
    }

    public void onStop() {
    }
}
