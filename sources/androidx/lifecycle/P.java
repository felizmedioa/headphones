package androidx.lifecycle;

import B0.s;
import Q1.l;
import android.os.Bundle;
import androidx.lifecycle.N;
import androidx.lifecycle.X;
import i0.d;
import i0.e;
import i0.f;
import i0.g;
import java.util.Arrays;
import n0.C0597b;
import n0.C0599d;

public abstract class P {

    /* renamed from: a  reason: collision with root package name */
    public static final s f3438a = new s(10);

    /* renamed from: b  reason: collision with root package name */
    public static final s f3439b = new s(11);

    /* renamed from: c  reason: collision with root package name */
    public static final s f3440c = new s(9);

    public static final N a(f fVar) {
        Q q2;
        Bundle bundle;
        l.checkNotNullParameter(fVar, "<this>");
        C0599d dVar = (C0599d) fVar.a(f3438a);
        if (dVar != null) {
            b0 b0Var = (b0) fVar.a(f3439b);
            if (b0Var != null) {
                Bundle bundle2 = (Bundle) fVar.a(f3440c);
                String str = (String) fVar.a(X.b.f3472c);
                if (str != null) {
                    l.checkNotNullParameter(dVar, "<this>");
                    C0597b b3 = dVar.getSavedStateRegistry().b();
                    if (b3 instanceof Q) {
                        q2 = (Q) b3;
                    } else {
                        q2 = null;
                    }
                    if (q2 != null) {
                        S b4 = b(b0Var);
                        N n2 = (N) b4.f3447d.get(str);
                        if (n2 != null) {
                            return n2;
                        }
                        N.a aVar = N.f3430f;
                        l.checkNotNullParameter(str, "key");
                        q2.performRestore();
                        Bundle bundle3 = q2.f3443c;
                        if (bundle3 != null) {
                            bundle = bundle3.getBundle(str);
                        } else {
                            bundle = null;
                        }
                        Bundle bundle4 = q2.f3443c;
                        if (bundle4 != null) {
                            bundle4.remove(str);
                        }
                        Bundle bundle5 = q2.f3443c;
                        if (bundle5 != null && bundle5.isEmpty()) {
                            q2.f3443c = null;
                        }
                        aVar.getClass();
                        N a3 = N.a.a(bundle, bundle2);
                        b4.f3447d.put(str, a3);
                        return a3;
                    }
                    throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    public static final S b(b0 b0Var) {
        l.checkNotNullParameter(b0Var, "<this>");
        e eVar = new e();
        Q1.s.f1510a.getClass();
        Class<S> cls = S.class;
        eVar.addInitializer(new Q1.e(cls), O.f3437b);
        g[] gVarArr = (g[]) eVar.f5563a.toArray(new g[0]);
        return (S) new X(b0Var, (Y) new d((g[]) Arrays.copyOf(gVarArr, gVarArr.length))).a(cls, "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final <T extends C0599d & b0> void enableSavedStateHandles(T t2) {
        l.checkNotNullParameter(t2, "<this>");
        C0301p a3 = t2.getLifecycle().a();
        if (a3 != C0301p.f3485b && a3 != C0301p.f3486c) {
            throw new IllegalArgumentException("Failed requirement.");
        } else if (t2.getSavedStateRegistry().b() == null) {
            Q q2 = new Q(t2.getSavedStateRegistry(), (b0) t2);
            t2.getSavedStateRegistry().registerSavedStateProvider("androidx.lifecycle.internal.SavedStateHandlesProvider", q2);
            t2.getLifecycle().addObserver(new SavedStateHandleAttacher(q2));
        }
    }
}
