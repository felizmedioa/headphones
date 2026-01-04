package Q0;

import P0.h;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

public final class d implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1475a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f1476b;

    public d(e eVar) {
        this.f1476b = new WeakReference(eVar);
    }

    public final boolean onPreDraw() {
        int i2;
        int i3;
        switch (this.f1475a) {
            case 0:
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                e eVar = (e) this.f1476b.get();
                if (eVar == null) {
                    return true;
                }
                ArrayList arrayList = eVar.f1479b;
                if (arrayList.isEmpty()) {
                    return true;
                }
                View view = eVar.f1478a;
                int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int i4 = 0;
                if (layoutParams != null) {
                    i2 = layoutParams.width;
                } else {
                    i2 = 0;
                }
                int a3 = eVar.a(view.getWidth(), i2, paddingRight);
                int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    i4 = layoutParams2.height;
                }
                int a4 = eVar.a(view.getHeight(), i4, paddingBottom);
                if (a3 <= 0 && a3 != Integer.MIN_VALUE) {
                    return true;
                }
                if (a4 <= 0 && a4 != Integer.MIN_VALUE) {
                    return true;
                }
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    ((h) ((j) it.next())).onSizeReady(a3, a4);
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(eVar.f1480c);
                }
                eVar.f1480c = null;
                arrayList.clear();
                return true;
            default:
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                l lVar = (l) this.f1476b.get();
                if (lVar == null) {
                    return true;
                }
                ArrayList arrayList2 = lVar.f1486b;
                if (arrayList2.isEmpty()) {
                    return true;
                }
                View view2 = lVar.f1485a;
                int paddingRight2 = view2.getPaddingRight() + view2.getPaddingLeft();
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                int i5 = 0;
                if (layoutParams3 != null) {
                    i3 = layoutParams3.width;
                } else {
                    i3 = 0;
                }
                int a5 = lVar.a(view2.getWidth(), i3, paddingRight2);
                int paddingBottom2 = view2.getPaddingBottom() + view2.getPaddingTop();
                ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                if (layoutParams4 != null) {
                    i5 = layoutParams4.height;
                }
                int a6 = lVar.a(view2.getHeight(), i5, paddingBottom2);
                if (a5 <= 0 && a5 != Integer.MIN_VALUE) {
                    return true;
                }
                if (a6 <= 0 && a6 != Integer.MIN_VALUE) {
                    return true;
                }
                Iterator it2 = new ArrayList(arrayList2).iterator();
                while (it2.hasNext()) {
                    ((h) ((j) it2.next())).onSizeReady(a5, a6);
                }
                ViewTreeObserver viewTreeObserver2 = view2.getViewTreeObserver();
                if (viewTreeObserver2.isAlive()) {
                    viewTreeObserver2.removeOnPreDrawListener(lVar.f1488d);
                }
                lVar.f1488d = null;
                arrayList2.clear();
                return true;
        }
    }

    public d(l lVar) {
        this.f1476b = new WeakReference(lVar);
    }
}
