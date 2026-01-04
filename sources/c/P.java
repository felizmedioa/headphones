package C;

import android.graphics.Rect;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import x.C0781h;

public final class P {

    /* renamed from: a  reason: collision with root package name */
    public final int f484a;

    /* renamed from: b  reason: collision with root package name */
    public final int f485b;

    /* renamed from: c  reason: collision with root package name */
    public final r f486c;

    /* renamed from: d  reason: collision with root package name */
    public final int f487d;

    /* renamed from: e  reason: collision with root package name */
    public final C0781h f488e = new C0781h();

    /* renamed from: f  reason: collision with root package name */
    public final T f489f;

    /* renamed from: g  reason: collision with root package name */
    public final Interpolator f490g;
    public boolean h = false;

    /* renamed from: i  reason: collision with root package name */
    public float f491i;

    /* renamed from: j  reason: collision with root package name */
    public float f492j;

    /* renamed from: k  reason: collision with root package name */
    public long f493k;

    /* renamed from: l  reason: collision with root package name */
    public final Rect f494l = new Rect();

    /* renamed from: m  reason: collision with root package name */
    public final boolean f495m = false;

    public P(T t2, r rVar, int i2, int i3, int i4, Interpolator interpolator, int i5, int i6) {
        float f2;
        this.f489f = t2;
        this.f486c = rVar;
        this.f487d = i3;
        this.f493k = System.nanoTime();
        if (t2.f526e == null) {
            t2.f526e = new ArrayList();
        }
        t2.f526e.add(this);
        this.f490g = interpolator;
        this.f484a = i5;
        this.f485b = i6;
        if (i4 == 3) {
            this.f495m = true;
        }
        if (i2 == 0) {
            f2 = Float.MAX_VALUE;
        } else {
            f2 = 1.0f / ((float) i2);
        }
        this.f492j = f2;
        a();
    }

    public final void a() {
        float interpolation;
        float interpolation2;
        boolean z2 = this.h;
        T t2 = this.f489f;
        Interpolator interpolator = this.f490g;
        r rVar = this.f486c;
        int i2 = this.f485b;
        int i3 = this.f484a;
        if (z2) {
            long nanoTime = System.nanoTime();
            this.f493k = nanoTime;
            float f2 = this.f491i - (((float) (((double) (nanoTime - this.f493k)) * 1.0E-6d)) * this.f492j);
            this.f491i = f2;
            if (f2 < 0.0f) {
                this.f491i = 0.0f;
            }
            if (interpolator == null) {
                interpolation2 = this.f491i;
            } else {
                interpolation2 = interpolator.getInterpolation(this.f491i);
            }
            boolean d3 = rVar.d(interpolation2, nanoTime, rVar.f646b, this.f488e);
            if (this.f491i <= 0.0f) {
                if (i3 != -1) {
                    rVar.f646b.setTag(i3, Long.valueOf(System.nanoTime()));
                }
                if (i2 != -1) {
                    rVar.f646b.setTag(i2, (Object) null);
                }
                t2.f527f.add(this);
            }
            if (this.f491i > 0.0f || d3) {
                t2.f522a.invalidate();
                return;
            }
            return;
        }
        long nanoTime2 = System.nanoTime();
        this.f493k = nanoTime2;
        float f3 = (((float) (((double) (nanoTime2 - this.f493k)) * 1.0E-6d)) * this.f492j) + this.f491i;
        this.f491i = f3;
        if (f3 >= 1.0f) {
            this.f491i = 1.0f;
        }
        if (interpolator == null) {
            interpolation = this.f491i;
        } else {
            interpolation = interpolator.getInterpolation(this.f491i);
        }
        boolean d4 = rVar.d(interpolation, nanoTime2, rVar.f646b, this.f488e);
        if (this.f491i >= 1.0f) {
            if (i3 != -1) {
                rVar.f646b.setTag(i3, Long.valueOf(System.nanoTime()));
            }
            if (i2 != -1) {
                rVar.f646b.setTag(i2, (Object) null);
            }
            if (!this.f495m) {
                t2.f527f.add(this);
            }
        }
        if (this.f491i < 1.0f || d4) {
            t2.f522a.invalidate();
        }
    }

    public final void b() {
        float f2;
        this.h = true;
        int i2 = this.f487d;
        if (i2 != -1) {
            if (i2 == 0) {
                f2 = Float.MAX_VALUE;
            } else {
                f2 = 1.0f / ((float) i2);
            }
            this.f492j = f2;
        }
        this.f489f.f522a.invalidate();
        this.f493k = System.nanoTime();
    }

    public void reactTo(int i2, float f2, float f3) {
        if (i2 != 1) {
            if (i2 == 2) {
                View view = this.f486c.f646b;
                Rect rect = this.f494l;
                view.getHitRect(rect);
                if (!rect.contains((int) f2, (int) f3) && !this.h) {
                    b();
                }
            }
        } else if (!this.h) {
            b();
        }
    }
}
