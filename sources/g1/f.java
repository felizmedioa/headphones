package G1;

import I.c;
import P1.p;
import Q1.g;
import Q1.l;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class f extends d {

    /* renamed from: d  reason: collision with root package name */
    public static final a f961d = new a((g) null);

    /* renamed from: e  reason: collision with root package name */
    public static final Object[] f962e = new Object[0];

    /* renamed from: a  reason: collision with root package name */
    public int f963a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f964b;

    /* renamed from: c  reason: collision with root package name */
    public int f965c;

    public static final class a {
        public a(g gVar) {
        }
    }

    public f() {
        this.f964b = f962e;
    }

    public final void a(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f964b.length;
        while (i2 < length && it.hasNext()) {
            this.f964b[i2] = it.next();
            i2++;
        }
        int i3 = this.f963a;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.f964b[i4] = it.next();
        }
        this.f965c = collection.size() + this.f965c;
    }

    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    public final boolean addAll(Collection collection) {
        l.checkNotNullParameter(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        b(collection.size() + this.f965c);
        a(d(this.f963a + this.f965c), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        b(this.f965c + 1);
        int i2 = this.f963a;
        if (i2 == 0) {
            Object[] objArr = this.f964b;
            l.checkNotNullParameter(objArr, "<this>");
            i2 = objArr.length;
        }
        int i3 = i2 - 1;
        this.f963a = i3;
        this.f964b[i3] = obj;
        this.f965c++;
    }

    public final void addLast(Object obj) {
        b(this.f965c + 1);
        this.f964b[d(this.f963a + this.f965c)] = obj;
        this.f965c++;
    }

    public final void b(int i2) {
        if (i2 >= 0) {
            Object[] objArr = this.f964b;
            if (i2 > objArr.length) {
                if (objArr == f962e) {
                    if (i2 < 10) {
                        i2 = 10;
                    }
                    this.f964b = new Object[i2];
                    return;
                }
                int length = objArr.length;
                f961d.getClass();
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                if (i3 - 2147483639 > 0) {
                    if (i2 > 2147483639) {
                        i3 = Integer.MAX_VALUE;
                    } else {
                        i3 = 2147483639;
                    }
                }
                Object[] objArr2 = new Object[i3];
                Object[] objArr3 = this.f964b;
                i.a(objArr3, objArr2, 0, this.f963a, objArr3.length);
                Object[] objArr4 = this.f964b;
                int length2 = objArr4.length;
                int i4 = this.f963a;
                i.a(objArr4, objArr2, length2 - i4, 0, i4);
                this.f963a = 0;
                this.f964b = objArr2;
                return;
            }
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    public final int c(int i2) {
        Object[] objArr = this.f964b;
        l.checkNotNullParameter(objArr, "<this>");
        if (i2 == objArr.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    public void clear() {
        int d3 = d(this.f963a + this.f965c);
        int i2 = this.f963a;
        if (i2 < d3) {
            i.fill((T[]) this.f964b, null, i2, d3);
        } else if (!isEmpty()) {
            Object[] objArr = this.f964b;
            i.fill((T[]) objArr, null, this.f963a, objArr.length);
            i.fill((T[]) this.f964b, null, 0, d3);
        }
        this.f963a = 0;
        this.f965c = 0;
    }

    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final int d(int i2) {
        Object[] objArr = this.f964b;
        if (i2 >= objArr.length) {
            return i2 - objArr.length;
        }
        return i2;
    }

    public final Object get(int i2) {
        c.f958a.checkElementIndex$kotlin_stdlib(i2, this.f965c);
        return this.f964b[d(this.f963a + i2)];
    }

    public final int indexOf(Object obj) {
        int i2;
        int d3 = d(this.f963a + this.f965c);
        int i3 = this.f963a;
        if (i3 < d3) {
            while (i3 < d3) {
                if (l.a(obj, this.f964b[i3])) {
                    i2 = this.f963a;
                } else {
                    i3++;
                }
            }
            return -1;
        } else if (i3 < d3) {
            return -1;
        } else {
            int length = this.f964b.length;
            while (true) {
                if (i3 >= length) {
                    int i4 = 0;
                    while (i4 < d3) {
                        if (l.a(obj, this.f964b[i4])) {
                            i3 = i4 + this.f964b.length;
                            i2 = this.f963a;
                        } else {
                            i4++;
                        }
                    }
                    return -1;
                } else if (l.a(obj, this.f964b[i3])) {
                    i2 = this.f963a;
                    break;
                } else {
                    i3++;
                }
            }
        }
        return i3 - i2;
    }

    public final void internalStructure$kotlin_stdlib(p pVar) {
        int i2;
        int i3;
        l.checkNotNullParameter(pVar, "structure");
        int d3 = d(this.f963a + this.f965c);
        if (isEmpty() || (i3 = this.f963a) < d3) {
            i2 = this.f963a;
        } else {
            i2 = i3 - this.f964b.length;
        }
        pVar.f(Integer.valueOf(i2), toArray());
    }

    public final boolean isEmpty() {
        if (this.f965c == 0) {
            return true;
        }
        return false;
    }

    public final int lastIndexOf(Object obj) {
        int i2;
        int i3;
        int d3 = d(this.f963a + this.f965c);
        int i4 = this.f963a;
        if (i4 < d3) {
            i2 = d3 - 1;
            if (i4 <= i2) {
                while (!l.a(obj, this.f964b[i2])) {
                    if (i2 != i4) {
                        i2--;
                    }
                }
                i3 = this.f963a;
            }
            return -1;
        }
        if (i4 > d3) {
            int i5 = d3 - 1;
            while (true) {
                if (-1 >= i5) {
                    Object[] objArr = this.f964b;
                    l.checkNotNullParameter(objArr, "<this>");
                    int length = objArr.length - 1;
                    int i6 = this.f963a;
                    if (i6 <= length) {
                        while (!l.a(obj, this.f964b[i2])) {
                            if (i2 != i6) {
                                length = i2 - 1;
                            }
                        }
                        i3 = this.f963a;
                    }
                } else if (l.a(obj, this.f964b[i5])) {
                    i2 = i5 + this.f964b.length;
                    i3 = this.f963a;
                    break;
                } else {
                    i5--;
                }
            }
        }
        return -1;
        return i2 - i3;
    }

    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean removeAll(java.util.Collection r12) {
        /*
            r11 = this;
            java.lang.String r0 = "elements"
            Q1.l.checkNotNullParameter(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x008e
            java.lang.Object[] r0 = r11.f964b
            int r0 = r0.length
            if (r0 != 0) goto L_0x0013
            goto L_0x008e
        L_0x0013:
            int r0 = r11.f963a
            int r2 = r11.f965c
            int r0 = r0 + r2
            int r0 = r11.d(r0)
            int r2 = r11.f963a
            r3 = 1
            r4 = 0
            if (r2 >= r0) goto L_0x0041
            r5 = r2
        L_0x0023:
            if (r2 >= r0) goto L_0x003b
            java.lang.Object[] r6 = r11.f964b
            r6 = r6[r2]
            boolean r7 = r12.contains(r6)
            if (r7 != 0) goto L_0x0037
            java.lang.Object[] r7 = r11.f964b
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x0038
        L_0x0037:
            r1 = 1
        L_0x0038:
            int r2 = r2 + 1
            goto L_0x0023
        L_0x003b:
            java.lang.Object[] r12 = r11.f964b
            G1.i.fill((T[]) r12, r4, (int) r5, (int) r0)
            goto L_0x0081
        L_0x0041:
            java.lang.Object[] r5 = r11.f964b
            int r5 = r5.length
            r6 = r2
            r7 = 0
        L_0x0046:
            if (r2 >= r5) goto L_0x0060
            java.lang.Object[] r8 = r11.f964b
            r9 = r8[r2]
            r8[r2] = r4
            boolean r8 = r12.contains(r9)
            if (r8 != 0) goto L_0x005c
            java.lang.Object[] r8 = r11.f964b
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x005d
        L_0x005c:
            r7 = 1
        L_0x005d:
            int r2 = r2 + 1
            goto L_0x0046
        L_0x0060:
            int r2 = r11.d(r6)
            r5 = r2
        L_0x0065:
            if (r1 >= r0) goto L_0x0080
            java.lang.Object[] r2 = r11.f964b
            r6 = r2[r1]
            r2[r1] = r4
            boolean r2 = r12.contains(r6)
            if (r2 != 0) goto L_0x007c
            java.lang.Object[] r2 = r11.f964b
            r2[r5] = r6
            int r5 = r11.c(r5)
            goto L_0x007d
        L_0x007c:
            r7 = 1
        L_0x007d:
            int r1 = r1 + 1
            goto L_0x0065
        L_0x0080:
            r1 = r7
        L_0x0081:
            if (r1 == 0) goto L_0x008e
            int r12 = r11.f963a
            int r5 = r5 - r12
            if (r5 >= 0) goto L_0x008c
            java.lang.Object[] r12 = r11.f964b
            int r12 = r12.length
            int r5 = r5 + r12
        L_0x008c:
            r11.f965c = r5
        L_0x008e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: G1.f.removeAll(java.util.Collection):boolean");
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            Object[] objArr = this.f964b;
            int i2 = this.f963a;
            Object obj = objArr[i2];
            objArr[i2] = null;
            this.f963a = c(i2);
            this.f965c--;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            int i2 = this.f963a;
            l.checkNotNullParameter(this, "<this>");
            int d3 = d((size() - 1) + i2);
            Object[] objArr = this.f964b;
            Object obj = objArr[d3];
            objArr[d3] = null;
            this.f965c--;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3, types: [int] */
    /* JADX WARNING: type inference failed for: r1v4 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: type inference failed for: r1v9 */
    /* JADX WARNING: type inference failed for: r1v10 */
    /* JADX WARNING: type inference failed for: r1v12 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean retainAll(java.util.Collection r12) {
        /*
            r11 = this;
            java.lang.String r0 = "elements"
            Q1.l.checkNotNullParameter(r12, r0)
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x008e
            java.lang.Object[] r0 = r11.f964b
            int r0 = r0.length
            if (r0 != 0) goto L_0x0013
            goto L_0x008e
        L_0x0013:
            int r0 = r11.f963a
            int r2 = r11.f965c
            int r0 = r0 + r2
            int r0 = r11.d(r0)
            int r2 = r11.f963a
            r3 = 1
            r4 = 0
            if (r2 >= r0) goto L_0x0041
            r5 = r2
        L_0x0023:
            if (r2 >= r0) goto L_0x003b
            java.lang.Object[] r6 = r11.f964b
            r6 = r6[r2]
            boolean r7 = r12.contains(r6)
            if (r7 == 0) goto L_0x0037
            java.lang.Object[] r7 = r11.f964b
            int r8 = r5 + 1
            r7[r5] = r6
            r5 = r8
            goto L_0x0038
        L_0x0037:
            r1 = 1
        L_0x0038:
            int r2 = r2 + 1
            goto L_0x0023
        L_0x003b:
            java.lang.Object[] r12 = r11.f964b
            G1.i.fill((T[]) r12, r4, (int) r5, (int) r0)
            goto L_0x0081
        L_0x0041:
            java.lang.Object[] r5 = r11.f964b
            int r5 = r5.length
            r6 = r2
            r7 = 0
        L_0x0046:
            if (r2 >= r5) goto L_0x0060
            java.lang.Object[] r8 = r11.f964b
            r9 = r8[r2]
            r8[r2] = r4
            boolean r8 = r12.contains(r9)
            if (r8 == 0) goto L_0x005c
            java.lang.Object[] r8 = r11.f964b
            int r10 = r6 + 1
            r8[r6] = r9
            r6 = r10
            goto L_0x005d
        L_0x005c:
            r7 = 1
        L_0x005d:
            int r2 = r2 + 1
            goto L_0x0046
        L_0x0060:
            int r2 = r11.d(r6)
            r5 = r2
        L_0x0065:
            if (r1 >= r0) goto L_0x0080
            java.lang.Object[] r2 = r11.f964b
            r6 = r2[r1]
            r2[r1] = r4
            boolean r2 = r12.contains(r6)
            if (r2 == 0) goto L_0x007c
            java.lang.Object[] r2 = r11.f964b
            r2[r5] = r6
            int r5 = r11.c(r5)
            goto L_0x007d
        L_0x007c:
            r7 = 1
        L_0x007d:
            int r1 = r1 + 1
            goto L_0x0065
        L_0x0080:
            r1 = r7
        L_0x0081:
            if (r1 == 0) goto L_0x008e
            int r12 = r11.f963a
            int r5 = r5 - r12
            if (r5 >= 0) goto L_0x008c
            java.lang.Object[] r12 = r11.f964b
            int r12 = r12.length
            int r5 = r5 + r12
        L_0x008c:
            r11.f965c = r5
        L_0x008e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: G1.f.retainAll(java.util.Collection):boolean");
    }

    public final Object set(int i2, Object obj) {
        c.f958a.checkElementIndex$kotlin_stdlib(i2, this.f965c);
        int d3 = d(this.f963a + i2);
        Object[] objArr = this.f964b;
        Object obj2 = objArr[d3];
        objArr[d3] = obj;
        return obj2;
    }

    public final Object[] toArray() {
        return toArray(new Object[this.f965c]);
    }

    public void add(int i2, Object obj) {
        int i3;
        c.f958a.checkPositionIndex$kotlin_stdlib(i2, this.f965c);
        int i4 = this.f965c;
        if (i2 == i4) {
            addLast(obj);
        } else if (i2 == 0) {
            addFirst(obj);
        } else {
            b(i4 + 1);
            int d3 = d(this.f963a + i2);
            int i5 = this.f965c;
            if (i2 < ((i5 + 1) >> 1)) {
                if (d3 == 0) {
                    Object[] objArr = this.f964b;
                    l.checkNotNullParameter(objArr, "<this>");
                    d3 = objArr.length;
                }
                int i6 = d3 - 1;
                int i7 = this.f963a;
                if (i7 == 0) {
                    Object[] objArr2 = this.f964b;
                    l.checkNotNullParameter(objArr2, "<this>");
                    i3 = objArr2.length - 1;
                } else {
                    i3 = i7 - 1;
                }
                int i8 = this.f963a;
                if (i6 >= i8) {
                    Object[] objArr3 = this.f964b;
                    objArr3[i3] = objArr3[i8];
                    i.a(objArr3, objArr3, i8, i8 + 1, i6 + 1);
                } else {
                    Object[] objArr4 = this.f964b;
                    i.a(objArr4, objArr4, i8 - 1, i8, objArr4.length);
                    Object[] objArr5 = this.f964b;
                    objArr5[objArr5.length - 1] = objArr5[0];
                    i.a(objArr5, objArr5, 0, 1, i6 + 1);
                }
                this.f964b[i6] = obj;
                this.f963a = i3;
            } else {
                int d4 = d(this.f963a + i5);
                if (d3 < d4) {
                    Object[] objArr6 = this.f964b;
                    i.a(objArr6, objArr6, d3 + 1, d3, d4);
                } else {
                    Object[] objArr7 = this.f964b;
                    i.a(objArr7, objArr7, 1, 0, d4);
                    Object[] objArr8 = this.f964b;
                    objArr8[0] = objArr8[objArr8.length - 1];
                    i.a(objArr8, objArr8, d3 + 1, d3, objArr8.length - 1);
                }
                this.f964b[d3] = obj;
            }
            this.f965c++;
        }
    }

    public f(int i2) {
        Object[] objArr;
        if (i2 == 0) {
            objArr = f962e;
        } else if (i2 > 0) {
            objArr = new Object[i2];
        } else {
            throw new IllegalArgumentException(c.h(i2, "Illegal Capacity: "));
        }
        this.f964b = objArr;
    }

    public final Object[] toArray(Object[] objArr) {
        l.checkNotNullParameter(objArr, "array");
        int length = objArr.length;
        int i2 = this.f965c;
        if (length < i2) {
            l.checkNotNullParameter(objArr, "reference");
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
            l.checkNotNull(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) newInstance;
        }
        int d3 = d(this.f963a + this.f965c);
        int i3 = this.f963a;
        if (i3 < d3) {
            i.a(this.f964b, objArr, 0, i3, d3);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f964b;
            i.a(objArr2, objArr, 0, this.f963a, objArr2.length);
            Object[] objArr3 = this.f964b;
            i.a(objArr3, objArr, objArr3.length - this.f963a, 0, d3);
        }
        int length2 = objArr.length;
        int i4 = this.f965c;
        if (length2 > i4) {
            objArr[i4] = null;
        }
        return objArr;
    }

    public final boolean addAll(int i2, Collection collection) {
        l.checkNotNullParameter(collection, "elements");
        c.f958a.checkPositionIndex$kotlin_stdlib(i2, this.f965c);
        if (collection.isEmpty()) {
            return false;
        }
        int i3 = this.f965c;
        if (i2 == i3) {
            return addAll(collection);
        }
        b(collection.size() + i3);
        int d3 = d(this.f963a + this.f965c);
        int d4 = d(this.f963a + i2);
        int size = collection.size();
        if (i2 < ((this.f965c + 1) >> 1)) {
            int i4 = this.f963a;
            int i5 = i4 - size;
            if (d4 < i4) {
                Object[] objArr = this.f964b;
                i.a(objArr, objArr, i5, i4, objArr.length);
                if (size >= d4) {
                    Object[] objArr2 = this.f964b;
                    i.a(objArr2, objArr2, objArr2.length - size, 0, d4);
                } else {
                    Object[] objArr3 = this.f964b;
                    i.a(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f964b;
                    i.a(objArr4, objArr4, 0, size, d4);
                }
            } else if (i5 >= 0) {
                Object[] objArr5 = this.f964b;
                i.a(objArr5, objArr5, i5, i4, d4);
            } else {
                Object[] objArr6 = this.f964b;
                i5 += objArr6.length;
                int i6 = d4 - i4;
                int length = objArr6.length - i5;
                if (length >= i6) {
                    i.a(objArr6, objArr6, i5, i4, d4);
                } else {
                    i.a(objArr6, objArr6, i5, i4, i4 + length);
                    Object[] objArr7 = this.f964b;
                    i.a(objArr7, objArr7, 0, this.f963a + length, d4);
                }
            }
            this.f963a = i5;
            int i7 = d4 - size;
            if (i7 < 0) {
                i7 += this.f964b.length;
            }
            a(i7, collection);
            return true;
        }
        int i8 = d4 + size;
        if (d4 < d3) {
            int i9 = size + d3;
            Object[] objArr8 = this.f964b;
            if (i9 <= objArr8.length) {
                i.a(objArr8, objArr8, i8, d4, d3);
            } else if (i8 >= objArr8.length) {
                i.a(objArr8, objArr8, i8 - objArr8.length, d4, d3);
            } else {
                int length2 = d3 - (i9 - objArr8.length);
                i.a(objArr8, objArr8, 0, length2, d3);
                Object[] objArr9 = this.f964b;
                i.a(objArr9, objArr9, i8, d4, length2);
            }
        } else {
            Object[] objArr10 = this.f964b;
            i.a(objArr10, objArr10, size, 0, d3);
            Object[] objArr11 = this.f964b;
            if (i8 >= objArr11.length) {
                i.a(objArr11, objArr11, i8 - objArr11.length, d4, objArr11.length);
            } else {
                i.a(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                Object[] objArr12 = this.f964b;
                i.a(objArr12, objArr12, i8, d4, objArr12.length - size);
            }
        }
        a(d4, collection);
        return true;
    }

    public f(Collection<Object> collection) {
        l.checkNotNullParameter(collection, "elements");
        Object[] array = collection.toArray(new Object[0]);
        this.f964b = array;
        this.f965c = array.length;
        if (array.length == 0) {
            this.f964b = f962e;
        }
    }
}
