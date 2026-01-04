package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;
import n.C0539e;
import n.C0542f;

public class ActionBarContainer extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2311a;

    /* renamed from: b  reason: collision with root package name */
    public g f2312b;

    /* renamed from: c  reason: collision with root package name */
    public View f2313c;

    /* renamed from: d  reason: collision with root package name */
    public View f2314d;

    /* renamed from: e  reason: collision with root package name */
    public Drawable f2315e;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f2316f;

    /* renamed from: g  reason: collision with root package name */
    public Drawable f2317g;
    public final boolean h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2318i;

    /* renamed from: j  reason: collision with root package name */
    public final int f2319j;

    public ActionBarContainer(Context context) {
        this(context, (AttributeSet) null);
    }

    public static int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2315e;
        if (drawable != null && drawable.isStateful()) {
            this.f2315e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f2316f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f2316f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f2317g;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f2317g.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return this.f2312b;
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2315e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2316f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f2317g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    public void onFinishInflate() {
        super.onFinishInflate();
        this.f2313c = findViewById(R.id.action_bar);
        this.f2314d = findViewById(R.id.action_context_bar);
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f2311a || super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        boolean z3;
        Drawable drawable;
        super.onLayout(z2, i2, i3, i4, i5);
        g gVar = this.f2312b;
        boolean z4 = true;
        boolean z5 = false;
        if (gVar == null || gVar.getVisibility() == 8) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!(gVar == null || gVar.getVisibility() == 8)) {
            int measuredHeight = getMeasuredHeight();
            int i6 = ((FrameLayout.LayoutParams) gVar.getLayoutParams()).bottomMargin;
            gVar.layout(i2, (measuredHeight - gVar.getMeasuredHeight()) - i6, i4, measuredHeight - i6);
        }
        if (this.h) {
            Drawable drawable2 = this.f2317g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z4 = false;
            }
        } else {
            if (this.f2315e != null) {
                if (this.f2313c.getVisibility() == 0) {
                    this.f2315e.setBounds(this.f2313c.getLeft(), this.f2313c.getTop(), this.f2313c.getRight(), this.f2313c.getBottom());
                } else {
                    View view = this.f2314d;
                    if (view == null || view.getVisibility() != 0) {
                        this.f2315e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f2315e.setBounds(this.f2314d.getLeft(), this.f2314d.getTop(), this.f2314d.getRight(), this.f2314d.getBottom());
                    }
                }
                z5 = true;
            }
            this.f2318i = z3;
            if (!z3 || (drawable = this.f2316f) == null) {
                z4 = z5;
            } else {
                drawable.setBounds(gVar.getLeft(), gVar.getTop(), gVar.getRight(), gVar.getBottom());
            }
        }
        if (z4) {
            invalidate();
        }
    }

    public void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        if (this.f2313c == null && View.MeasureSpec.getMode(i3) == Integer.MIN_VALUE && (i6 = this.f2319j) >= 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(Math.min(i6, View.MeasureSpec.getSize(i3)), Integer.MIN_VALUE);
        }
        super.onMeasure(i2, i3);
        if (this.f2313c != null) {
            int mode = View.MeasureSpec.getMode(i3);
            g gVar = this.f2312b;
            if (gVar != null && gVar.getVisibility() != 8 && mode != 1073741824) {
                View view = this.f2313c;
                if (view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0) {
                    View view2 = this.f2314d;
                    if (view2 == null || view2.getVisibility() == 8 || view2.getMeasuredHeight() == 0) {
                        i4 = 0;
                    } else {
                        i4 = a(this.f2314d);
                    }
                } else {
                    i4 = a(this.f2313c);
                }
                if (mode == Integer.MIN_VALUE) {
                    i5 = View.MeasureSpec.getSize(i3);
                } else {
                    i5 = Integer.MAX_VALUE;
                }
                setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.f2312b) + i4, i5));
            }
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f2315e;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f2315e);
        }
        this.f2315e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f2313c;
            if (view != null) {
                this.f2315e.setBounds(view.getLeft(), this.f2313c.getTop(), this.f2313c.getRight(), this.f2313c.getBottom());
            }
        }
        boolean z2 = false;
        if (!this.h ? this.f2315e == null && this.f2316f == null : this.f2317g == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        C0542f.invalidateOutline(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2317g;
        if (drawable3 != null) {
            drawable3.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f2317g);
        }
        this.f2317g = drawable;
        boolean z2 = this.h;
        boolean z3 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z2 && (drawable2 = this.f2317g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z2 ? this.f2315e == null && this.f2316f == null : this.f2317g == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        C0542f.invalidateOutline(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2316f;
        if (drawable3 != null) {
            drawable3.setCallback((Drawable.Callback) null);
            unscheduleDrawable(this.f2316f);
        }
        this.f2316f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2318i && (drawable2 = this.f2316f) != null) {
                drawable2.setBounds(this.f2312b.getLeft(), this.f2312b.getTop(), this.f2312b.getRight(), this.f2312b.getBottom());
            }
        }
        boolean z2 = false;
        if (!this.h ? this.f2315e == null && this.f2316f == null : this.f2317g == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        C0542f.invalidateOutline(this);
    }

    public void setTabContainer(g gVar) {
        g gVar2 = this.f2312b;
        if (gVar2 != null) {
            removeView(gVar2);
        }
        this.f2312b = gVar;
        if (gVar != null) {
            addView(gVar);
            ViewGroup.LayoutParams layoutParams = gVar.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            gVar.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z2) {
        int i2;
        this.f2311a = z2;
        if (z2) {
            i2 = 393216;
        } else {
            i2 = 262144;
        }
        setDescendantFocusability(i2);
    }

    public void setVisibility(int i2) {
        boolean z2;
        super.setVisibility(i2);
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Drawable drawable = this.f2315e;
        if (drawable != null) {
            drawable.setVisible(z2, false);
        }
        Drawable drawable2 = this.f2316f;
        if (drawable2 != null) {
            drawable2.setVisible(z2, false);
        }
        Drawable drawable3 = this.f2317g;
        if (drawable3 != null) {
            drawable3.setVisible(z2, false);
        }
    }

    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2315e;
        boolean z2 = this.h;
        if (drawable == drawable2 && !z2) {
            return true;
        }
        if (drawable == this.f2316f && this.f2318i) {
            return true;
        }
        if ((drawable != this.f2317g || !z2) && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C0539e(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412a.f5155a);
        boolean z2 = false;
        this.f2315e = obtainStyledAttributes.getDrawable(0);
        this.f2316f = obtainStyledAttributes.getDrawable(2);
        this.f2319j = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.h = true;
            this.f2317g = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.h ? this.f2315e == null && this.f2316f == null : this.f2317g == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
    }

    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i2) {
        if (i2 != 0) {
            return super.startActionModeForChild(view, callback, i2);
        }
        return null;
    }
}
