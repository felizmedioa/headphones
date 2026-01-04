package com.google.android.material.timepicker;

import I.g;
import S.C0167x0;
import T.h;
import T.l;
import V0.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.bumptech.glide.d;
import com.syrstore.buds3prosamsung.R;
import java.util.Arrays;

class ClockFaceView extends i implements g {

    /* renamed from: A  reason: collision with root package name */
    public final c f4881A;

    /* renamed from: B  reason: collision with root package name */
    public final int[] f4882B;

    /* renamed from: C  reason: collision with root package name */
    public final float[] f4883C;

    /* renamed from: D  reason: collision with root package name */
    public final int f4884D;

    /* renamed from: E  reason: collision with root package name */
    public final int f4885E;

    /* renamed from: F  reason: collision with root package name */
    public final int f4886F;

    /* renamed from: G  reason: collision with root package name */
    public final int f4887G;

    /* renamed from: H  reason: collision with root package name */
    public String[] f4888H;

    /* renamed from: I  reason: collision with root package name */
    public float f4889I;

    /* renamed from: J  reason: collision with root package name */
    public final ColorStateList f4890J;

    /* renamed from: v  reason: collision with root package name */
    public final ClockHandView f4891v;

    /* renamed from: w  reason: collision with root package name */
    public final Rect f4892w;

    /* renamed from: x  reason: collision with root package name */
    public final RectF f4893x;

    /* renamed from: y  reason: collision with root package name */
    public final Rect f4894y;

    /* renamed from: z  reason: collision with root package name */
    public final SparseArray f4895z;

    public ClockFaceView(Context context) {
        this(context, (AttributeSet) null);
    }

    public final void k() {
        super.k();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f4895z;
            if (i2 < sparseArray.size()) {
                ((TextView) sparseArray.get(i2)).setVisibility(0);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void l() {
        SparseArray sparseArray;
        RectF rectF;
        Rect rect;
        boolean z2;
        RadialGradient radialGradient;
        RectF rectF2 = this.f4891v.f4905j;
        float f2 = Float.MAX_VALUE;
        TextView textView = null;
        int i2 = 0;
        while (true) {
            sparseArray = this.f4895z;
            int size = sparseArray.size();
            rectF = this.f4893x;
            rect = this.f4892w;
            if (i2 >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i2);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float height = rectF.height() * rectF.width();
                if (height < f2) {
                    textView = textView2;
                    f2 = height;
                }
            }
            i2++;
        }
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            TextView textView3 = (TextView) sparseArray.get(i3);
            if (textView3 != null) {
                if (textView3 == textView) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                textView3.setSelected(z2);
                textView3.getHitRect(rect);
                rectF.set(rect);
                Rect rect2 = this.f4894y;
                textView3.getLineBounds(0, rect2);
                rectF.inset((float) rect2.left, (float) rect2.top);
                if (!RectF.intersects(rectF2, rectF)) {
                    radialGradient = null;
                } else {
                    radialGradient = new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f4882B, this.f4883C, Shader.TileMode.CLAMP);
                }
                textView3.getPaint().setShader(radialGradient);
                textView3.invalidate();
            }
        }
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        new h(accessibilityNodeInfo).setCollectionInfo(new l(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.f4888H.length, false, 1)));
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        l();
    }

    public final void onMeasure(int i2, int i3) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int max = (int) (((float) this.f4887G) / Math.max(Math.max(((float) this.f4885E) / ((float) displayMetrics.heightPixels), ((float) this.f4886F) / ((float) displayMetrics.widthPixels)), 1.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        setMeasuredDimension(max, max);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public void onRotate(float f2, boolean z2) {
        if (Math.abs(this.f4889I - f2) > 0.001f) {
            this.f4889I = f2;
            l();
        }
    }

    public void setHandRotation(float f2) {
        this.f4891v.setHandRotation(f2);
        l();
    }

    public void setRadius(int i2) {
        if (i2 != this.f4924t) {
            super.setRadius(i2);
            this.f4891v.setCircleRadius(this.f4924t);
        }
    }

    public void setValues(String[] strArr, int i2) {
        this.f4888H = strArr;
        LayoutInflater from = LayoutInflater.from(getContext());
        SparseArray sparseArray = this.f4895z;
        int size = sparseArray.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < Math.max(this.f4888H.length, size); i3++) {
            TextView textView = (TextView) sparseArray.get(i3);
            if (i3 >= this.f4888H.length) {
                removeView(textView);
                sparseArray.remove(i3);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(R.layout.material_clockface_textview, this, false);
                    sparseArray.put(i3, textView);
                    addView(textView);
                }
                textView.setText(this.f4888H[i3]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i3));
                int i4 = (i3 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i4));
                if (i4 > 1) {
                    z2 = true;
                }
                C0167x0.setAccessibilityDelegate(textView, this.f4881A);
                textView.setTextColor(this.f4890J);
                if (i2 != 0) {
                    textView.setContentDescription(getResources().getString(i2, new Object[]{this.f4888H[i3]}));
                }
            }
        }
        ClockHandView clockHandView = this.f4891v;
        if (clockHandView.f4901e && !z2) {
            clockHandView.f4911p = 1;
        }
        clockHandView.f4901e = z2;
        clockHandView.invalidate();
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialClockStyle);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4892w = new Rect();
        this.f4893x = new RectF();
        this.f4894y = new Rect();
        this.f4895z = new SparseArray();
        this.f4883C = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f1784i, i2, 2131821662);
        Resources resources = getResources();
        ColorStateList s2 = d.s(context, obtainStyledAttributes, 1);
        this.f4890J = s2;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f4891v = clockHandView;
        this.f4884D = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = s2.getColorForState(new int[]{16842913}, s2.getDefaultColor());
        this.f4882B = new int[]{colorForState, colorForState, s2.getDefaultColor()};
        clockHandView.addOnRotateListener(this);
        int defaultColor = g.c(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList s3 = d.s(context, obtainStyledAttributes, 0);
        setBackgroundColor(s3 != null ? s3.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        obtainStyledAttributes.recycle();
        this.f4881A = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        setValues(strArr, 0);
        this.f4885E = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f4886F = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f4887G = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }
}
