package androidx.fragment.app;

import I.c;
import Q1.g;
import Q1.l;
import S.C0140j0;
import S.C0167x0;
import S.Y0;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.syrstore.buds3prosamsung.R;
import f0.C0413a;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

public final class FragmentContainerView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3137a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f3138b;

    /* renamed from: c  reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f3139c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3140d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (g) null);
        l.checkNotNullParameter(context, "context");
    }

    public final void a(View view) {
        if (this.f3138b.contains(view)) {
            this.f3137a.add(view);
        }
    }

    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        D d3;
        l.checkNotNullParameter(view, "child");
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if (tag instanceof D) {
            d3 = (D) tag;
        } else {
            d3 = null;
        }
        if (d3 != null) {
            super.addView(view, i2, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        Y0 y02;
        l.checkNotNullParameter(windowInsets, "insets");
        Y0 g2 = Y0.g((View) null, windowInsets);
        l.checkNotNullExpressionValue(g2, "toWindowInsetsCompat(insets)");
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f3139c;
        if (onApplyWindowInsetsListener != null) {
            l.checkNotNull(onApplyWindowInsetsListener);
            l.checkNotNullParameter(onApplyWindowInsetsListener, "onApplyWindowInsetsListener");
            l.checkNotNullParameter(this, "v");
            l.checkNotNullParameter(windowInsets, "insets");
            WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            l.checkNotNullExpressionValue(onApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            y02 = Y0.g((View) null, onApplyWindowInsets);
        } else {
            Method method = C0167x0.f1675a;
            WindowInsets f2 = g2.f();
            if (f2 != null) {
                WindowInsets b3 = C0140j0.b(this, f2);
                if (!b3.equals(f2)) {
                    g2 = Y0.g(this, b3);
                }
            }
            y02 = g2;
        }
        l.checkNotNullExpressionValue(y02, "if (applyWindowInsetsLis…, insetsCompat)\n        }");
        if (!y02.f1589a.n()) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                Method method2 = C0167x0.f1675a;
                WindowInsets f3 = y02.f();
                if (f3 != null) {
                    WindowInsets a3 = C0140j0.a(childAt, f3);
                    if (!a3.equals(f3)) {
                        Y0.g(childAt, a3);
                    }
                }
            }
        }
        return windowInsets;
    }

    public final void dispatchDraw(Canvas canvas) {
        l.checkNotNullParameter(canvas, "canvas");
        if (this.f3140d) {
            Iterator it = this.f3137a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    public final boolean drawChild(Canvas canvas, View view, long j2) {
        l.checkNotNullParameter(canvas, "canvas");
        l.checkNotNullParameter(view, "child");
        if (this.f3140d) {
            ArrayList arrayList = this.f3137a;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j2);
    }

    public void endViewTransition(View view) {
        l.checkNotNullParameter(view, "view");
        this.f3138b.remove(view);
        if (this.f3137a.remove(view)) {
            this.f3140d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends D> F getFragment() {
        I i2;
        D d3;
        FragmentManager fragmentManager;
        View view = this;
        while (true) {
            i2 = null;
            if (view == null) {
                d3 = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            if (tag instanceof D) {
                d3 = (D) tag;
            } else {
                d3 = null;
            }
            if (d3 != null) {
                break;
            }
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                view = null;
            }
        }
        if (d3 == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                } else if (context instanceof I) {
                    i2 = (I) context;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (i2 != null) {
                fragmentManager = i2.getSupportFragmentManager();
            } else {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
        } else if (d3.j()) {
            fragmentManager = d3.d();
        } else {
            throw new IllegalStateException("The Fragment " + d3 + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        return fragmentManager.A(getId());
    }

    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        l.checkNotNullParameter(windowInsets, "insets");
        return windowInsets;
    }

    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 < childCount) {
                View childAt = getChildAt(childCount);
                l.checkNotNullExpressionValue(childAt, "view");
                a(childAt);
            } else {
                super.removeAllViewsInLayout();
                return;
            }
        }
    }

    public void removeView(View view) {
        l.checkNotNullParameter(view, "view");
        a(view);
        super.removeView(view);
    }

    public void removeViewAt(int i2) {
        View childAt = getChildAt(i2);
        l.checkNotNullExpressionValue(childAt, "view");
        a(childAt);
        super.removeViewAt(i2);
    }

    public void removeViewInLayout(View view) {
        l.checkNotNullParameter(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    public void removeViews(int i2, int i3) {
        int i4 = i2 + i3;
        for (int i5 = i2; i5 < i4; i5++) {
            View childAt = getChildAt(i5);
            l.checkNotNullExpressionValue(childAt, "view");
            a(childAt);
        }
        super.removeViews(i2, i3);
    }

    public void removeViewsInLayout(int i2, int i3) {
        int i4 = i2 + i3;
        for (int i5 = i2; i5 < i4; i5++) {
            View childAt = getChildAt(i5);
            l.checkNotNullExpressionValue(childAt, "view");
            a(childAt);
        }
        super.removeViewsInLayout(i2, i3);
    }

    public final void setDrawDisappearingViewsLast(boolean z2) {
        this.f3140d = z2;
    }

    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        l.checkNotNullParameter(onApplyWindowInsetsListener, "listener");
        this.f3139c = onApplyWindowInsetsListener;
    }

    public void startViewTransition(View view) {
        l.checkNotNullParameter(view, "view");
        if (view.getParent() == this) {
            this.f3138b.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context) {
        super(context);
        l.checkNotNullParameter(context, "context");
        this.f3137a = new ArrayList();
        this.f3138b = new ArrayList();
        this.f3140d = true;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FragmentContainerView(Context context, AttributeSet attributeSet, int i2, int i3, g gVar) {
        this(context, attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        String str;
        l.checkNotNullParameter(context, "context");
        this.f3137a = new ArrayList();
        this.f3138b = new ArrayList();
        this.f3140d = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            int[] iArr = C0413a.f5181b;
            l.checkNotNullExpressionValue(iArr, "FragmentContainerView");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
            if (classAttribute == null) {
                classAttribute = obtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            obtainStyledAttributes.recycle();
            if (classAttribute != null && !isInEditMode()) {
                throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, FragmentManager fragmentManager) {
        super(context, attributeSet);
        View view;
        l.checkNotNullParameter(context, "context");
        l.checkNotNullParameter(attributeSet, "attrs");
        l.checkNotNullParameter(fragmentManager, "fm");
        this.f3137a = new ArrayList();
        this.f3138b = new ArrayList();
        this.f3140d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int[] iArr = C0413a.f5181b;
        l.checkNotNullExpressionValue(iArr, "FragmentContainerView");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        D A2 = fragmentManager.A(id);
        if (classAttribute != null && A2 == null) {
            if (id == -1) {
                throw new IllegalStateException(c.l("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            D a3 = fragmentManager.C().a(context.getClassLoader(), classAttribute);
            l.checkNotNullExpressionValue(a3, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            a3.onInflate(context, attributeSet, (Bundle) null);
            C0248a aVar = new C0248a(fragmentManager);
            aVar.f3384o = true;
            a3.f3081H = this;
            aVar.c(getId(), a3, string, 1);
            aVar.commitNowAllowingStateLoss();
        }
        Iterator it = fragmentManager.f3160c.d().iterator();
        while (it.hasNext()) {
            t0 t0Var = (t0) it.next();
            D d3 = t0Var.f3337c;
            if (d3.f3121y == getId() && (view = d3.f3082I) != null && view.getParent() == null) {
                d3.f3081H = this;
                t0Var.b();
            }
        }
    }
}
