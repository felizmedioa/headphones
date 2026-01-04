package r1;

import C1.a;
import Y.C0177f;
import Y.C0179h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.bumptech.glide.d;
import com.syrstore.buds3prosamsung.R;
import n.J;
import o1.F;

/* renamed from: r1.a  reason: case insensitive filesystem */
public class C0697a extends J {

    /* renamed from: g  reason: collision with root package name */
    public static final int[][] f6813g = {new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};

    /* renamed from: e  reason: collision with root package name */
    public ColorStateList f6814e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6815f;

    public C0697a(Context context) {
        this(context, (AttributeSet) null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f6814e == null) {
            int r2 = d.r(this, R.attr.colorControlActivated);
            int r3 = d.r(this, R.attr.colorOnSurface);
            int r4 = d.r(this, R.attr.colorSurface);
            this.f6814e = new ColorStateList(f6813g, new int[]{d.L(r4, r2, 1.0f), d.L(r4, r3, 0.54f), d.L(r4, r3, 0.38f), d.L(r4, r3, 0.38f)});
        }
        return this.f6814e;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f6815f && C0177f.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z2) {
        this.f6815f = z2;
        if (z2) {
            C0179h.setButtonTintList(this, getMaterialThemeColorsTintList());
        } else {
            C0179h.setButtonTintList(this, (ColorStateList) null);
        }
    }

    public C0697a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.radioButtonStyle);
    }

    public C0697a(Context context, AttributeSet attributeSet, int i2) {
        super(a.a(context, attributeSet, i2, 2131821595), attributeSet, i2);
        Context context2 = getContext();
        TypedArray d3 = F.d(context2, attributeSet, V0.a.f1800y, i2, 2131821595, new int[0]);
        if (d3.hasValue(0)) {
            C0179h.setButtonTintList(this, d.s(context2, d3, 0));
        }
        this.f6815f = d3.getBoolean(1, false);
        d3.recycle();
    }
}
