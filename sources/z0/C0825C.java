package z0;

import T0.q;
import x0.C0789g;

/* renamed from: z0.C  reason: case insensitive filesystem */
public final class C0825C implements C0831I {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f7874a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f7875b;

    /* renamed from: c  reason: collision with root package name */
    public final C0831I f7876c;

    /* renamed from: d  reason: collision with root package name */
    public final t f7877d;

    /* renamed from: e  reason: collision with root package name */
    public final C0789g f7878e;

    /* renamed from: f  reason: collision with root package name */
    public int f7879f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f7880g;

    public C0825C(C0831I i2, boolean z2, boolean z3, C0789g gVar, t tVar) {
        q.b(i2, "Argument must not be null");
        this.f7876c = i2;
        this.f7874a = z2;
        this.f7875b = z3;
        this.f7878e = gVar;
        q.b(tVar, "Argument must not be null");
        this.f7877d = tVar;
    }

    public final synchronized void a() {
        if (!this.f7880g) {
            this.f7879f++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    public final int b() {
        return this.f7876c.b();
    }

    public final Class c() {
        return this.f7876c.c();
    }

    public final void d() {
        boolean z2;
        synchronized (this) {
            int i2 = this.f7879f;
            if (i2 > 0) {
                z2 = true;
                int i3 = i2 - 1;
                this.f7879f = i3;
                if (i3 != 0) {
                    z2 = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z2) {
            this.f7877d.onResourceReleased(this.f7878e, this);
        }
    }

    public final Object get() {
        return this.f7876c.get();
    }

    public synchronized void recycle() {
        if (this.f7879f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.f7880g) {
            this.f7880g = true;
            if (this.f7875b) {
                this.f7876c.recycle();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f7874a + ", listener=" + this.f7877d + ", key=" + this.f7878e + ", acquired=" + this.f7879f + ", isRecycled=" + this.f7880g + ", resource=" + this.f7876c + '}';
    }
}
