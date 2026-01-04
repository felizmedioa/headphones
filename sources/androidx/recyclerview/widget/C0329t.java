package androidx.recyclerview.widget;

import android.view.View;

/* renamed from: androidx.recyclerview.widget.t  reason: case insensitive filesystem */
public final class C0329t {

    /* renamed from: a  reason: collision with root package name */
    public C0335z f3888a;

    /* renamed from: b  reason: collision with root package name */
    public int f3889b;

    /* renamed from: c  reason: collision with root package name */
    public int f3890c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3891d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3892e;

    public C0329t() {
        b();
    }

    public final void a() {
        int i2;
        if (this.f3891d) {
            i2 = this.f3888a.g();
        } else {
            i2 = this.f3888a.k();
        }
        this.f3890c = i2;
    }

    public void assignFromView(View view, int i2) {
        int i3;
        if (this.f3891d) {
            int b3 = this.f3888a.b(view);
            C0335z zVar = this.f3888a;
            if (Integer.MIN_VALUE == zVar.f3913b) {
                i3 = 0;
            } else {
                i3 = zVar.l() - zVar.f3913b;
            }
            this.f3890c = i3 + b3;
        } else {
            this.f3890c = this.f3888a.e(view);
        }
        this.f3889b = i2;
    }

    public void assignFromViewAndKeepVisibleRect(View view, int i2) {
        int i3;
        C0335z zVar = this.f3888a;
        if (Integer.MIN_VALUE == zVar.f3913b) {
            i3 = 0;
        } else {
            i3 = zVar.l() - zVar.f3913b;
        }
        if (i3 >= 0) {
            assignFromView(view, i2);
            return;
        }
        this.f3889b = i2;
        if (this.f3891d) {
            int g2 = (this.f3888a.g() - i3) - this.f3888a.b(view);
            this.f3890c = this.f3888a.g() - g2;
            if (g2 > 0) {
                int c3 = this.f3890c - this.f3888a.c(view);
                int k2 = this.f3888a.k();
                int min = c3 - (Math.min(this.f3888a.e(view) - k2, 0) + k2);
                if (min < 0) {
                    this.f3890c = Math.min(g2, -min) + this.f3890c;
                    return;
                }
                return;
            }
            return;
        }
        int e2 = this.f3888a.e(view);
        int k3 = e2 - this.f3888a.k();
        this.f3890c = e2;
        if (k3 > 0) {
            int g3 = (this.f3888a.g() - Math.min(0, (this.f3888a.g() - i3) - this.f3888a.b(view))) - (this.f3888a.c(view) + e2);
            if (g3 < 0) {
                this.f3890c -= Math.min(k3, -g3);
            }
        }
    }

    public final void b() {
        this.f3889b = -1;
        this.f3890c = Integer.MIN_VALUE;
        this.f3891d = false;
        this.f3892e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f3889b + ", mCoordinate=" + this.f3890c + ", mLayoutFromEnd=" + this.f3891d + ", mValid=" + this.f3892e + '}';
    }
}
