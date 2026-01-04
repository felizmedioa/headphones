package w0;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* renamed from: w0.e  reason: case insensitive filesystem */
public class C0752e {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f7290a = new byte[256];

    /* renamed from: b  reason: collision with root package name */
    public ByteBuffer f7291b;

    /* renamed from: c  reason: collision with root package name */
    public C0751d f7292c;

    /* renamed from: d  reason: collision with root package name */
    public int f7293d = 0;

    public final boolean a() {
        if (this.f7292c.f7280b != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r6v3, types: [w0.c, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r6v28, types: [w0.c, java.lang.Object] */
    public final C0751d b() {
        boolean z2;
        byte[] bArr;
        boolean z3;
        boolean z4;
        boolean z5;
        if (this.f7291b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        } else if (a()) {
            return this.f7292c;
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < 6; i2++) {
                sb.append((char) c());
            }
            if (!sb.toString().startsWith("GIF")) {
                this.f7292c.f7280b = 1;
            } else {
                this.f7292c.f7284f = this.f7291b.getShort();
                this.f7292c.f7285g = this.f7291b.getShort();
                int c3 = c();
                C0751d dVar = this.f7292c;
                if ((c3 & 128) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                dVar.h = z5;
                dVar.f7286i = (int) Math.pow(2.0d, (double) ((c3 & 7) + 1));
                this.f7292c.f7287j = c();
                C0751d dVar2 = this.f7292c;
                c();
                dVar2.getClass();
                if (this.f7292c.h && !a()) {
                    C0751d dVar3 = this.f7292c;
                    dVar3.f7279a = e(dVar3.f7286i);
                    C0751d dVar4 = this.f7292c;
                    dVar4.f7288k = dVar4.f7279a[dVar4.f7287j];
                }
            }
            if (!a()) {
                boolean z6 = false;
                while (!z6 && !a() && this.f7292c.f7281c <= Integer.MAX_VALUE) {
                    int c4 = c();
                    if (c4 == 33) {
                        int c5 = c();
                        if (c5 == 1) {
                            f();
                        } else if (c5 == 249) {
                            this.f7292c.f7282d = new Object();
                            c();
                            int c6 = c();
                            C0750c cVar = this.f7292c.f7282d;
                            int i3 = (c6 & 28) >> 2;
                            cVar.f7275g = i3;
                            if (i3 == 0) {
                                cVar.f7275g = 1;
                            }
                            if ((c6 & 1) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            cVar.f7274f = z2;
                            short s2 = this.f7291b.getShort();
                            if (s2 < 2) {
                                s2 = 10;
                            }
                            C0750c cVar2 = this.f7292c.f7282d;
                            cVar2.f7276i = s2 * 10;
                            cVar2.h = c();
                            c();
                        } else if (c5 == 254) {
                            f();
                        } else if (c5 != 255) {
                            f();
                        } else {
                            d();
                            StringBuilder sb2 = new StringBuilder();
                            int i4 = 0;
                            while (true) {
                                bArr = this.f7290a;
                                if (i4 >= 11) {
                                    break;
                                }
                                sb2.append((char) bArr[i4]);
                                i4++;
                            }
                            if (sb2.toString().equals("NETSCAPE2.0")) {
                                do {
                                    d();
                                    if (bArr[0] == 1) {
                                        this.f7292c.f7289l = (bArr[1] & 255) | ((bArr[2] & 255) << 8);
                                    }
                                    if (this.f7293d <= 0) {
                                        break;
                                    }
                                } while (a());
                            } else {
                                f();
                            }
                        }
                    } else if (c4 == 44) {
                        C0751d dVar5 = this.f7292c;
                        if (dVar5.f7282d == null) {
                            dVar5.f7282d = new Object();
                        }
                        dVar5.f7282d.f7269a = this.f7291b.getShort();
                        this.f7292c.f7282d.f7270b = this.f7291b.getShort();
                        this.f7292c.f7282d.f7271c = this.f7291b.getShort();
                        this.f7292c.f7282d.f7272d = this.f7291b.getShort();
                        int c7 = c();
                        if ((c7 & 128) != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        int pow = (int) Math.pow(2.0d, (double) ((c7 & 7) + 1));
                        C0750c cVar3 = this.f7292c.f7282d;
                        if ((c7 & 64) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        cVar3.f7273e = z4;
                        if (z3) {
                            cVar3.f7278k = e(pow);
                        } else {
                            cVar3.f7278k = null;
                        }
                        this.f7292c.f7282d.f7277j = this.f7291b.position();
                        c();
                        f();
                        if (!a()) {
                            C0751d dVar6 = this.f7292c;
                            dVar6.f7281c++;
                            dVar6.f7283e.add(dVar6.f7282d);
                        }
                    } else if (c4 != 59) {
                        this.f7292c.f7280b = 1;
                    } else {
                        z6 = true;
                    }
                }
                C0751d dVar7 = this.f7292c;
                if (dVar7.f7281c < 0) {
                    dVar7.f7280b = 1;
                }
            }
            return this.f7292c;
        }
    }

    public final int c() {
        try {
            return this.f7291b.get() & 255;
        } catch (Exception unused) {
            this.f7292c.f7280b = 1;
            return 0;
        }
    }

    public void clear() {
        this.f7291b = null;
        this.f7292c = null;
    }

    public final void d() {
        int c3 = c();
        this.f7293d = c3;
        if (c3 > 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                try {
                    int i4 = this.f7293d;
                    if (i2 < i4) {
                        i3 = i4 - i2;
                        this.f7291b.get(this.f7290a, i2, i3);
                        i2 += i3;
                    } else {
                        return;
                    }
                } catch (Exception e2) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i2 + " count: " + i3 + " blockSize: " + this.f7293d, e2);
                    }
                    this.f7292c.f7280b = 1;
                    return;
                }
            }
        }
    }

    public final int[] e(int i2) {
        byte[] bArr = new byte[(i2 * 3)];
        try {
            this.f7291b.get(bArr);
            int[] iArr = new int[256];
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i4 + 2;
                i4 += 3;
                int i6 = i3 + 1;
                iArr[i3] = ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4] & 255) << 16) | -16777216 | (bArr[i5] & 255);
                i3 = i6;
            }
            return iArr;
        } catch (BufferUnderflowException e2) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e2);
            }
            this.f7292c.f7280b = 1;
            return null;
        }
    }

    public final void f() {
        int c3;
        do {
            c3 = c();
            this.f7291b.position(Math.min(this.f7291b.position() + c3, this.f7291b.limit()));
        } while (c3 > 0);
    }
}
