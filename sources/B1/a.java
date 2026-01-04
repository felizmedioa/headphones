package B1;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.syrstore.buds3prosamsung.R;
import n.C0564m0;
import s1.C0716c;

public class a extends C0564m0 {
    public a(Context context) {
        this(context, (AttributeSet) null);
    }

    public static int l(Context context, TypedArray typedArray, int... iArr) {
        int i2 = -1;
        for (int i3 = 0; i3 < iArr.length && i2 < 0; i3++) {
            int i4 = iArr[i3];
            TypedValue typedValue = new TypedValue();
            if (!typedArray.getValue(i4, typedValue) || typedValue.type != 2) {
                i2 = typedArray.getDimensionPixelSize(i4, -1);
            } else {
                TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, -1);
                obtainStyledAttributes.recycle();
                i2 = dimensionPixelSize;
            }
        }
        return i2;
    }

    public final void k(AttributeSet attributeSet, int i2, int i3) {
        Context context = getContext();
        if (C0716c.b(context, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context.getTheme();
            int[] iArr = V0.a.f1765B;
            TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i2, i3);
            int l2 = l(context, obtainStyledAttributes, 1, 2);
            obtainStyledAttributes.recycle();
            if (l2 == -1) {
                TypedArray obtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, i2, i3);
                int resourceId = obtainStyledAttributes2.getResourceId(0, -1);
                obtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray obtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, V0.a.f1764A);
                    int l3 = l(getContext(), obtainStyledAttributes3, 1, 2);
                    obtainStyledAttributes3.recycle();
                    if (l3 >= 0) {
                        setLineHeight(l3);
                    }
                }
            }
        }
    }

    public void setTextAppearance(Context context, int i2) {
        super.setTextAppearance(context, i2);
        if (C0716c.b(context, R.attr.textAppearanceLineHeightEnabled, true)) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(i2, V0.a.f1764A);
            int l2 = l(getContext(), obtainStyledAttributes, 1, 2);
            obtainStyledAttributes.recycle();
            if (l2 >= 0) {
                setLineHeight(l2);
            }
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public a(Context context, AttributeSet attributeSet, int i2) {
        super(C1.a.a(context, attributeSet, i2, 0), attributeSet, i2);
        k(attributeSet, i2, 0);
    }

    @Deprecated
    public a(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(C1.a.a(context, attributeSet, i2, i3), attributeSet, i2);
        k(attributeSet, i2, i3);
    }
}
