package b1;

import S.C0167x0;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import com.bumptech.glide.d;
import com.google.android.material.button.MaterialButton;
import com.syrstore.buds3prosamsung.R;
import java.lang.reflect.Method;
import w1.C0761h;
import w1.C0765l;
import w1.t;

public final class c {

    /* renamed from: u  reason: collision with root package name */
    public static final boolean f3996u = true;

    /* renamed from: v  reason: collision with root package name */
    public static final boolean f3997v;

    /* renamed from: a  reason: collision with root package name */
    public final MaterialButton f3998a;

    /* renamed from: b  reason: collision with root package name */
    public C0765l f3999b;

    /* renamed from: c  reason: collision with root package name */
    public int f4000c;

    /* renamed from: d  reason: collision with root package name */
    public int f4001d;

    /* renamed from: e  reason: collision with root package name */
    public int f4002e;

    /* renamed from: f  reason: collision with root package name */
    public int f4003f;

    /* renamed from: g  reason: collision with root package name */
    public int f4004g;
    public int h;

    /* renamed from: i  reason: collision with root package name */
    public PorterDuff.Mode f4005i;

    /* renamed from: j  reason: collision with root package name */
    public ColorStateList f4006j;

    /* renamed from: k  reason: collision with root package name */
    public ColorStateList f4007k;

    /* renamed from: l  reason: collision with root package name */
    public ColorStateList f4008l;

    /* renamed from: m  reason: collision with root package name */
    public Drawable f4009m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f4010n = false;

    /* renamed from: o  reason: collision with root package name */
    public boolean f4011o = false;

    /* renamed from: p  reason: collision with root package name */
    public boolean f4012p = false;

    /* renamed from: q  reason: collision with root package name */
    public boolean f4013q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f4014r = true;

    /* renamed from: s  reason: collision with root package name */
    public LayerDrawable f4015s;

    /* renamed from: t  reason: collision with root package name */
    public int f4016t;

    static {
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = true;
        if (i2 > 22) {
            z2 = false;
        }
        f3997v = z2;
    }

    public c(MaterialButton materialButton, C0765l lVar) {
        this.f3998a = materialButton;
        this.f3999b = lVar;
    }

    public final t a() {
        LayerDrawable layerDrawable = this.f4015s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        if (this.f4015s.getNumberOfLayers() > 2) {
            return (t) this.f4015s.getDrawable(2);
        }
        return (t) this.f4015s.getDrawable(1);
    }

    public final C0761h b(boolean z2) {
        LayerDrawable layerDrawable = this.f4015s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        if (f3996u) {
            return (C0761h) ((LayerDrawable) ((InsetDrawable) this.f4015s.getDrawable(0)).getDrawable()).getDrawable(z2 ^ true ? 1 : 0);
        }
        return (C0761h) this.f4015s.getDrawable(z2 ^ true ? 1 : 0);
    }

    public final void c(C0765l lVar) {
        this.f3999b = lVar;
        if (!f3997v || this.f4011o) {
            if (b(false) != null) {
                b(false).setShapeAppearanceModel(lVar);
            }
            if (b(true) != null) {
                b(true).setShapeAppearanceModel(lVar);
            }
            if (a() != null) {
                a().setShapeAppearanceModel(lVar);
                return;
            }
            return;
        }
        Method method = C0167x0.f1675a;
        MaterialButton materialButton = this.f3998a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        e();
        C0167x0.setPaddingRelative(materialButton, paddingStart, paddingTop, paddingEnd, paddingBottom);
    }

    public final void d(int i2, int i3) {
        Method method = C0167x0.f1675a;
        MaterialButton materialButton = this.f3998a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i4 = this.f4002e;
        int i5 = this.f4003f;
        this.f4003f = i3;
        this.f4002e = i2;
        if (!this.f4011o) {
            e();
        }
        C0167x0.setPaddingRelative(materialButton, paddingStart, (paddingTop + i2) - i4, paddingEnd, (paddingBottom + i3) - i5);
    }

