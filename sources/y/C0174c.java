package Y;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;

/* renamed from: Y.c  reason: case insensitive filesystem */
public abstract class C0174c implements View.OnTouchListener {

    /* renamed from: q  reason: collision with root package name */
    public static final int f1888q = ViewConfiguration.getTapTimeout();

    /* renamed from: a  reason: collision with root package name */
    public final C0172a f1889a;

    /* renamed from: b  reason: collision with root package name */
    public final AccelerateInterpolator f1890b = new AccelerateInterpolator();

    /* renamed from: c  reason: collision with root package name */
    public final View f1891c;

    /* renamed from: d  reason: collision with root package name */
    public C0173b f1892d;

    /* renamed from: e  reason: collision with root package name */
    public final float[] f1893e;

    /* renamed from: f  reason: collision with root package name */
    public final float[] f1894f;

    /* renamed from: g  reason: collision with root package name */
    public final int f1895g;
    public final int h;

    /* renamed from: i  reason: collision with root package name */
    public final float[] f1896i;

    /* renamed from: j  reason: collision with root package name */
    public final float[] f1897j;

    /* renamed from: k  reason: collision with root package name */
    public final float[] f1898k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f1899l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f1900m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f1901n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f1902o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f1903p;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, Y.a] */
    public C0174c(View view) {
        ? obj = new Object();
        obj.f1881e = Long.MIN_VALUE;
        obj.f1884i = -1;
        obj.f1882f = 0;
        obj.f1883g = 0;
        obj.h = 0;
        this.f1889a = obj;
        float[] fArr = {0.0f, 0.0f};
        this.f1893e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f1894f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f1896i = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f1897j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f1898k = fArr5;
        this.f1891c = view;
        float f2 = Resources.getSystem().getDisplayMetrics().density;
        float f3 = ((float) ((int) ((1575.0f * f2) + 0.5f))) / 1000.0f;
        fArr5[0] = f3;
        fArr5[1] = f3;
        float f4 = ((float) ((int) ((f2 * 315.0f) + 0.5f))) / 1000.0f;
        fArr4[0] = f4;
        fArr4[1] = f4;
        this.f1895g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.h = f1888q;
        obj.setRampUpDuration(500);
        obj.setRampDownDuration(500);
    }

    public static float c(float f2, float f3, float f4) {
        if (f2 > f4) {
            return f4;
        }
        if (f2 < f3) {
            return f3;
        }
        return f2;
    }

    public abstract boolean a(int i2);

    /* JADX WARNING: Removed duplicated region for block: B:10:0x003c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x003d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float b(float r4, float r5, float r6, int r7) {
        /*
            r3 = this;
            float[] r0 = r3.f1893e
            r0 = r0[r7]
            float[] r1 = r3.f1894f
            r1 = r1[r7]
            float r0 = r0 * r5
            r2 = 0
            float r0 = c(r0, r2, r1)
            float r1 = r3.d(r4, r0)
            float r5 = r5 - r4
            float r4 = r3.d(r5, r0)
            float r4 = r4 - r1
            android.view.animation.AccelerateInterpolator r5 = r3.f1890b
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x0026
            float r4 = -r4
            float r4 = r5.getInterpolation(r4)
            float r4 = -r4
            goto L_0x002e
        L_0x0026:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0037
            float r4 = r5.getInterpolation(r4)
        L_0x002e:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = c(r4, r5, r0)
            goto L_0x0038
        L_0x0037:
            r4 = 0
        L_0x0038:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 != 0) goto L_0x003d
            return r2
        L_0x003d:
            float[] r0 = r3.f1896i
            r0 = r0[r7]
            float[] r1 = r3.f1897j
            r1 = r1[r7]
            float[] r2 = r3.f1898k
            r7 = r2[r7]
            float r0 = r0 * r6
            if (r5 <= 0) goto L_0x0054
            float r4 = r4 * r0
            float r4 = c(r4, r1, r7)
            return r4
        L_0x0054:
            float r4 = -r4
            float r4 = r4 * r0
            float r4 = c(r4, r1, r7)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.C0174c.b(float, float, float, int):float");
    }

    public final float d(float f2, float f3) {
        if (f3 != 0.0f) {
            int i2 = this.f1895g;
            if (i2 == 0 || i2 == 1) {
                if (f2 < f3) {
                    if (f2 >= 0.0f) {
                        return 1.0f - (f2 / f3);
                    }
                    if (!this.f1902o || i2 != 1) {
                        return 0.0f;
                    }
                    return 1.0f;
                }
            } else if (i2 == 2 && f2 < 0.0f) {
                return f2 / (-f3);
            }
        }
        return 0.0f;
    }

    public final boolean e() {
        C0172a aVar = this.f1889a;
        float f2 = aVar.f1880d;
        int abs = (int) (f2 / Math.abs(f2));
        Math.abs(aVar.f1879c);
        if (abs == 0 || !a(abs)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0016, code lost:
        if (r0 != 3) goto L_0x0080;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            boolean r0 = r8.f1903p
            r1 = 0
            if (r0 != 0) goto L_0x0007
            goto L_0x0080
        L_0x0007:
            int r0 = r10.getActionMasked()
            Y.a r2 = r8.f1889a
            r3 = 1
            if (r0 == 0) goto L_0x0024
            if (r0 == r3) goto L_0x0019
            r4 = 2
            if (r0 == r4) goto L_0x0028
            r9 = 3
            if (r0 == r9) goto L_0x0019
            goto L_0x0080
        L_0x0019:
            boolean r9 = r8.f1900m
            if (r9 == 0) goto L_0x0020
            r8.f1902o = r1
            return r1
        L_0x0020:
            r2.requestStop()
            return r1
        L_0x0024:
            r8.f1901n = r3
            r8.f1899l = r1
        L_0x0028:
            float r0 = r10.getX()
            int r4 = r9.getWidth()
            float r4 = (float) r4
            android.view.View r5 = r8.f1891c
            int r6 = r5.getWidth()
            float r6 = (float) r6
            float r0 = r8.b(r0, r4, r6, r1)
            float r10 = r10.getY()
            int r9 = r9.getHeight()
            float r9 = (float) r9
            int r4 = r5.getHeight()
            float r4 = (float) r4
            float r9 = r8.b(r10, r9, r4, r3)
            r2.setTargetVelocity(r0, r9)
            boolean r9 = r8.f1902o
            if (r9 != 0) goto L_0x0080
            boolean r9 = r8.e()
            if (r9 == 0) goto L_0x0080
            Y.b r9 = r8.f1892d
            if (r9 != 0) goto L_0x0066
            Y.b r9 = new Y.b
            r9.<init>(r8)
            r8.f1892d = r9
        L_0x0066:
            r8.f1902o = r3
            r8.f1900m = r3
            boolean r9 = r8.f1899l
            if (r9 != 0) goto L_0x0079
            int r9 = r8.h
            if (r9 <= 0) goto L_0x0079
            Y.b r10 = r8.f1892d
            long r6 = (long) r9
            S.C0167x0.postOnAnimationDelayed(r5, r10, r6)
            goto L_0x007e
        L_0x0079:
            Y.b r9 = r8.f1892d
            r9.run()
        L_0x007e:
            r8.f1899l = r3
        L_0x0080:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.C0174c.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public abstract void scrollTargetBy(int i2, int i3);
}
