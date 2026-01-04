package W1;

import F1.j;
import F1.m;
import I1.k;
import I1.l;
import K1.f;
import R1.a;
import Y1.C0199p;
import Y1.o0;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class e extends f implements Iterator, I1.e, a {

    /* renamed from: a  reason: collision with root package name */
    public int f1831a;

    /* renamed from: b  reason: collision with root package name */
    public C0199p f1832b;

    /* renamed from: c  reason: collision with root package name */
    public I1.e f1833c;

    public final void a(C0199p pVar, o0 o0Var) {
        this.f1832b = pVar;
        this.f1831a = 3;
        this.f1833c = o0Var;
        f.probeCoroutineSuspended(o0Var);
    }

    public final RuntimeException b() {
        int i2 = this.f1831a;
        if (i2 == 4) {
            return new NoSuchElementException();
        }
        if (i2 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f1831a);
    }

    public final k e() {
        return l.f1126a;
    }

    public final boolean hasNext() {
        int i2;
        while (true) {
            i2 = this.f1831a;
            if (i2 != 0) {
                break;
            }
            this.f1831a = 5;
            I1.e eVar = this.f1833c;
            Q1.l.checkNotNull(eVar);
            this.f1833c = null;
            int i3 = j.f937a;
            eVar.resumeWith(m.f942c);
        }
        if (i2 == 1) {
            Q1.l.checkNotNull((Object) null);
            throw null;
        } else if (i2 == 2 || i2 == 3) {
            return true;
        } else {
            if (i2 == 4) {
                return false;
            }
            throw b();
        }
    }

    public final Object next() {
        int i2 = this.f1831a;
        if (i2 == 0 || i2 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        } else if (i2 == 2) {
            this.f1831a = 1;
            Q1.l.checkNotNull((Object) null);
            throw null;
        } else if (i2 == 3) {
            this.f1831a = 0;
            C0199p pVar = this.f1832b;
            this.f1832b = null;
            return pVar;
        } else {
            throw b();
        }
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void resumeWith(Object obj) {
        F1.k.throwOnFailure(obj);
        this.f1831a = 4;
    }

    public final void setNextStep(I1.e eVar) {
        this.f1833c = eVar;
    }
}
