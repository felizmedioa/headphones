package F0;

import E0.K;
import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.i;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.e;
import java.io.FileNotFoundException;
import x0.C0783a;
import x0.k;

public final class h implements e {

    /* renamed from: k  reason: collision with root package name */
    public static final String[] f919k = {"_data"};

    /* renamed from: a  reason: collision with root package name */
    public final Context f920a;

    /* renamed from: b  reason: collision with root package name */
    public final K f921b;

    /* renamed from: c  reason: collision with root package name */
    public final K f922c;

    /* renamed from: d  reason: collision with root package name */
    public final Uri f923d;

    /* renamed from: e  reason: collision with root package name */
    public final int f924e;

    /* renamed from: f  reason: collision with root package name */
    public final int f925f;

    /* renamed from: g  reason: collision with root package name */
    public final k f926g;
    public final Class h;

    /* renamed from: i  reason: collision with root package name */
    public volatile boolean f927i;

    /* renamed from: j  reason: collision with root package name */
    public volatile e f928j;

    public h(Context context, K k2, K k3, Uri uri, int i2, int i3, k kVar, Class cls) {
        this.f920a = context.getApplicationContext();
        this.f921b = k2;
        this.f922c = k3;
        this.f923d = uri;
        this.f924e = i2;
        this.f925f = i3;
        this.f926g = kVar;
        this.h = cls;
    }

    public final Class a() {
        return this.h;
    }

    public final C0783a b() {
        return C0783a.f7579a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0073  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.bumptech.glide.load.data.e c() {
        /*
            r13 = this;
            boolean r0 = android.os.Environment.isExternalStorageLegacy()
            r1 = 0
            android.content.Context r2 = r13.f920a
            x0.k r3 = r13.f926g
            int r4 = r13.f925f
            int r5 = r13.f924e
            if (r0 == 0) goto L_0x0077
            android.net.Uri r7 = r13.f923d
            java.lang.String r0 = "Failed to media store entry for: "
            java.lang.String r12 = "File path was empty in media store for: "
            android.content.ContentResolver r6 = r2.getContentResolver()     // Catch:{ all -> 0x0070 }
            java.lang.String[] r8 = f919k     // Catch:{ all -> 0x0070 }
            r10 = 0
            r11 = 0
            r9 = 0
            android.database.Cursor r2 = r6.query(r7, r8, r9, r10, r11)     // Catch:{ all -> 0x0070 }
            if (r2 == 0) goto L_0x005e
            boolean r6 = r2.moveToFirst()     // Catch:{ all -> 0x0049 }
            if (r6 == 0) goto L_0x005e
            java.lang.String r0 = "_data"
            int r0 = r2.getColumnIndexOrThrow(r0)     // Catch:{ all -> 0x0049 }
            java.lang.String r0 = r2.getString(r0)     // Catch:{ all -> 0x0049 }
            boolean r6 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x0049 }
            if (r6 != 0) goto L_0x004c
            java.io.File r6 = new java.io.File     // Catch:{ all -> 0x0049 }
            r6.<init>(r0)     // Catch:{ all -> 0x0049 }
            r2.close()
            E0.K r0 = r13.f921b
            E0.J r0 = r0.b(r6, r5, r4, r3)
            goto L_0x00a0
        L_0x0049:
            r0 = move-exception
            r1 = r2
            goto L_0x0071
        L_0x004c:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException     // Catch:{ all -> 0x0049 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0049 }
            r1.<init>(r12)     // Catch:{ all -> 0x0049 }
            r1.append(r7)     // Catch:{ all -> 0x0049 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0049 }
            r0.<init>(r1)     // Catch:{ all -> 0x0049 }
            throw r0     // Catch:{ all -> 0x0049 }
        L_0x005e:
            java.io.FileNotFoundException r1 = new java.io.FileNotFoundException     // Catch:{ all -> 0x0049 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0049 }
            r3.<init>(r0)     // Catch:{ all -> 0x0049 }
            r3.append(r7)     // Catch:{ all -> 0x0049 }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x0049 }
            r1.<init>(r0)     // Catch:{ all -> 0x0049 }
            throw r1     // Catch:{ all -> 0x0049 }
        L_0x0070:
            r0 = move-exception
        L_0x0071:
            if (r1 == 0) goto L_0x0076
            r1.close()
        L_0x0076:
            throw r0
        L_0x0077:
            android.net.Uri r0 = r13.f923d
            boolean r6 = Y1.H.B(r0)
            E0.K r7 = r13.f922c
            if (r6 == 0) goto L_0x0092
            java.util.List r6 = r0.getPathSegments()
            java.lang.String r8 = "picker"
            boolean r6 = r6.contains(r8)
            if (r6 == 0) goto L_0x0092
            E0.J r0 = r7.b(r0, r5, r4, r3)
            goto L_0x00a0
        L_0x0092:
            int r2 = r2.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION")
            if (r2 != 0) goto L_0x009c
            android.net.Uri r0 = android.provider.MediaStore.setRequireOriginal(r0)
        L_0x009c:
            E0.J r0 = r7.b(r0, r5, r4, r3)
        L_0x00a0:
            if (r0 == 0) goto L_0x00a5
            com.bumptech.glide.load.data.e r0 = r0.f825c
            return r0
        L_0x00a5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.h.c():com.bumptech.glide.load.data.e");
    }

    public void cancel() {
        this.f927i = true;
        e eVar = this.f928j;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    public void cleanup() {
        e eVar = this.f928j;
        if (eVar != null) {
            eVar.cleanup();
        }
    }

    public void loadData(i iVar, d dVar) {
        try {
            e c3 = c();
            if (c3 == null) {
                dVar.onLoadFailed(new IllegalArgumentException("Failed to build fetcher for: " + this.f923d));
                return;
            }
            this.f928j = c3;
            if (this.f927i) {
                cancel();
            } else {
                c3.loadData(iVar, dVar);
            }
        } catch (FileNotFoundException e2) {
            dVar.onLoadFailed(e2);
        }
    }
}
