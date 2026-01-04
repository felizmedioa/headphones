package a2;

import I1.i;
import P1.p;
import Q1.m;
import Y1.C;
import Y1.w0;

public final class B extends m implements p {

    /* renamed from: c  reason: collision with root package name */
    public static final B f2097c = new B(2, 0);

    /* renamed from: d  reason: collision with root package name */
    public static final B f2098d = new B(2, 1);

    /* renamed from: e  reason: collision with root package name */
    public static final B f2099e = new B(2, 2);

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2100b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(int i2, int i3) {
        super(i2);
        this.f2100b = i3;
    }

    public final Object f(Object obj, Object obj2) {
        Integer num;
        int i2;
        switch (this.f2100b) {
            case 0:
                i iVar = (i) obj2;
                if (!(iVar instanceof w0)) {
                    return obj;
                }
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                if (num != null) {
                    i2 = num.intValue();
                } else {
                    i2 = 1;
                }
                if (i2 == 0) {
                    return iVar;
                }
                return Integer.valueOf(i2 + 1);
            case 1:
                w0 w0Var = (w0) obj;
                i iVar2 = (i) obj2;
                if (w0Var != null) {
                    return w0Var;
                }
                if (iVar2 instanceof w0) {
                    return (w0) iVar2;
                }
                return null;
            default:
                F f2 = (F) obj;
                i iVar3 = (i) obj2;
                if (iVar3 instanceof w0) {
                    w0 w0Var2 = (w0) iVar3;
                    f2.append(w0Var2, ((C) w0Var2).c(f2.f2107a));
                }
                return f2;
        }
    }
}
