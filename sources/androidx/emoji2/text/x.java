package androidx.emoji2.text;

import c0.C0361c;

public final class x {

    /* renamed from: a  reason: collision with root package name */
    public int f3034a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final E f3035b;

    /* renamed from: c  reason: collision with root package name */
    public E f3036c;

    /* renamed from: d  reason: collision with root package name */
    public E f3037d;

    /* renamed from: e  reason: collision with root package name */
    public int f3038e;

    /* renamed from: f  reason: collision with root package name */
    public int f3039f;

    public x(E e2) {
        this.f3035b = e2;
        this.f3036c = e2;
    }

    public final void a() {
        this.f3034a = 1;
        this.f3036c = this.f3035b;
        this.f3039f = 0;
    }

    public final boolean b() {
        C0361c b3 = this.f3036c.f2981b.b();
        int a3 = b3.a(6);
        if ((a3 == 0 || b3.f4067b.get(a3 + b3.f4066a) == 0) && this.f3038e != 65039) {
            return false;
        }
        return true;
    }
}
