package p;

import java.util.Iterator;
import p.C0632f;

/* renamed from: p.e  reason: case insensitive filesystem */
public abstract class C0631e extends C0632f.a implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public C0629c f6530a;

    /* renamed from: b  reason: collision with root package name */
    public C0629c f6531b;

    public abstract C0629c a(C0629c cVar);

    public abstract C0629c b(C0629c cVar);

    public final boolean hasNext() {
        if (this.f6531b != null) {
            return true;
        }
        return false;
    }

    public final Object next() {
        C0629c cVar;
        C0629c cVar2 = this.f6531b;
        C0629c cVar3 = this.f6530a;
        if (cVar2 == cVar3 || cVar3 == null) {
            cVar = null;
        } else {
            cVar = b(cVar2);
        }
        this.f6531b = cVar;
        return cVar2;
    }

    public void supportRemove(C0629c cVar) {
        C0629c cVar2 = null;
        if (this.f6530a == cVar && cVar == this.f6531b) {
            this.f6531b = null;
            this.f6530a = null;
        }
        C0629c cVar3 = this.f6530a;
        if (cVar3 == cVar) {
            this.f6530a = a(cVar3);
        }
        C0629c cVar4 = this.f6531b;
        if (cVar4 == cVar) {
            C0629c cVar5 = this.f6530a;
            if (!(cVar4 == cVar5 || cVar5 == null)) {
                cVar2 = b(cVar4);
            }
            this.f6531b = cVar2;
        }
    }
}
