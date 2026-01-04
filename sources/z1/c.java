package Z1;

import F1.m;
import I1.k;
import Q1.g;
import Q1.l;
import Y1.C0192i;
import Y1.C0193j;
import Y1.O;
import Y1.i0;
import a2.s;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

public final class c extends e {
    private volatile c _immediate;

    /* renamed from: c  reason: collision with root package name */
    public final Handler f2062c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2063d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2064e;

    /* renamed from: f  reason: collision with root package name */
    public final c f2065f;

    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ C0192i f2066a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c f2067b;

        public a(C0192i iVar, c cVar) {
            this.f2066a = iVar;
            this.f2067b = cVar;
        }

        public final void run() {
            this.f2066a.resumeUndispatched(this.f2067b, m.f942c);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(Handler handler, String str, boolean z2) {
        super((g) null);
        c cVar = null;
        this.f2062c = handler;
        this.f2063d = str;
        this.f2064e = z2;
        this._immediate = z2 ? this : cVar;
        c cVar2 = this._immediate;
        if (cVar2 == null) {
            cVar2 = new c(handler, str, true);
            this._immediate = cVar2;
        }
        this.f2065f = cVar2;
    }

    public final boolean c() {
        if (!this.f2064e || !l.a(Looper.myLooper(), this.f2062c.getLooper())) {
            return true;
        }
        return false;
    }

    public final void d(k kVar, Runnable runnable) {
        i0.cancel(kVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        O.f1947b.dispatch(kVar, runnable);
    }

    public void dispatch(k kVar, Runnable runnable) {
        if (!this.f2062c.post(runnable)) {
            d(kVar, runnable);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c) || ((c) obj).f2062c != this.f2062c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f2062c);
    }

    public void scheduleResumeAfterDelay(long j2, C0192i iVar) {
        a aVar = new a(iVar, this);
        if (j2 > 4611686018427387903L) {
            j2 = 4611686018427387903L;
        }
        if (this.f2062c.postDelayed(aVar, j2)) {
            iVar.invokeOnCancellation(new d(this, aVar));
        } else {
            d(((C0193j) iVar).f1977e, aVar);
        }
    }

    public final String toString() {
        String str;
        c cVar;
        c2.c cVar2 = O.f1946a;
        c cVar3 = s.f2146a;
        if (this == cVar3) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar3.f2065f;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            if (this == cVar) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str != null) {
            return str;
        }
        String str2 = this.f2063d;
        if (str2 == null) {
            str2 = this.f2062c.toString();
        }
        if (this.f2064e) {
            return I.c.k(str2, ".immediate");
        }
        return str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Handler handler, String str, int i2, g gVar) {
        this(handler, (i2 & 2) != 0 ? null : str);
    }

    public c(Handler handler, String str) {
        this(handler, str, false);
    }
}