    /* JADX WARNING: type inference failed for: r6v10, types: [android.graphics.drawable.LayerDrawable, android.graphics.drawable.RippleDrawable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
            r14 = this;
            r0 = 1
            r1 = 2
            r2 = 0
            w1.h r3 = new w1.h
            w1.l r4 = r14.f3999b
            r3.<init>((w1.C0765l) r4)
            com.google.android.material.button.MaterialButton r4 = r14.f3998a
            android.content.Context r5 = r4.getContext()
            r3.initializeElevationOverlay(r5)
            android.content.res.ColorStateList r5 = r14.f4006j
            L.c.setTintList(r3, r5)
            android.graphics.PorterDuff$Mode r5 = r14.f4005i
            if (r5 == 0) goto L_0x001f
            L.c.setTintMode(r3, r5)
        L_0x001f:
            int r5 = r14.h
            float r5 = (float) r5
            android.content.res.ColorStateList r6 = r14.f4007k
            r3.setStroke((float) r5, (android.content.res.ColorStateList) r6)
            w1.h r5 = new w1.h
            w1.l r6 = r14.f3999b
            r5.<init>((w1.C0765l) r6)
            r5.setTint(r2)
            int r6 = r14.h
            float r6 = (float) r6
            boolean r7 = r14.f4010n
            if (r7 == 0) goto L_0x0040
            r7 = 2130903328(0x7f030120, float:1.741347E38)
            int r7 = com.bumptech.glide.d.r(r4, r7)
            goto L_0x0041
        L_0x0040:
            r7 = 0
        L_0x0041:
            r5.setStroke((float) r6, (int) r7)
            boolean r6 = f3996u
            if (r6 == 0) goto L_0x007d
            w1.h r6 = new w1.h
            w1.l r7 = r14.f3999b
            r6.<init>((w1.C0765l) r7)
            r14.f4009m = r6
            r7 = -1
            L.c.setTint(r6, r7)
            android.graphics.drawable.RippleDrawable r6 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r7 = r14.f4008l
            android.content.res.ColorStateList r7 = t1.c.a(r7)
            android.graphics.drawable.LayerDrawable r9 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r1]
            r1[r2] = r5
            r1[r0] = r3
            r9.<init>(r1)
            android.graphics.drawable.InsetDrawable r8 = new android.graphics.drawable.InsetDrawable
            int r10 = r14.f4000c
            int r11 = r14.f4002e
            int r12 = r14.f4001d
            int r13 = r14.f4003f
            r8.<init>(r9, r10, r11, r12, r13)
            android.graphics.drawable.Drawable r0 = r14.f4009m
            r6.<init>(r7, r8, r0)
            r14.f4015s = r6
            goto L_0x00af
        L_0x007d:
            t1.a r6 = new t1.a
            w1.l r7 = r14.f3999b
            r6.<init>((w1.C0765l) r7)
            r14.f4009m = r6
            android.content.res.ColorStateList r7 = r14.f4008l
            android.content.res.ColorStateList r7 = t1.c.a(r7)
            L.c.setTintList(r6, r7)
            android.graphics.drawable.LayerDrawable r9 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable r6 = r14.f4009m
            r7 = 3
            android.graphics.drawable.Drawable[] r7 = new android.graphics.drawable.Drawable[r7]
            r7[r2] = r5
            r7[r0] = r3
            r7[r1] = r6
            r9.<init>(r7)
            r14.f4015s = r9
            android.graphics.drawable.InsetDrawable r8 = new android.graphics.drawable.InsetDrawable
            int r10 = r14.f4000c
            int r11 = r14.f4002e
            int r12 = r14.f4001d
            int r13 = r14.f4003f
            r8.<init>(r9, r10, r11, r12, r13)
            r6 = r8
        L_0x00af:
            r4.setInternalBackground(r6)
            w1.h r0 = r14.b(r2)
            if (r0 == 0) goto L_0x00c5
            int r1 = r14.f4016t
            float r1 = (float) r1
            r0.setElevation(r1)
            int[] r1 = r4.getDrawableState()
            r0.setState(r1)
        L_0x00c5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.c.e():void");
    }

    public final void f() {
        int i2 = 0;
        C0761h b3 = b(false);
        C0761h b4 = b(true);
        if (b3 != null) {
            b3.setStroke((float) this.h, this.f4007k);
            if (b4 != null) {
                float f2 = (float) this.h;
                if (this.f4010n) {
                    i2 = d.r(this.f3998a, R.attr.colorSurface);
                }
                b4.setStroke(f2, i2);
            }
        }
    }

    public void setInsetBottom(int i2) {
        d(this.f4002e, i2);
    }

    public void setInsetTop(int i2) {
        d(i2, this.f4003f);
    }
}
