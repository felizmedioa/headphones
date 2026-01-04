package androidx.lifecycle;

import Q1.g;
import Q1.l;
import android.app.Application;
import i0.C0482a;
import i0.f;
import java.lang.reflect.InvocationTargetException;

public class X {

    /* renamed from: a  reason: collision with root package name */
    public final a0 f3463a;

    /* renamed from: b  reason: collision with root package name */
    public final Y f3464b;

    /* renamed from: c  reason: collision with root package name */
    public final i0.c f3465c;

    public static class b implements Y {

        /* renamed from: a  reason: collision with root package name */
        public static final a f3470a = new a((g) null);

        /* renamed from: b  reason: collision with root package name */
        public static b f3471b;

        /* renamed from: c  reason: collision with root package name */
        public static final Z f3472c = Z.f3473a;

        public static final class a {
            public a(g gVar) {
            }

            public static /* synthetic */ void getInstance$annotations() {
            }
        }

        public V a(Class cls) {
            l.checkNotNullParameter(cls, "modelClass");
            try {
                Object newInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                l.checkNotNullExpressionValue(newInstance, "{\n                modelC…wInstance()\n            }");
                return (V) newInstance;
            } catch (NoSuchMethodException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            } catch (InstantiationException e3) {
                throw new RuntimeException("Cannot create an instance of " + cls, e3);
            } catch (IllegalAccessException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            }
        }

        public V b(Class cls, f fVar) {
            l.checkNotNullParameter(cls, "modelClass");
            l.checkNotNullParameter(fVar, "extras");
            return a(cls);
        }
    }

