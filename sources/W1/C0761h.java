package w1;

import L.e;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;
import java.util.Objects;
import k1.C0495c;
import l1.C0506a;
import v1.C0745a;
import w1.C0765l;

/* renamed from: w1.h  reason: case insensitive filesystem */
public class C0761h extends Drawable implements e, t {

    /* renamed from: x  reason: collision with root package name */
    public static final Paint f7318x;

    /* renamed from: a  reason: collision with root package name */
    public a f7319a;

    /* renamed from: b  reason: collision with root package name */
    public final r[] f7320b;

    /* renamed from: c  reason: collision with root package name */
    public final r[] f7321c;

    /* renamed from: d  reason: collision with root package name */
    public final BitSet f7322d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7323e;

    /* renamed from: f  reason: collision with root package name */
    public final Matrix f7324f;

    /* renamed from: g  reason: collision with root package name */
    public final Path f7325g;
    public final Path h;

    /* renamed from: i  reason: collision with root package name */
    public final RectF f7326i;

    /* renamed from: j  reason: collision with root package name */
    public final RectF f7327j;

    /* renamed from: k  reason: collision with root package name */
    public final Region f7328k;

    /* renamed from: l  reason: collision with root package name */
    public final Region f7329l;

    /* renamed from: m  reason: collision with root package name */
    public C0765l f7330m;

    /* renamed from: n  reason: collision with root package name */
    public final Paint f7331n;

    /* renamed from: o  reason: collision with root package name */
    public final Paint f7332o;

    /* renamed from: p  reason: collision with root package name */
    public final C0745a f7333p;

    /* renamed from: q  reason: collision with root package name */
    public final C0760g f7334q;

    /* renamed from: r  reason: collision with root package name */
    public final o f7335r;

    /* renamed from: s  reason: collision with root package name */
    public PorterDuffColorFilter f7336s;

    /* renamed from: t  reason: collision with root package name */
    public PorterDuffColorFilter f7337t;

    /* renamed from: u  reason: collision with root package name */
    public int f7338u;

    /* renamed from: v  reason: collision with root package name */
    public final RectF f7339v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f7340w;

