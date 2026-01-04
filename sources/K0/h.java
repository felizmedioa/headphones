package k0;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Executor;

public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static final e f5600a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final f f5601b = new Object();

    public static void a(PackageInfo packageInfo, File file) {
        DataOutputStream dataOutputStream;
        try {
            dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            dataOutputStream.writeLong(packageInfo.lastUpdateTime);
            dataOutputStream.close();
            return;
        } catch (IOException unused) {
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:209:0x0283, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x0286, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x0289, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:0x02a2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:228:?, code lost:
        r8.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x02b0, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:?, code lost:
        r6.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x02bc, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:?, code lost:
        r5.addSuppressed(r0);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:195:0x0265, B:224:0x029e] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:197:0x0268, B:233:0x02ac] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:199:0x026b, B:241:0x02b8] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0186 A[SYNTHETIC, Splitter:B:107:0x0186] */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x01ba A[Catch:{ all -> 0x01a8, all -> 0x01b5, FileNotFoundException -> 0x01a6, IOException -> 0x01a3, IllegalStateException -> 0x01a1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x01d2  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x029e A[SYNTHETIC, Splitter:B:224:0x029e] */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x02ac A[SYNTHETIC, Splitter:B:233:0x02ac] */
    /* JADX WARNING: Removed duplicated region for block: B:266:0x02e2  */
    /* JADX WARNING: Removed duplicated region for block: B:274:0x02f7 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0111 A[SYNTHETIC, Splitter:B:58:0x0111] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(android.content.Context r16, java.util.concurrent.Executor r17, k0.g r18, boolean r19) {
        /*
            r1 = r16
            r5 = r18
            android.content.Context r0 = r1.getApplicationContext()
            java.lang.String r2 = r0.getPackageName()
            android.content.pm.ApplicationInfo r3 = r0.getApplicationInfo()
            android.content.res.AssetManager r4 = r0.getAssets()
            java.io.File r0 = new java.io.File
            java.lang.String r3 = r3.sourceDir
            r0.<init>(r3)
            java.lang.String r6 = r0.getName()
            android.content.pm.PackageManager r0 = r1.getPackageManager()
            r11 = 0
            android.content.pm.PackageInfo r12 = r0.getPackageInfo(r2, r11)     // Catch:{ NameNotFoundException -> 0x0300 }
            java.io.File r13 = r1.getFilesDir()
            java.lang.String r3 = "ProfileInstaller"
            r14 = 0
            r15 = 1
            if (r19 != 0) goto L_0x008d
            java.io.File r0 = new java.io.File
            java.lang.String r7 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat"
            r0.<init>(r13, r7)
            boolean r7 = r0.exists()
            if (r7 != 0) goto L_0x0041
        L_0x003f:
            r0 = 0
            goto L_0x006f
        L_0x0041:
            java.io.DataInputStream r7 = new java.io.DataInputStream     // Catch:{ IOException -> 0x0062 }
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ IOException -> 0x0062 }
            r8.<init>(r0)     // Catch:{ IOException -> 0x0062 }
            r7.<init>(r8)     // Catch:{ IOException -> 0x0062 }
            long r8 = r7.readLong()     // Catch:{ all -> 0x0064 }
            r7.close()     // Catch:{ IOException -> 0x0062 }
            long r10 = r12.lastUpdateTime
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 != 0) goto L_0x005a
            r0 = 1
            goto L_0x005b
        L_0x005a:
            r0 = 0
        L_0x005b:
            if (r0 == 0) goto L_0x006f
            r7 = 2
            r5.onResultReceived(r7, r14)
            goto L_0x006f
        L_0x0062:
            goto L_0x003f
        L_0x0064:
            r0 = move-exception
            r8 = r0
            r7.close()     // Catch:{ all -> 0x006a }
            goto L_0x006e
        L_0x006a:
            r0 = move-exception
            r8.addSuppressed(r0)     // Catch:{ IOException -> 0x0062 }
        L_0x006e:
            throw r8     // Catch:{ IOException -> 0x0062 }
        L_0x006f:
            if (r0 != 0) goto L_0x0072
            goto L_0x008d
        L_0x0072:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Skipping profile installation for "
            r0.<init>(r2)
            java.lang.String r2 = r1.getPackageName()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            r2 = 0
            k0.m.c(r1, r2)
            goto L_0x02ff
        L_0x008d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r7 = "Installing profile for "
            r0.<init>(r7)
            java.lang.String r7 = r1.getPackageName()
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            java.io.File r9 = new java.io.File
            java.io.File r0 = new java.io.File
            java.lang.String r3 = "/data/misc/profiles/cur/0"
            r0.<init>(r3, r2)
            java.lang.String r2 = "primary.prof"
            r9.<init>(r0, r2)
            k0.a r2 = new k0.a
            java.lang.String r7 = "dexopt/baseline.prof"
            java.lang.String r8 = "dexopt/baseline.profm"
            r3 = r4
            r4 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            byte[] r3 = r2.f5584d
            if (r3 != 0) goto L_0x00cd
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3 = 3
            r2.b(r0, r3)
        L_0x00ca:
            r7 = 1
            goto L_0x02f4
        L_0x00cd:
            java.io.File r0 = r2.f5585e
            boolean r4 = r0.exists()
            r5 = 4
            if (r4 == 0) goto L_0x00e0
            boolean r0 = r0.canWrite()
            if (r0 != 0) goto L_0x00ed
            r2.b(r14, r5)
            goto L_0x00ca
        L_0x00e0:
            boolean r0 = r0.createNewFile()     // Catch:{ IOException -> 0x00ea }
            if (r0 != 0) goto L_0x00ed
            r2.b(r14, r5)     // Catch:{ IOException -> 0x00ea }
            goto L_0x00ca
        L_0x00ea:
            r7 = 1
            goto L_0x02f1
        L_0x00ed:
            r2.f5588i = r15
            android.content.res.AssetManager r4 = r2.f5581a
            k0.g r6 = r2.f5583c
            byte[] r7 = k0.j.f5604a
            r8 = 6
            java.lang.String r0 = r2.f5587g     // Catch:{ FileNotFoundException -> 0x0101, IOException -> 0x00fe }
            java.io.FileInputStream r0 = r2.a(r4, r0)     // Catch:{ FileNotFoundException -> 0x0101, IOException -> 0x00fe }
            r9 = r0
            goto L_0x010b
        L_0x00fe:
            r0 = move-exception
            r9 = 7
            goto L_0x0103
        L_0x0101:
            r0 = move-exception
            goto L_0x0107
        L_0x0103:
            r6.onResultReceived(r9, r0)
            goto L_0x010a
        L_0x0107:
            r6.onResultReceived(r8, r0)
        L_0x010a:
            r9 = r14
        L_0x010b:
            java.lang.String r10 = "Invalid magic"
            r11 = 8
            if (r9 == 0) goto L_0x0166
            byte[] r0 = k0.j.e(r9, r5)     // Catch:{ IOException -> 0x0137, IllegalStateException -> 0x0135 }
            boolean r0 = java.util.Arrays.equals(r7, r0)     // Catch:{ IOException -> 0x0137, IllegalStateException -> 0x0135 }
            if (r0 == 0) goto L_0x0139
            byte[] r0 = k0.j.e(r9, r5)     // Catch:{ IOException -> 0x0137, IllegalStateException -> 0x0135 }
            java.lang.String r8 = r2.f5586f     // Catch:{ IOException -> 0x0137, IllegalStateException -> 0x0135 }
            k0.b[] r8 = k0.j.k(r9, r0, r8)     // Catch:{ IOException -> 0x0137, IllegalStateException -> 0x0135 }
            r9.close()     // Catch:{ IOException -> 0x0129 }
            goto L_0x0159
        L_0x0129:
            r0 = move-exception
            r9 = 7
            r6.onResultReceived(r9, r0)
            goto L_0x0159
        L_0x012f:
            r1 = r0
            goto L_0x015c
        L_0x0131:
            r8 = 7
            goto L_0x014f
        L_0x0133:
            r0 = move-exception
            goto L_0x012f
        L_0x0135:
            r0 = move-exception
            goto L_0x013f
        L_0x0137:
            r0 = move-exception
            goto L_0x0131
        L_0x0139:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x0137, IllegalStateException -> 0x0135 }
            r0.<init>(r10)     // Catch:{ IOException -> 0x0137, IllegalStateException -> 0x0135 }
            throw r0     // Catch:{ IOException -> 0x0137, IllegalStateException -> 0x0135 }
        L_0x013f:
            r6.onResultReceived(r11, r0)     // Catch:{ all -> 0x014c }
            r9.close()     // Catch:{ IOException -> 0x0146 }
            goto L_0x0158
        L_0x0146:
            r0 = move-exception
            r8 = 7
        L_0x0148:
            r6.onResultReceived(r8, r0)
            goto L_0x0158
        L_0x014c:
            r0 = move-exception
            r8 = 7
            goto L_0x012f
        L_0x014f:
            r6.onResultReceived(r8, r0)     // Catch:{ all -> 0x0133 }
            r9.close()     // Catch:{ IOException -> 0x0156 }
            goto L_0x0158
        L_0x0156:
            r0 = move-exception
            goto L_0x0148
        L_0x0158:
            r8 = r14
        L_0x0159:
            r2.f5589j = r8
            goto L_0x0166
        L_0x015c:
            r9.close()     // Catch:{ IOException -> 0x0160 }
            goto L_0x0165
        L_0x0160:
            r0 = move-exception
            r9 = 7
            r6.onResultReceived(r9, r0)
        L_0x0165:
            throw r1
        L_0x0166:
            k0.b[] r0 = r2.f5589j
            if (r0 == 0) goto L_0x01d3
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 24
            if (r8 >= r9) goto L_0x0172
            goto L_0x01d3
        L_0x0172:
            r15 = 31
            if (r8 < r15) goto L_0x0177
            goto L_0x017e
        L_0x0177:
            if (r8 == r9) goto L_0x017e
            r9 = 25
            if (r8 == r9) goto L_0x017e
            goto L_0x01d3
        L_0x017e:
            java.lang.String r8 = r2.h     // Catch:{ FileNotFoundException -> 0x01a6, IOException -> 0x01a3, IllegalStateException -> 0x01a1 }
            java.io.FileInputStream r4 = r2.a(r4, r8)     // Catch:{ FileNotFoundException -> 0x01a6, IOException -> 0x01a3, IllegalStateException -> 0x01a1 }
            if (r4 == 0) goto L_0x01ba
            byte[] r8 = k0.j.f5605b     // Catch:{ all -> 0x01a8 }
            byte[] r9 = k0.j.e(r4, r5)     // Catch:{ all -> 0x01a8 }
            boolean r8 = java.util.Arrays.equals(r8, r9)     // Catch:{ all -> 0x01a8 }
            if (r8 == 0) goto L_0x01ab
            byte[] r5 = k0.j.e(r4, r5)     // Catch:{ all -> 0x01a8 }
            k0.b[] r0 = k0.j.h(r4, r5, r3, r0)     // Catch:{ all -> 0x01a8 }
            r2.f5589j = r0     // Catch:{ all -> 0x01a8 }
            r4.close()     // Catch:{ FileNotFoundException -> 0x01a6, IOException -> 0x01a3, IllegalStateException -> 0x01a1 }
            r0 = r2
            goto L_0x01d0
        L_0x01a1:
            r0 = move-exception
            goto L_0x01c0
        L_0x01a3:
            r0 = move-exception
            r9 = 7
            goto L_0x01c6
        L_0x01a6:
            r0 = move-exception
            goto L_0x01ca
        L_0x01a8:
            r0 = move-exception
            r3 = r0
            goto L_0x01b1
        L_0x01ab:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x01a8 }
            r0.<init>(r10)     // Catch:{ all -> 0x01a8 }
            throw r0     // Catch:{ all -> 0x01a8 }
        L_0x01b1:
            r4.close()     // Catch:{ all -> 0x01b5 }
            goto L_0x01b9
        L_0x01b5:
            r0 = move-exception
            r3.addSuppressed(r0)     // Catch:{ FileNotFoundException -> 0x01a6, IOException -> 0x01a3, IllegalStateException -> 0x01a1 }
        L_0x01b9:
            throw r3     // Catch:{ FileNotFoundException -> 0x01a6, IOException -> 0x01a3, IllegalStateException -> 0x01a1 }
        L_0x01ba:
            if (r4 == 0) goto L_0x01cf
            r4.close()     // Catch:{ FileNotFoundException -> 0x01a6, IOException -> 0x01a3, IllegalStateException -> 0x01a1 }
            goto L_0x01cf
        L_0x01c0:
            r2.f5589j = r14
            r6.onResultReceived(r11, r0)
            goto L_0x01cf
        L_0x01c6:
            r6.onResultReceived(r9, r0)
            goto L_0x01cf
        L_0x01ca:
            r3 = 9
            r6.onResultReceived(r3, r0)
        L_0x01cf:
            r0 = r14
        L_0x01d0:
            if (r0 == 0) goto L_0x01d3
            r2 = r0
        L_0x01d3:
            k0.g r3 = r2.f5583c
            k0.b[] r0 = r2.f5589j
            java.lang.String r4 = "This device doesn't support aot. Did you call deviceSupportsAotProfile()?"
            if (r0 == 0) goto L_0x022a
            byte[] r5 = r2.f5584d
            if (r5 != 0) goto L_0x01e0
            goto L_0x022a
        L_0x01e0:
            boolean r6 = r2.f5588i
            if (r6 == 0) goto L_0x0224
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch:{ IOException -> 0x0201, IllegalStateException -> 0x01ff }
            r6.<init>()     // Catch:{ IOException -> 0x0201, IllegalStateException -> 0x01ff }
            r6.write(r7)     // Catch:{ all -> 0x0204 }
            r6.write(r5)     // Catch:{ all -> 0x0204 }
            boolean r0 = k0.j.n(r6, r5, r0)     // Catch:{ all -> 0x0204 }
            if (r0 != 0) goto L_0x0207
            r0 = 5
            r3.onResultReceived(r0, r14)     // Catch:{ all -> 0x0204 }
            r2.f5589j = r14     // Catch:{ all -> 0x0204 }
            r6.close()     // Catch:{ IOException -> 0x0201, IllegalStateException -> 0x01ff }
            goto L_0x022a
        L_0x01ff:
            r0 = move-exception
            goto L_0x021a
        L_0x0201:
            r0 = move-exception
            r9 = 7
            goto L_0x021e
        L_0x0204:
            r0 = move-exception
            r5 = r0
            goto L_0x0211
        L_0x0207:
            byte[] r0 = r6.toByteArray()     // Catch:{ all -> 0x0204 }
            r2.f5590k = r0     // Catch:{ all -> 0x0204 }
            r6.close()     // Catch:{ IOException -> 0x0201, IllegalStateException -> 0x01ff }
            goto L_0x0221
        L_0x0211:
            r6.close()     // Catch:{ all -> 0x0215 }
            goto L_0x0219
        L_0x0215:
            r0 = move-exception
            r5.addSuppressed(r0)     // Catch:{ IOException -> 0x0201, IllegalStateException -> 0x01ff }
        L_0x0219:
            throw r5     // Catch:{ IOException -> 0x0201, IllegalStateException -> 0x01ff }
        L_0x021a:
            r3.onResultReceived(r11, r0)
            goto L_0x0221
        L_0x021e:
            r3.onResultReceived(r9, r0)
        L_0x0221:
            r2.f5589j = r14
            goto L_0x022a
        L_0x0224:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L_0x022a:
            byte[] r0 = r2.f5590k
            if (r0 != 0) goto L_0x0232
            r2 = 0
            r7 = 1
            goto L_0x02e0
        L_0x0232:
            boolean r3 = r2.f5588i
            if (r3 == 0) goto L_0x02eb
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch:{ FileNotFoundException -> 0x02d0, IOException -> 0x02cd }
            r3.<init>(r0)     // Catch:{ FileNotFoundException -> 0x02d0, IOException -> 0x02cd }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ all -> 0x02c1 }
            java.io.File r0 = r2.f5585e     // Catch:{ all -> 0x02c1 }
            r4.<init>(r0)     // Catch:{ all -> 0x02c1 }
            java.nio.channels.FileChannel r5 = r4.getChannel()     // Catch:{ all -> 0x02b5 }
            java.nio.channels.FileLock r6 = r5.tryLock()     // Catch:{ all -> 0x02a7 }
            if (r6 == 0) goto L_0x028f
            boolean r0 = r6.isValid()     // Catch:{ all -> 0x0291 }
            if (r0 == 0) goto L_0x028f
            r0 = 512(0x200, float:7.175E-43)
            byte[] r0 = new byte[r0]     // Catch:{ all -> 0x0291 }
        L_0x0256:
            int r7 = r3.read(r0)     // Catch:{ all -> 0x0291 }
            if (r7 <= 0) goto L_0x0261
            r8 = 0
            r4.write(r0, r8, r7)     // Catch:{ all -> 0x0291 }
            goto L_0x0256
        L_0x0261:
            r7 = 1
            r2.b(r14, r7)     // Catch:{ all -> 0x028c }
            r6.close()     // Catch:{ all -> 0x0289 }
            r5.close()     // Catch:{ all -> 0x0286 }
            r4.close()     // Catch:{ all -> 0x0283 }
            r3.close()     // Catch:{ FileNotFoundException -> 0x027f, IOException -> 0x027b }
            r2.f5590k = r14
            r2.f5589j = r14
            r2 = 1
            goto L_0x02e0
        L_0x0278:
            r0 = move-exception
            goto L_0x02e6
        L_0x027b:
            r0 = move-exception
        L_0x027c:
            r9 = 7
            goto L_0x02d3
        L_0x027f:
            r0 = move-exception
        L_0x0280:
            r3 = 6
            goto L_0x02db
        L_0x0283:
            r0 = move-exception
        L_0x0284:
            r4 = r0
            goto L_0x02c4
        L_0x0286:
            r0 = move-exception
        L_0x0287:
            r5 = r0
            goto L_0x02b8
        L_0x0289:
            r0 = move-exception
        L_0x028a:
            r6 = r0
            goto L_0x02aa
        L_0x028c:
            r0 = move-exception
        L_0x028d:
            r8 = r0
            goto L_0x029c
        L_0x028f:
            r7 = 1
            goto L_0x0294
        L_0x0291:
            r0 = move-exception
            r7 = 1
            goto L_0x028d
        L_0x0294:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x028c }
            java.lang.String r8 = "Unable to acquire a lock on the underlying file channel."
            r0.<init>(r8)     // Catch:{ all -> 0x028c }
            throw r0     // Catch:{ all -> 0x028c }
        L_0x029c:
            if (r6 == 0) goto L_0x02a6
            r6.close()     // Catch:{ all -> 0x02a2 }
            goto L_0x02a6
        L_0x02a2:
            r0 = move-exception
            r8.addSuppressed(r0)     // Catch:{ all -> 0x0289 }
        L_0x02a6:
            throw r8     // Catch:{ all -> 0x0289 }
        L_0x02a7:
            r0 = move-exception
            r7 = 1
            goto L_0x028a
        L_0x02aa:
            if (r5 == 0) goto L_0x02b4
            r5.close()     // Catch:{ all -> 0x02b0 }
            goto L_0x02b4
        L_0x02b0:
            r0 = move-exception
            r6.addSuppressed(r0)     // Catch:{ all -> 0x0286 }
        L_0x02b4:
            throw r6     // Catch:{ all -> 0x0286 }
        L_0x02b5:
            r0 = move-exception
            r7 = 1
            goto L_0x0287
        L_0x02b8:
            r4.close()     // Catch:{ all -> 0x02bc }
            goto L_0x02c0
        L_0x02bc:
            r0 = move-exception
            r5.addSuppressed(r0)     // Catch:{ all -> 0x0283 }
        L_0x02c0:
            throw r5     // Catch:{ all -> 0x0283 }
        L_0x02c1:
            r0 = move-exception
            r7 = 1
            goto L_0x0284
        L_0x02c4:
            r3.close()     // Catch:{ all -> 0x02c8 }
            goto L_0x02cc
        L_0x02c8:
            r0 = move-exception
            r4.addSuppressed(r0)     // Catch:{ FileNotFoundException -> 0x027f, IOException -> 0x027b }
        L_0x02cc:
            throw r4     // Catch:{ FileNotFoundException -> 0x027f, IOException -> 0x027b }
        L_0x02cd:
            r0 = move-exception
            r7 = 1
            goto L_0x027c
        L_0x02d0:
            r0 = move-exception
            r7 = 1
            goto L_0x0280
        L_0x02d3:
            r2.b(r0, r9)     // Catch:{ all -> 0x0278 }
        L_0x02d6:
            r2.f5590k = r14
            r2.f5589j = r14
            goto L_0x02df
        L_0x02db:
            r2.b(r0, r3)     // Catch:{ all -> 0x0278 }
            goto L_0x02d6
        L_0x02df:
            r2 = 0
        L_0x02e0:
            if (r2 == 0) goto L_0x02f5
            a(r12, r13)
            goto L_0x02f5
        L_0x02e6:
            r2.f5590k = r14
            r2.f5589j = r14
            throw r0
        L_0x02eb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r4)
            throw r0
        L_0x02f1:
            r2.b(r14, r5)
        L_0x02f4:
            r2 = 0
        L_0x02f5:
            if (r2 == 0) goto L_0x02fb
            if (r19 == 0) goto L_0x02fb
            r11 = 1
            goto L_0x02fc
        L_0x02fb:
            r11 = 0
        L_0x02fc:
            k0.m.c(r1, r11)
        L_0x02ff:
            return
        L_0x0300:
            r0 = move-exception
            r9 = 7
            r5.onResultReceived(r9, r0)
            r2 = 0
            k0.m.c(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.h.b(android.content.Context, java.util.concurrent.Executor, k0.g, boolean):void");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.concurrent.Executor, java.lang.Object] */
    public static void writeProfile(Context context) {
        writeProfile(context, new Object(), f5600a);
    }

    public static void writeProfile(Context context, Executor executor, g gVar) {
        b(context, executor, gVar, false);
    }
}
