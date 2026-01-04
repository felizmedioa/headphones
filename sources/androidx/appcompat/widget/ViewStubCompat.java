package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import f.C0412a;
import java.lang.ref.WeakReference;
import n.P1;

public final class ViewStubCompat extends View {

    /* renamed from: a  reason: collision with root package name */
    public int f2534a;

    /* renamed from: b  reason: collision with root package name */
    public int f2535b;

    /* renamed from: c  reason: collision with root package name */
    public WeakReference f2536c;

    /* renamed from: d  reason: collision with root package name */
    public LayoutInflater f2537d;

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final View a() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        } else if (this.f2534a != 0) {
            ViewGroup viewGroup = (ViewGroup) parent;
            LayoutInflater layoutInflater = this.f2537d;
            if (layoutInflater == null) {
                layoutInflater = LayoutInflater.from(getContext());
            }
            View inflate = layoutInflater.inflate(this.f2534a, viewGroup, false);
            int i2 = this.f2535b;
            if (i2 != -1) {
                inflate.setId(i2);
            }
            int indexOfChild = viewGroup.indexOfChild(this);
            viewGroup.removeViewInLayout(this);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                viewGroup.addView(inflate, indexOfChild, layoutParams);
            } else {
                viewGroup.addView(inflate, indexOfChild);
            }
            this.f2536c = new WeakReference(inflate);
            return inflate;
        } else {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
    }

    public final void dispatchDraw(Canvas canvas) {
    }

    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f2535b;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f2537d;
    }

    public int getLayoutResource() {
        return this.f2534a;
    }

    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i2) {
        this.f2535b = i2;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f2537d = layoutInflater;
    }

    public void setLayoutResource(int i2) {
        this.f2534a = i2;
    }

    public void setVisibility(int i2) {
        WeakReference weakReference = this.f2536c;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (view != null) {
                view.setVisibility(i2);
                return;
            }
            throw new IllegalStateException("setVisibility called on un-referenced view");
        }
        super.setVisibility(i2);
        if (i2 == 0 || i2 == 4) {
            a();
        }
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2534a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412a.f5154C, i2, 0);
        this.f2535b = obtainStyledAttributes.getResourceId(2, -1);
        this.f2534a = obtainStyledAttributes.getResourceId(1, 0);
        setId(obtainStyledAttributes.getResourceId(0, -1));
        obtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    public void setOnInflateListener(P1 p1) {
    }
}
