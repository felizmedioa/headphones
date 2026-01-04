package com.google.android.material.snackbar;

import S.C0167x0;
import W0.a;
import Y1.H;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.ViewPropertyAnimator;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import y1.C0813e;

public class SnackbarContentLayout extends LinearLayout implements C0813e {

    /* renamed from: a  reason: collision with root package name */
    public TextView f4794a;

    /* renamed from: b  reason: collision with root package name */
    public Button f4795b;

    /* renamed from: c  reason: collision with root package name */
    public final TimeInterpolator f4796c;

    /* renamed from: d  reason: collision with root package name */
    public int f4797d;

    public SnackbarContentLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public final boolean a(int i2, int i3, int i4) {
        boolean z2;
        if (i2 != getOrientation()) {
            setOrientation(i2);
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.f4794a.getPaddingTop() == i3 && this.f4794a.getPaddingBottom() == i4) {
            return z2;
        }
        TextView textView = this.f4794a;
        Method method = C0167x0.f1675a;
        if (textView.isPaddingRelative()) {
            C0167x0.setPaddingRelative(textView, textView.getPaddingStart(), i3, textView.getPaddingEnd(), i4);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i3, textView.getPaddingRight(), i4);
        return true;
    }

    public void animateContentIn(int i2, int i3) {
        this.f4794a.setAlpha(0.0f);
        long j2 = (long) i3;
        ViewPropertyAnimator duration = this.f4794a.animate().alpha(1.0f).setDuration(j2);
        TimeInterpolator timeInterpolator = this.f4796c;
        long j3 = (long) i2;
        duration.setInterpolator(timeInterpolator).setStartDelay(j3).start();
        if (this.f4795b.getVisibility() == 0) {
            this.f4795b.setAlpha(0.0f);
            this.f4795b.animate().alpha(1.0f).setDuration(j2).setInterpolator(timeInterpolator).setStartDelay(j3).start();
        }
    }

    public void animateContentOut(int i2, int i3) {
        this.f4794a.setAlpha(1.0f);
        long j2 = (long) i3;
        ViewPropertyAnimator duration = this.f4794a.animate().alpha(0.0f).setDuration(j2);
        TimeInterpolator timeInterpolator = this.f4796c;
        long j3 = (long) i2;
        duration.setInterpolator(timeInterpolator).setStartDelay(j3).start();
        if (this.f4795b.getVisibility() == 0) {
            this.f4795b.setAlpha(1.0f);
            this.f4795b.animate().alpha(0.0f).setDuration(j2).setInterpolator(timeInterpolator).setStartDelay(j3).start();
        }
    }

    public Button getActionView() {
        return this.f4795b;
    }

    public TextView getMessageView() {
        return this.f4794a;
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f4794a = (TextView) findViewById(R.id.snackbar_text);
        this.f4795b = (Button) findViewById(R.id.snackbar_action);
    }

    public final void onMeasure(int i2, int i3) {
        boolean z2;
        super.onMeasure(i2, i3);
        if (getOrientation() != 1) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
            Layout layout = this.f4794a.getLayout();
            if (layout == null || layout.getLineCount() <= 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2 || this.f4797d <= 0 || this.f4795b.getMeasuredWidth() <= this.f4797d) {
                if (!z2) {
                    dimensionPixelSize = dimensionPixelSize2;
                }
                if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                    return;
                }
            } else if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
                return;
            }
            super.onMeasure(i2, i3);
        }
    }

    public void setMaxInlineActionWidth(int i2) {
        this.f4797d = i2;
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4796c = H.I(context, R.attr.motionEasingEmphasizedInterpolator, a.f1804b);
    }
}
