package l1;

import K.a;
import android.content.Context;
import android.graphics.Color;
import com.bumptech.glide.d;
import com.syrstore.buds3prosamsung.R;
import s1.C0716c;

/* renamed from: l1.a  reason: case insensitive filesystem */
public class C0506a {

    /* renamed from: f  reason: collision with root package name */
    public static final int f5691f = ((int) Math.round(5.1000000000000005d));

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5692a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5693b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5694c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5695d;

    /* renamed from: e  reason: collision with root package name */
    public final float f5696e;

    public C0506a(Context context) {
        this(C0716c.b(context, R.attr.elevationOverlayEnabled, false), d.q(context, R.attr.elevationOverlayColor, 0), d.q(context, R.attr.elevationOverlayAccentColor, 0), d.q(context, R.attr.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    public final int a(int i2, float f2) {
        float f3;
        int i3;
        if (!this.f5692a || a.e(i2, 255) != this.f5695d) {
            return i2;
        }
        float f4 = this.f5696e;
        if (f4 <= 0.0f || f2 <= 0.0f) {
            f3 = 0.0f;
        } else {
            f3 = Math.min(((((float) Math.log1p((double) (f2 / f4))) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        int alpha = Color.alpha(i2);
        int L2 = d.L(a.e(i2, 255), this.f5693b, f3);
        if (f3 > 0.0f && (i3 = this.f5694c) != 0) {
            L2 = a.b(a.e(i3, f5691f), L2);
        }
        return a.e(L2, alpha);
    }

    public C0506a(boolean z2, int i2, int i3, int i4, float f2) {
        this.f5692a = z2;
        this.f5693b = i2;
        this.f5694c = i3;
        this.f5695d = i4;
        this.f5696e = f2;
    }
}
