package androidx.lifecycle;

import Q1.l;
import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.X;
import androidx.savedstate.a;
import i0.f;
import java.lang.reflect.Constructor;
import n0.C0599d;

public final class T extends X.c implements Y {

    /* renamed from: a  reason: collision with root package name */
    public final Application f3452a;

    /* renamed from: b  reason: collision with root package name */
    public final X.a f3453b;

    /* renamed from: c  reason: collision with root package name */
    public final Bundle f3454c;

    /* renamed from: d  reason: collision with root package name */
    public final C0302q f3455d;

    /* renamed from: e  reason: collision with root package name */
    public final a f3456e;

    public T() {
        this.f3453b = new X.a();
    }

    public final V a(Class cls) {
        l.checkNotNullParameter(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return c(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public final V b(Class cls, f fVar) {
        Constructor constructor;
        l.checkNotNullParameter(cls, "modelClass");
        l.checkNotNullParameter(fVar, "extras");
        String str = (String) fVar.a(X.b.f3472c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        } else if (fVar.a(P.f3438a) != null && fVar.a(P.f3439b) != null) {
            Application application = (Application) fVar.a(X.a.f3468g);
            boolean isAssignableFrom = C0286a.class.isAssignableFrom(cls);
            if (!isAssignableFrom || application == null) {
                constructor = U.a(cls, U.f3458b);
            } else {
                constructor = U.a(cls, U.f3457a);
            }
            if (constructor == null) {
                return this.f3453b.b(cls, fVar);
            }
            if (!isAssignableFrom || application == null) {
                return U.b(cls, constructor, P.a(fVar));
            }
            return U.b(cls, constructor, application, P.a(fVar));
        } else if (this.f3455d != null) {
            return c(cls, str);
        } else {
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: androidx.lifecycle.SavedStateHandleController} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: androidx.lifecycle.SavedStateHandleController} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: androidx.lifecycle.SavedStateHandleController} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final androidx.lifecycle.V c(java.lang.Class r10, java.lang.String r11) {
        /*
            r9 = this;
            r0 = 1
            r1 = 0
            java.lang.String r2 = "key"
            Q1.l.checkNotNullParameter(r11, r2)
            java.lang.String r2 = "modelClass"
            Q1.l.checkNotNullParameter(r10, r2)
            androidx.lifecycle.q r2 = r9.f3455d
            if (r2 == 0) goto L_0x00de
            java.lang.Class<androidx.lifecycle.a> r3 = androidx.lifecycle.C0286a.class
            boolean r3 = r3.isAssignableFrom(r10)
            if (r3 == 0) goto L_0x0023
            android.app.Application r4 = r9.f3452a
            if (r4 == 0) goto L_0x0023
            java.util.List r4 = androidx.lifecycle.U.f3457a
            java.lang.reflect.Constructor r4 = androidx.lifecycle.U.a(r10, r4)
            goto L_0x0029
        L_0x0023:
            java.util.List r4 = androidx.lifecycle.U.f3458b
            java.lang.reflect.Constructor r4 = androidx.lifecycle.U.a(r10, r4)
        L_0x0029:
            if (r4 != 0) goto L_0x0051
            android.app.Application r11 = r9.f3452a
            if (r11 == 0) goto L_0x0036
            androidx.lifecycle.X$a r11 = r9.f3453b
            androidx.lifecycle.V r10 = r11.a(r10)
            return r10
        L_0x0036:
            androidx.lifecycle.X$b$a r11 = androidx.lifecycle.X.b.f3470a
            r11.getClass()
            androidx.lifecycle.X$b r11 = androidx.lifecycle.X.b.f3471b
            if (r11 != 0) goto L_0x0047
            androidx.lifecycle.X$b r11 = new androidx.lifecycle.X$b
            r11.<init>()
            androidx.lifecycle.X.b.f3471b = r11
        L_0x0047:
            androidx.lifecycle.X$b r11 = androidx.lifecycle.X.b.f3471b
            Q1.l.checkNotNull(r11)
            androidx.lifecycle.V r10 = r11.a(r10)
            return r10
        L_0x0051:
            androidx.savedstate.a r5 = r9.f3456e
            Q1.l.checkNotNull(r5)
            android.os.Bundle r6 = r9.f3454c
            java.lang.String r7 = "registry"
            Q1.l.checkNotNullParameter(r5, r7)
            java.lang.String r7 = "lifecycle"
            Q1.l.checkNotNullParameter(r2, r7)
            Q1.l.checkNotNull(r11)
            android.os.Bundle r7 = r5.a(r11)
            androidx.lifecycle.N$a r8 = androidx.lifecycle.N.f3430f
            r8.getClass()
            androidx.lifecycle.N r6 = androidx.lifecycle.N.a.a(r7, r6)
            androidx.lifecycle.SavedStateHandleController r7 = new androidx.lifecycle.SavedStateHandleController
            r7.<init>(r11, r6)
            r7.attachToLifecycle(r5, r2)
            androidx.lifecycle.p r11 = r2.a()
            androidx.lifecycle.p r6 = androidx.lifecycle.C0301p.f3485b
            if (r11 == r6) goto L_0x0094
            androidx.lifecycle.p r6 = androidx.lifecycle.C0301p.f3487d
            boolean r11 = r11.a(r6)
            if (r11 == 0) goto L_0x008b
            goto L_0x0094
        L_0x008b:
            androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1 r11 = new androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
            r11.<init>(r5, r2)
            r2.addObserver(r11)
            goto L_0x0099
        L_0x0094:
            java.lang.Class<androidx.lifecycle.k> r11 = androidx.lifecycle.C0296k.class
            r5.runOnNextRecreation(r11)
        L_0x0099:
            if (r3 == 0) goto L_0x00b0
            android.app.Application r11 = r9.f3452a
            if (r11 == 0) goto L_0x00b0
            Q1.l.checkNotNull(r11)
            androidx.lifecycle.N r2 = r7.f3450b
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r1] = r11
            r3[r0] = r2
            androidx.lifecycle.V r10 = androidx.lifecycle.U.b(r10, r4, r3)
            goto L_0x00ba
        L_0x00b0:
            androidx.lifecycle.N r11 = r7.f3450b
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r1] = r11
            androidx.lifecycle.V r10 = androidx.lifecycle.U.b(r10, r4, r0)
        L_0x00ba:
            java.lang.String r11 = "androidx.lifecycle.savedstate.vm.tag"
            java.util.HashMap r0 = r10.f3459a
            monitor-enter(r0)
            java.util.HashMap r1 = r10.f3459a     // Catch:{ all -> 0x00cd }
            java.lang.Object r1 = r1.get(r11)     // Catch:{ all -> 0x00cd }
            if (r1 != 0) goto L_0x00cf
            java.util.HashMap r2 = r10.f3459a     // Catch:{ all -> 0x00cd }
            r2.put(r11, r7)     // Catch:{ all -> 0x00cd }
            goto L_0x00cf
        L_0x00cd:
            r10 = move-exception
            goto L_0x00dc
        L_0x00cf:
            monitor-exit(r0)     // Catch:{ all -> 0x00cd }
            if (r1 != 0) goto L_0x00d3
            goto L_0x00d4
        L_0x00d3:
            r7 = r1
        L_0x00d4:
            boolean r11 = r10.f3461c
            if (r11 == 0) goto L_0x00db
            androidx.lifecycle.V.a(r7)
        L_0x00db:
            return r10
        L_0x00dc:
            monitor-exit(r0)     // Catch:{ all -> 0x00cd }
            throw r10
        L_0x00de:
            java.lang.UnsupportedOperationException r10 = new java.lang.UnsupportedOperationException
            java.lang.String r11 = "SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras)."
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.T.c(java.lang.Class, java.lang.String):androidx.lifecycle.V");
    }

    public void onRequery(V v2) {
        l.checkNotNullParameter(v2, "viewModel");
        C0302q qVar = this.f3455d;
        if (qVar != null) {
            a aVar = this.f3456e;
            l.checkNotNull(aVar);
            l.checkNotNull(qVar);
            C0297l.attachHandleIfNeeded(v2, aVar, qVar);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public T(Application application, C0599d dVar) {
        this(application, dVar, (Bundle) null);
        l.checkNotNullParameter(dVar, "owner");
    }

    @SuppressLint({"LambdaLast"})
    public T(Application application, C0599d dVar, Bundle bundle) {
        X.a aVar;
        l.checkNotNullParameter(dVar, "owner");
        this.f3456e = dVar.getSavedStateRegistry();
        this.f3455d = dVar.getLifecycle();
        this.f3454c = bundle;
        this.f3452a = application;
        if (application != null) {
            X.a.f3466e.getClass();
            l.checkNotNullParameter(application, "application");
            if (X.a.f3467f == null) {
                X.a.f3467f = new X.a(application);
            }
            aVar = X.a.f3467f;
            l.checkNotNull(aVar);
        } else {
            aVar = new X.a();
        }
        this.f3453b = aVar;
    }
}
