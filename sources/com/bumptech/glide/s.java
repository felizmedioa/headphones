package com.bumptech.glide;

import R0.a;

public abstract class s implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public final a.C0004a f4306a = a.f1522b;

    /* renamed from: a */
    public final s clone() {
        try {
            return (s) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new RuntimeException(e2);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof s) {
            return T0.s.a(this.f4306a, ((s) obj).f4306a);
        }
        return false;
    }

    public int hashCode() {
        a.C0004a aVar = this.f4306a;
        if (aVar != null) {
            return aVar.hashCode();
        }
        return 0;
    }
}
