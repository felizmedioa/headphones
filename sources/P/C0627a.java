package p;

import java.util.HashMap;

/* renamed from: p.a  reason: case insensitive filesystem */
public class C0627a extends C0632f {

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f6521e = new HashMap();

    public final C0629c a(Object obj) {
        return (C0629c) this.f6521e.get(obj);
    }

    public final Object b(Object obj) {
        Object b3 = super.b(obj);
        this.f6521e.remove(obj);
        return b3;
    }
}
