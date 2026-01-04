package androidx.activity;

import Q1.g;
import Q1.l;
import android.window.BackEvent;

/* renamed from: androidx.activity.b  reason: case insensitive filesystem */
public final class C0231b {

    /* renamed from: a  reason: collision with root package name */
    public final float f2184a;

    /* renamed from: b  reason: collision with root package name */
    public final float f2185b;

    /* renamed from: c  reason: collision with root package name */
    public final float f2186c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2187d;

    /* renamed from: androidx.activity.b$a */
    public static final class a {
        public a(g gVar) {
        }
    }

    static {
        new a((g) null);
    }

    public C0231b(float f2, float f3, float f4, int i2) {
        this.f2184a = f2;
        this.f2185b = f3;
        this.f2186c = f4;
        this.f2187d = i2;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f2184a + ", touchY=" + this.f2185b + ", progress=" + this.f2186c + ", swipeEdge=" + this.f2187d + '}';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C0231b(BackEvent backEvent) {
        this(C0230a.c(backEvent), C0230a.d(backEvent), C0230a.a(backEvent), C0230a.b(backEvent));
        l.checkNotNullParameter(backEvent, "backEvent");
    }
}
