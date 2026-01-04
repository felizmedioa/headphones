package T0;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReference f1724a = new AtomicReference();

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x002c */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004d A[SYNTHETIC, Splitter:B:29:0x004d] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0054 A[SYNTHETIC, Splitter:B:33:0x0054] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.nio.MappedByteBuffer a(java.io.File r9) {
        /*
            r1 = 0
            long r6 = r9.length()     // Catch:{ all -> 0x0037 }
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 > 0) goto L_0x0043
            r2 = 0
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x003b
            java.io.RandomAccessFile r8 = new java.io.RandomAccessFile     // Catch:{ all -> 0x0037 }
            java.lang.String r0 = "r"
            r8.<init>(r9, r0)     // Catch:{ all -> 0x0037 }
            java.nio.channels.FileChannel r2 = r8.getChannel()     // Catch:{ all -> 0x0034 }
            java.nio.channels.FileChannel$MapMode r3 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch:{ all -> 0x0030 }
            r4 = 0
            java.nio.MappedByteBuffer r9 = r2.map(r3, r4, r6)     // Catch:{ all -> 0x0030 }
            java.nio.MappedByteBuffer r9 = r9.load()     // Catch:{ all -> 0x0030 }
            r2.close()     // Catch:{ IOException -> 0x002c }
        L_0x002c:
            r8.close()     // Catch:{ IOException -> 0x002f }
        L_0x002f:
            return r9
        L_0x0030:
            r0 = move-exception
            r9 = r0
            r1 = r2
            goto L_0x004b
        L_0x0034:
            r0 = move-exception
            r9 = r0
            goto L_0x004b
        L_0x0037:
            r0 = move-exception
            r9 = r0
            r8 = r1
            goto L_0x004b
        L_0x003b:
            java.io.IOException r9 = new java.io.IOException     // Catch:{ all -> 0x0037 }
            java.lang.String r0 = "File unsuitable for memory mapping"
            r9.<init>(r0)     // Catch:{ all -> 0x0037 }
            throw r9     // Catch:{ all -> 0x0037 }
        L_0x0043:
            java.io.IOException r9 = new java.io.IOException     // Catch:{ all -> 0x0037 }
            java.lang.String r0 = "File too large to map into memory"
            r9.<init>(r0)     // Catch:{ all -> 0x0037 }
            throw r9     // Catch:{ all -> 0x0037 }
        L_0x004b:
            if (r1 == 0) goto L_0x0052
            r1.close()     // Catch:{ IOException -> 0x0051 }
            goto L_0x0052
        L_0x0051:
        L_0x0052:
            if (r8 == 0) goto L_0x0057
            r8.close()     // Catch:{ IOException -> 0x0057 }
        L_0x0057:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.c.a(java.io.File):java.nio.MappedByteBuffer");
    }

    public static ByteBuffer b(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        AtomicReference atomicReference = f1724a;
        byte[] bArr = (byte[]) atomicReference.getAndSet((Object) null);
        if (bArr == null) {
            bArr = new byte[16384];
        }
        while (true) {
            int read = inputStream.read(bArr);
            if (read >= 0) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                atomicReference.set(bArr);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return c(ByteBuffer.allocateDirect(byteArray.length).put(byteArray));
            }
        }
    }

    public static ByteBuffer c(ByteBuffer byteBuffer) {
        return (ByteBuffer) byteBuffer.position(0);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:3|4|5|6|7|8|22) */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x001f */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0029 A[SYNTHETIC, Splitter:B:14:0x0029] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0030 A[SYNTHETIC, Splitter:B:18:0x0030] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void toFile(java.nio.ByteBuffer r3, java.io.File r4) {
        /*
            c(r3)
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch:{ all -> 0x0025 }
            java.lang.String r2 = "rw"
            r1.<init>(r4, r2)     // Catch:{ all -> 0x0025 }
            java.nio.channels.FileChannel r0 = r1.getChannel()     // Catch:{ all -> 0x0023 }
            r0.write(r3)     // Catch:{ all -> 0x0023 }
            r3 = 0
            r0.force(r3)     // Catch:{ all -> 0x0023 }
            r0.close()     // Catch:{ all -> 0x0023 }
            r1.close()     // Catch:{ all -> 0x0023 }
            r0.close()     // Catch:{ IOException -> 0x001f }
        L_0x001f:
            r1.close()     // Catch:{ IOException -> 0x0022 }
        L_0x0022:
            return
        L_0x0023:
            r3 = move-exception
            goto L_0x0027
        L_0x0025:
            r3 = move-exception
            r1 = r0
        L_0x0027:
            if (r0 == 0) goto L_0x002e
            r0.close()     // Catch:{ IOException -> 0x002d }
            goto L_0x002e
        L_0x002d:
        L_0x002e:
            if (r1 == 0) goto L_0x0033
            r1.close()     // Catch:{ IOException -> 0x0033 }
        L_0x0033:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.c.toFile(java.nio.ByteBuffer, java.io.File):void");
    }

    public static void toStream(ByteBuffer byteBuffer, OutputStream outputStream) {
        b bVar;
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            bVar = null;
        } else {
            bVar = new b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        }
        if (bVar != null) {
            int i2 = bVar.f1721a;
            outputStream.write((byte[]) bVar.f1723c, i2, bVar.f1722b + i2);
            return;
        }
        AtomicReference atomicReference = f1724a;
        byte[] bArr = (byte[]) atomicReference.getAndSet((Object) null);
        if (bArr == null) {
            bArr = new byte[16384];
        }
        while (byteBuffer.remaining() > 0) {
            int min = Math.min(byteBuffer.remaining(), bArr.length);
            byteBuffer.get(bArr, 0, min);
            outputStream.write(bArr, 0, min);
        }
        atomicReference.set(bArr);
    }
}
