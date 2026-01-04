package H0;

import java.nio.ByteBuffer;
import x0.k;
import x0.m;
import z0.C0831I;

/* renamed from: H0.g  reason: case insensitive filesystem */
public class C0104g implements m {

    /* renamed from: a  reason: collision with root package name */
    public final C0114q f1063a;

    public C0104g(C0114q qVar) {
        this.f1063a = qVar;
    }

    public final C0831I a(Object obj, int i2, int i3, k kVar) {
        C0114q qVar = this.f1063a;
        return qVar.a(new C0120x((ByteBuffer) obj, qVar.f1085d, qVar.f1084c), i2, i3, kVar, C0114q.f1080k);
    }

    public final boolean b(Object obj, k kVar) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        this.f1063a.getClass();
        return true;
    }
}
