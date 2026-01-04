package s;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: s.c  reason: case insensitive filesystem */
public final class C0700c implements Collection, Set {

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f6821e = new int[0];

    /* renamed from: f  reason: collision with root package name */
    public static final Object[] f6822f = new Object[0];

    /* renamed from: g  reason: collision with root package name */
    public static Object[] f6823g;
    public static int h;

    /* renamed from: i  reason: collision with root package name */
    public static Object[] f6824i;

    /* renamed from: j  reason: collision with root package name */
    public static int f6825j;

    /* renamed from: a  reason: collision with root package name */
    public int[] f6826a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f6827b;

    /* renamed from: c  reason: collision with root package name */
    public int f6828c;

    /* renamed from: d  reason: collision with root package name */
    public C0698a f6829d;

    public C0700c() {
        this(0);
    }

    public static void b(int[] iArr, Object[] objArr, int i2) {
        if (iArr.length == 8) {
            synchronized (C0700c.class) {
                try {
                    if (f6825j < 10) {
                        objArr[0] = f6824i;
                        objArr[1] = iArr;
                        for (int i3 = i2 - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        f6824i = objArr;
                        f6825j++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C0700c.class) {
                try {
                    if (h < 10) {
                        objArr[0] = f6823g;
                        objArr[1] = iArr;
                        for (int i4 = i2 - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f6823g = objArr;
                        h++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void a(int i2) {
        if (i2 == 8) {
            synchronized (C0700c.class) {
                try {
                    Object[] objArr = f6824i;
                    if (objArr != null) {
                        this.f6827b = objArr;
                        f6824i = (Object[]) objArr[0];
                        this.f6826a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f6825j--;
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (i2 == 4) {
            synchronized (C0700c.class) {
                try {
                    Object[] objArr2 = f6823g;
                    if (objArr2 != null) {
                        this.f6827b = objArr2;
                        f6823g = (Object[]) objArr2[0];
                        this.f6826a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        h--;
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f6826a = new int[i2];
        this.f6827b = new Object[i2];
    }

    public final boolean add(Object obj) {
        int i2;
        int i3;
        if (obj == null) {
            i3 = d();
            i2 = 0;
        } else {
            int hashCode = obj.hashCode();
            i2 = hashCode;
            i3 = c(hashCode, obj);
        }
        if (i3 >= 0) {
            return false;
        }
        int i4 = ~i3;
        int i5 = this.f6828c;
        int[] iArr = this.f6826a;
        if (i5 >= iArr.length) {
            int i6 = 8;
            if (i5 >= 8) {
                i6 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i6 = 4;
            }
            Object[] objArr = this.f6827b;
            a(i6);
            int[] iArr2 = this.f6826a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f6827b, 0, objArr.length);
            }
            b(iArr, objArr, this.f6828c);
        }
        int i7 = this.f6828c;
        if (i4 < i7) {
            int[] iArr3 = this.f6826a;
            int i8 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i8, i7 - i4);
            Object[] objArr2 = this.f6827b;
            System.arraycopy(objArr2, i4, objArr2, i8, this.f6828c - i4);
        }
        this.f6826a[i4] = i2;
        this.f6827b[i4] = obj;
        this.f6828c++;
        return true;
    }

    public void addAll(C0700c cVar) {
        int i2 = cVar.f6828c;
        ensureCapacity(this.f6828c + i2);
        if (this.f6828c != 0) {
            for (int i3 = 0; i3 < i2; i3++) {
                add(cVar.f6827b[i3]);
            }
        } else if (i2 > 0) {
            System.arraycopy(cVar.f6826a, 0, this.f6826a, 0, i2);
            System.arraycopy(cVar.f6827b, 0, this.f6827b, 0, i2);
            this.f6828c = i2;
        }
    }

    public final int c(int i2, Object obj) {
        int i3 = this.f6828c;
        if (i3 == 0) {
            return -1;
        }
        int a3 = C0701d.a(this.f6826a, i3, i2);
        if (a3 < 0 || obj.equals(this.f6827b[a3])) {
            return a3;
        }
        int i4 = a3 + 1;
        while (i4 < i3 && this.f6826a[i4] == i2) {
            if (obj.equals(this.f6827b[i4])) {
                return i4;
            }
            i4++;
        }
        int i5 = a3 - 1;
        while (i5 >= 0 && this.f6826a[i5] == i2) {
            if (obj.equals(this.f6827b[i5])) {
                return i5;
            }
            i5--;
        }
        return ~i4;
    }

    public void clear() {
        int i2 = this.f6828c;
        if (i2 != 0) {
            b(this.f6826a, this.f6827b, i2);
            this.f6826a = f6821e;
            this.f6827b = f6822f;
            this.f6828c = 0;
        }
    }

    public final boolean contains(Object obj) {
        int i2;
        if (obj == null) {
            i2 = d();
        } else {
            i2 = c(obj.hashCode(), obj);
        }
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final int d() {
        int i2 = this.f6828c;
        if (i2 == 0) {
            return -1;
        }
        int a3 = C0701d.a(this.f6826a, i2, 0);
        if (a3 < 0 || this.f6827b[a3] == null) {
            return a3;
        }
        int i3 = a3 + 1;
        while (i3 < i2 && this.f6826a[i3] == 0) {
            if (this.f6827b[i3] == null) {
                return i3;
            }
            i3++;
        }
        int i4 = a3 - 1;
        while (i4 >= 0 && this.f6826a[i4] == 0) {
            if (this.f6827b[i4] == null) {
                return i4;
            }
            i4--;
        }
        return ~i3;
    }

    public final void e(int i2) {
        Object[] objArr = this.f6827b;
        Object obj = objArr[i2];
        int i3 = this.f6828c;
        if (i3 <= 1) {
            b(this.f6826a, objArr, i3);
            this.f6826a = f6821e;
            this.f6827b = f6822f;
            this.f6828c = 0;
            return;
        }
        int[] iArr = this.f6826a;
        int i4 = 8;
        if (iArr.length <= 8 || i3 >= iArr.length / 3) {
            int i5 = i3 - 1;
            this.f6828c = i5;
            if (i2 < i5) {
                int i6 = i2 + 1;
                System.arraycopy(iArr, i6, iArr, i2, i5 - i2);
                Object[] objArr2 = this.f6827b;
                System.arraycopy(objArr2, i6, objArr2, i2, this.f6828c - i2);
            }
            this.f6827b[this.f6828c] = null;
            return;
        }
        if (i3 > 8) {
            i4 = i3 + (i3 >> 1);
        }
        a(i4);
        this.f6828c--;
        if (i2 > 0) {
            System.arraycopy(iArr, 0, this.f6826a, 0, i2);
            System.arraycopy(objArr, 0, this.f6827b, 0, i2);
        }
        int i7 = this.f6828c;
        if (i2 < i7) {
            int i8 = i2 + 1;
            System.arraycopy(iArr, i8, this.f6826a, i2, i7 - i2);
            System.arraycopy(objArr, i8, this.f6827b, i2, this.f6828c - i2);
        }
    }

    public void ensureCapacity(int i2) {
        int[] iArr = this.f6826a;
        if (iArr.length < i2) {
            Object[] objArr = this.f6827b;
            a(i2);
            int i3 = this.f6828c;
            if (i3 > 0) {
                System.arraycopy(iArr, 0, this.f6826a, 0, i3);
                System.arraycopy(objArr, 0, this.f6827b, 0, this.f6828c);
            }
            b(iArr, objArr, this.f6828c);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f6828c != set.size()) {
                return false;
            }
            int i2 = 0;
            while (i2 < this.f6828c) {
                try {
                    if (!set.contains(this.f6827b[i2])) {
                        return false;
                    }
                    i2++;
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f6826a;
        int i2 = this.f6828c;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    public final boolean isEmpty() {
        if (this.f6828c <= 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        if (this.f6829d == null) {
            this.f6829d = new C0698a(1, this);
        }
        C0698a aVar = this.f6829d;
        if (aVar.f6817b == null) {
            aVar.f6817b = new C0706i(aVar);
        }
        return aVar.f6817b.iterator();
    }

    public final boolean remove(Object obj) {
        int i2;
        if (obj == null) {
            i2 = d();
        } else {
            i2 = c(obj.hashCode(), obj);
        }
        if (i2 < 0) {
            return false;
        }
        e(i2);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        boolean z2 = false;
        for (Object remove : collection) {
            z2 |= remove(remove);
        }
        return z2;
    }

    public final boolean retainAll(Collection collection) {
        boolean z2 = false;
        for (int i2 = this.f6828c - 1; i2 >= 0; i2--) {
            if (!collection.contains(this.f6827b[i2])) {
                e(i2);
                z2 = true;
            }
        }
        return z2;
    }

    public final int size() {
        return this.f6828c;
    }

    public final Object[] toArray() {
        int i2 = this.f6828c;
        Object[] objArr = new Object[i2];
        System.arraycopy(this.f6827b, 0, objArr, 0, i2);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f6828c * 14);
        sb.append('{');
        for (int i2 = 0; i2 < this.f6828c; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.f6827b[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public C0700c(int i2) {
        if (i2 == 0) {
            this.f6826a = f6821e;
            this.f6827b = f6822f;
        } else {
            a(i2);
        }
        this.f6828c = 0;
    }

    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f6828c) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f6828c);
        }
        System.arraycopy(this.f6827b, 0, objArr, 0, this.f6828c);
        int length = objArr.length;
        int i2 = this.f6828c;
        if (length > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }

    public C0700c(C0700c cVar) {
        this();
        if (cVar != null) {
            addAll(cVar);
        }
    }

    public C0700c(Collection<Object> collection) {
        this();
        if (collection != null) {
            addAll((Collection) collection);
        }
    }

    public final boolean addAll(Collection collection) {
        ensureCapacity(collection.size() + this.f6828c);
        boolean z2 = false;
        for (Object add : collection) {
            z2 |= add(add);
        }
        return z2;
    }
}
