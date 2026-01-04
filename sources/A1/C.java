package A1;

import C1.a;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import com.bumptech.glide.d;
import com.google.android.material.textfield.TextInputLayout;
import com.syrstore.buds3prosamsung.R;
import java.util.List;
import java.util.Locale;
import n.C0580s;
import n.W0;
import o1.F;
import w1.C0761h;

public class C extends C0580s {

    /* renamed from: e  reason: collision with root package name */
    public final W0 f103e;

    /* renamed from: f  reason: collision with root package name */
    public final AccessibilityManager f104f;

    /* renamed from: g  reason: collision with root package name */
    public final Rect f105g;
    public final int h;

    /* renamed from: i  reason: collision with root package name */
    public final float f106i;

    /* renamed from: j  reason: collision with root package name */
    public ColorStateList f107j;

    /* renamed from: k  reason: collision with root package name */
    public int f108k;

    /* renamed from: l  reason: collision with root package name */
    public ColorStateList f109l;

    public C(Context context) {
        this(context, (AttributeSet) null);
    }

    public static void a(C c3, Object obj) {
        c3.setText(c3.convertSelectionToString(obj), false);
    }

    public final TextInputLayout b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    public final boolean c() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f104f;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            return true;
        }
        if (accessibilityManager == null || !accessibilityManager.isEnabled() || (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16)) == null) {
            return false;
        }
        for (AccessibilityServiceInfo next : enabledAccessibilityServiceList) {
            if (next.getSettingsActivityName() != null && next.getSettingsActivityName().contains("SwitchAccess")) {
                return true;
            }
        }
        return false;
    }

    public void dismissDropDown() {
        if (c()) {
            this.f103e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f107j;
    }

    public CharSequence getHint() {
        TextInputLayout b3 = b();
        if (b3 == null || !b3.f4806E) {
            return super.getHint();
        }
        return b3.getHint();
    }

    public float getPopupElevation() {
        return this.f106i;
    }

    public int getSimpleItemSelectedColor() {
        return this.f108k;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f109l;
    }

    public final void onAttachedToWindow() {
        String str;
        super.onAttachedToWindow();
        TextInputLayout b3 = b();
        if (b3 != null && b3.f4806E && super.getHint() == null) {
            String str2 = Build.MANUFACTURER;
            if (str2 != null) {
                str = str2.toLowerCase(Locale.ENGLISH);
            } else {
                str = "";
            }
            if (str.equals("meizu")) {
                setHint("");
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f103e.dismiss();
    }

    public final void onMeasure(int i2, int i3) {
        int i4;
        super.onMeasure(i2, i3);
        if (View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout b3 = b();
            int i5 = 0;
            if (!(adapter == null || b3 == null)) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                W0 w02 = this.f103e;
                if (!w02.f6067F.isShowing()) {
                    i4 = -1;
                } else {
                    i4 = w02.f6070c.getSelectedItemPosition();
                }
                int min = Math.min(adapter.getCount(), Math.max(0, i4) + 15);
                View view = null;
                int i6 = 0;
                for (int max = Math.max(0, min - 15); max < min; max++) {
                    int itemViewType = adapter.getItemViewType(max);
                    if (itemViewType != i5) {
                        view = null;
                        i5 = itemViewType;
                    }
                    view = adapter.getView(max, view, b3);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i6 = Math.max(i6, view.getMeasuredWidth());
                }
                Drawable background = w02.f6067F.getBackground();
                if (background != null) {
                    Rect rect = this.f105g;
                    background.getPadding(rect);
                    i6 += rect.left + rect.right;
                }
                i5 = b3.getEndIconView().getMeasuredWidth() + i6;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, i5), View.MeasureSpec.getSize(i2)), getMeasuredHeight());
        }
    }

    public void onWindowFocusChanged(boolean z2) {
        if (!c()) {
            super.onWindowFocusChanged(z2);
        }
    }

    public <T extends ListAdapter & Filterable> void setAdapter(T t2) {
        super.setAdapter(t2);
        this.f103e.setAdapter(getAdapter());
    }

    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        W0 w02 = this.f103e;
        if (w02 != null) {
            w02.setBackgroundDrawable(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i2) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i2));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f107j = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof C0761h) {
            ((C0761h) dropDownBackground).setFillColor(this.f107j);
        }
    }

    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f103e.setOnItemSelectedListener(getOnItemSelectedListener());
    }

    public void setRawInputType(int i2) {
        super.setRawInputType(i2);
        TextInputLayout b3 = b();
        if (b3 != null) {
            b3.s();
        }
    }

    public void setSimpleItemSelectedColor(int i2) {
        this.f108k = i2;
        if (getAdapter() instanceof B) {
            ((B) getAdapter()).a();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f109l = colorStateList;
        if (getAdapter() instanceof B) {
            ((B) getAdapter()).a();
        }
    }

    public void setSimpleItems(int i2) {
        setSimpleItems(getResources().getStringArray(i2));
    }

    public void showDropDown() {
        if (c()) {
            this.f103e.show();
        } else {
            super.showDropDown();
        }
    }

    public C(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new B(this, getContext(), this.h, strArr));
    }

    public C(Context context, AttributeSet attributeSet, int i2) {
        super(a.a(context, attributeSet, i2, 0), attributeSet, i2);
        this.f105g = new Rect();
        Context context2 = getContext();
        TypedArray d3 = F.d(context2, attributeSet, V0.a.f1793r, i2, 2131821302, new int[0]);
        if (d3.hasValue(0) && d3.getInt(0, 0) == 0) {
            setKeyListener((KeyListener) null);
        }
        this.h = d3.getResourceId(3, R.layout.mtrl_auto_complete_simple_item);
        this.f106i = (float) d3.getDimensionPixelOffset(1, R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (d3.hasValue(2)) {
            this.f107j = ColorStateList.valueOf(d3.getColor(2, 0));
        }
        this.f108k = d3.getColor(4, 0);
        this.f109l = d.s(context2, d3, 5);
        this.f104f = (AccessibilityManager) context2.getSystemService("accessibility");
        W0 w02 = new W0(context2);
        this.f103e = w02;
        w02.setModal(true);
        w02.setAnchorView(this);
        w02.setInputMethodMode(2);
        w02.setAdapter(getAdapter());
        w02.setOnItemClickListener(new A(this));
        if (d3.hasValue(6)) {
            setSimpleItems(d3.getResourceId(6, 0));
        }
        d3.recycle();
    }
}
