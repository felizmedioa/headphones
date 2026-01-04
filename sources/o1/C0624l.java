package o1;

import S.C0167x0;
import V0.a;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;

/* renamed from: o1.l  reason: case insensitive filesystem */
public class C0624l extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    public int f6484a;

    /* renamed from: b  reason: collision with root package name */
    public int f6485b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6486c;

    /* renamed from: d  reason: collision with root package name */
    public int f6487d;

    public C0624l(Context context) {
        this(context, (AttributeSet) null);
    }

    public boolean a() {
        return this.f6486c;
    }

    public int getItemSpacing() {
        return this.f6485b;
    }

    public int getLineSpacing() {
        return this.f6484a;
    }

    public int getRowCount() {
        return this.f6487d;
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        if (getChildCount() == 0) {
            this.f6487d = 0;
            return;
        }
        this.f6487d = 1;
        Method method = C0167x0.f1675a;
        if (getLayoutDirection() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i6 = getPaddingRight();
        } else {
            i6 = getPaddingLeft();
        }
        if (z3) {
            i7 = getPaddingLeft();
        } else {
            i7 = getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int i10 = (i4 - i2) - i7;
        int i11 = i6;
        int i12 = paddingTop;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(R.id.row_index_key, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i8 = marginLayoutParams.getMarginStart();
                    i9 = marginLayoutParams.getMarginEnd();
                } else {
                    i9 = 0;
                    i8 = 0;
                }
                int measuredWidth = childAt.getMeasuredWidth() + i11 + i8;
                if (!this.f6486c && measuredWidth > i10) {
                    i12 = this.f6484a + paddingTop;
                    this.f6487d++;
                    i11 = i6;
                }
                childAt.setTag(R.id.row_index_key, Integer.valueOf(this.f6487d - 1));
                int i14 = i11 + i8;
                int measuredWidth2 = childAt.getMeasuredWidth() + i14;
                int measuredHeight = childAt.getMeasuredHeight() + i12;
                if (z3) {
                    childAt.layout(i10 - measuredWidth2, i12, (i10 - i11) - i8, measuredHeight);
                } else {
                    childAt.layout(i14, i12, measuredWidth2, measuredHeight);
                }
                i11 += childAt.getMeasuredWidth() + i8 + i9 + this.f6485b;
                paddingTop = measuredHeight;
            }
        }
    }

    public final void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i4 = size;
        } else {
            i4 = Integer.MAX_VALUE;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i4 - getPaddingRight();
        int i8 = paddingTop;
        int i9 = 0;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                int i11 = i2;
                int i12 = i3;
            } else {
                measureChild(childAt, i2, i3);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i6 = marginLayoutParams.leftMargin;
                    i7 = marginLayoutParams.rightMargin;
                } else {
                    i7 = 0;
                    i6 = 0;
                }
                int i13 = i7;
                if (childAt.getMeasuredWidth() + paddingLeft + i6 > paddingRight && !a()) {
                    paddingLeft = getPaddingLeft();
                    i8 = paddingTop + this.f6484a;
                }
                int measuredWidth = childAt.getMeasuredWidth() + paddingLeft + i6;
                int measuredHeight = childAt.getMeasuredHeight() + i8;
                if (measuredWidth > i9) {
                    i9 = measuredWidth;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + i6 + i13 + this.f6485b + paddingLeft;
                if (i10 == getChildCount() - 1) {
                    i9 += i13;
                }
                paddingLeft = measuredWidth2;
                paddingTop = measuredHeight;
            }
        }
        int paddingRight2 = getPaddingRight() + i9;
        int paddingBottom = getPaddingBottom() + paddingTop;
        if (mode != Integer.MIN_VALUE) {
            i5 = 1073741824;
            if (mode != 1073741824) {
                size = paddingRight2;
            }
        } else {
            i5 = 1073741824;
            size = Math.min(paddingRight2, size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(paddingBottom, size2);
        } else if (mode2 != i5) {
            size2 = paddingBottom;
        }
        setMeasuredDimension(size, size2);
    }

    public void setItemSpacing(int i2) {
        this.f6485b = i2;
    }

    public void setLineSpacing(int i2) {
        this.f6484a = i2;
    }

    public void setSingleLine(boolean z2) {
        this.f6486c = z2;
    }

    public C0624l(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C0624l(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f6486c = false;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a.f1790o, 0, 0);
        this.f6484a = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f6485b = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
    }

    @TargetApi(21)
    public C0624l(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.f6486c = false;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a.f1790o, 0, 0);
        this.f6484a = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f6485b = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
    }
}
