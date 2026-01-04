package v0;

import java.io.File;
import java.io.IOException;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final d f7171a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean[] f7172b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7173c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ e f7174d;

    public c(e eVar, d dVar) {
        boolean[] zArr;
        this.f7174d = eVar;
        this.f7171a = dVar;
        if (dVar.f7179e) {
            zArr = null;
        } else {
            zArr = new boolean[eVar.f7188g];
        }
        this.f7172b = zArr;
    }

    public final File a(int i2) {
        File file;
        synchronized (this.f7174d) {
            try {
                d dVar = this.f7171a;
                if (dVar.f7180f == this) {
                    if (!dVar.f7179e) {
                        this.f7172b[i2] = true;
                    }
                    file = dVar.f7178d[i2];
                    this.f7174d.f7182a.mkdirs();
                } else {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public void abort() {
        e.a(this.f7174d, this, false);
    }

    public void abortUnlessCommitted() {
        if (!this.f7173c) {
            try {
                abort();
            } catch (IOException unused) {
            }
        }
    }

    public void commit() {
        e.a(this.f7174d, this, true);
        this.f7173c = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0022 A[SYNTHETIC, Splitter:B:15:0x0022] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void set(int r4, java.lang.String r5) {
        /*
            r3 = this;
            r0 = 0
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch:{ all -> 0x001d }
            java.io.File r4 = r3.a(r4)     // Catch:{ all -> 0x001d }
            r1.<init>(r4)     // Catch:{ all -> 0x001d }
            java.io.OutputStreamWriter r4 = new java.io.OutputStreamWriter     // Catch:{ all -> 0x001d }
            java.nio.charset.Charset r2 = v0.h.f7202b     // Catch:{ all -> 0x001d }
            r4.<init>(r1, r2)     // Catch:{ all -> 0x001d }
            r4.write(r5)     // Catch:{ all -> 0x001a }
            r4.close()     // Catch:{ RuntimeException -> 0x0018, Exception -> 0x0017 }
        L_0x0017:
            return
        L_0x0018:
            r4 = move-exception
            throw r4
        L_0x001a:
            r5 = move-exception
            r0 = r4
            goto L_0x001e
        L_0x001d:
            r5 = move-exception
        L_0x001e:
            java.nio.charset.Charset r4 = v0.h.f7201a
            if (r0 == 0) goto L_0x0028
            r0.close()     // Catch:{ RuntimeException -> 0x0026, Exception -> 0x0028 }
            goto L_0x0028
        L_0x0026:
            r4 = move-exception
            throw r4
        L_0x0028:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.c.set(int, java.lang.String):void");
    }
}
