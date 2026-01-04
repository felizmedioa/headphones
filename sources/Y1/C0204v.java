package Y1;

import I1.i;
import I1.k;
import P1.p;
import Q1.m;

/* renamed from: Y1.v  reason: case insensitive filesystem */
public final class C0204v extends m implements p {

    /* renamed from: c  reason: collision with root package name */
    public static final C0204v f2016c = new C0204v(2, 0);

    /* renamed from: d  reason: collision with root package name */
    public static final C0204v f2017d = new C0204v(2, 1);

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2018b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0204v(int i2, int i3) {
        super(i2);
        this.f2018b = i3;
    }

    public final Object f(Object obj, Object obj2) {
        switch (this.f2018b) {
            case 0:
                return ((k) obj).g((i) obj2);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                i iVar = (i) obj2;
                return bool;
            default:
                return ((k) obj).g((i) obj2);
        }
    }
}
