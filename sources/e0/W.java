package E0;

import A0.b;
import x0.C0785c;

public class W implements C0785c {

    /* renamed from: a  reason: collision with root package name */
    public final b f853a;

    public W(b bVar) {
        this.f853a = bVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0040 A[Catch:{ all -> 0x0036 }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0047 A[SYNTHETIC, Splitter:B:24:0x0047] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0050 A[SYNTHETIC, Splitter:B:29:0x0050] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(java.lang.Object r6, java.io.File r7, x0.k r8) {
        /*
            r5 = this;
            java.io.InputStream r6 = (java.io.InputStream) r6
            java.lang.String r8 = "StreamEncoder"
            A0.b r0 = r5.f853a
            r1 = r0
            A0.l r1 = (A0.l) r1
            r2 = 65536(0x10000, float:9.18355E-41)
            java.lang.Class<byte[]> r3 = byte[].class
            java.lang.Object r1 = r1.c(r2, r3)
            byte[] r1 = (byte[]) r1
            r2 = 0
            r3 = 0
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x0038 }
            r4.<init>(r7)     // Catch:{ IOException -> 0x0038 }
        L_0x001a:
            int r7 = r6.read(r1)     // Catch:{ IOException -> 0x0028, all -> 0x0025 }
            r3 = -1
            if (r7 == r3) goto L_0x002b
            r4.write(r1, r2, r7)     // Catch:{ IOException -> 0x0028, all -> 0x0025 }
            goto L_0x001a
        L_0x0025:
            r6 = move-exception
            r3 = r4
            goto L_0x004e
        L_0x0028:
            r6 = move-exception
            r3 = r4
            goto L_0x0039
        L_0x002b:
            r4.close()     // Catch:{ IOException -> 0x0028, all -> 0x0025 }
            r4.close()     // Catch:{ IOException -> 0x0031 }
        L_0x0031:
            r0.put(r1)
            r2 = 1
            goto L_0x004d
        L_0x0036:
            r6 = move-exception
            goto L_0x004e
        L_0x0038:
            r6 = move-exception
        L_0x0039:
            r7 = 3
            boolean r7 = android.util.Log.isLoggable(r8, r7)     // Catch:{ all -> 0x0036 }
            if (r7 == 0) goto L_0x0045
            java.lang.String r7 = "Failed to encode data onto the OutputStream"
            android.util.Log.d(r8, r7, r6)     // Catch:{ all -> 0x0036 }
        L_0x0045:
            if (r3 == 0) goto L_0x004a
            r3.close()     // Catch:{ IOException -> 0x004a }
        L_0x004a:
            r0.put(r1)
        L_0x004d:
            return r2
        L_0x004e:
            if (r3 == 0) goto L_0x0053
            r3.close()     // Catch:{ IOException -> 0x0053 }
        L_0x0053:
            r0.put(r1)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: E0.W.a(java.lang.Object, java.io.File, x0.k):boolean");
    }
}
