package f1;

import S.C0167x0;
import T.h;
import T.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import com.syrstore.buds3prosamsung.R;
import java.util.List;
import o1.C0615c;
import o1.C0624l;
import o1.F;

/* renamed from: f1.i  reason: case insensitive filesystem */
public class C0422i extends C0624l {

    /* renamed from: e  reason: collision with root package name */
    public int f5250e;

    /* renamed from: f  reason: collision with root package name */
    public int f5251f;

    /* renamed from: g  reason: collision with root package name */
    public C0424k f5252g;
    public final C0615c h;

    /* renamed from: i  reason: collision with root package name */
    public final int f5253i;

    /* renamed from: j  reason: collision with root package name */
    public final C0425l f5254j;

    /* renamed from: f1.i$a */
    public static class a extends ViewGroup.MarginLayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public a(int i2, int i3) {
            super(i2, i3);
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public C0422i(Context context) {
        this(context, (AttributeSet) null);
    }

    private int getVisibleChipCount() {
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if ((getChildAt(i3) instanceof Chip) && getChildAt(i3).getVisibility() == 0) {
                i2++;
            }
        }
        return i2;
    }

    public final boolean a() {
        return this.f6486c;
    }

    public void check(int i2) {
        this.h.check(i2);
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!super.checkLayoutParams(layoutParams) || !(layoutParams instanceof a)) {
            return false;
        }
        return true;
    }

    public void clearCheck() {
        this.h.clearCheck();
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public int getCheckedChipId() {
        return this.h.c();
    }

    public List<Integer> getCheckedChipIds() {
        return this.h.b(this);
    }

    public int getChipSpacingHorizontal() {
        return this.f5250e;
    }

    public int getChipSpacingVertical() {
        return this.f5251f;
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        int i2 = this.f5253i;
        if (i2 != -1) {
            this.h.check(i2);
        }
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i2;
        int i3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        h hVar = new h(accessibilityNodeInfo);
        if (this.f6486c) {
            i2 = getVisibleChipCount();
        } else {
            i2 = -1;
        }
        int rowCount = getRowCount();
        if (this.h.f6404d) {
            i3 = 1;
        } else {
            i3 = 2;
        }
        hVar.setCollectionInfo(new l(AccessibilityNodeInfo.CollectionInfo.obtain(rowCount, i2, false, i3)));
    }

    public void setChipSpacing(int i2) {
        setChipSpacingHorizontal(i2);
        setChipSpacingVertical(i2);
    }

    public void setChipSpacingHorizontal(int i2) {
        if (this.f5250e != i2) {
            this.f5250e = i2;
            setItemSpacing(i2);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(int i2) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i2));
    }

    public void setChipSpacingResource(int i2) {
        setChipSpacing(getResources().getDimensionPixelOffset(i2));
    }

    public void setChipSpacingVertical(int i2) {
        if (this.f5251f != i2) {
            this.f5251f = i2;
            setLineSpacing(i2);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(int i2) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i2));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i2) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(C0423j jVar) {
        if (jVar == null) {
            setOnCheckedStateChangeListener((C0424k) null);
        } else {
            setOnCheckedStateChangeListener(new C0421h(this));
        }
    }

    public void setOnCheckedStateChangeListener(C0424k kVar) {
        this.f5252g = kVar;
    }

    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f5254j.f5255a = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z2) {
        this.h.setSelectionRequired(z2);
    }

    @Deprecated
    public void setShowDividerHorizontal(int i2) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i2) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    public void setSingleLine(boolean z2) {
        super.setSingleLine(z2);
    }

    public void setSingleSelection(boolean z2) {
        this.h.setSingleSelection(z2);
    }

    public C0422i(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.chipGroupStyle);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public void setSingleLine(int i2) {
        setSingleLine(getResources().getBoolean(i2));
    }

    public void setSingleSelection(int i2) {
        setSingleSelection(getResources().getBoolean(i2));
    }

    public C0422i(Context context, AttributeSet attributeSet, int i2) {
        super(C1.a.a(context, attributeSet, i2, 2131821588), attributeSet, i2);
        C0615c cVar = new C0615c();
        this.h = cVar;
        C0425l lVar = new C0425l(this);
        this.f5254j = lVar;
        TypedArray d3 = F.d(getContext(), attributeSet, V0.a.h, i2, 2131821588, new int[0]);
        int dimensionPixelOffset = d3.getDimensionPixelOffset(1, 0);
        setChipSpacingHorizontal(d3.getDimensionPixelOffset(2, dimensionPixelOffset));
        setChipSpacingVertical(d3.getDimensionPixelOffset(3, dimensionPixelOffset));
        setSingleLine(d3.getBoolean(5, false));
        setSingleSelection(d3.getBoolean(6, false));
        setSelectionRequired(d3.getBoolean(4, false));
        this.f5253i = d3.getResourceId(0, -1);
        d3.recycle();
        cVar.setOnCheckedStateChangeListener(new C0420g(this));
        super.setOnHierarchyChangeListener(lVar);
        C0167x0.setImportantForAccessibility(this, 1);
    }
}
