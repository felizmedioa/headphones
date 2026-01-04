package H0;

import A0.b;
import T0.q;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.util.List;

public final class z implements A {

    /* renamed from: a  reason: collision with root package name */
    public final b f1104a;

    /* renamed from: b  reason: collision with root package name */
    public final List f1105b;

    /* renamed from: c  reason: collision with root package name */
    public final ParcelFileDescriptorRewinder f1106c;

    public z(ParcelFileDescriptor parcelFileDescriptor, List list, b bVar) {
        q.b(bVar, "Argument must not be null");
        this.f1104a = bVar;
        q.b(list, "Argument must not be null");
        this.f1105b = list;
        this.f1106c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
    }

    public final Bitmap a(BitmapFactory.Options options) {
        return BitmapFactory.decodeFileDescriptor(this.f1106c.b().getFileDescriptor(), (Rect) null, options);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.bumptech.glide.load.ImageHeaderParser$ImageType b() {
        /*
            r10 = this;
            com.bumptech.glide.load.data.ParcelFileDescriptorRewinder r0 = r10.f1106c
            A0.b r1 = r10.f1104a
            java.util.List r2 = r10.f1105b
            int r3 = r2.size()
            r4 = 0
        L_0x000b:
            if (r4 >= r3) goto L_0x0045
            java.lang.Object r5 = r2.get(r4)
            x0.f r5 = (x0.C0788f) r5
            r6 = 0
            H0.F r7 = new H0.F     // Catch:{ all -> 0x003b }
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ all -> 0x003b }
            android.os.ParcelFileDescriptor r9 = r0.b()     // Catch:{ all -> 0x003b }
            java.io.FileDescriptor r9 = r9.getFileDescriptor()     // Catch:{ all -> 0x003b }
            r8.<init>(r9)     // Catch:{ all -> 0x003b }
            r7.<init>(r8, r1)     // Catch:{ all -> 0x003b }
            com.bumptech.glide.load.ImageHeaderParser$ImageType r5 = r5.c(r7)     // Catch:{ all -> 0x0038 }
            r7.release()
            r0.b()
            com.bumptech.glide.load.ImageHeaderParser$ImageType r6 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN
            if (r5 == r6) goto L_0x0035
            return r5
        L_0x0035:
            int r4 = r4 + 1
            goto L_0x000b
        L_0x0038:
            r1 = move-exception
            r6 = r7
            goto L_0x003c
        L_0x003b:
            r1 = move-exception
        L_0x003c:
            if (r6 == 0) goto L_0x0041
            r6.release()
        L_0x0041:
            r0.b()
            throw r1
        L_0x0045:
            com.bumptech.glide.load.ImageHeaderParser$ImageType r0 = com.bumptech.glide.load.ImageHeaderParser$ImageType.UNKNOWN
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.z.b():com.bumptech.glide.load.ImageHeaderParser$ImageType");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c() {
        /*
            r11 = this;
            com.bumptech.glide.load.data.ParcelFileDescriptorRewinder r0 = r11.f1106c
            A0.b r1 = r11.f1104a
            java.util.List r2 = r11.f1105b
            int r3 = r2.size()
            r4 = 0
        L_0x000b:
            r5 = -1
            if (r4 >= r3) goto L_0x0044
            java.lang.Object r6 = r2.get(r4)
            x0.f r6 = (x0.C0788f) r6
            r7 = 0
            H0.F r8 = new H0.F     // Catch:{ all -> 0x003a }
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch:{ all -> 0x003a }
            android.os.ParcelFileDescriptor r10 = r0.b()     // Catch:{ all -> 0x003a }
            java.io.FileDescriptor r10 = r10.getFileDescriptor()     // Catch:{ all -> 0x003a }
            r9.<init>(r10)     // Catch:{ all -> 0x003a }
            r8.<init>(r9, r1)     // Catch:{ all -> 0x003a }
            int r6 = r6.b(r8, r1)     // Catch:{ all -> 0x0037 }
            r8.release()
            r0.b()
            if (r6 == r5) goto L_0x0034
            return r6
        L_0x0034:
            int r4 = r4 + 1
            goto L_0x000b
        L_0x0037:
            r1 = move-exception
            r7 = r8
            goto L_0x003b
        L_0x003a:
            r1 = move-exception
        L_0x003b:
            if (r7 == 0) goto L_0x0040
            r7.release()
        L_0x0040:
            r0.b()
            throw r1
        L_0x0044:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.z.c():int");
    }

    public void stopGrowingBuffers() {
    }
}
