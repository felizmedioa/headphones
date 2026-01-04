package androidx.constraintlayout.widget;

import D.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

public class j extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    public g f2864a;

    public j(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public g getConstraintSet() {
        if (this.f2864a == null) {
            this.f2864a = new g();
        }
        this.f2864a.clone(this);
        return this.f2864a;
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.a(layoutParams);
    }

    public j(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Log.v("Constraints", " ################# init");
        super.setVisibility(8);
    }

    public j(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Log.v("Constraints", " ################# init");
        super.setVisibility(8);
    }

    public static class a extends ConstraintLayout.a {

        /* renamed from: A0  reason: collision with root package name */
        public final float f2865A0;

        /* renamed from: B0  reason: collision with root package name */
        public final float f2866B0;

        /* renamed from: C0  reason: collision with root package name */
        public final float f2867C0;

        /* renamed from: D0  reason: collision with root package name */
        public final float f2868D0;

        /* renamed from: r0  reason: collision with root package name */
        public final float f2869r0;

        /* renamed from: s0  reason: collision with root package name */
        public final boolean f2870s0;

        /* renamed from: t0  reason: collision with root package name */
        public final float f2871t0;

        /* renamed from: u0  reason: collision with root package name */
        public final float f2872u0;

        /* renamed from: v0  reason: collision with root package name */
        public final float f2873v0;

        /* renamed from: w0  reason: collision with root package name */
        public final float f2874w0;

        /* renamed from: x0  reason: collision with root package name */
        public final float f2875x0;

        /* renamed from: y0  reason: collision with root package name */
        public final float f2876y0;

        /* renamed from: z0  reason: collision with root package name */
        public final float f2877z0;

        public a(int i2, int i3) {
            super(i2, i3);
            this.f2869r0 = 1.0f;
            this.f2870s0 = false;
            this.f2871t0 = 0.0f;
            this.f2872u0 = 0.0f;
            this.f2873v0 = 0.0f;
            this.f2874w0 = 0.0f;
            this.f2875x0 = 1.0f;
            this.f2876y0 = 1.0f;
            this.f2877z0 = 0.0f;
            this.f2865A0 = 0.0f;
            this.f2866B0 = 0.0f;
            this.f2867C0 = 0.0f;
            this.f2868D0 = 0.0f;
        }

        public a(a aVar) {
            super(aVar);
            this.f2869r0 = 1.0f;
            this.f2870s0 = false;
            this.f2871t0 = 0.0f;
            this.f2872u0 = 0.0f;
            this.f2873v0 = 0.0f;
            this.f2874w0 = 0.0f;
            this.f2875x0 = 1.0f;
            this.f2876y0 = 1.0f;
            this.f2877z0 = 0.0f;
            this.f2865A0 = 0.0f;
            this.f2866B0 = 0.0f;
            this.f2867C0 = 0.0f;
            this.f2868D0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2869r0 = 1.0f;
            this.f2870s0 = false;
            this.f2871t0 = 0.0f;
            this.f2872u0 = 0.0f;
            this.f2873v0 = 0.0f;
            this.f2874w0 = 0.0f;
            this.f2875x0 = 1.0f;
            this.f2876y0 = 1.0f;
            this.f2877z0 = 0.0f;
            this.f2865A0 = 0.0f;
            this.f2866B0 = 0.0f;
            this.f2867C0 = 0.0f;
            this.f2868D0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f731e);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 15) {
                    this.f2869r0 = obtainStyledAttributes.getFloat(index, this.f2869r0);
                } else if (index == 28) {
                    this.f2871t0 = obtainStyledAttributes.getFloat(index, this.f2871t0);
                    this.f2870s0 = true;
                } else if (index == 23) {
                    this.f2873v0 = obtainStyledAttributes.getFloat(index, this.f2873v0);
                } else if (index == 24) {
                    this.f2874w0 = obtainStyledAttributes.getFloat(index, this.f2874w0);
                } else if (index == 22) {
                    this.f2872u0 = obtainStyledAttributes.getFloat(index, this.f2872u0);
                } else if (index == 20) {
                    this.f2875x0 = obtainStyledAttributes.getFloat(index, this.f2875x0);
                } else if (index == 21) {
                    this.f2876y0 = obtainStyledAttributes.getFloat(index, this.f2876y0);
                } else if (index == 16) {
                    this.f2877z0 = obtainStyledAttributes.getFloat(index, this.f2877z0);
                } else if (index == 17) {
                    this.f2865A0 = obtainStyledAttributes.getFloat(index, this.f2865A0);
                } else if (index == 18) {
                    this.f2866B0 = obtainStyledAttributes.getFloat(index, this.f2866B0);
                } else if (index == 19) {
                    this.f2867C0 = obtainStyledAttributes.getFloat(index, this.f2867C0);
                } else if (index == 27) {
                    this.f2868D0 = obtainStyledAttributes.getFloat(index, this.f2868D0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }
}
