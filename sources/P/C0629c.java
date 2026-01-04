package p;

import java.util.Map;

/* renamed from: p.c  reason: case insensitive filesystem */
public final class C0629c implements Map.Entry {

    /* renamed from: a  reason: collision with root package name */
    public final Object f6523a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f6524b;

    /* renamed from: c  reason: collision with root package name */
    public C0629c f6525c;

    /* renamed from: d  reason: collision with root package name */
    public C0629c f6526d;

    public C0629c(Object obj, Object obj2) {
        this.f6523a = obj;
        this.f6524b = obj2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0629c)) {
            return false;
        }
        C0629c cVar = (C0629c) obj;
        if (!this.f6523a.equals(cVar.f6523a) || !this.f6524b.equals(cVar.f6524b)) {
            return false;
        }
        return true;
    }

    public final Object getKey() {
        return this.f6523a;
    }

    public final Object getValue() {
        return this.f6524b;
    }

    public final int hashCode() {
        return this.f6523a.hashCode() ^ this.f6524b.hashCode();
    }

    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f6523a + "=" + this.f6524b;
    }
}
