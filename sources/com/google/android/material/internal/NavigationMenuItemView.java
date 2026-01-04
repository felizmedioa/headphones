package com.google.android.material.internal;

import J.j;
import L.c;
import S.C0167x0;
import Y.C;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import androidx.appcompat.widget.d;
import com.syrstore.buds3prosamsung.R;
import m.C0507A;
import m.p;
import n.K1;
import o1.C0625m;
import o1.r;

public class NavigationMenuItemView extends C0625m implements C0507A {

    /* renamed from: G  reason: collision with root package name */
    public static final int[] f4701G = {16842912};

    /* renamed from: A  reason: collision with root package name */
    public FrameLayout f4702A;

    /* renamed from: B  reason: collision with root package name */
    public p f4703B;

    /* renamed from: C  reason: collision with root package name */
    public ColorStateList f4704C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f4705D;

    /* renamed from: E  reason: collision with root package name */
    public Drawable f4706E;

    /* renamed from: F  reason: collision with root package name */
    public final r f4707F;

    /* renamed from: v  reason: collision with root package name */
    public int f4708v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f4709w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f4710x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f4711y;

    /* renamed from: z  reason: collision with root package name */
    public final CheckedTextView f4712z;

    public NavigationMenuItemView(Context context) {
        this(context, (AttributeSet) null);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f4702A == null) {
                this.f4702A = (FrameLayout) ((ViewStub) findViewById(R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f4702A.removeAllViews();
            this.f4702A.addView(view);
        }
    }

    public p getItemData() {
        return this.f4703B;
    }

    public void initialize(p pVar, int i2) {
        StateListDrawable stateListDrawable;
        this.f4703B = pVar;
        int i3 = pVar.f5834a;
        if (i3 > 0) {
            setId(i3);
        }
        setVisibility(pVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f4701G, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            C0167x0.setBackground(this, stateListDrawable);
        }
        setCheckable(pVar.isCheckable());
        setChecked(pVar.isChecked());
        setEnabled(pVar.isEnabled());
        setTitle(pVar.f5838e);
        setIcon(pVar.getIcon());
        setActionView(pVar.getActionView());
        setContentDescription(pVar.f5849q);
        K1.setTooltipText(this, pVar.f5850r);
        p pVar2 = this.f4703B;
        CharSequence charSequence = pVar2.f5838e;
        CheckedTextView checkedTextView = this.f4712z;
        if (charSequence == null && pVar2.getIcon() == null && this.f4703B.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f4702A;
            if (frameLayout != null) {
                d.a aVar = (d.a) frameLayout.getLayoutParams();
                aVar.width = -1;
                this.f4702A.setLayoutParams(aVar);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f4702A;
        if (frameLayout2 != null) {
            d.a aVar2 = (d.a) frameLayout2.getLayoutParams();
            aVar2.width = -2;
            this.f4702A.setLayoutParams(aVar2);
        }
    }

    public final int[] onCreateDrawableState(int i2) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i2 + 1);
        p pVar = this.f4703B;
        if (pVar != null && pVar.isCheckable() && this.f4703B.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f4701G);
        }
        return onCreateDrawableState;
    }

    public void recycle() {
        FrameLayout frameLayout = this.f4702A;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f4712z.setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setCheckable(boolean z2) {
        refreshDrawableState();
        if (this.f4710x != z2) {
            this.f4710x = z2;
            this.f4707F.sendAccessibilityEvent(this.f4712z, 2048);
        }
    }

    public void setChecked(boolean z2) {
        int i2;
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f4712z;
        checkedTextView.setChecked(z2);
        Typeface typeface = checkedTextView.getTypeface();
        if (!z2 || !this.f4711y) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        checkedTextView.setTypeface(typeface, i2);
    }

    public void setHorizontalPadding(int i2) {
        setPadding(i2, getPaddingTop(), i2, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f4705D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = c.d(drawable).mutate();
                c.setTintList(drawable, this.f4704C);
            }
            int i2 = this.f4708v;
            drawable.setBounds(0, 0, i2, i2);
        } else if (this.f4709w) {
            if (this.f4706E == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = J.r.f1163a;
                Drawable a3 = j.a(resources, R.drawable.navigation_empty_icon, theme);
                this.f4706E = a3;
                if (a3 != null) {
                    int i3 = this.f4708v;
                    a3.setBounds(0, 0, i3, i3);
                }
            }
            drawable = this.f4706E;
        }
        C.setCompoundDrawablesRelative(this.f4712z, drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setIconPadding(int i2) {
        this.f4712z.setCompoundDrawablePadding(i2);
    }

    public void setIconSize(int i2) {
        this.f4708v = i2;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        boolean z2;
        this.f4704C = colorStateList;
        if (colorStateList != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f4705D = z2;
        p pVar = this.f4703B;
        if (pVar != null) {
            setIcon(pVar.getIcon());
        }
    }

    public void setMaxLines(int i2) {
        this.f4712z.setMaxLines(i2);
    }

    public void setNeedsEmptyIcon(boolean z2) {
        this.f4709w = z2;
    }

    public void setShortcut(boolean z2, char c3) {
    }

    public void setTextAppearance(int i2) {
        C.setTextAppearance(this.f4712z, i2);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f4712z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f4712z.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4711y = true;
        r rVar = new r(this);
        this.f4707F = rVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(R.layout.design_navigation_menu_item, this, true);
        setIconSize(context.getResources().getDimensionPixelSize(R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(R.id.design_menu_item_text);
        this.f4712z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C0167x0.setAccessibilityDelegate(checkedTextView, rVar);
    }

    public void initialize(p pVar, boolean z2) {
        this.f4711y = z2;
        initialize(pVar, 0);
    }
}
