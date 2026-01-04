package i;

import L.a;
import L.c;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;

public class l extends Drawable implements Drawable.Callback {

    /* renamed from: m  reason: collision with root package name */
    public static final /* synthetic */ int f5532m = 0;

    /* renamed from: a  reason: collision with root package name */
    public C0481k f5533a;

    /* renamed from: b  reason: collision with root package name */
    public Rect f5534b;

    /* renamed from: c  reason: collision with root package name */
    public Drawable f5535c;

    /* renamed from: d  reason: collision with root package name */
    public Drawable f5536d;

    /* renamed from: e  reason: collision with root package name */
    public int f5537e = 255;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5538f;

    /* renamed from: g  reason: collision with root package name */
    public int f5539g = -1;
    public boolean h;

    /* renamed from: i  reason: collision with root package name */
    public C0478h f5540i;

    /* renamed from: j  reason: collision with root package name */
    public long f5541j;

    /* renamed from: k  reason: collision with root package name */
    public long f5542k;

    /* renamed from: l  reason: collision with root package name */
    public C0480j f5543l;

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006a A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f5538f = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f5535c
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r8 = 0
            if (r3 == 0) goto L_0x0038
            long r9 = r13.f5541j
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 == 0) goto L_0x003a
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L_0x0022
            int r9 = r13.f5537e
            r3.setAlpha(r9)
            r13.f5541j = r6
            goto L_0x003a
        L_0x0022:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            i.k r9 = r13.f5533a
            int r9 = r9.f5531z
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.f5537e
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L_0x003b
        L_0x0038:
            r13.f5541j = r6
        L_0x003a:
            r3 = 0
        L_0x003b:
            android.graphics.drawable.Drawable r9 = r13.f5536d
            if (r9 == 0) goto L_0x0065
            long r10 = r13.f5542k
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 == 0) goto L_0x0067
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L_0x0052
            r9.setVisible(r8, r8)
            r0 = 0
            r13.f5536d = r0
            r13.f5542k = r6
            goto L_0x0067
        L_0x0052:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            i.k r4 = r13.f5533a
            int r4 = r4.f5499A
            int r3 = r3 / r4
            int r4 = r13.f5537e
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L_0x0068
        L_0x0065:
            r13.f5542k = r6
        L_0x0067:
            r0 = r3
        L_0x0068:
            if (r14 == 0) goto L_0x0074
            if (r0 == 0) goto L_0x0074
            i.h r14 = r13.f5540i
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i.l.a(boolean):void");
    }

    public void applyTheme(Resources.Theme theme) {
        C0481k kVar = this.f5533a;
        if (theme != null) {
            kVar.c();
            int i2 = kVar.h;
            Drawable[] drawableArr = kVar.f5513g;
            for (int i3 = 0; i3 < i2; i3++) {
                Drawable drawable = drawableArr[i3];
                if (drawable != null && a.b(drawable)) {
                    c.applyTheme(drawableArr[i3], theme);
                    kVar.f5511e |= drawableArr[i3].getChangingConfigurations();
                }
            }
            Resources resources = theme.getResources();
            if (resources != null) {
                kVar.f5508b = resources;
                int i4 = resources.getDisplayMetrics().densityDpi;
                if (i4 == 0) {
                    i4 = 160;
                }
                int i5 = kVar.f5509c;
                kVar.f5509c = i4;
                if (i5 != i4) {
                    kVar.f5518m = false;
                    kVar.f5515j = false;
                    return;
                }
                return;
            }
            return;
        }
        kVar.getClass();
    }

    public C0481k b() {
        return this.f5533a;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [i.j, java.lang.Object] */
    public final void c(Drawable drawable) {
        if (this.f5543l == null) {
            this.f5543l = new Object();
        }
        C0480j jVar = this.f5543l;
        jVar.f5498a = drawable.getCallback();
        drawable.setCallback(jVar);
        try {
            if (this.f5533a.f5531z <= 0 && this.f5538f) {
                drawable.setAlpha(this.f5537e);
            }
            C0481k kVar = this.f5533a;
            if (kVar.f5502D) {
                drawable.setColorFilter(kVar.f5501C);
            } else {
                if (kVar.f5505G) {
                    c.setTintList(drawable, kVar.f5503E);
                }
                C0481k kVar2 = this.f5533a;
                if (kVar2.f5506H) {
                    c.setTintMode(drawable, kVar2.f5504F);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f5533a.f5529x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                c.b(drawable, c.a(this));
            }
            c.setAutoMirrored(drawable, this.f5533a.f5500B);
            Rect rect = this.f5534b;
            if (rect != null) {
                c.setHotspotBounds(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
            C0480j jVar2 = this.f5543l;
            Drawable.Callback callback = jVar2.f5498a;
            jVar2.f5498a = null;
            drawable.setCallback(callback);
        } catch (Throwable th) {
            C0480j jVar3 = this.f5543l;
            Drawable.Callback callback2 = jVar3.f5498a;
            jVar3.f5498a = null;
            drawable.setCallback(callback2);
            throw th;
        }
    }

    public final boolean canApplyTheme() {
        return this.f5533a.canApplyTheme();
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0076  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(int r10) {
        /*
            r9 = this;
            int r0 = r9.f5539g
            r1 = 0
            if (r10 != r0) goto L_0x0006
            return r1
        L_0x0006:
            long r2 = android.os.SystemClock.uptimeMillis()
            i.k r0 = r9.f5533a
            int r0 = r0.f5499A
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L_0x002e
            android.graphics.drawable.Drawable r0 = r9.f5536d
            if (r0 == 0) goto L_0x001a
            r0.setVisible(r1, r1)
        L_0x001a:
            android.graphics.drawable.Drawable r0 = r9.f5535c
            if (r0 == 0) goto L_0x0029
            r9.f5536d = r0
            i.k r0 = r9.f5533a
            int r0 = r0.f5499A
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f5542k = r0
            goto L_0x0035
        L_0x0029:
            r9.f5536d = r4
            r9.f5542k = r5
            goto L_0x0035
        L_0x002e:
            android.graphics.drawable.Drawable r0 = r9.f5535c
            if (r0 == 0) goto L_0x0035
            r0.setVisible(r1, r1)
        L_0x0035:
            if (r10 < 0) goto L_0x0055
            i.k r0 = r9.f5533a
            int r1 = r0.h
            if (r10 >= r1) goto L_0x0055
            android.graphics.drawable.Drawable r0 = r0.d(r10)
            r9.f5535c = r0
            r9.f5539g = r10
            if (r0 == 0) goto L_0x005a
            i.k r10 = r9.f5533a
            int r10 = r10.f5531z
            if (r10 <= 0) goto L_0x0051
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f5541j = r2
        L_0x0051:
            r9.c(r0)
            goto L_0x005a
        L_0x0055:
            r9.f5535c = r4
            r10 = -1
            r9.f5539g = r10
        L_0x005a:
            long r0 = r9.f5541j
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0067
            long r0 = r9.f5542k
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x007c
        L_0x0067:
            i.h r0 = r9.f5540i
            if (r0 != 0) goto L_0x0076
            i.h r0 = new i.h
            r1 = r9
            i.p r1 = (i.p) r1
            r0.<init>(r1)
            r9.f5540i = r0
            goto L_0x0079
        L_0x0076:
            r9.unscheduleSelf(r0)
        L_0x0079:
            r9.a(r10)
        L_0x007c:
            r9.invalidateSelf()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: i.l.d(int):boolean");
    }

    public void draw(Canvas canvas) {
        Drawable drawable = this.f5535c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f5536d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    public void e(C0481k kVar) {
        this.f5533a = kVar;
        int i2 = this.f5539g;
        if (i2 >= 0) {
            Drawable d3 = kVar.d(i2);
            this.f5535c = d3;
            if (d3 != null) {
                c(d3);
            }
        }
        this.f5536d = null;
    }

    public final int getAlpha() {
        return this.f5537e;
    }

    public final int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f5533a.getChangingConfigurations();
    }

    public final Drawable.ConstantState getConstantState() {
        boolean z2;
        C0481k kVar = this.f5533a;
        if (!kVar.f5527v) {
            kVar.c();
            kVar.f5527v = true;
            int i2 = kVar.h;
            Drawable[] drawableArr = kVar.f5513g;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    kVar.f5528w = true;
                    z2 = true;
                    break;
                } else if (drawableArr[i3].getConstantState() == null) {
                    kVar.f5528w = false;
                    z2 = false;
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            z2 = kVar.f5528w;
        }
        if (!z2) {
            return null;
        }
        this.f5533a.f5510d = getChangingConfigurations();
        return this.f5533a;
    }

    public final Drawable getCurrent() {
        return this.f5535c;
    }

    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f5534b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    public final int getIntrinsicHeight() {
        C0481k kVar = this.f5533a;
        if (kVar.f5517l) {
            if (!kVar.f5518m) {
                kVar.b();
            }
            return kVar.f5520o;
        }
        Drawable drawable = this.f5535c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    public final int getIntrinsicWidth() {
        C0481k kVar = this.f5533a;
        if (kVar.f5517l) {
            if (!kVar.f5518m) {
                kVar.b();
            }
            return kVar.f5519n;
        }
        Drawable drawable = this.f5535c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    public final int getMinimumHeight() {
        C0481k kVar = this.f5533a;
        if (kVar.f5517l) {
            if (!kVar.f5518m) {
                kVar.b();
            }
            return kVar.f5522q;
        }
        Drawable drawable = this.f5535c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    public final int getMinimumWidth() {
        C0481k kVar = this.f5533a;
        if (kVar.f5517l) {
            if (!kVar.f5518m) {
                kVar.b();
            }
            return kVar.f5521p;
        }
        Drawable drawable = this.f5535c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    public final int getOpacity() {
        Drawable drawable = this.f5535c;
        int i2 = -2;
        if (drawable != null && drawable.isVisible()) {
            C0481k kVar = this.f5533a;
            if (kVar.f5523r) {
                return kVar.f5524s;
            }
            kVar.c();
            int i3 = kVar.h;
            Drawable[] drawableArr = kVar.f5513g;
            if (i3 > 0) {
                i2 = drawableArr[0].getOpacity();
            }
            for (int i4 = 1; i4 < i3; i4++) {
                i2 = Drawable.resolveOpacity(i2, drawableArr[i4].getOpacity());
            }
            kVar.f5524s = i2;
            kVar.f5523r = true;
        }
        return i2;
    }

    public void getOutline(Outline outline) {
        Drawable drawable = this.f5535c;
        if (drawable != null) {
            C0479i.getOutline(drawable, outline);
        }
    }

    public final boolean getPadding(Rect rect) {
        C0481k kVar = this.f5533a;
        boolean z2 = false;
        Rect rect2 = null;
        if (!kVar.f5514i) {
            Rect rect3 = kVar.f5516k;
            if (rect3 != null || kVar.f5515j) {
                rect2 = rect3;
            } else {
                kVar.c();
                Rect rect4 = new Rect();
                int i2 = kVar.h;
                Drawable[] drawableArr = kVar.f5513g;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (drawableArr[i3].getPadding(rect4)) {
                        if (rect2 == null) {
                            rect2 = new Rect(0, 0, 0, 0);
                        }
                        int i4 = rect4.left;
                        if (i4 > rect2.left) {
                            rect2.left = i4;
                        }
                        int i5 = rect4.top;
                        if (i5 > rect2.top) {
                            rect2.top = i5;
                        }
                        int i6 = rect4.right;
                        if (i6 > rect2.right) {
                            rect2.right = i6;
                        }
                        int i7 = rect4.bottom;
                        if (i7 > rect2.bottom) {
                            rect2.bottom = i7;
                        }
                    }
                }
                kVar.f5515j = true;
                kVar.f5516k = rect2;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            if ((rect2.left | rect2.top | rect2.bottom | rect2.right) != 0) {
                z2 = true;
            }
        } else {
            Drawable drawable = this.f5535c;
            if (drawable != null) {
                z2 = drawable.getPadding(rect);
            } else {
                z2 = super.getPadding(rect);
            }
        }
        if (this.f5533a.f5500B && c.a(this) == 1) {
            int i8 = rect.left;
            rect.left = rect.right;
            rect.right = i8;
        }
        return z2;
    }

    public void invalidateDrawable(Drawable drawable) {
        C0481k kVar = this.f5533a;
        if (kVar != null) {
            kVar.f5523r = false;
            kVar.f5525t = false;
        }
        if (drawable == this.f5535c && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public final boolean isAutoMirrored() {
        return this.f5533a.f5500B;
    }

    public boolean isStateful() {
        C0481k kVar = this.f5533a;
        if (kVar.f5525t) {
            return kVar.f5526u;
        }
        kVar.c();
        int i2 = kVar.h;
        Drawable[] drawableArr = kVar.f5513g;
        boolean z2 = false;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            } else if (drawableArr[i3].isStateful()) {
                z2 = true;
                break;
            } else {
                i3++;
            }
        }
        kVar.f5526u = z2;
        kVar.f5525t = true;
        return z2;
    }

    public void jumpToCurrentState() {
        boolean z2;
        Drawable drawable = this.f5536d;
        boolean z3 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f5536d = null;
            z2 = true;
        } else {
            z2 = false;
        }
        Drawable drawable2 = this.f5535c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f5538f) {
                this.f5535c.setAlpha(this.f5537e);
            }
        }
        if (this.f5542k != 0) {
            this.f5542k = 0;
            z2 = true;
        }
        if (this.f5541j != 0) {
            this.f5541j = 0;
        } else {
            z3 = z2;
        }
        if (z3) {
            invalidateSelf();
        }
    }

    public Drawable mutate() {
        if (!this.h && super.mutate() == this) {
            C0481k b3 = b();
            b3.e();
            e(b3);
            this.h = true;
        }
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f5536d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f5535c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    public final boolean onLayoutDirectionChanged(int i2) {
        boolean z2;
        C0481k kVar = this.f5533a;
        int i3 = this.f5539g;
        int i4 = kVar.h;
        Drawable[] drawableArr = kVar.f5513g;
        boolean z3 = false;
        for (int i5 = 0; i5 < i4; i5++) {
            Drawable drawable = drawableArr[i5];
            if (drawable != null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    z2 = c.b(drawable, i2);
                } else {
                    z2 = false;
                }
                if (i5 == i3) {
                    z3 = z2;
                }
            }
        }
        kVar.f5530y = i2;
        return z3;
    }

    public final boolean onLevelChange(int i2) {
        Drawable drawable = this.f5536d;
        if (drawable != null) {
            return drawable.setLevel(i2);
        }
        Drawable drawable2 = this.f5535c;
        if (drawable2 != null) {
            return drawable2.setLevel(i2);
        }
        return false;
    }

    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f5536d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f5535c;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        if (drawable == this.f5535c && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j2);
        }
    }

    public void setAlpha(int i2) {
        if (!this.f5538f || this.f5537e != i2) {
            this.f5538f = true;
            this.f5537e = i2;
            Drawable drawable = this.f5535c;
            if (drawable == null) {
                return;
            }
            if (this.f5541j == 0) {
                drawable.setAlpha(i2);
            } else {
                a(false);
            }
        }
    }

    public void setAutoMirrored(boolean z2) {
        C0481k kVar = this.f5533a;
        if (kVar.f5500B != z2) {
            kVar.f5500B = z2;
            Drawable drawable = this.f5535c;
            if (drawable != null) {
                c.setAutoMirrored(drawable, z2);
            }
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        C0481k kVar = this.f5533a;
        kVar.f5502D = true;
        if (kVar.f5501C != colorFilter) {
            kVar.f5501C = colorFilter;
            Drawable drawable = this.f5535c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    public void setDither(boolean z2) {
        C0481k kVar = this.f5533a;
        if (kVar.f5529x != z2) {
            kVar.f5529x = z2;
            Drawable drawable = this.f5535c;
            if (drawable != null) {
                drawable.setDither(z2);
            }
        }
    }

    public void setEnterFadeDuration(int i2) {
        this.f5533a.f5531z = i2;
    }

    public void setExitFadeDuration(int i2) {
        this.f5533a.f5499A = i2;
    }

    public void setHotspot(float f2, float f3) {
        Drawable drawable = this.f5535c;
        if (drawable != null) {
            c.setHotspot(drawable, f2, f3);
        }
    }

    public void setHotspotBounds(int i2, int i3, int i4, int i5) {
        Rect rect = this.f5534b;
        if (rect == null) {
            this.f5534b = new Rect(i2, i3, i4, i5);
        } else {
            rect.set(i2, i3, i4, i5);
        }
        Drawable drawable = this.f5535c;
        if (drawable != null) {
            c.setHotspotBounds(drawable, i2, i3, i4, i5);
        }
    }

    public void setTint(int i2) {
        setTintList(ColorStateList.valueOf(i2));
    }

    public void setTintList(ColorStateList colorStateList) {
        C0481k kVar = this.f5533a;
        kVar.f5505G = true;
        if (kVar.f5503E != colorStateList) {
            kVar.f5503E = colorStateList;
            c.setTintList(this.f5535c, colorStateList);
        }
    }

    public void setTintMode(PorterDuff.Mode mode) {
        C0481k kVar = this.f5533a;
        kVar.f5506H = true;
        if (kVar.f5504F != mode) {
            kVar.f5504F = mode;
            c.setTintMode(this.f5535c, mode);
        }
    }

    public boolean setVisible(boolean z2, boolean z3) {
        boolean visible = super.setVisible(z2, z3);
        Drawable drawable = this.f5536d;
        if (drawable != null) {
            drawable.setVisible(z2, z3);
        }
        Drawable drawable2 = this.f5535c;
        if (drawable2 != null) {
            drawable2.setVisible(z2, z3);
        }
        return visible;
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable == this.f5535c && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }
}
