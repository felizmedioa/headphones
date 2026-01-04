package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import f.C0412a;
import m.C0507A;
import m.D;
import m.k;
import m.p;
import m.v;
import n.C0564m0;
import n.C0569o;
import n.K1;
import n.M0;

public class ActionMenuItemView extends C0564m0 implements C0507A, View.OnClickListener, C0569o {
    public p h;

    /* renamed from: i  reason: collision with root package name */
    public CharSequence f2282i;

    /* renamed from: j  reason: collision with root package name */
    public Drawable f2283j;

    /* renamed from: k  reason: collision with root package name */
    public k f2284k;

    /* renamed from: l  reason: collision with root package name */
    public a f2285l;

    /* renamed from: m  reason: collision with root package name */
    public b f2286m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f2287n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f2288o;

    /* renamed from: p  reason: collision with root package name */
    public final int f2289p;

    /* renamed from: q  reason: collision with root package name */
    public int f2290q;

    /* renamed from: r  reason: collision with root package name */
    public final int f2291r;

    public class a extends M0 {
        public a() {
            super(ActionMenuItemView.this);
        }

        public final D b() {
            b bVar = ActionMenuItemView.this.f2286m;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        public final boolean c() {
            D b3;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            k kVar = actionMenuItemView.f2284k;
            if (kVar == null || !kVar.a(actionMenuItemView.h) || (b3 = b()) == null || !b3.a()) {
                return false;
            }
            return true;
        }
    }

    public static abstract class b {
        public abstract v a();
    }

    public ActionMenuItemView(Context context) {
        this(context, (AttributeSet) null);
    }

    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    public final boolean b() {
        if (TextUtils.isEmpty(getText()) || this.h.getIcon() != null) {
            return false;
        }
        return true;
    }

    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    public p getItemData() {
        return this.h;
    }

    public void initialize(p pVar, int i2) {
        int i3;
        this.h = pVar;
        setIcon(pVar.getIcon());
        setTitle(pVar.getTitleCondensed());
        setId(pVar.f5834a);
        if (pVar.isVisible()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        setVisibility(i3);
        setEnabled(pVar.isEnabled());
        if (pVar.hasSubMenu() && this.f2285l == null) {
            this.f2285l = new a();
        }
    }

    public final boolean k() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (i2 >= 480) {
            return true;
        }
        if ((i2 < 640 || i3 < 480) && configuration.orientation != 2) {
            return false;
        }
        return true;
    }

    public final void l() {
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.f2282i);
        if (this.f2283j != null && ((this.h.f5857y & 4) != 4 || (!this.f2287n && !this.f2288o))) {
            z2 = false;
        }
        boolean z4 = z3 & z2;
        CharSequence charSequence3 = null;
        if (z4) {
            charSequence = this.f2282i;
        } else {
            charSequence = null;
        }
        setText(charSequence);
        CharSequence charSequence4 = this.h.f5849q;
        if (TextUtils.isEmpty(charSequence4)) {
            if (z4) {
                charSequence2 = null;
            } else {
                charSequence2 = this.h.f5838e;
            }
            setContentDescription(charSequence2);
        } else {
            setContentDescription(charSequence4);
        }
        CharSequence charSequence5 = this.h.f5850r;
        if (TextUtils.isEmpty(charSequence5)) {
            if (!z4) {
                charSequence3 = this.h.f5838e;
            }
            K1.setTooltipText(this, charSequence3);
            return;
        }
        K1.setTooltipText(this, charSequence5);
    }

    public void onClick(View view) {
        k kVar = this.f2284k;
        if (kVar != null) {
            kVar.a(this.h);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2287n = k();
        l();
    }

    public final void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i5 = this.f2290q) >= 0) {
            super.setPadding(i5, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i2, i3);
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int measuredWidth = getMeasuredWidth();
        int i6 = this.f2289p;
        if (mode == Integer.MIN_VALUE) {
            i4 = Math.min(size, i6);
        } else {
            i4 = i6;
        }
        if (mode != 1073741824 && i6 > 0 && measuredWidth < i4) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), i3);
        }
        if (isEmpty && this.f2283j != null) {
            super.setPadding((getMeasuredWidth() - this.f2283j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState((Parcelable) null);
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (!this.h.hasSubMenu() || (aVar = this.f2285l) == null || !aVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setCheckable(boolean z2) {
    }

    public void setChecked(boolean z2) {
    }

    public void setExpandedFormat(boolean z2) {
        if (this.f2288o != z2) {
            this.f2288o = z2;
            p pVar = this.h;
            if (pVar != null) {
                pVar.actionFormatChanged();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f2283j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i2 = this.f2291r;
            if (intrinsicWidth > i2) {
                intrinsicHeight = (int) (((float) intrinsicHeight) * (((float) i2) / ((float) intrinsicWidth)));
                intrinsicWidth = i2;
            }
            if (intrinsicHeight > i2) {
                intrinsicWidth = (int) (((float) intrinsicWidth) * (((float) i2) / ((float) intrinsicHeight)));
            } else {
                i2 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i2);
        }
        setCompoundDrawables(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        l();
    }

    public void setItemInvoker(k kVar) {
        this.f2284k = kVar;
    }

    public void setPadding(int i2, int i3, int i4, int i5) {
        this.f2290q = i2;
        super.setPadding(i2, i3, i4, i5);
    }

    public void setPopupCallback(b bVar) {
        this.f2286m = bVar;
    }

    public void setShortcut(boolean z2, char c3) {
    }

    public void setTitle(CharSequence charSequence) {
        this.f2282i = charSequence;
        l();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Resources resources = context.getResources();
        this.f2287n = k();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0412a.f5157c, i2, 0);
        this.f2289p = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f2291r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f2290q = -1;
        setSaveEnabled(false);
    }
}
