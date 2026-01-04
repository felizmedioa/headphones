package y0;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.c;
import com.bumptech.glide.i;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import x0.C0783a;

/* renamed from: y0.b  reason: case insensitive filesystem */
public final class C0806b implements e {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f7644a;

    /* renamed from: b  reason: collision with root package name */
    public final C0808d f7645b;

    /* renamed from: c  reason: collision with root package name */
    public InputStream f7646c;

    public C0806b(Uri uri, C0808d dVar) {
        this.f7644a = uri;
        this.f7645b = dVar;
    }

    public static C0806b c(Context context, Uri uri, C0807c cVar) {
        return new C0806b(uri, new C0808d(c.a(context).f4151d.b().c(), cVar, c.a(context).f4152e, context.getContentResolver()));
    }

    public final Class a() {
        return InputStream.class;
    }

    public final C0783a b() {
        return C0783a.f7579a;
    }

    public void cleanup() {
        InputStream inputStream = this.f7646c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [java.io.InputStream] */
    /* JADX WARNING: type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARNING: type inference failed for: r5v4 */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0027, code lost:
        if (r6 != null) goto L_0x0029;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0029, code lost:
        r6.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002c, code lost:
        r3 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0048, code lost:
        if (r6 == null) goto L_0x002c;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0039 A[Catch:{ all -> 0x0021 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.InputStream d() {
        /*
            r12 = this;
            java.lang.String r0 = "ThumbStreamOpener"
            android.net.Uri r1 = r12.f7644a
            y0.d r2 = r12.f7645b
            java.lang.String r3 = "Failed to query for thumbnail for Uri: "
            r4 = 3
            r5 = 0
            y0.c r6 = r2.f7647a     // Catch:{ SecurityException -> 0x0031, all -> 0x002e }
            android.database.Cursor r6 = r6.a(r1)     // Catch:{ SecurityException -> 0x0031, all -> 0x002e }
            if (r6 == 0) goto L_0x0027
            boolean r7 = r6.moveToFirst()     // Catch:{ SecurityException -> 0x0025 }
            if (r7 == 0) goto L_0x0027
            r7 = 0
            java.lang.String r3 = r6.getString(r7)     // Catch:{ SecurityException -> 0x0025 }
            r6.close()
            goto L_0x004b
        L_0x0021:
            r0 = move-exception
            r5 = r6
            goto L_0x00e1
        L_0x0025:
            r7 = move-exception
            goto L_0x0033
        L_0x0027:
            if (r6 == 0) goto L_0x002c
        L_0x0029:
            r6.close()
        L_0x002c:
            r3 = r5
            goto L_0x004b
        L_0x002e:
            r0 = move-exception
            goto L_0x00e1
        L_0x0031:
            r7 = move-exception
            r6 = r5
        L_0x0033:
            boolean r8 = android.util.Log.isLoggable(r0, r4)     // Catch:{ all -> 0x0021 }
            if (r8 == 0) goto L_0x0048
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0021 }
            r8.<init>(r3)     // Catch:{ all -> 0x0021 }
            r8.append(r1)     // Catch:{ all -> 0x0021 }
            java.lang.String r3 = r8.toString()     // Catch:{ all -> 0x0021 }
            android.util.Log.d(r0, r3, r7)     // Catch:{ all -> 0x0021 }
        L_0x0048:
            if (r6 == 0) goto L_0x002c
            goto L_0x0029
        L_0x004b:
            boolean r6 = android.text.TextUtils.isEmpty(r3)
            android.content.ContentResolver r7 = r2.f7649c
            if (r6 == 0) goto L_0x0055
        L_0x0053:
            r3 = r5
            goto L_0x0096
        L_0x0055:
            java.io.File r6 = new java.io.File
            r6.<init>(r3)
            boolean r3 = r6.exists()
            if (r3 == 0) goto L_0x0053
            long r8 = r6.length()
            r10 = 0
            int r3 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r3 >= 0) goto L_0x0053
            android.net.Uri r3 = android.net.Uri.fromFile(r6)
            java.io.InputStream r3 = r7.openInputStream(r3)     // Catch:{ NullPointerException -> 0x0073 }
            goto L_0x0096
        L_0x0073:
            r0 = move-exception
            java.io.FileNotFoundException r2 = new java.io.FileNotFoundException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "NPE opening uri: "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = " -> "
            r4.append(r1)
            r4.append(r3)
            java.lang.String r1 = r4.toString()
            r2.<init>(r1)
            java.lang.Throwable r0 = r2.initCause(r0)
            java.io.FileNotFoundException r0 = (java.io.FileNotFoundException) r0
            throw r0
        L_0x0096:
            r6 = -1
            if (r3 == 0) goto L_0x00d7
            java.lang.String r8 = "Failed to open uri: "
            java.io.InputStream r5 = r7.openInputStream(r1)     // Catch:{ IOException -> 0x00b3, NullPointerException -> 0x00b1 }
            java.util.ArrayList r7 = r2.f7650d     // Catch:{ IOException -> 0x00b3, NullPointerException -> 0x00b1 }
            A0.l r2 = r2.f7648b     // Catch:{ IOException -> 0x00b3, NullPointerException -> 0x00b1 }
            int r0 = Y1.H.v(r7, r5, r2)     // Catch:{ IOException -> 0x00b3, NullPointerException -> 0x00b1 }
            if (r5 == 0) goto L_0x00d8
            r5.close()     // Catch:{ IOException -> 0x00ad }
            goto L_0x00d8
        L_0x00ad:
            goto L_0x00d8
        L_0x00af:
            r0 = move-exception
            goto L_0x00d1
        L_0x00b1:
            r2 = move-exception
            goto L_0x00b4
        L_0x00b3:
            r2 = move-exception
        L_0x00b4:
            boolean r4 = android.util.Log.isLoggable(r0, r4)     // Catch:{ all -> 0x00af }
            if (r4 == 0) goto L_0x00c9
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00af }
            r4.<init>(r8)     // Catch:{ all -> 0x00af }
            r4.append(r1)     // Catch:{ all -> 0x00af }
            java.lang.String r1 = r4.toString()     // Catch:{ all -> 0x00af }
            android.util.Log.d(r0, r1, r2)     // Catch:{ all -> 0x00af }
        L_0x00c9:
            if (r5 == 0) goto L_0x00d7
            r5.close()     // Catch:{ IOException -> 0x00cf }
            goto L_0x00d7
        L_0x00cf:
            goto L_0x00d7
        L_0x00d1:
            if (r5 == 0) goto L_0x00d6
            r5.close()     // Catch:{ IOException -> 0x00d6 }
        L_0x00d6:
            throw r0
        L_0x00d7:
            r0 = -1
        L_0x00d8:
            if (r0 == r6) goto L_0x00e0
            com.bumptech.glide.load.data.k r1 = new com.bumptech.glide.load.data.k
            r1.<init>(r3, r0)
            r3 = r1
        L_0x00e0:
            return r3
        L_0x00e1:
            if (r5 == 0) goto L_0x00e6
            r5.close()
        L_0x00e6:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.C0806b.d():java.io.InputStream");
    }

    public void loadData(i iVar, d dVar) {
        try {
            InputStream d3 = d();
            this.f7646c = d3;
            dVar.onDataReady(d3);
        } catch (FileNotFoundException e2) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e2);
            }
            dVar.onLoadFailed(e2);
        }
    }

    public void cancel() {
    }
}
