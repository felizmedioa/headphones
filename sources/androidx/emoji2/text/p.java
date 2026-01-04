package androidx.emoji2.text;

import R.g;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.inputmethod.EditorInfo;
import c0.C0362d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import s.C0700c;

public final class p {

    /* renamed from: j  reason: collision with root package name */
    public static final Object f3017j = new Object();

    /* renamed from: k  reason: collision with root package name */
    public static final Object f3018k = new Object();

    /* renamed from: l  reason: collision with root package name */
    public static volatile p f3019l;

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantReadWriteLock f3020a;

    /* renamed from: b  reason: collision with root package name */
    public final C0700c f3021b;

    /* renamed from: c  reason: collision with root package name */
    public volatile int f3022c = 3;

    /* renamed from: d  reason: collision with root package name */
    public final Handler f3023d;

    /* renamed from: e  reason: collision with root package name */
    public final C0244i f3024e;

    /* renamed from: f  reason: collision with root package name */
    public final n f3025f;

    /* renamed from: g  reason: collision with root package name */
    public final C0246k f3026g;
    public final int h;

    /* renamed from: i  reason: collision with root package name */
    public final C0242g f3027i;

    public p(q qVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f3020a = reentrantReadWriteLock;
        n nVar = qVar.f3011a;
        this.f3025f = nVar;
        int i2 = qVar.f3012b;
        this.h = i2;
        this.f3027i = qVar.f3013c;
        this.f3023d = new Handler(Looper.getMainLooper());
        this.f3021b = new C0700c();
        this.f3026g = new C0246k();
        C0244i iVar = new C0244i(this);
        this.f3024e = iVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i2 == 0) {
            try {
                this.f3022c = 0;
            } catch (Throwable th) {
                this.f3020a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                nVar.load(new C0243h(iVar));
            } catch (Throwable th2) {
                c(th2);
            }
        }
    }

    public static p a() {
        p pVar;
        boolean z2;
        synchronized (f3017j) {
            pVar = f3019l;
            if (pVar != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            g.checkState(z2, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return pVar;
    }

    public static void skipDefaultConfigurationLookup(boolean z2) {
        synchronized (f3018k) {
        }
    }

    public final int b() {
        this.f3020a.readLock().lock();
        try {
            return this.f3022c;
        } finally {
            this.f3020a.readLock().unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    public final void c(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f3020a.writeLock().lock();
        try {
            this.f3022c = 2;
            arrayList.addAll(this.f3021b);
            this.f3021b.clear();
            this.f3020a.writeLock().unlock();
            this.f3023d.post(new m(arrayList, this.f3022c, th));
        } catch (Throwable th2) {
            this.f3020a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARNING: type inference failed for: r4v7, types: [java.lang.Object, androidx.emoji2.text.L] */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0117, code lost:
        if (r9 != false) goto L_0x0119;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0119, code lost:
        ((androidx.emoji2.text.H) r19).endBatchEdit();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0120, code lost:
        return r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0121, code lost:
        if (r9 == false) goto L_0x012e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00b3 A[Catch:{ all -> 0x0095 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00d4 A[Catch:{ all -> 0x0095 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.CharSequence d(int r17, int r18, java.lang.CharSequence r19, int r20, int r21) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            int r4 = r16.b()
            r5 = 0
            r6 = 1
            if (r4 != r6) goto L_0x0012
            r4 = 1
            goto L_0x0013
        L_0x0012:
            r4 = 0
        L_0x0013:
            java.lang.String r7 = "Not initialized yet"
            R.g.checkState(r4, r7)
            if (r0 < 0) goto L_0x0143
            if (r1 < 0) goto L_0x0139
            if (r3 < 0) goto L_0x012f
            if (r0 > r1) goto L_0x0022
            r4 = 1
            goto L_0x0023
        L_0x0022:
            r4 = 0
        L_0x0023:
            java.lang.String r7 = "start should be <= than end"
            R.g.checkArgument(r4, r7)
            r4 = 0
            if (r2 != 0) goto L_0x002c
            return r4
        L_0x002c:
            int r7 = r2.length()
            if (r0 > r7) goto L_0x0034
            r7 = 1
            goto L_0x0035
        L_0x0034:
            r7 = 0
        L_0x0035:
            java.lang.String r8 = "start should be < than charSequence length"
            R.g.checkArgument(r7, r8)
            int r7 = r2.length()
            if (r1 > r7) goto L_0x0042
            r7 = 1
            goto L_0x0043
        L_0x0042:
            r7 = 0
        L_0x0043:
            java.lang.String r8 = "end should be < than charSequence length"
            R.g.checkArgument(r7, r8)
            int r7 = r2.length()
            if (r7 == 0) goto L_0x0050
            if (r0 != r1) goto L_0x0054
        L_0x0050:
            r7 = r16
            goto L_0x012e
        L_0x0054:
            r7 = r21
            if (r7 == r6) goto L_0x0059
            r6 = 0
        L_0x0059:
            r7 = r16
            androidx.emoji2.text.i r8 = r7.f3024e
            U0.d r8 = r8.f3009b
            r8.getClass()
            boolean r9 = r2 instanceof androidx.emoji2.text.H
            if (r9 == 0) goto L_0x006c
            r10 = r2
            androidx.emoji2.text.H r10 = (androidx.emoji2.text.H) r10
            r10.beginBatchEdit()
        L_0x006c:
            java.lang.Class<androidx.emoji2.text.J> r10 = androidx.emoji2.text.J.class
            if (r9 != 0) goto L_0x0098
            boolean r11 = r2 instanceof android.text.Spannable     // Catch:{ all -> 0x0095 }
            if (r11 == 0) goto L_0x0075
            goto L_0x0098
        L_0x0075:
            boolean r11 = r2 instanceof android.text.Spanned     // Catch:{ all -> 0x0095 }
            if (r11 == 0) goto L_0x00a0
            r11 = r2
            android.text.Spanned r11 = (android.text.Spanned) r11     // Catch:{ all -> 0x0095 }
            int r12 = r0 + -1
            int r13 = r1 + 1
            int r11 = r11.nextSpanTransition(r12, r13, r10)     // Catch:{ all -> 0x0095 }
            if (r11 > r1) goto L_0x00a0
            androidx.emoji2.text.L r4 = new androidx.emoji2.text.L     // Catch:{ all -> 0x0095 }
            r4.<init>()     // Catch:{ all -> 0x0095 }
            r4.f3001a = r5     // Catch:{ all -> 0x0095 }
            android.text.SpannableString r11 = new android.text.SpannableString     // Catch:{ all -> 0x0095 }
            r11.<init>(r2)     // Catch:{ all -> 0x0095 }
            r4.f3002b = r11     // Catch:{ all -> 0x0095 }
            goto L_0x00a0
        L_0x0095:
            r0 = move-exception
            goto L_0x0124
        L_0x0098:
            androidx.emoji2.text.L r4 = new androidx.emoji2.text.L     // Catch:{ all -> 0x0095 }
            r11 = r2
            android.text.Spannable r11 = (android.text.Spannable) r11     // Catch:{ all -> 0x0095 }
            r4.<init>(r11)     // Catch:{ all -> 0x0095 }
        L_0x00a0:
            if (r4 == 0) goto L_0x00d2
            android.text.Spannable r11 = r4.f3002b     // Catch:{ all -> 0x0095 }
            java.lang.Object[] r11 = r11.getSpans(r0, r1, r10)     // Catch:{ all -> 0x0095 }
            androidx.emoji2.text.J[] r11 = (androidx.emoji2.text.J[]) r11     // Catch:{ all -> 0x0095 }
            if (r11 == 0) goto L_0x00d2
            int r12 = r11.length     // Catch:{ all -> 0x0095 }
            if (r12 <= 0) goto L_0x00d2
            int r12 = r11.length     // Catch:{ all -> 0x0095 }
            r13 = 0
        L_0x00b1:
            if (r13 >= r12) goto L_0x00d2
            r14 = r11[r13]     // Catch:{ all -> 0x0095 }
            android.text.Spannable r15 = r4.f3002b     // Catch:{ all -> 0x0095 }
            int r15 = r15.getSpanStart(r14)     // Catch:{ all -> 0x0095 }
            android.text.Spannable r5 = r4.f3002b     // Catch:{ all -> 0x0095 }
            int r5 = r5.getSpanEnd(r14)     // Catch:{ all -> 0x0095 }
            if (r15 == r1) goto L_0x00c6
            r4.removeSpan(r14)     // Catch:{ all -> 0x0095 }
        L_0x00c6:
            int r0 = java.lang.Math.min(r15, r0)     // Catch:{ all -> 0x0095 }
            int r1 = java.lang.Math.max(r5, r1)     // Catch:{ all -> 0x0095 }
            int r13 = r13 + 1
            r5 = 0
            goto L_0x00b1
        L_0x00d2:
            if (r0 == r1) goto L_0x0121
            int r5 = r2.length()     // Catch:{ all -> 0x0095 }
            if (r0 < r5) goto L_0x00db
            goto L_0x0121
        L_0x00db:
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r5) goto L_0x00f3
            if (r4 == 0) goto L_0x00f3
            android.text.Spannable r5 = r4.f3002b     // Catch:{ all -> 0x0095 }
            int r5 = r5.length()     // Catch:{ all -> 0x0095 }
            android.text.Spannable r11 = r4.f3002b     // Catch:{ all -> 0x0095 }
            r12 = 0
            java.lang.Object[] r5 = r11.getSpans(r12, r5, r10)     // Catch:{ all -> 0x0095 }
            androidx.emoji2.text.J[] r5 = (androidx.emoji2.text.J[]) r5     // Catch:{ all -> 0x0095 }
            int r5 = r5.length     // Catch:{ all -> 0x0095 }
            int r3 = r3 - r5
        L_0x00f3:
            r5 = r6
            B0.g r6 = new B0.g     // Catch:{ all -> 0x0095 }
            java.lang.Object r10 = r8.f1752a     // Catch:{ all -> 0x0095 }
            androidx.emoji2.text.k r10 = (androidx.emoji2.text.C0246k) r10     // Catch:{ all -> 0x0095 }
            r11 = 7
            r6.<init>((int) r11, (java.lang.Object) r4, (java.lang.Object) r10)     // Catch:{ all -> 0x0095 }
            r4 = r3
            r3 = r1
            r1 = r2
            r2 = r0
            r0 = r8
            java.lang.Object r0 = r0.l(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0095 }
            androidx.emoji2.text.L r0 = (androidx.emoji2.text.L) r0     // Catch:{ all -> 0x0095 }
            if (r0 == 0) goto L_0x0117
            android.text.Spannable r0 = r0.f3002b     // Catch:{ all -> 0x0095 }
            if (r9 == 0) goto L_0x0116
            r1 = r19
            androidx.emoji2.text.H r1 = (androidx.emoji2.text.H) r1
            r1.endBatchEdit()
        L_0x0116:
            return r0
        L_0x0117:
            if (r9 == 0) goto L_0x012e
        L_0x0119:
            r0 = r19
            androidx.emoji2.text.H r0 = (androidx.emoji2.text.H) r0
            r0.endBatchEdit()
            return r19
        L_0x0121:
            if (r9 == 0) goto L_0x012e
            goto L_0x0119
        L_0x0124:
            if (r9 == 0) goto L_0x012d
            r1 = r19
            androidx.emoji2.text.H r1 = (androidx.emoji2.text.H) r1
            r1.endBatchEdit()
        L_0x012d:
            throw r0
        L_0x012e:
            return r19
        L_0x012f:
            r7 = r16
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "maxEmojiCount cannot be negative"
            r0.<init>(r1)
            throw r0
        L_0x0139:
            r7 = r16
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "end cannot be negative"
            r0.<init>(r1)
            throw r0
        L_0x0143:
            r7 = r16
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "start cannot be negative"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.p.d(int, int, java.lang.CharSequence, int, int):java.lang.CharSequence");
    }

    public void load() {
        boolean z2;
        if (this.h == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        g.checkState(z2, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (b() != 1) {
            this.f3020a.writeLock().lock();
            try {
                if (this.f3022c != 0) {
                    this.f3022c = 0;
                    this.f3020a.writeLock().unlock();
                    C0244i iVar = this.f3024e;
                    p pVar = iVar.f3008a;
                    try {
                        pVar.f3025f.load(new C0243h(iVar));
                    } catch (Throwable th) {
                        pVar.c(th);
                    }
                }
            } finally {
                this.f3020a.writeLock().unlock();
            }
        }
    }

    public void registerInitCallback(C0247l lVar) {
        g.b(lVar, "initCallback cannot be null");
        this.f3020a.writeLock().lock();
        try {
            if (this.f3022c != 1) {
                if (this.f3022c != 2) {
                    this.f3021b.add(lVar);
                }
            }
            this.f3023d.post(new m(Arrays.asList(new C0247l[]{lVar}), this.f3022c, (Throwable) null));
        } finally {
            this.f3020a.writeLock().unlock();
        }
    }

    public void unregisterInitCallback(C0247l lVar) {
        g.b(lVar, "initCallback cannot be null");
        ReentrantReadWriteLock reentrantReadWriteLock = this.f3020a;
        reentrantReadWriteLock.writeLock().lock();
        try {
            this.f3021b.remove(lVar);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    public void updateEditorInfo(EditorInfo editorInfo) {
        int i2;
        if (b() == 1 && editorInfo != null) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            C0244i iVar = this.f3024e;
            iVar.getClass();
            Bundle bundle = editorInfo.extras;
            C0362d dVar = iVar.f3010c.f2984a;
            int a3 = dVar.a(4);
            if (a3 != 0) {
                i2 = dVar.f4067b.getInt(a3 + dVar.f4066a);
            } else {
                i2 = 0;
            }
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", i2);
            Bundle bundle2 = editorInfo.extras;
            iVar.f3008a.getClass();
            bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }
}
