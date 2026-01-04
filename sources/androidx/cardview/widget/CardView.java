package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.syrstore.buds3prosamsung.R;
import q.C0636a;
import r.C0688a;
import r.C0689b;
import r.C0692e;

public class CardView extends FrameLayout {
    public static final int[] h = {16842801};

    /* renamed from: i  reason: collision with root package name */
    public static final C0689b f2619i;

    /* renamed from: a  reason: collision with root package name */
    public boolean f2620a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2621b;

    /* renamed from: c  reason: collision with root package name */
    public int f2622c;

    /* renamed from: d  reason: collision with root package name */
    public int f2623d;

    /* renamed from: e  reason: collision with root package name */
    public final Rect f2624e;

    /* renamed from: f  reason: collision with root package name */
    public final Rect f2625f;

    /* renamed from: g  reason: collision with root package name */
    public final C0688a f2626g;

    /* JADX WARNING: type inference failed for: r0v2, types: [r.b, r.d, java.lang.Object] */
    static {
        ? obj = new Object();
        f2619i = obj;
        obj.initStatic();
    }

    public CardView(Context context) {
        this(context, (AttributeSet) null);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((C0692e) this.f2626g.f6715a).h;
    }

    public float getCardElevation() {
        return this.f2626g.f6716b.getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f2624e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f2624e.left;
    }

    public int getContentPaddingRight() {
        return this.f2624e.right;
    }

    public int getContentPaddingTop() {
        return this.f2624e.top;
    }

    public float getMaxCardElevation() {
        return ((C0692e) this.f2626g.f6715a).f6721e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f2621b;
    }

    public float getRadius() {
        return ((C0692e) this.f2626g.f6715a).f6717a;
    }

    public boolean getUseCompatPadding() {
        return this.f2620a;
    }

    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    public void setCardBackgroundColor(int i2) {
        f2619i.setBackgroundColor(this.f2626g, ColorStateList.valueOf(i2));
    }

    public void setCardElevation(float f2) {
        f2619i.setElevation(this.f2626g, f2);
    }

    public void setContentPadding(int i2, int i3, int i4, int i5) {
        this.f2624e.set(i2, i3, i4, i5);
        f2619i.updatePadding(this.f2626g);
    }

    public void setMaxCardElevation(float f2) {
        f2619i.setMaxElevation(this.f2626g, f2);
    }

    public void setMinimumHeight(int i2) {
        this.f2623d = i2;
        super.setMinimumHeight(i2);
    }

    public void setMinimumWidth(int i2) {
        this.f2622c = i2;
        super.setMinimumWidth(i2);
    }

    public void setPadding(int i2, int i3, int i4, int i5) {
    }

    public void setPaddingRelative(int i2, int i3, int i4, int i5) {
    }

    public void setPreventCornerOverlap(boolean z2) {
        if (z2 != this.f2621b) {
            this.f2621b = z2;
            f2619i.onPreventCornerOverlapChanged(this.f2626g);
        }
    }

    public void setRadius(float f2) {
        f2619i.setRadius(this.f2626g, f2);
    }

    public void setUseCompatPadding(boolean z2) {
        if (this.f2620a != z2) {
            this.f2620a = z2;
            f2619i.onCompatPaddingChanged(this.f2626g);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.cardViewStyle);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f2619i.setBackgroundColor(this.f2626g, colorStateList);
    }

    public CardView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        int i3;
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f2624e = rect;
        this.f2625f = new Rect();
        C0688a aVar = new C0688a(this);
        this.f2626g = aVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0636a.f6541a, i2, R.style.CardView);
        if (obtainStyledAttributes.hasValue(2)) {
            valueOf = obtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(h);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                i3 = getResources().getColor(R.color.cardview_light_background);
            } else {
                i3 = getResources().getColor(R.color.cardview_dark_background);
            }
            valueOf = ColorStateList.valueOf(i3);
        }
        ColorStateList colorStateList = valueOf;
        float dimension = obtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(5, 0.0f);
        this.f2620a = obtainStyledAttributes.getBoolean(7, false);
        this.f2621b = obtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        float f2 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f2622c = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f2623d = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        f2619i.initialize(aVar, context, colorStateList, dimension, dimension2, f2);
    }
}
