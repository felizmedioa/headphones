package p;

import java.util.Iterator;
import p.C0632f;

/* renamed from: p.d  reason: case insensitive filesystem */
public final class C0630d extends C0632f.a implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public C0629c f6527a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6528b = true;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0632f f6529c;

    public C0630d(C0632f fVar) {
        this.f6529c = fVar;
    }

    public final boolean hasNext() {
        if (!this.f6528b) {
            C0629c cVar = this.f6527a;
            if (cVar == null || cVar.f6525c == null) {
                return false;
            }
            return true;
        } else if (this.f6529c.f6532a != null) {
            return true;
        } else {
            return false;
        }
    }

    public final Object next() {
        C0629c cVar;
        if (this.f6528b) {
            this.f6528b = false;
            this.f6527a = this.f6529c.f6532a;
        } else {
            C0629c cVar2 = this.f6527a;
            if (cVar2 != null) {
                cVar = cVar2.f6525c;
            } else {
                cVar = null;
            }
            this.f6527a = cVar;
        }
        return this.f6527a;
    }

    public final void supportRemove(C0629c cVar) {
        boolean z2;
        C0629c cVar2 = this.f6527a;
        if (cVar == cVar2) {
            C0629c cVar3 = cVar2.f6526d;
            this.f6527a = cVar3;
            if (cVar3 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f6528b = z2;
        }
    }
}
