package H0;

import A0.b;
import java.io.InputStream;
import x0.k;
import x0.m;

public class I implements m {

    /* renamed from: a  reason: collision with root package name */
    public final C0114q f1038a;

    /* renamed from: b  reason: collision with root package name */
    public final b f1039b;

    public I(C0114q qVar, b bVar) {
        this.f1038a = qVar;
        this.f1039b = bVar;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r0v7, types: [java.io.InputStream] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final z0.C0831I a(java.lang.Object r10, int r11, int r12, x0.k r13) {
        /*
            r9 = this;
            java.io.InputStream r10 = (java.io.InputStream) r10
            boolean r0 = r10 instanceof H0.F
            if (r0 == 0) goto L_0x000b
            H0.F r10 = (H0.F) r10
            r0 = 0
            r1 = 0
            goto L_0x0015
        L_0x000b:
            H0.F r0 = new H0.F
            A0.b r1 = r9.f1039b
            r0.<init>(r10, r1)
            r10 = 1
            r10 = r0
            r1 = 1
        L_0x0015:
            java.util.ArrayDeque r2 = T0.f.f1728c
            monitor-enter(r2)
            java.lang.Object r0 = r2.poll()     // Catch:{ all -> 0x0059 }
            T0.f r0 = (T0.f) r0     // Catch:{ all -> 0x0059 }
            monitor-exit(r2)     // Catch:{ all -> 0x0059 }
            if (r0 != 0) goto L_0x0026
            T0.f r0 = new T0.f
            r0.<init>()
        L_0x0026:
            r2 = r0
            r2.f1729a = r10
            T0.o r0 = new T0.o
            r0.<init>(r2)
            H0.H r8 = new H0.H
            r8.<init>(r10, r2)
            H0.q r3 = r9.f1038a     // Catch:{ all -> 0x004e }
            H0.y r4 = new H0.y     // Catch:{ all -> 0x004e }
            java.util.List r5 = r3.f1085d     // Catch:{ all -> 0x004e }
            A0.b r6 = r3.f1084c     // Catch:{ all -> 0x004e }
            r4.<init>(r0, r5, r6)     // Catch:{ all -> 0x004e }
            r5 = r11
            r6 = r12
            r7 = r13
            H0.e r11 = r3.a(r4, r5, r6, r7, r8)     // Catch:{ all -> 0x004e }
            r2.release()
            if (r1 == 0) goto L_0x004d
            r10.release()
        L_0x004d:
            return r11
        L_0x004e:
            r0 = move-exception
            r11 = r0
            r2.release()
            if (r1 == 0) goto L_0x0058
            r10.release()
        L_0x0058:
            throw r11
        L_0x0059:
            r0 = move-exception
            r10 = r0
            monitor-exit(r2)     // Catch:{ all -> 0x0059 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.I.a(java.lang.Object, int, int, x0.k):z0.I");
    }

    public final boolean b(Object obj, k kVar) {
        InputStream inputStream = (InputStream) obj;
        this.f1038a.getClass();
        return true;
    }
}
