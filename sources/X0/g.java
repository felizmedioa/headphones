package X0;

import S.C0160u;
import S.C0167x0;
import S.Y0;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bumptech.glide.d;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar;
import java.lang.reflect.Method;
import java.util.ArrayList;

public abstract class g extends h {

    /* renamed from: c  reason: collision with root package name */
    public final Rect f1859c = new Rect();

    /* renamed from: d  reason: collision with root package name */
    public final Rect f1860d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    public int f1861e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f1862f;

    public g() {
    }

    public final boolean f(CoordinatorLayout coordinatorLayout, View view, int i2, int i3, int i4) {
        AppBarLayout o2;
        int i5;
        Y0 lastWindowInsets;
        int i6 = view.getLayoutParams().height;
        if ((i6 != -1 && i6 != -2) || (o2 = o(coordinatorLayout.e(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i4);
        if (size > 0) {
            Method method = C0167x0.f1675a;
            if (o2.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.a() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        int q2 = q(o2) + size;
        int measuredHeight = o2.getMeasuredHeight();
        if (this instanceof SearchBar.ScrollingViewBehavior) {
            view.setTranslationY((float) (-measuredHeight));
        } else {
            view.setTranslationY(0.0f);
            q2 -= measuredHeight;
        }
        if (i6 == -1) {
            i5 = 1073741824;
        } else {
            i5 = Integer.MIN_VALUE;
        }
        coordinatorLayout.onMeasureChild(view, i2, i3, View.MeasureSpec.makeMeasureSpec(q2, i5), 0);
        return true;
    }

    public final void n(CoordinatorLayout coordinatorLayout, View view, int i2) {
        int i3;
        AppBarLayout o2 = o(coordinatorLayout.e(view));
        int i4 = 0;
        if (o2 != null) {
            CoordinatorLayout.b bVar = (CoordinatorLayout.b) view.getLayoutParams();
            int paddingLeft = coordinatorLayout.getPaddingLeft() + bVar.leftMargin;
            int bottom = o2.getBottom() + bVar.topMargin;
            int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - bVar.rightMargin;
            int height = coordinatorLayout.getHeight();
            Rect rect = this.f1859c;
            rect.set(paddingLeft, bottom, width, ((o2.getBottom() + height) - coordinatorLayout.getPaddingBottom()) - bVar.bottomMargin);
            Y0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null) {
                Method method = C0167x0.f1675a;
                if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rect.left = lastWindowInsets.b() + rect.left;
                    rect.right -= lastWindowInsets.c();
                }
            }
            int i5 = bVar.f2907c;
            if (i5 == 0) {
                i3 = 8388659;
            } else {
                i3 = i5;
            }
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            Rect rect2 = this.f1860d;
            C0160u.apply(i3, measuredWidth, measuredHeight, rect, rect2, i2);
            if (this.f1862f != 0) {
                float p2 = p(o2);
                int i6 = this.f1862f;
                i4 = d.k((int) (p2 * ((float) i6)), 0, i6);
            }
            view.layout(rect2.left, rect2.top - i4, rect2.right, rect2.bottom - i4);
            this.f1861e = rect2.top - o2.getBottom();
            return;
        }
        View view2 = view;
        coordinatorLayout.onLayoutChild(view, i2);
        this.f1861e = 0;
    }

    public abstract AppBarLayout o(ArrayList arrayList);

    public float p(View view) {
        return 1.0f;
    }

    public int q(View view) {
        return view.getMeasuredHeight();
    }

    public final void setOverlayTop(int i2) {
        this.f1862f = i2;
    }

    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