    public static class c {
        public void onRequery(V v2) {
            l.checkNotNullParameter(v2, "viewModel");
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public X(a0 a0Var, Y y2) {
        this(a0Var, y2, (i0.c) null, 4, (g) null);
        l.checkNotNullParameter(a0Var, "store");
        l.checkNotNullParameter(y2, "factory");
    }

    public final V a(Class cls, String str) {
        V v2;
        c cVar;
        l.checkNotNullParameter(str, "key");
        l.checkNotNullParameter(cls, "modelClass");
        a0 a0Var = this.f3463a;
        a0Var.getClass();
        l.checkNotNullParameter(str, "key");
        V v3 = (V) a0Var.f3474a.get(str);
        boolean isInstance = cls.isInstance(v3);
        Y y2 = this.f3464b;
        if (isInstance) {
            if (y2 instanceof c) {
                cVar = (c) y2;
            } else {
                cVar = null;
            }
            if (cVar != null) {
                l.checkNotNull(v3);
                cVar.onRequery(v3);
            }
            l.checkNotNull(v3, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            return v3;
        }
        f fVar = new f(this.f3465c);
        fVar.set(b.f3472c, str);
        try {
            v2 = y2.b(cls, fVar);
        } catch (AbstractMethodError unused) {
            v2 = y2.a(cls);
        }
        a0Var.put(str, v2);
        return v2;
    }

    public static class a extends b {

        /* renamed from: e  reason: collision with root package name */
        public static final C0008a f3466e = new C0008a((g) null);

        /* renamed from: f  reason: collision with root package name */
        public static a f3467f;

        /* renamed from: g  reason: collision with root package name */
        public static final W f3468g = W.f3462a;

        /* renamed from: d  reason: collision with root package name */
        public final Application f3469d;

        /* renamed from: androidx.lifecycle.X$a$a  reason: collision with other inner class name */
        public static final class C0008a {
            public C0008a(g gVar) {
            }
        }

        public a(Application application, int i2) {
            this.f3469d = application;
        }

        public final V a(Class cls) {
            l.checkNotNullParameter(cls, "modelClass");
            Application application = this.f3469d;
            if (application != null) {
                return c(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        public final V b(Class cls, f fVar) {
            l.checkNotNullParameter(cls, "modelClass");
            l.checkNotNullParameter(fVar, "extras");
            if (this.f3469d != null) {
                return a(cls);
            }
            Application application = (Application) fVar.a(f3468g);
            if (application != null) {
                return c(cls, application);
            }
            if (!C0286a.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }

        public final V c(Class cls, Application application) {
            if (!C0286a.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                V v2 = (V) cls.getConstructor(new Class[]{Application.class}).newInstance(new Object[]{application});
                l.checkNotNullExpressionValue(v2, "{\n                try {\n…          }\n            }");
                return v2;
            } catch (NoSuchMethodException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("Cannot create an instance of " + cls, e3);
            } catch (InstantiationException e4) {
                throw new RuntimeException("Cannot create an instance of " + cls, e4);
            } catch (InvocationTargetException e5) {
                throw new RuntimeException("Cannot create an instance of " + cls, e5);
            }
        }

        public a() {
            this((Application) null, 0);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            l.checkNotNullParameter(application, "application");
        }
    }

    public X(a0 a0Var, Y y2, i0.c cVar) {
        l.checkNotNullParameter(a0Var, "store");
        l.checkNotNullParameter(y2, "factory");
        l.checkNotNullParameter(cVar, "defaultCreationExtras");
        this.f3463a = a0Var;
        this.f3464b = y2;
        this.f3465c = cVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(a0 a0Var, Y y2, i0.c cVar, int i2, g gVar) {
        this(a0Var, y2, (i2 & 4) != 0 ? C0482a.f5560b : cVar);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public X(androidx.lifecycle.b0 r5) {
        /*
            r4 = this;
            java.lang.String r0 = "owner"
            Q1.l.checkNotNullParameter(r5, r0)
            androidx.lifecycle.a0 r1 = r5.getViewModelStore()
            androidx.lifecycle.X$a$a r2 = androidx.lifecycle.X.a.f3466e
            r2.getClass()
            Q1.l.checkNotNullParameter(r5, r0)
            boolean r2 = r5 instanceof androidx.lifecycle.C0295j
            if (r2 == 0) goto L_0x001d
            r3 = r5
            androidx.lifecycle.j r3 = (androidx.lifecycle.C0295j) r3
            androidx.lifecycle.Y r3 = r3.getDefaultViewModelProviderFactory()
            goto L_0x0033
        L_0x001d:
            androidx.lifecycle.X$b$a r3 = androidx.lifecycle.X.b.f3470a
            r3.getClass()
            androidx.lifecycle.X$b r3 = androidx.lifecycle.X.b.f3471b
            if (r3 != 0) goto L_0x002e
            androidx.lifecycle.X$b r3 = new androidx.lifecycle.X$b
            r3.<init>()
            androidx.lifecycle.X.b.f3471b = r3
        L_0x002e:
            androidx.lifecycle.X$b r3 = androidx.lifecycle.X.b.f3471b
            Q1.l.checkNotNull(r3)
        L_0x0033:
            Q1.l.checkNotNullParameter(r5, r0)
            if (r2 == 0) goto L_0x003f
            androidx.lifecycle.j r5 = (androidx.lifecycle.C0295j) r5
            i0.c r5 = r5.getDefaultViewModelCreationExtras()
            goto L_0x0041
        L_0x003f:
            i0.a r5 = i0.C0482a.f5560b
        L_0x0041:
            r4.<init>(r1, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.X.<init>(androidx.lifecycle.b0):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public X(androidx.lifecycle.b0 r3, androidx.lifecycle.Y r4) {
        /*
            r2 = this;
            java.lang.String r0 = "owner"
            Q1.l.checkNotNullParameter(r3, r0)
            java.lang.String r1 = "factory"
            Q1.l.checkNotNullParameter(r4, r1)
            androidx.lifecycle.a0 r1 = r3.getViewModelStore()
            Q1.l.checkNotNullParameter(r3, r0)
            boolean r0 = r3 instanceof androidx.lifecycle.C0295j
            if (r0 == 0) goto L_0x001c
            androidx.lifecycle.j r3 = (androidx.lifecycle.C0295j) r3
            i0.c r3 = r3.getDefaultViewModelCreationExtras()
            goto L_0x001e
        L_0x001c:
            i0.a r3 = i0.C0482a.f5560b
        L_0x001e:
            r2.<init>(r1, r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.X.<init>(androidx.lifecycle.b0, androidx.lifecycle.Y):void");
    }
}
