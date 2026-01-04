package com.bumptech.glide.load.data;

import A0.b;
import H0.F;
import java.io.InputStream;

public final class o implements g {

    /* renamed from: a  reason: collision with root package name */
    public final F f4224a;

    public static final class a implements f {

        /* renamed from: a  reason: collision with root package name */
        public final b f4225a;

        public a(b bVar) {
            this.f4225a = bVar;
        }

        public final Class a() {
            return InputStream.class;
        }

        public final g b(Object obj) {
            return new o((InputStream) obj, this.f4225a);
        }
    }

    public o(InputStream inputStream, b bVar) {
        F f2 = new F(inputStream, bVar);
        this.f4224a = f2;
        f2.mark(5242880);
    }

    public final Object a() {
        F f2 = this.f4224a;
        f2.reset();
        return f2;
    }

    public void cleanup() {
        this.f4224a.release();
    }

    public void fixMarkLimits() {
        this.f4224a.fixMarkLimit();
    }
}
