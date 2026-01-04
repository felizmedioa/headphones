package a2;

import I1.k;
import Q1.g;
import Y1.C0192i;
import Y1.K;
import Y1.q0;

public final class t extends q0 implements K {

    /* renamed from: c  reason: collision with root package name */
    public final Throwable f2147c;

    /* renamed from: d  reason: collision with root package name */
    public final String f2148d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(Throwable th, String str, int i2, g gVar) {
        this(th, (i2 & 2) != 0 ? null : str);
    }

    public final boolean c() {
        d();
        throw null;
    }

    public final void d() {
        String str;
        Throwable th = this.f2147c;
        if (th != null) {
            String str2 = this.f2148d;
            if (str2 == null || (str = ". ".concat(str2)) == null) {
                str = "";
            }
            throw new IllegalStateException("Module with the Main dispatcher had failed to initialize".concat(str), th);
        }
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public void dispatch(k kVar, Runnable runnable) {
        d();
        throw null;
    }

    public void scheduleResumeAfterDelay(long j2, C0192i iVar) {
        d();
        throw null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dispatchers.Main[missing");
        Throwable th = this.f2147c;
        if (th != null) {
            str = ", cause=" + th;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(']');
        return sb.toString();
    }

    public t(Throwable th, String str) {
        this.f2147c = th;
        this.f2148d = str;
    }
}
