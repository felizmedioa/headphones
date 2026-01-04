package s;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* renamed from: s.l  reason: case insensitive filesystem */
public class C0709l {

    /* renamed from: d  reason: collision with root package name */
    public static Object[] f6855d;

    /* renamed from: e  reason: collision with root package name */
    public static int f6856e;

    /* renamed from: f  reason: collision with root package name */
    public static Object[] f6857f;

    /* renamed from: g  reason: collision with root package name */
    public static int f6858g;

    /* renamed from: a  reason: collision with root package name */
    public int[] f6859a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f6860b;

    /* renamed from: c  reason: collision with root package name */
    public int f6861c;

    public C0709l() {
        this.f6859a = C0701d.f6830a;
        this.f6860b = C0701d.f6832c;
        this.f6861c = 0;
    }

    public static void b(int[] iArr, Object[] objArr, int i2) {
        if (iArr.length == 8) {
            synchronized (C0709l.class) {
                try {
                    if (f6858g < 10) {
                        objArr[0] = f6857f;
                        objArr[1] = iArr;
                        for (int i3 = (i2 << 1) - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f6857f = objArr;
                        f6858g++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C0709l.class) {
                try {
                    if (f6856e < 10) {
                        objArr[0] = f6855d;
                        objArr[1] = iArr;
                        for (int i4 = (i2 << 1) - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f6855d = objArr;
                        f6856e++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void a(int i2) {
        if (i2 == 8) {
            synchronized (C0709l.class) {
                try {
                    Object[] objArr = f6857f;
                    if (objArr != null) {
                        this.f6860b = objArr;
                        f6857f = (Object[]) objArr[0];
                        this.f6859a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f6858g--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i2 == 4) {
            synchronized (C0709l.class) {
                try {
                    Object[] objArr2 = f6855d;
                    if (objArr2 != null) {
                        this.f6860b = objArr2;
                        f6855d = (Object[]) objArr2[0];
                        this.f6859a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f6856e--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f6859a = new int[i2];
        this.f6860b = new Object[(i2 << 1)];
    }

    public final int c(int i2, Object obj) {
        int i3 = this.f6861c;
        if (i3 == 0) {
            return -1;
        }
        try {
            int a3 = C0701d.a(this.f6859a, i3, i2);
            if (a3 < 0 || obj.equals(this.f6860b[a3 << 1])) {
                return a3;
            }
            int i4 = a3 + 1;
            while (i4 < i3 && this.f6859a[i4] == i2) {
                if (obj.equals(this.f6860b[i4 << 1])) {
                    return i4;
                }
                i4++;
            }
            int i5 = a3 - 1;
            while (i5 >= 0 && this.f6859a[i5] == i2) {
                if (obj.equals(this.f6860b[i5 << 1])) {
                    return i5;
                }
                i5--;
            }
            return ~i4;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i2 = this.f6861c;
        if (i2 > 0) {
            int[] iArr = this.f6859a;
            Object[] objArr = this.f6860b;
            this.f6859a = C0701d.f6830a;
            this.f6860b = C0701d.f6832c;
            this.f6861c = 0;
            b(iArr, objArr, i2);
        }
        if (this.f6861c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean containsKey(Object obj) {
        if (d(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsValue(Object obj) {
        if (f(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final int d(Object obj) {
        if (obj == null) {
            return e();
        }
        return c(obj.hashCode(), obj);
    }

    public final int e() {
        int i2 = this.f6861c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a3 = C0701d.a(this.f6859a, i2, 0);
            if (a3 < 0 || this.f6860b[a3 << 1] == null) {
                return a3;
            }
            int i3 = a3 + 1;
            while (i3 < i2 && this.f6859a[i3] == 0) {
                if (this.f6860b[i3 << 1] == null) {
                    return i3;
                }
                i3++;
            }
            int i4 = a3 - 1;
            while (i4 >= 0 && this.f6859a[i4] == 0) {
                if (this.f6860b[i4 << 1] == null) {
                    return i4;
                }
                i4--;
            }
            return ~i3;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public void ensureCapacity(int i2) {
        int i3 = this.f6861c;
        int[] iArr = this.f6859a;
        if (iArr.length < i2) {
            Object[] objArr = this.f6860b;
            a(i2);
            if (this.f6861c > 0) {
                System.arraycopy(iArr, 0, this.f6859a, 0, i3);
                System.arraycopy(objArr, 0, this.f6860b, 0, i3 << 1);
            }
            b(iArr, objArr, i3);
        }
        if (this.f6861c != i3) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0709l) {
            C0709l lVar = (C0709l) obj;
            if (this.f6861c != lVar.f6861c) {
                return false;
            }
            int i2 = 0;
            while (i2 < this.f6861c) {
                try {
                    Object g2 = g(i2);
                    Object j2 = j(i2);
                    Object orDefault = lVar.getOrDefault(g2, (Object) null);
                    if (j2 == null) {
                        if (orDefault != null || !lVar.containsKey(g2)) {
                            return false;
                        }
                    } else if (!j2.equals(orDefault)) {
                        return false;
                    }
                    i2++;
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f6861c != map.size()) {
                return false;
            }
            int i3 = 0;
            while (i3 < this.f6861c) {
                try {
                    Object g3 = g(i3);
                    Object j3 = j(i3);
                    Object obj2 = map.get(g3);
                    if (j3 == null) {
                        if (obj2 != null || !map.containsKey(g3)) {
                            return false;
                        }
                    } else if (!j3.equals(obj2)) {
                        return false;
                    }
                    i3++;
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(Object obj) {
        int i2 = this.f6861c * 2;
        Object[] objArr = this.f6860b;
        if (obj == null) {
            for (int i3 = 1; i3 < i2; i3 += 2) {
                if (objArr[i3] == null) {
                    return i3 >> 1;
                }
            }
            return -1;
        }
        for (int i4 = 1; i4 < i2; i4 += 2) {
            if (obj.equals(objArr[i4])) {
                return i4 >> 1;
            }
        }
        return -1;
    }

    public final Object g(int i2) {
        return this.f6860b[i2 << 1];
    }

    public final Object get(Object obj) {
        return getOrDefault(obj, (Object) null);
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int d3 = d(obj);
        if (d3 >= 0) {
            return this.f6860b[(d3 << 1) + 1];
        }
        return obj2;
    }

    public Object h(int i2) {
        Object[] objArr = this.f6860b;
        int i3 = i2 << 1;
        Object obj = objArr[i3 + 1];
        int i4 = this.f6861c;
        int i5 = 0;
        if (i4 <= 1) {
            b(this.f6859a, objArr, i4);
            this.f6859a = C0701d.f6830a;
            this.f6860b = C0701d.f6832c;
        } else {
            int i6 = i4 - 1;
            int[] iArr = this.f6859a;
            int i7 = 8;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (i2 < i6) {
                    int i8 = i2 + 1;
                    int i9 = i6 - i2;
                    System.arraycopy(iArr, i8, iArr, i2, i9);
                    Object[] objArr2 = this.f6860b;
                    System.arraycopy(objArr2, i8 << 1, objArr2, i3, i9 << 1);
                }
                Object[] objArr3 = this.f6860b;
                int i10 = i6 << 1;
                objArr3[i10] = null;
                objArr3[i10 + 1] = null;
            } else {
                if (i4 > 8) {
                    i7 = i4 + (i4 >> 1);
                }
                a(i7);
                if (i4 == this.f6861c) {
                    if (i2 > 0) {
                        System.arraycopy(iArr, 0, this.f6859a, 0, i2);
                        System.arraycopy(objArr, 0, this.f6860b, 0, i3);
                    }
                    if (i2 < i6) {
                        int i11 = i2 + 1;
                        int i12 = i6 - i2;
                        System.arraycopy(iArr, i11, this.f6859a, i2, i12);
                        System.arraycopy(objArr, i11 << 1, this.f6860b, i3, i12 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
            i5 = i6;
        }
        if (i4 == this.f6861c) {
            this.f6861c = i5;
            return obj;
        }
        throw new ConcurrentModificationException();
    }

    public int hashCode() {
        int i2;
        int[] iArr = this.f6859a;
        Object[] objArr = this.f6860b;
        int i3 = this.f6861c;
        int i4 = 1;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i3) {
            Object obj = objArr[i4];
            int i7 = iArr[i5];
            if (obj == null) {
                i2 = 0;
            } else {
                i2 = obj.hashCode();
            }
            i6 += i2 ^ i7;
            i5++;
            i4 += 2;
        }
        return i6;
    }

    public Object i(int i2, Object obj) {
        int i3 = (i2 << 1) + 1;
        Object[] objArr = this.f6860b;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    public final boolean isEmpty() {
        if (this.f6861c <= 0) {
            return true;
        }
        return false;
    }

    public final Object j(int i2) {
        return this.f6860b[(i2 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i2;
        int i3;
        int i4 = this.f6861c;
        if (obj == null) {
            i3 = e();
            i2 = 0;
        } else {
            int hashCode = obj.hashCode();
            i2 = hashCode;
            i3 = c(hashCode, obj);
        }
        if (i3 >= 0) {
            int i5 = (i3 << 1) + 1;
            Object[] objArr = this.f6860b;
            Object obj3 = objArr[i5];
            objArr[i5] = obj2;
            return obj3;
        }
        int i6 = ~i3;
        int[] iArr = this.f6859a;
        if (i4 >= iArr.length) {
            int i7 = 8;
            if (i4 >= 8) {
                i7 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i7 = 4;
            }
            Object[] objArr2 = this.f6860b;
            a(i7);
            if (i4 == this.f6861c) {
                int[] iArr2 = this.f6859a;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f6860b, 0, objArr2.length);
                }
                b(iArr, objArr2, i4);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i6 < i4) {
            int[] iArr3 = this.f6859a;
            int i8 = i6 + 1;
            System.arraycopy(iArr3, i6, iArr3, i8, i4 - i6);
            Object[] objArr3 = this.f6860b;
            System.arraycopy(objArr3, i6 << 1, objArr3, i8 << 1, (this.f6861c - i6) << 1);
        }
        int i9 = this.f6861c;
        if (i4 == i9) {
            int[] iArr4 = this.f6859a;
            if (i6 < iArr4.length) {
                iArr4[i6] = i2;
                Object[] objArr4 = this.f6860b;
                int i10 = i6 << 1;
                objArr4[i10] = obj;
                objArr4[i10 + 1] = obj2;
                this.f6861c = i9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public void putAll(C0709l lVar) {
        int i2 = lVar.f6861c;
        ensureCapacity(this.f6861c + i2);
        if (this.f6861c != 0) {
            for (int i3 = 0; i3 < i2; i3++) {
                put(lVar.g(i3), lVar.j(i3));
            }
        } else if (i2 > 0) {
            System.arraycopy(lVar.f6859a, 0, this.f6859a, 0, i2);
            System.arraycopy(lVar.f6860b, 0, this.f6860b, 0, i2 << 1);
            this.f6861c = i2;
        }
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object orDefault = getOrDefault(obj, (Object) null);
        if (orDefault == null) {
            return put(obj, obj2);
        }
        return orDefault;
    }

    public final Object remove(Object obj) {
        int d3 = d(obj);
        if (d3 >= 0) {
            return h(d3);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int d3 = d(obj);
        if (d3 >= 0) {
            return i(d3, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f6861c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f6861c * 28);
        sb.append('{');
        for (int i2 = 0; i2 < this.f6861c; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object g2 = g(i2);
            if (g2 != this) {
                sb.append(g2);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object j2 = j(i2);
            if (j2 != this) {
                sb.append(j2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int d3 = d(obj);
        if (d3 < 0) {
            return false;
        }
        Object j2 = j(d3);
        if (obj2 != j2 && (obj2 == null || !obj2.equals(j2))) {
            return false;
        }
        h(d3);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int d3 = d(obj);
        if (d3 < 0) {
            return false;
        }
        Object j2 = j(d3);
        if (j2 != obj2 && (obj2 == null || !obj2.equals(j2))) {
            return false;
        }
        i(d3, obj3);
        return true;
    }

    public C0709l(int i2) {
        if (i2 == 0) {
            this.f6859a = C0701d.f6830a;
            this.f6860b = C0701d.f6832c;
        } else {
            a(i2);
        }
        this.f6861c = 0;
    }

    public C0709l(C0709l lVar) {
        this();
        if (lVar != null) {
            putAll(lVar);
        }
    }
}
