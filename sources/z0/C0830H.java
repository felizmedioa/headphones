package z0;

import B0.s;
import U0.d;
import U0.e;
import U0.g;
import U0.i;

/* renamed from: z0.H  reason: case insensitive filesystem */
public final class C0830H implements C0831I, e {

    /* renamed from: e  reason: collision with root package name */
    public static final d f7892e = g.a(20, new s(21));

    /* renamed from: a  reason: collision with root package name */
    public final i f7893a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public C0831I f7894b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7895c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f7896d;

    public final i a() {
        return this.f7893a;
    }

    public final int b() {
        return this.f7894b.b();
    }

    public final Class c() {
        return this.f7894b.c();
    }

    public final synchronized void d() {
        this.f7893a.throwIfRecycled();
        if (this.f7895c) {
            this.f7895c = false;
            if (this.f7896d) {
                recycle();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }

    public final Object get() {
        return this.f7894b.get();
    }

    public synchronized void recycle() {
        this.f7893a.throwIfRecycled();
        this.f7896d = true;
        if (!this.f7895c) {
            this.f7894b.recycle();
            this.f7894b = null;
            f7892e.a(this);
        }
    }
}
