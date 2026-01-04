package n;

import S.C0167x0;
import S.H0;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.a;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;

/* renamed from: n.c  reason: case insensitive filesystem */
public abstract class C0533c extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    public final C0530b f6119a = new C0530b(this);

    /* renamed from: b  reason: collision with root package name */
    public final Context f6120b;

    /* renamed from: c  reason: collision with root package name */
    public ActionMenuView f6121c;

    /* renamed from: d  reason: collision with root package name */
    public a f6122d;

    /* renamed from: e  reason: collision with root package name */
    public int f6123e;

    /* renamed from: f  reason: collision with root package name */
    public H0 f6124f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6125g;
    public boolean h;

    public C0533c(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f6120b = context;
        } else {
            this.f6120b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public static int c(View view, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), i3);
        return Math.max(0, i2 - view.getMeasuredWidth());
    }

    public static int d(View view, int i2, int i3, int i4, boolean z2) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = ((i4 - measuredHeight) / 2) + i3;
        if (z2) {
            view.layout(i2 - measuredWidth, i5, i2, measuredHeight + i5);
        } else {
            view.layout(i2, i5, i2 + measuredWidth, measuredHeight + i5);
        }
        if (z2) {
            return -measuredWidth;
        }
        return measuredWidth;
    }

    public void animateToVisibility(int i2) {
        e(200, i2).start();
    }

    public void dismissPopupMenus() {
        a aVar = this.f6122d;
        if (aVar != null) {
            aVar.i();
            a.C0006a aVar2 = aVar.f2556y;
            if (aVar2 != null) {
                aVar2.dismiss();
            }
        }
    }

    public final H0 e(long j2, int i2) {
        H0 h02 = this.f6124f;
        if (h02 != null) {
            h02.cancel();
        }
        C0530b bVar = this.f6119a;
        if (i2 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            H0 a3 = C0167x0.a(this);
            a3.a(1.0f);
            a3.b(j2);
            bVar.f6105c.f6124f = a3;
            bVar.f6104b = i2;
            a3.c(bVar);
            return a3;
        }
        H0 a4 = C0167x0.a(this);
        a4.a(0.0f);
        a4.b(j2);
        bVar.f6105c.f6124f = a4;
        bVar.f6104b = i2;
        a4.c(bVar);
        return a4;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes((AttributeSet) null, C0412a.f5155a, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        a aVar = this.f6122d;
        if (aVar != null) {
            aVar.onConfigurationChanged(configuration);
        }
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.h = false;
        }
        if (!this.h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.h = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.h = false;
        return true;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f6125g = false;
        }
        if (!this.f6125g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f6125g = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f6125g = false;
        return true;
    }

    public void postShowOverflowMenu() {
        post(new C0527a(this));
    }

    public void setContentHeight(int i2) {
        this.f6123e = i2;
        requestLayout();
    }

    public void setVisibility(int i2) {
        if (i2 != getVisibility()) {
            H0 h02 = this.f6124f;
            if (h02 != null) {
                h02.cancel();
            }
            super.setVisibility(i2);
        }
    }
}
