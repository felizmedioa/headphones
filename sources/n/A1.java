package n;

import I.g;
import J.r;
import Y1.H;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.TypedValue;

public final class A1 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5930a;

    /* renamed from: b  reason: collision with root package name */
    public final TypedArray f5931b;

    /* renamed from: c  reason: collision with root package name */
    public TypedValue f5932c;

    public A1(Context context, TypedArray typedArray) {
        this.f5930a = context;
        this.f5931b = typedArray;
    }

    public static A1 e(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3) {
        return new A1(context, context.obtainStyledAttributes(attributeSet, iArr, i2, i3));
    }

    public final ColorStateList a(int i2) {
        int resourceId;
        ColorStateList c3;
        TypedArray typedArray = this.f5931b;
        if (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (c3 = g.c(this.f5930a, resourceId)) == null) {
            return typedArray.getColorStateList(i2);
        }
        return c3;
    }

    public final Drawable b(int i2) {
        int resourceId;
        TypedArray typedArray = this.f5931b;
        if (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0) {
            return typedArray.getDrawable(i2);
        }
        return H.q(this.f5930a, resourceId);
    }

    public final Drawable c(int i2) {
        int resourceId;
        Drawable g2;
        if (!this.f5931b.hasValue(i2) || (resourceId = this.f5931b.getResourceId(i2, 0)) == 0) {
            return null;
        }
        C0592y a3 = C0592y.a();
        Context context = this.f5930a;
        synchronized (a3) {
            g2 = a3.f6263a.g(context, resourceId, true);
        }
        return g2;
    }

    public final Typeface d(int i2, int i3, C0531b0 b0Var) {
        int resourceId = this.f5931b.getResourceId(i2, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f5932c == null) {
            this.f5932c = new TypedValue();
        }
        TypedValue typedValue = this.f5932c;
        ThreadLocal threadLocal = r.f1163a;
        Context context = this.f5930a;
        if (context.isRestricted()) {
            return null;
        }
        return r.c(context, resourceId, typedValue, i3, b0Var, (Handler) null, true, false);
    }

    public void recycle() {
        this.f5931b.recycle();
    }
}
