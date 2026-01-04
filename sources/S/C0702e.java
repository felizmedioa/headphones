package s;

/* renamed from: s.e  reason: case insensitive filesystem */
public class C0702e implements Cloneable {

    /* renamed from: e  reason: collision with root package name */
    public static final Object f6833e = new Object();

    /* renamed from: a  reason: collision with root package name */
    public boolean f6834a;

    /* renamed from: b  reason: collision with root package name */
    public long[] f6835b;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f6836c;

    /* renamed from: d  reason: collision with root package name */
    public int f6837d;

    public C0702e() {
        this(10);
    }

    /* renamed from: a */
    public final C0702e clone() {
        try {
            C0702e eVar = (C0702e) super.clone();
            eVar.f6835b = (long[]) this.f6835b.clone();
            eVar.f6836c = (Object[]) this.f6836c.clone();
            return eVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public void append(long j2, Object obj) {
        int i2 = this.f6837d;
        if (i2 == 0 || j2 > this.f6835b[i2 - 1]) {
            if (this.f6834a && i2 >= this.f6835b.length) {
                b();
            }
            int i3 = this.f6837d;
            if (i3 >= this.f6835b.length) {
                int i4 = (i3 + 1) * 8;
                int i5 = 4;
                while (true) {
                    if (i5 >= 32) {
                        break;
                    }
                    int i6 = (1 << i5) - 12;
                    if (i4 <= i6) {
                        i4 = i6;
                        break;
                    }
                    i5++;
                }
                int i7 = i4 / 8;
                long[] jArr = new long[i7];
                Object[] objArr = new Object[i7];
                long[] jArr2 = this.f6835b;
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
                Object[] objArr2 = this.f6836c;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f6835b = jArr;
                this.f6836c = objArr;
            }
            this.f6835b[i3] = j2;
            this.f6836c[i3] = obj;
            this.f6837d = i3 + 1;
            return;
        }
        put(j2, obj);
    }

    public final void b() {
        int i2 = this.f6837d;
        long[] jArr = this.f6835b;
        Object[] objArr = this.f6836c;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (obj != f6833e) {
                if (i4 != i3) {
                    jArr[i3] = jArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        this.f6834a = false;
        this.f6837d = i3;
    }

    public final Object c(long j2, Long l2) {
        Object obj;
        int b3 = C0701d.b(this.f6835b, this.f6837d, j2);
        if (b3 < 0 || (obj = this.f6836c[b3]) == f6833e) {
            return l2;
        }
        return obj;
    }

    public void clear() {
        int i2 = this.f6837d;
        Object[] objArr = this.f6836c;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.f6837d = 0;
        this.f6834a = false;
    }

    public final long d(int i2) {
        if (this.f6834a) {
            b();
        }
        return this.f6835b[i2];
    }

    @Deprecated
    public void delete(long j2) {
        remove(j2);
    }

    public final int e() {
        if (this.f6834a) {
            b();
        }
        return this.f6837d;
    }

    public final Object f(int i2) {
        if (this.f6834a) {
            b();
        }
        return this.f6836c[i2];
    }

    public void put(long j2, Object obj) {
        int b3 = C0701d.b(this.f6835b, this.f6837d, j2);
        if (b3 >= 0) {
            this.f6836c[b3] = obj;
            return;
        }
        int i2 = ~b3;
        int i3 = this.f6837d;
        if (i2 < i3) {
            Object[] objArr = this.f6836c;
            if (objArr[i2] == f6833e) {
                this.f6835b[i2] = j2;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.f6834a && i3 >= this.f6835b.length) {
            b();
            i2 = ~C0701d.b(this.f6835b, this.f6837d, j2);
        }
        int i4 = this.f6837d;
        if (i4 >= this.f6835b.length) {
            int i5 = (i4 + 1) * 8;
            int i6 = 4;
            while (true) {
                if (i6 >= 32) {
                    break;
                }
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
                i6++;
            }
            int i8 = i5 / 8;
            long[] jArr = new long[i8];
            Object[] objArr2 = new Object[i8];
            long[] jArr2 = this.f6835b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f6836c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f6835b = jArr;
            this.f6836c = objArr2;
        }
        int i9 = this.f6837d - i2;
        if (i9 != 0) {
            long[] jArr3 = this.f6835b;
            int i10 = i2 + 1;
            System.arraycopy(jArr3, i2, jArr3, i10, i9);
            Object[] objArr4 = this.f6836c;
            System.arraycopy(objArr4, i2, objArr4, i10, this.f6837d - i2);
        }
        this.f6835b[i2] = j2;
        this.f6836c[i2] = obj;
        this.f6837d++;
    }

    public void putAll(C0702e eVar) {
        int e2 = eVar.e();
        for (int i2 = 0; i2 < e2; i2++) {
            put(eVar.d(i2), eVar.f(i2));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r4 = r2.f6836c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void remove(long r3) {
        /*
            r2 = this;
            long[] r0 = r2.f6835b
            int r1 = r2.f6837d
            int r3 = s.C0701d.b(r0, r1, r3)
            if (r3 < 0) goto L_0x0017
            java.lang.Object[] r4 = r2.f6836c
            r0 = r4[r3]
            java.lang.Object r1 = f6833e
            if (r0 == r1) goto L_0x0017
            r4[r3] = r1
            r3 = 1
            r2.f6834a = r3
        L_0x0017:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.C0702e.remove(long):void");
    }

    public void removeAt(int i2) {
        Object[] objArr = this.f6836c;
        Object obj = objArr[i2];
        Object obj2 = f6833e;
        if (obj != obj2) {
            objArr[i2] = obj2;
            this.f6834a = true;
        }
    }

    public void setValueAt(int i2, Object obj) {
        if (this.f6834a) {
            b();
        }
        this.f6836c[i2] = obj;
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f6837d * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.f6837d; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(d(i2));
            sb.append('=');
            Object f2 = f(i2);
            if (f2 != this) {
                sb.append(f2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public C0702e(int i2) {
        this.f6834a = false;
        if (i2 == 0) {
            this.f6835b = C0701d.f6831b;
            this.f6836c = C0701d.f6832c;
            return;
        }
        int i3 = i2 * 8;
        int i4 = 4;
        while (true) {
            if (i4 >= 32) {
                break;
            }
            int i5 = (1 << i4) - 12;
            if (i3 <= i5) {
                i3 = i5;
                break;
            }
            i4++;
        }
        int i6 = i3 / 8;
        this.f6835b = new long[i6];
        this.f6836c = new Object[i6];
    }
}
