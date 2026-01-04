package s;

/* renamed from: s.m  reason: case insensitive filesystem */
public class C0710m implements Cloneable {

    /* renamed from: e  reason: collision with root package name */
    public static final Object f6862e = new Object();

    /* renamed from: a  reason: collision with root package name */
    public boolean f6863a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f6864b;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f6865c;

    /* renamed from: d  reason: collision with root package name */
    public int f6866d;

    public C0710m() {
        this(10);
    }

    /* renamed from: a */
    public final C0710m clone() {
        try {
            C0710m mVar = (C0710m) super.clone();
            mVar.f6864b = (int[]) this.f6864b.clone();
            mVar.f6865c = (Object[]) this.f6865c.clone();
            return mVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public void append(int i2, Object obj) {
        int i3 = this.f6866d;
        if (i3 == 0 || i2 > this.f6864b[i3 - 1]) {
            if (this.f6863a && i3 >= this.f6864b.length) {
                b();
            }
            int i4 = this.f6866d;
            if (i4 >= this.f6864b.length) {
                int i5 = (i4 + 1) * 4;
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
                int i8 = i5 / 4;
                int[] iArr = new int[i8];
                Object[] objArr = new Object[i8];
                int[] iArr2 = this.f6864b;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.f6865c;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f6864b = iArr;
                this.f6865c = objArr;
            }
            this.f6864b[i4] = i2;
            this.f6865c[i4] = obj;
            this.f6866d = i4 + 1;
            return;
        }
        put(i2, obj);
    }

    public final void b() {
        int i2 = this.f6866d;
        int[] iArr = this.f6864b;
        Object[] objArr = this.f6865c;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (obj != f6862e) {
                if (i4 != i3) {
                    iArr[i3] = iArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        this.f6863a = false;
        this.f6866d = i3;
    }

    public final Object c(int i2, Integer num) {
        Object obj;
        int a3 = C0701d.a(this.f6864b, this.f6866d, i2);
        if (a3 < 0 || (obj = this.f6865c[a3]) == f6862e) {
            return num;
        }
        return obj;
    }

    public void clear() {
        int i2 = this.f6866d;
        Object[] objArr = this.f6865c;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = null;
        }
        this.f6866d = 0;
        this.f6863a = false;
    }

    public final int d(int i2) {
        if (this.f6863a) {
            b();
        }
        return this.f6864b[i2];
    }

    @Deprecated
    public void delete(int i2) {
        remove(i2);
    }

    public final int e() {
        if (this.f6863a) {
            b();
        }
        return this.f6866d;
    }

    public final Object f(int i2) {
        if (this.f6863a) {
            b();
        }
        return this.f6865c[i2];
    }

    public void put(int i2, Object obj) {
        int a3 = C0701d.a(this.f6864b, this.f6866d, i2);
        if (a3 >= 0) {
            this.f6865c[a3] = obj;
            return;
        }
        int i3 = ~a3;
        int i4 = this.f6866d;
        if (i3 < i4) {
            Object[] objArr = this.f6865c;
            if (objArr[i3] == f6862e) {
                this.f6864b[i3] = i2;
                objArr[i3] = obj;
                return;
            }
        }
        if (this.f6863a && i4 >= this.f6864b.length) {
            b();
            i3 = ~C0701d.a(this.f6864b, this.f6866d, i2);
        }
        int i5 = this.f6866d;
        if (i5 >= this.f6864b.length) {
            int i6 = (i5 + 1) * 4;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
                i7++;
            }
            int i9 = i6 / 4;
            int[] iArr = new int[i9];
            Object[] objArr2 = new Object[i9];
            int[] iArr2 = this.f6864b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f6865c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f6864b = iArr;
            this.f6865c = objArr2;
        }
        int i10 = this.f6866d - i3;
        if (i10 != 0) {
            int[] iArr3 = this.f6864b;
            int i11 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i11, i10);
            Object[] objArr4 = this.f6865c;
            System.arraycopy(objArr4, i3, objArr4, i11, this.f6866d - i3);
        }
        this.f6864b[i3] = i2;
        this.f6865c[i3] = obj;
        this.f6866d++;
    }

    public void putAll(C0710m mVar) {
        int e2 = mVar.e();
        for (int i2 = 0; i2 < e2; i2++) {
            put(mVar.d(i2), mVar.f(i2));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = r3.f6865c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void remove(int r4) {
        /*
            r3 = this;
            int[] r0 = r3.f6864b
            int r1 = r3.f6866d
            int r4 = s.C0701d.a(r0, r1, r4)
            if (r4 < 0) goto L_0x0017
            java.lang.Object[] r0 = r3.f6865c
            r1 = r0[r4]
            java.lang.Object r2 = f6862e
            if (r1 == r2) goto L_0x0017
            r0[r4] = r2
            r4 = 1
            r3.f6863a = r4
        L_0x0017:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.C0710m.remove(int):void");
    }

    public void removeAt(int i2) {
        Object[] objArr = this.f6865c;
        Object obj = objArr[i2];
        Object obj2 = f6862e;
        if (obj != obj2) {
            objArr[i2] = obj2;
            this.f6863a = true;
        }
    }

    public void removeAtRange(int i2, int i3) {
        int min = Math.min(this.f6866d, i3 + i2);
        while (i2 < min) {
            removeAt(i2);
            i2++;
        }
    }

    public void setValueAt(int i2, Object obj) {
        if (this.f6863a) {
            b();
        }
        this.f6865c[i2] = obj;
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f6866d * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.f6866d; i2++) {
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

    public C0710m(int i2) {
        this.f6863a = false;
        if (i2 == 0) {
            this.f6864b = C0701d.f6830a;
            this.f6865c = C0701d.f6832c;
            return;
        }
        int i3 = i2 * 4;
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
        int i6 = i3 / 4;
        this.f6864b = new int[i6];
        this.f6865c = new Object[i6];
    }
}
