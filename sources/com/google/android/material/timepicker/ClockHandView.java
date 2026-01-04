package com.google.android.material.timepicker;

import S.C0167x0;
import V0.a;
import Y1.H;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bumptech.glide.d;
import com.syrstore.buds3prosamsung.R;
import java.util.ArrayList;
import java.util.Iterator;

class ClockHandView extends View {

    /* renamed from: q  reason: collision with root package name */
    public static final /* synthetic */ int f4896q = 0;

    /* renamed from: a  reason: collision with root package name */
    public final int f4897a;

    /* renamed from: b  reason: collision with root package name */
    public final TimeInterpolator f4898b;

    /* renamed from: c  reason: collision with root package name */
    public final ValueAnimator f4899c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4900d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f4901e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f4902f;

    /* renamed from: g  reason: collision with root package name */
    public final int f4903g;
    public final float h;

    /* renamed from: i  reason: collision with root package name */
    public final Paint f4904i;

    /* renamed from: j  reason: collision with root package name */
    public final RectF f4905j;

    /* renamed from: k  reason: collision with root package name */
    public final int f4906k;

    /* renamed from: l  reason: collision with root package name */
    public float f4907l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f4908m;

    /* renamed from: n  reason: collision with root package name */
    public double f4909n;

    /* renamed from: o  reason: collision with root package name */
    public int f4910o;

    /* renamed from: p  reason: collision with root package name */
    public int f4911p;

    public ClockHandView(Context context) {
        this(context, (AttributeSet) null);
    }

    public final int a(int i2) {
        if (i2 == 2) {
            return Math.round(((float) this.f4910o) * 0.66f);
        }
        return this.f4910o;
    }

    public void addOnRotateListener(g gVar) {
        this.f4902f.add(gVar);
    }

    public final void b(float f2, boolean z2) {
        float f3 = f2 % 360.0f;
        this.f4907l = f3;
        this.f4909n = Math.toRadians((double) (f3 - 90.0f));
        float a3 = (float) a(this.f4911p);
        float cos = (((float) Math.cos(this.f4909n)) * a3) + ((float) (getWidth() / 2));
        float sin = (a3 * ((float) Math.sin(this.f4909n))) + ((float) (getHeight() / 2));
        RectF rectF = this.f4905j;
        float f4 = (float) this.f4903g;
        rectF.set(cos - f4, sin - f4, cos + f4, sin + f4);
        Iterator it = this.f4902f.iterator();
        while (it.hasNext()) {
            ((g) it.next()).onRotate(f3, z2);
        }
        invalidate();
    }

    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int a3 = a(this.f4911p);
        float f2 = (float) width;
        float f3 = (float) a3;
        float cos = (((float) Math.cos(this.f4909n)) * f3) + f2;
        float f4 = (float) height;
        Paint paint = this.f4904i;
        paint.setStrokeWidth(0.0f);
        int i2 = this.f4903g;
        canvas.drawCircle(cos, (f3 * ((float) Math.sin(this.f4909n))) + f4, (float) i2, paint);
        double sin = Math.sin(this.f4909n);
        double d3 = (double) ((float) (a3 - i2));
        paint.setStrokeWidth((float) this.f4906k);
        Canvas canvas2 = canvas;
        canvas2.drawLine(f2, f4, (float) (width + ((int) (Math.cos(this.f4909n) * d3))), (float) (height + ((int) (d3 * sin))), paint);
        canvas2.drawCircle(f2, f4, this.h, paint);
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        super.onLayout(z2, i2, i3, i4, i5);
        if (!this.f4899c.isRunning()) {
            setHandRotation(this.f4907l);
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        int actionMasked = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        boolean z6 = false;
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                z3 = this.f4908m;
                if (actionMasked == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (this.f4901e) {
                    if (d.o((float) (getWidth() / 2), (float) (getHeight() / 2), x2, y2) <= ((float) a(2)) + TypedValue.applyDimension(1, (float) 12, getContext().getResources().getDisplayMetrics())) {
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                    this.f4911p = i2;
                }
            } else {
                z4 = false;
                z3 = false;
            }
            z2 = false;
        } else {
            this.f4908m = false;
            z4 = false;
            z3 = false;
            z2 = true;
        }
        boolean z7 = this.f4908m;
        int degrees = (int) Math.toDegrees(Math.atan2((double) (y2 - ((float) (getHeight() / 2))), (double) (x2 - ((float) (getWidth() / 2)))));
        int i3 = degrees + 90;
        if (i3 < 0) {
            i3 = degrees + 450;
        }
        float f2 = (float) i3;
        if (this.f4907l != f2) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z2 || !z5) {
            if (z5 || z3) {
                if (z4 && this.f4900d) {
                    z6 = true;
                }
                setHandRotation(f2, z6);
            }
            this.f4908m = z7 | z6;
            return true;
        }
        z6 = true;
        this.f4908m = z7 | z6;
        return true;
    }

    public void setAnimateOnTouchUp(boolean z2) {
        this.f4900d = z2;
    }

    public void setCircleRadius(int i2) {
        this.f4910o = i2;
        invalidate();
    }

    public void setHandRotation(float f2) {
        setHandRotation(f2, false);
    }

    public void setOnActionUpListener(f fVar) {
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialClockStyle);
    }

    public void setHandRotation(float f2, boolean z2) {
        ValueAnimator valueAnimator = this.f4899c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z2) {
            b(f2, false);
            return;
        }
        float f3 = this.f4907l;
        if (Math.abs(f3 - f2) > 180.0f) {
            if (f3 > 180.0f && f2 < 180.0f) {
                f2 += 360.0f;
            }
            if (f3 < 180.0f && f2 > 180.0f) {
                f3 += 360.0f;
            }
        }
        Pair pair = new Pair(Float.valueOf(f3), Float.valueOf(f2));
        valueAnimator.setFloatValues(new float[]{((Float) pair.first).floatValue(), ((Float) pair.second).floatValue()});
        valueAnimator.setDuration((long) this.f4897a);
        valueAnimator.setInterpolator(this.f4898b);
        valueAnimator.addUpdateListener(new d(this));
        valueAnimator.addListener(new AnimatorListenerAdapter());
        valueAnimator.start();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4899c = new ValueAnimator();
        this.f4902f = new ArrayList();
        Paint paint = new Paint();
        this.f4904i = paint;
        this.f4905j = new RectF();
        this.f4911p = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f1785j, i2, 2131821662);
        this.f4897a = H.H(context, R.attr.motionDurationLong2, 200);
        this.f4898b = H.I(context, R.attr.motionEasingEmphasizedInterpolator, W0.a.f1804b);
        this.f4910o = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f4903g = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.f4906k = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.h = (float) resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        setHandRotation(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        C0167x0.setImportantForAccessibility(this, 2);
        obtainStyledAttributes.recycle();
    }
}
