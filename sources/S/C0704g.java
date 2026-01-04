package s;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: s.g  reason: case insensitive filesystem */
public final class C0704g implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final int f6843a;

    /* renamed from: b  reason: collision with root package name */
    public int f6844b;

    /* renamed from: c  reason: collision with root package name */
    public int f6845c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6846d = false;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0698a f6847e;

    public C0704g(C0698a aVar, int i2) {
        this.f6847e = aVar;
        this.f6843a = i2;
        this.f6844b = aVar.d();
    }

    public final boolean hasNext() {
        if (this.f6845c < this.f6844b) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (hasNext()) {
            Object b3 = this.f6847e.b(this.f6845c, this.f6843a);
            this.f6845c++;
            this.f6846d = true;
            return b3;
        }
        throw new NoSuchElementException();
    }

    public void remove() {
        if (this.f6846d) {
            int i2 = this.f6845c - 1;
            this.f6845c = i2;
            this.f6844b--;
            this.f6846d = false;
            this.f6847e.g(i2);
            return;
        }
        throw new IllegalStateException();
    }
}
