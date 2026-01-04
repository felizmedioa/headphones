package E0;

import I.c;

public final class C {

    /* renamed from: a  reason: collision with root package name */
    public final String f810a;

    public C(String str) {
        this.f810a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C) {
            return this.f810a.equals(((C) obj).f810a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f810a.hashCode();
    }

    public final String toString() {
        return c.m(new StringBuilder("StringHeaderFactory{value='"), this.f810a, "'}");
    }
}
