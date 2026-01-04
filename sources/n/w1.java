package n;

import K.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import f.C0412a;

public abstract class w1 {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f6241a = new ThreadLocal();

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f6242b = {-16842910};

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f6243c = {16842908};

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f6244d = {16842919};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f6245e = {16842912};

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f6246f = new int[0];

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f6247g = new int[1];

    public static int a(Context context, int i2) {
        ColorStateList c3 = c(context, i2);
        if (c3 != null && c3.isStateful()) {
            return c3.getColorForState(f6242b, c3.getDefaultColor());
        }
        ThreadLocal threadLocal = f6241a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(16842803, typedValue, true);
        float f2 = typedValue.getFloat();
        int b3 = b(context, i2);
        return a.e(b3, Math.round(((float) Color.alpha(b3)) * f2));
    }

    public static int b(Context context, int i2) {
        int[] iArr = f6247g;
        iArr[0] = i2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        A1 a12 = new A1(context, obtainStyledAttributes);
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            a12.recycle();
        }
    }

    public static ColorStateList c(Context context, int i2) {
        int[] iArr = f6247g;
        iArr[0] = i2;
        A1 a12 = new A1(context, context.obtainStyledAttributes((AttributeSet) null, iArr));
        try {
            return a12.a(0);
        } finally {
            a12.recycle();
        }
    }

    public static void checkAppCompatTheme(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C0412a.f5163j);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