    static {
        Paint paint = new Paint(1);
        f7318x = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public C0761h() {
        this(new C0765l());
    }

    public final void a(RectF rectF, Path path) {
        a aVar = this.f7319a;
        RectF rectF2 = rectF;
        Path path2 = path;
        this.f7335r.calculatePath(aVar.f7341a, aVar.f7349j, rectF2, this.f7334q, path2);
        if (this.f7319a.f7348i != 1.0f) {
            Matrix matrix = this.f7324f;
            matrix.reset();
            float f2 = this.f7319a.f7348i;
            matrix.setScale(f2, f2, rectF2.width() / 2.0f, rectF2.height() / 2.0f);
            path2.transform(matrix);
        }
        path2.computeBounds(this.f7339v, true);
    }

    public final PorterDuffColorFilter b(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z2) {
        if (colorStateList != null && mode != null) {
            int colorForState = colorStateList.getColorForState(getState(), 0);
            if (z2) {
                colorForState = c(colorForState);
            }
            this.f7338u = colorForState;
            return new PorterDuffColorFilter(colorForState, mode);
        } else if (!z2) {
            return null;
        } else {
            int color = paint.getColor();
            int c3 = c(color);
            this.f7338u = c3;
            if (c3 != color) {
                return new PorterDuffColorFilter(c3, PorterDuff.Mode.SRC_IN);
            }
            return null;
        }
    }

    public final int c(int i2) {
        a aVar = this.f7319a;
        float f2 = aVar.f7353n + aVar.f7354o + aVar.f7352m;
        C0506a aVar2 = aVar.f7342b;
        if (aVar2 != null) {
            return aVar2.a(i2, f2);
        }
        return i2;
    }

    public final void d(Canvas canvas) {
        if (this.f7322d.cardinality() > 0) {
            Log.w("h", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i2 = this.f7319a.f7357r;
        Path path = this.f7325g;
        C0745a aVar = this.f7333p;
        if (i2 != 0) {
            canvas.drawPath(path, aVar.f7207a);
        }
        for (int i3 = 0; i3 < 4; i3++) {
            this.f7320b[i3].draw(aVar, this.f7319a.f7356q, canvas);
            this.f7321c[i3].draw(aVar, this.f7319a.f7356q, canvas);
        }
        if (this.f7340w) {
            a aVar2 = this.f7319a;
            int sin = (int) (Math.sin(Math.toRadians((double) aVar2.f7358s)) * ((double) aVar2.f7357r));
            int h2 = h();
            canvas.translate((float) (-sin), (float) (-h2));
            canvas.drawPath(path, f7318x);
            canvas.translate((float) sin, (float) h2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00ee, code lost:
        if (r1 < 29) goto L_0x00f0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void draw(android.graphics.Canvas r13) {
        /*
            r12 = this;
            android.graphics.Paint r2 = r12.f7331n
            android.graphics.PorterDuffColorFilter r0 = r12.f7336s
            r2.setColorFilter(r0)
            int r6 = r2.getAlpha()
            w1.h$a r0 = r12.f7319a
            int r0 = r0.f7351l
            int r1 = r0 >>> 7
            int r0 = r0 + r1
            int r0 = r0 * r6
            int r0 = r0 >>> 8
            r2.setAlpha(r0)
            android.graphics.Paint r7 = r12.f7332o
            android.graphics.PorterDuffColorFilter r0 = r12.f7337t
            r7.setColorFilter(r0)
            w1.h$a r0 = r12.f7319a
            float r0 = r0.f7350k
            r7.setStrokeWidth(r0)
            int r8 = r7.getAlpha()
            w1.h$a r0 = r12.f7319a
            int r0 = r0.f7351l
            int r1 = r0 >>> 7
            int r0 = r0 + r1
            int r0 = r0 * r8
            int r0 = r0 >>> 8
            r7.setAlpha(r0)
            boolean r0 = r12.f7323e
            android.graphics.Path r3 = r12.f7325g
            if (r0 == 0) goto L_0x00ca
            boolean r0 = r12.j()
            r1 = 0
            r4 = 1073741824(0x40000000, float:2.0)
            if (r0 == 0) goto L_0x004e
            float r0 = r7.getStrokeWidth()
            float r0 = r0 / r4
            goto L_0x004f
        L_0x004e:
            r0 = 0
        L_0x004f:
            float r0 = -r0
            w1.h$a r5 = r12.f7319a
            w1.l r5 = r5.f7341a
            r5.getClass()
            w1.l$a r9 = new w1.l$a
            r9.<init>(r5)
            w1.c r10 = r5.f7368e
            boolean r11 = r10 instanceof w1.C0763j
            if (r11 == 0) goto L_0x0063
            goto L_0x0069
        L_0x0063:
            w1.b r11 = new w1.b
            r11.<init>(r0, r10)
            r10 = r11
        L_0x0069:
            r9.f7379e = r10
            w1.c r10 = r5.f7369f
            boolean r11 = r10 instanceof w1.C0763j
            if (r11 == 0) goto L_0x0072
            goto L_0x0078
        L_0x0072:
            w1.b r11 = new w1.b
            r11.<init>(r0, r10)
            r10 = r11
        L_0x0078:
            r9.f7380f = r10
            w1.c r10 = r5.h
            boolean r11 = r10 instanceof w1.C0763j
            if (r11 == 0) goto L_0x0081
            goto L_0x0087
        L_0x0081:
            w1.b r11 = new w1.b
            r11.<init>(r0, r10)
            r10 = r11
        L_0x0087:
            r9.h = r10
            w1.c r5 = r5.f7370g
            boolean r10 = r5 instanceof w1.C0763j
            if (r10 == 0) goto L_0x0090
            goto L_0x0096
        L_0x0090:
            w1.b r10 = new w1.b
            r10.<init>(r0, r5)
            r5 = r10
        L_0x0096:
            r9.f7381g = r5
            w1.l r0 = r9.a()
            r12.f7330m = r0
            w1.h$a r5 = r12.f7319a
            float r5 = r5.f7349j
            android.graphics.RectF r9 = r12.f7327j
            android.graphics.RectF r10 = r12.g()
            r9.set(r10)
            boolean r10 = r12.j()
            if (r10 == 0) goto L_0x00b6
            float r1 = r7.getStrokeWidth()
            float r1 = r1 / r4
        L_0x00b6:
            r9.inset(r1, r1)
            android.graphics.Path r1 = r12.h
            w1.o r4 = r12.f7335r
            r4.calculatePath(r0, r5, r9, r1)
            android.graphics.RectF r0 = r12.g()
            r12.a(r0, r3)
            r0 = 0
            r12.f7323e = r0
        L_0x00ca:
            w1.h$a r0 = r12.f7319a
            int r1 = r0.f7355p
            r4 = 1
            if (r1 == r4) goto L_0x0199
            int r4 = r0.f7356q
            if (r4 <= 0) goto L_0x0199
            r4 = 2
            if (r1 == r4) goto L_0x00f0
            int r1 = android.os.Build.VERSION.SDK_INT
            w1.l r0 = r0.f7341a
            android.graphics.RectF r5 = r12.g()
            boolean r0 = r0.e(r5)
            if (r0 != 0) goto L_0x0199
            boolean r0 = r3.isConvex()
            if (r0 != 0) goto L_0x0199
            r0 = 29
            if (r1 >= r0) goto L_0x0199
        L_0x00f0:
            r13.save()
            w1.h$a r0 = r12.f7319a
            int r1 = r0.f7357r
            double r9 = (double) r1
            int r0 = r0.f7358s
            double r0 = (double) r0
            double r0 = java.lang.Math.toRadians(r0)
            double r0 = java.lang.Math.sin(r0)
            double r0 = r0 * r9
            int r0 = (int) r0
            int r1 = r12.h()
            float r0 = (float) r0
            float r1 = (float) r1
            r13.translate(r0, r1)
            boolean r0 = r12.f7340w
            if (r0 != 0) goto L_0x011b
            r12.d(r13)
            r13.restore()
            goto L_0x0199
        L_0x011b:
            android.graphics.RectF r0 = r12.f7339v
            float r1 = r0.width()
            android.graphics.Rect r5 = r12.getBounds()
            int r5 = r5.width()
            float r5 = (float) r5
            float r1 = r1 - r5
            int r1 = (int) r1
            float r5 = r0.height()
            android.graphics.Rect r9 = r12.getBounds()
            int r9 = r9.height()
            float r9 = (float) r9
            float r5 = r5 - r9
            int r5 = (int) r5
            if (r1 < 0) goto L_0x0191
            if (r5 < 0) goto L_0x0191
            float r9 = r0.width()
            int r9 = (int) r9
            w1.h$a r10 = r12.f7319a
            int r10 = r10.f7356q
            int r10 = r10 * 2
            int r10 = r10 + r9
            int r10 = r10 + r1
            float r0 = r0.height()
            int r0 = (int) r0
            w1.h$a r9 = r12.f7319a
            int r9 = r9.f7356q
            int r9 = r9 * 2
            int r9 = r9 + r0
            int r9 = r9 + r5
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r10, r9, r0)
            android.graphics.Canvas r4 = new android.graphics.Canvas
            r4.<init>(r0)
            android.graphics.Rect r9 = r12.getBounds()
            int r9 = r9.left
            w1.h$a r10 = r12.f7319a
            int r10 = r10.f7356q
            int r9 = r9 - r10
            int r9 = r9 - r1
            float r1 = (float) r9
            android.graphics.Rect r9 = r12.getBounds()
            int r9 = r9.top
            w1.h$a r10 = r12.f7319a
            int r10 = r10.f7356q
            int r9 = r9 - r10
            int r9 = r9 - r5
            float r5 = (float) r9
            float r9 = -r1
            float r10 = -r5
            r4.translate(r9, r10)
            r12.d(r4)
            r4 = 0
            r13.drawBitmap(r0, r1, r5, r4)
            r0.recycle()
            r13.restore()
            goto L_0x0199
        L_0x0191:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid shadow bounds. Check that the treatments result in a valid path."
            r13.<init>(r0)
            throw r13
        L_0x0199:
            w1.h$a r0 = r12.f7319a
            android.graphics.Paint$Style r1 = r0.f7360u
            android.graphics.Paint$Style r4 = android.graphics.Paint.Style.FILL_AND_STROKE
            if (r1 == r4) goto L_0x01a8
            android.graphics.Paint$Style r4 = android.graphics.Paint.Style.FILL
            if (r1 != r4) goto L_0x01a6
            goto L_0x01a8
        L_0x01a6:
            r1 = r13
            goto L_0x01b3
        L_0x01a8:
            w1.l r4 = r0.f7341a
            android.graphics.RectF r5 = r12.g()
            r0 = r12
            r1 = r13
            r0.e(r1, r2, r3, r4, r5)
        L_0x01b3:
            boolean r13 = r12.j()
            if (r13 == 0) goto L_0x01bc
            r12.f(r1)
        L_0x01bc:
            r2.setAlpha(r6)
            r7.setAlpha(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w1.C0761h.draw(android.graphics.Canvas):void");
    }

    public final void e(Canvas canvas, Paint paint, Path path, C0765l lVar, RectF rectF) {
        if (lVar.e(rectF)) {
            float a3 = lVar.f7369f.a(rectF) * this.f7319a.f7349j;
            canvas.drawRoundRect(rectF, a3, a3, paint);
            return;
        }
        canvas.drawPath(path, paint);
    }

    public void f(Canvas canvas) {
        float f2;
        Paint paint = this.f7332o;
        Path path = this.h;
        C0765l lVar = this.f7330m;
        RectF rectF = this.f7327j;
        rectF.set(g());
        if (j()) {
            f2 = paint.getStrokeWidth() / 2.0f;
        } else {
            f2 = 0.0f;
        }
        rectF.inset(f2, f2);
        e(canvas, paint, path, lVar, rectF);
    }

    public final RectF g() {
        RectF rectF = this.f7326i;
        rectF.set(getBounds());
        return rectF;
    }

    public int getAlpha() {
        return this.f7319a.f7351l;
    }

    public final Drawable.ConstantState getConstantState() {
        return this.f7319a;
    }

    public int getOpacity() {
        return -3;
    }

    @TargetApi(21)
    public void getOutline(Outline outline) {
        a aVar = this.f7319a;
        if (aVar.f7355p != 2) {
            if (aVar.f7341a.e(g())) {
                outline.setRoundRect(getBounds(), i() * this.f7319a.f7349j);
                return;
            }
            RectF g2 = g();
            Path path = this.f7325g;
            a(g2, path);
            C0495c.setOutlineToPath(outline, path);
        }
    }

    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f7319a.h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Deprecated
    public void getPathForSize(int i2, int i3, Path path) {
        RectF rectF = new RectF(0.0f, 0.0f, (float) i2, (float) i3);
        a aVar = this.f7319a;
        this.f7335r.calculatePath(aVar.f7341a, aVar.f7349j, rectF, this.f7334q, path);
    }

    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f7328k;
        region.set(bounds);
        RectF g2 = g();
        Path path = this.f7325g;
        a(g2, path);
        Region region2 = this.f7329l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final int h() {
        a aVar = this.f7319a;
        return (int) (Math.cos(Math.toRadians((double) aVar.f7358s)) * ((double) aVar.f7357r));
    }

    public final float i() {
        return this.f7319a.f7341a.f7368e.a(g());
    }

    public void initializeElevationOverlay(Context context) {
        this.f7319a.f7342b = new C0506a(context);
        m();
    }

    public void invalidateSelf() {
        this.f7323e = true;
        super.invalidateSelf();
    }

    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f7319a.f7346f;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f7319a.f7345e;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f7319a.f7344d;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f7319a.f7343c;
        if (colorStateList4 == null || !colorStateList4.isStateful()) {
            return false;
        }
        return true;
    }

    public final boolean j() {
        Paint.Style style = this.f7319a.f7360u;
        if ((style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f7332o.getStrokeWidth() > 0.0f) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = r5.f7331n;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0023, code lost:
        r2 = r5.f7332o;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k(int[] r6) {
        /*
            r5 = this;
            w1.h$a r0 = r5.f7319a
            android.content.res.ColorStateList r0 = r0.f7343c
            r1 = 1
            if (r0 == 0) goto L_0x001c
            android.graphics.Paint r0 = r5.f7331n
            int r2 = r0.getColor()
            w1.h$a r3 = r5.f7319a
            android.content.res.ColorStateList r3 = r3.f7343c
            int r3 = r3.getColorForState(r6, r2)
            if (r2 == r3) goto L_0x001c
            r0.setColor(r3)
            r0 = 1
            goto L_0x001d
        L_0x001c:
            r0 = 0
        L_0x001d:
            w1.h$a r2 = r5.f7319a
            android.content.res.ColorStateList r2 = r2.f7344d
            if (r2 == 0) goto L_0x0037
            android.graphics.Paint r2 = r5.f7332o
            int r3 = r2.getColor()
            w1.h$a r4 = r5.f7319a
            android.content.res.ColorStateList r4 = r4.f7344d
            int r6 = r4.getColorForState(r6, r3)
            if (r3 == r6) goto L_0x0037
            r2.setColor(r6)
            return r1
        L_0x0037:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: w1.C0761h.k(int[]):boolean");
    }

    public final boolean l() {
        PorterDuffColorFilter porterDuffColorFilter = this.f7336s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f7337t;
        a aVar = this.f7319a;
        this.f7336s = b(aVar.f7346f, aVar.f7347g, this.f7331n, true);
        a aVar2 = this.f7319a;
        this.f7337t = b(aVar2.f7345e, aVar2.f7347g, this.f7332o, false);
        a aVar3 = this.f7319a;
        if (aVar3.f7359t) {
            this.f7333p.setShadowColor(aVar3.f7346f.getColorForState(getState(), 0));
        }
        if (!Objects.equals(porterDuffColorFilter, this.f7336s) || !Objects.equals(porterDuffColorFilter2, this.f7337t)) {
            return true;
        }
        return false;
    }

    public final void m() {
        a aVar = this.f7319a;
        float f2 = aVar.f7353n + aVar.f7354o;
        aVar.f7356q = (int) Math.ceil((double) (0.75f * f2));
        this.f7319a.f7357r = (int) Math.ceil((double) (f2 * 0.25f));
        l();
        super.invalidateSelf();
    }

    public Drawable mutate() {
        this.f7319a = new a(this.f7319a);
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        this.f7323e = true;
        super.onBoundsChange(rect);
    }

    public boolean onStateChange(int[] iArr) {
        boolean z2;
        boolean k2 = k(iArr);
        boolean l2 = l();
        if (k2 || l2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            invalidateSelf();
        }
        return z2;
    }

    public void setAlpha(int i2) {
        a aVar = this.f7319a;
        if (aVar.f7351l != i2) {
            aVar.f7351l = i2;
            super.invalidateSelf();
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f7319a.getClass();
        super.invalidateSelf();
    }

    public void setCornerSize(float f2) {
        setShapeAppearanceModel(this.f7319a.f7341a.f(f2));
    }

    public void setEdgeIntersectionCheckEnable(boolean z2) {
        this.f7335r.f7397l = z2;
    }

    public void setElevation(float f2) {
        a aVar = this.f7319a;
        if (aVar.f7353n != f2) {
            aVar.f7353n = f2;
            m();
        }
    }

    public void setFillColor(ColorStateList colorStateList) {
        a aVar = this.f7319a;
        if (aVar.f7343c != colorStateList) {
            aVar.f7343c = colorStateList;
            onStateChange(getState());
        }
    }

    public void setInterpolation(float f2) {
        a aVar = this.f7319a;
        if (aVar.f7349j != f2) {
            aVar.f7349j = f2;
            this.f7323e = true;
            invalidateSelf();
        }
    }

    public void setPadding(int i2, int i3, int i4, int i5) {
        a aVar = this.f7319a;
        if (aVar.h == null) {
            aVar.h = new Rect();
        }
        this.f7319a.h.set(i2, i3, i4, i5);
        invalidateSelf();
    }

    public void setPaintStyle(Paint.Style style) {
        this.f7319a.f7360u = style;
        super.invalidateSelf();
    }

    public void setParentAbsoluteElevation(float f2) {
        a aVar = this.f7319a;
        if (aVar.f7352m != f2) {
            aVar.f7352m = f2;
            m();
        }
    }

    public void setScale(float f2) {
        a aVar = this.f7319a;
        if (aVar.f7348i != f2) {
            aVar.f7348i = f2;
            invalidateSelf();
        }
    }

    public void setShadowBitmapDrawingEnable(boolean z2) {
        this.f7340w = z2;
    }

    public void setShadowColor(int i2) {
        this.f7333p.setShadowColor(i2);
        this.f7319a.f7359t = false;
        super.invalidateSelf();
    }

    public void setShadowCompatRotation(int i2) {
        a aVar = this.f7319a;
        if (aVar.f7358s != i2) {
            aVar.f7358s = i2;
            super.invalidateSelf();
        }
    }

    public void setShadowCompatibilityMode(int i2) {
        a aVar = this.f7319a;
        if (aVar.f7355p != i2) {
            aVar.f7355p = i2;
            super.invalidateSelf();
        }
    }

    @Deprecated
    public void setShadowElevation(int i2) {
        setElevation((float) i2);
    }

    @Deprecated
    public void setShadowEnabled(boolean z2) {
        setShadowCompatibilityMode(z2 ^ true ? 1 : 0);
    }

    @Deprecated
    public void setShadowRadius(int i2) {
        this.f7319a.f7356q = i2;
    }

    public void setShadowVerticalOffset(int i2) {
        a aVar = this.f7319a;
        if (aVar.f7357r != i2) {
            aVar.f7357r = i2;
            super.invalidateSelf();
        }
    }

    public void setShapeAppearanceModel(C0765l lVar) {
        this.f7319a.f7341a = lVar;
        invalidateSelf();
    }

    @Deprecated
    public void setShapedViewModel(s sVar) {
        setShapeAppearanceModel(sVar);
    }

    public void setStroke(float f2, int i2) {
        setStrokeWidth(f2);
        setStrokeColor(ColorStateList.valueOf(i2));
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        a aVar = this.f7319a;
        if (aVar.f7344d != colorStateList) {
            aVar.f7344d = colorStateList;
            onStateChange(getState());
        }
    }

    public void setStrokeTint(ColorStateList colorStateList) {
        this.f7319a.f7345e = colorStateList;
        l();
        super.invalidateSelf();
    }

    public void setStrokeWidth(float f2) {
        this.f7319a.f7350k = f2;
        invalidateSelf();
    }

    public void setTint(int i2) {
        setTintList(ColorStateList.valueOf(i2));
    }

    public void setTintList(ColorStateList colorStateList) {
        this.f7319a.f7346f = colorStateList;
        l();
        super.invalidateSelf();
    }

    public void setTintMode(PorterDuff.Mode mode) {
        a aVar = this.f7319a;
        if (aVar.f7347g != mode) {
            aVar.f7347g = mode;
            l();
            super.invalidateSelf();
        }
    }

    public void setTranslationZ(float f2) {
        a aVar = this.f7319a;
        if (aVar.f7354o != f2) {
            aVar.f7354o = f2;
            m();
        }
    }

    public void setUseTintColorForShadow(boolean z2) {
        a aVar = this.f7319a;
        if (aVar.f7359t != z2) {
            aVar.f7359t = z2;
            invalidateSelf();
        }
    }

    public void setZ(float f2) {
        setTranslationZ(f2 - this.f7319a.f7353n);
    }

    public C0761h(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(C0765l.b(context, attributeSet, i2, i3).a());
    }

    public void setCornerSize(C0756c cVar) {
        C0765l lVar = this.f7319a.f7341a;
        lVar.getClass();
        C0765l.a aVar = new C0765l.a(lVar);
        aVar.f7379e = cVar;
        aVar.f7380f = cVar;
        aVar.f7381g = cVar;
        aVar.h = cVar;
        setShapeAppearanceModel(aVar.a());
    }

    @Deprecated
    public C0761h(s sVar) {
        this((C0765l) sVar);
    }

    public void setStroke(float f2, ColorStateList colorStateList) {
        setStrokeWidth(f2);
        setStrokeColor(colorStateList);
    }

    public C0761h(C0765l lVar) {
        this(new a(lVar, (C0506a) null));
    }

    public void setStrokeTint(int i2) {
        setStrokeTint(ColorStateList.valueOf(i2));
    }

    public C0761h(a aVar) {
        o oVar;
        this.f7320b = new r[4];
        this.f7321c = new r[4];
        this.f7322d = new BitSet(8);
        this.f7324f = new Matrix();
        this.f7325g = new Path();
        this.h = new Path();
        this.f7326i = new RectF();
        this.f7327j = new RectF();
        this.f7328k = new Region();
        this.f7329l = new Region();
        Paint paint = new Paint(1);
        this.f7331n = paint;
        Paint paint2 = new Paint(1);
        this.f7332o = paint2;
        this.f7333p = new C0745a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            oVar = C0766m.f7386a;
        } else {
            oVar = new o();
        }
        this.f7335r = oVar;
        this.f7339v = new RectF();
        this.f7340w = true;
        this.f7319a = aVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        l();
        k(getState());
        this.f7334q = new C0760g(this);
    }

    /* renamed from: w1.h$a */
    public static class a extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        public C0765l f7341a;

        /* renamed from: b  reason: collision with root package name */
        public C0506a f7342b;

        /* renamed from: c  reason: collision with root package name */
        public ColorStateList f7343c = null;

        /* renamed from: d  reason: collision with root package name */
        public ColorStateList f7344d = null;

        /* renamed from: e  reason: collision with root package name */
        public ColorStateList f7345e = null;

        /* renamed from: f  reason: collision with root package name */
        public ColorStateList f7346f = null;

        /* renamed from: g  reason: collision with root package name */
        public PorterDuff.Mode f7347g = PorterDuff.Mode.SRC_IN;
        public Rect h = null;

        /* renamed from: i  reason: collision with root package name */
        public float f7348i = 1.0f;

        /* renamed from: j  reason: collision with root package name */
        public float f7349j = 1.0f;

        /* renamed from: k  reason: collision with root package name */
        public float f7350k;

        /* renamed from: l  reason: collision with root package name */
        public int f7351l = 255;

        /* renamed from: m  reason: collision with root package name */
        public float f7352m = 0.0f;

        /* renamed from: n  reason: collision with root package name */
        public float f7353n = 0.0f;

        /* renamed from: o  reason: collision with root package name */
        public float f7354o = 0.0f;

        /* renamed from: p  reason: collision with root package name */
        public int f7355p = 0;

        /* renamed from: q  reason: collision with root package name */
        public int f7356q = 0;

        /* renamed from: r  reason: collision with root package name */
        public int f7357r = 0;

        /* renamed from: s  reason: collision with root package name */
        public int f7358s = 0;

        /* renamed from: t  reason: collision with root package name */
        public boolean f7359t = false;

        /* renamed from: u  reason: collision with root package name */
        public Paint.Style f7360u = Paint.Style.FILL_AND_STROKE;

        public a(C0765l lVar, C0506a aVar) {
            this.f7341a = lVar;
            this.f7342b = aVar;
        }

        public final int getChangingConfigurations() {
            return 0;
        }

        public Drawable newDrawable() {
            C0761h hVar = new C0761h(this);
            hVar.f7323e = true;
            return hVar;
        }

        public a(a aVar) {
            this.f7341a = aVar.f7341a;
            this.f7342b = aVar.f7342b;
            this.f7350k = aVar.f7350k;
            this.f7343c = aVar.f7343c;
            this.f7344d = aVar.f7344d;
            this.f7347g = aVar.f7347g;
            this.f7346f = aVar.f7346f;
            this.f7351l = aVar.f7351l;
            this.f7348i = aVar.f7348i;
            this.f7357r = aVar.f7357r;
            this.f7355p = aVar.f7355p;
            this.f7359t = aVar.f7359t;
            this.f7349j = aVar.f7349j;
            this.f7352m = aVar.f7352m;
            this.f7353n = aVar.f7353n;
            this.f7354o = aVar.f7354o;
            this.f7356q = aVar.f7356q;
            this.f7358s = aVar.f7358s;
            this.f7345e = aVar.f7345e;
            this.f7360u = aVar.f7360u;
            if (aVar.h != null) {
                this.h = new Rect(aVar.h);
            }
        }
    }
}
