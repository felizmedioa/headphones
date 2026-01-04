package androidx.appcompat.widget;

import S.C0167x0;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.syrstore.buds3prosamsung.R;
import f.C0412a;
import java.lang.reflect.Method;

public class ButtonBarLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2384a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2385b;

    /* renamed from: c  reason: collision with root package name */
    public int f2386c = -1;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int[] iArr = C0412a.f5164k;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        C0167x0.saveAttributeDataForStyleable(this, context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        this.f2384a = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f2384a);
        }
    }

    private void setStacked(boolean z2) {
        int i2;
        int i3;
        if (this.f2385b == z2) {
            return;
        }
        if (!z2 || this.f2384a) {
            this.f2385b = z2;
            setOrientation(z2 ? 1 : 0);
            if (z2) {
                i2 = 8388613;
            } else {
                i2 = 80;
            }
            setGravity(i2);
            View findViewById = findViewById(R.id.spacer);
            if (findViewById != null) {
                if (z2) {
                    i3 = 8;
                } else {
                    i3 = 4;
                }
                findViewById.setVisibility(i3);
            }
            for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                bringChildToFront(getChildAt(childCount));
            }
        }
    }

    public final void onMeasure(int i2, int i3) {
        boolean z2;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i2);
        int i6 = 0;
        if (this.f2384a) {
            if (size > this.f2386c && this.f2385b) {
                setStacked(false);
            }
            this.f2386c = size;
        }
        if (this.f2385b || View.MeasureSpec.getMode(i2) != 1073741824) {
            i4 = i2;
            z2 = false;
        } else {
            i4 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z2 = true;
        }
        super.onMeasure(i4, i3);
        if (this.f2384a && !this.f2385b && (getMeasuredWidthAndState() & -16777216) == 16777216) {
            setStacked(true);
            z2 = true;
        }
        if (z2) {
            super.onMeasure(i2, i3);
        }
        int childCount = getChildCount();
        int i7 = 0;
        while (true) {
            i5 = -1;
            if (i7 >= childCount) {
                i7 = -1;
                break;
            } else if (getChildAt(i7).getVisibility() == 0) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 >= 0) {
            View childAt = getChildAt(i7);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (this.f2385b) {
                int i8 = i7 + 1;
                int childCount2 = getChildCount();
                while (true) {
                    if (i8 >= childCount2) {
                        break;
                    } else if (getChildAt(i8).getVisibility() == 0) {
                        i5 = i8;
                        break;
                    } else {
                        i8++;
                    }
                }
                if (i5 >= 0) {
                    i6 = getChildAt(i5).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f)) + measuredHeight;
                } else {
                    i6 = measuredHeight;
                }
            } else {
                i6 = getPaddingBottom() + measuredHeight;
            }
        }
        Method method = C0167x0.f1675a;
        if (getMinimumHeight() != i6) {
            setMinimumHeight(i6);
            if (i3 == 0) {
                super.onMeasure(i2, i3);
            }
        }
    }

    public void setAllowStacking(boolean z2) {
        if (this.f2384a != z2) {
            this.f2384a = z2;
            if (!z2 && this.f2385b) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
