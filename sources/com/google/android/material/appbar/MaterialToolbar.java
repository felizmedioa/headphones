package com.google.android.material.appbar;

import C1.a;
import L.c;
import S.C0144l0;
import S.C0167x0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import k1.C0495c;
import m.l;
import o1.F;
import o1.G;
import w1.C0761h;
import w1.C0762i;

public class MaterialToolbar extends Toolbar {

    /* renamed from: c0  reason: collision with root package name */
    public static final ImageView.ScaleType[] f4348c0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: U  reason: collision with root package name */
    public Integer f4349U;

    /* renamed from: V  reason: collision with root package name */
    public boolean f4350V;

    /* renamed from: W  reason: collision with root package name */
    public boolean f4351W;

    /* renamed from: a0  reason: collision with root package name */
    public ImageView.ScaleType f4352a0;

    /* renamed from: b0  reason: collision with root package name */
    public Boolean f4353b0;

    public MaterialToolbar(Context context) {
        this(context, (AttributeSet) null);
    }

    public void clearNavigationIconTint() {
        this.f4349U = null;
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            c.setTintList(c.d(navigationIcon.mutate()), (ColorStateList) null);
            setNavigationIcon(navigationIcon);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f4352a0;
    }

    public Integer getNavigationIconTint() {
        return this.f4349U;
    }

    public void inflateMenu(int i2) {
        Menu menu = getMenu();
        boolean z2 = menu instanceof l;
        if (z2) {
            ((l) menu).stopDispatchingItemsChanged();
        }
        super.inflateMenu(i2);
        if (z2) {
            ((l) menu).startDispatchingItemsChanged();
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0762i.setParentAbsoluteElevation(this);
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        ImageView imageView;
        Drawable drawable;
        TextView textView;
        TextView textView2;
        super.onLayout(z2, i2, i3, i4, i5);
        int i6 = 0;
        ImageView imageView2 = null;
        if (this.f4350V || this.f4351W) {
            ArrayList d3 = G.d(this, getTitle());
            boolean isEmpty = d3.isEmpty();
            F.c cVar = G.f6388a;
            if (isEmpty) {
                textView = null;
            } else {
                textView = (TextView) Collections.min(d3, cVar);
            }
            ArrayList d4 = G.d(this, getSubtitle());
            if (d4.isEmpty()) {
                textView2 = null;
            } else {
                textView2 = (TextView) Collections.max(d4, cVar);
            }
            if (!(textView == null && textView2 == null)) {
                int measuredWidth = getMeasuredWidth();
                int i7 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i8 = 0; i8 < getChildCount(); i8++) {
                    View childAt = getChildAt(i8);
                    if (!(childAt.getVisibility() == 8 || childAt == textView || childAt == textView2)) {
                        if (childAt.getRight() < i7 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i7 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.f4350V && textView != null) {
                    v(textView, pair);
                }
                if (this.f4351W && textView2 != null) {
                    v(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            while (true) {
                if (i6 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i6);
                if ((childAt2 instanceof ImageView) && (drawable = imageView.getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = (ImageView) childAt2;
                    break;
                }
                i6++;
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f4353b0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f4352a0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    public void setElevation(float f2) {
        super.setElevation(f2);
        C0762i.setElevation(this, f2);
    }

    public void setLogoAdjustViewBounds(boolean z2) {
        Boolean bool = this.f4353b0;
        if (bool == null || bool.booleanValue() != z2) {
            this.f4353b0 = Boolean.valueOf(z2);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f4352a0 != scaleType) {
            this.f4352a0 = scaleType;
            requestLayout();
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (!(drawable == null || this.f4349U == null)) {
            drawable = c.d(drawable.mutate());
            c.setTint(drawable, this.f4349U.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i2) {
        this.f4349U = Integer.valueOf(i2);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z2) {
        if (this.f4351W != z2) {
            this.f4351W = z2;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z2) {
        if (this.f4350V != z2) {
            this.f4350V = z2;
            requestLayout();
        }
    }

    public final void v(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i2 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i3 = measuredWidth2 + i2;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i2, 0), Math.max(i3 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i2 += max;
            i3 -= max;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3 - i2, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i2, textView.getTop(), i3, textView.getBottom());
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet, int i2) {
        super(a.a(context, attributeSet, i2, 2131821670), attributeSet, i2);
        ColorStateList colorStateList;
        Context context2 = getContext();
        TypedArray d3 = F.d(context2, attributeSet, V0.a.f1766C, i2, 2131821670, new int[0]);
        if (d3.hasValue(2)) {
            setNavigationIconTint(d3.getColor(2, -1));
        }
        this.f4350V = d3.getBoolean(4, false);
        this.f4351W = d3.getBoolean(3, false);
        int i3 = d3.getInt(1, -1);
        if (i3 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f4348c0;
            if (i3 < scaleTypeArr.length) {
                this.f4352a0 = scaleTypeArr[i3];
            }
        }
        if (d3.hasValue(0)) {
            this.f4353b0 = Boolean.valueOf(d3.getBoolean(0, false));
        }
        d3.recycle();
        Drawable background = getBackground();
        if (background == null) {
            colorStateList = ColorStateList.valueOf(0);
        } else {
            colorStateList = C0495c.b(background);
        }
        if (colorStateList != null) {
            C0761h hVar = new C0761h();
            hVar.setFillColor(colorStateList);
            hVar.initializeElevationOverlay(context2);
            Method method = C0167x0.f1675a;
            hVar.setElevation(C0144l0.i(this));
            C0167x0.setBackground(this, hVar);
        }
    }
}
