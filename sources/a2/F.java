package a2;

import I1.k;
import Q1.l;
import Y1.w0;

public final class F {

    /* renamed from: a  reason: collision with root package name */
    public final k f2107a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f2108b;

    /* renamed from: c  reason: collision with root package name */
    public final w0[] f2109c;

    /* renamed from: d  reason: collision with root package name */
    public int f2110d;

    public F(k kVar, int i2) {
        this.f2107a = kVar;
        this.f2108b = new Object[i2];
        this.f2109c = new w0[i2];
    }

    public final void append(w0 w0Var, Object obj) {
        int i2 = this.f2110d;
        this.f2108b[i2] = obj;
        this.f2110d = i2 + 1;
        l.checkNotNull(w0Var, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        this.f2109c[i2] = w0Var;
    }

    public final void restore(k kVar) {
        w0[] w0VarArr = this.f2109c;
        int length = w0VarArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                w0 w0Var = w0VarArr[length];
                l.checkNotNull(w0Var);
                w0Var.restoreThreadContext(kVar, this.f2108b[length]);
                if (i2 >= 0) {
                    length = i2;
                } else {
                    return;
                }
            }
        }
    }
}
