package androidx.emoji2.text;

import android.util.SparseArray;

public final class E {

    /* renamed from: a  reason: collision with root package name */
    public final SparseArray f2980a;

    /* renamed from: b  reason: collision with root package name */
    public I f2981b;

    public E(int i2) {
        this.f2980a = new SparseArray(i2);
    }

    public final void a(I i2, int i3, int i4) {
        E e2;
        int a3 = i2.a(i3);
        SparseArray sparseArray = this.f2980a;
        if (sparseArray == null) {
            e2 = null;
        } else {
            e2 = (E) sparseArray.get(a3);
        }
        if (e2 == null) {
            e2 = new E(1);
            sparseArray.put(i2.a(i3), e2);
        }
        if (i4 > i3) {
            e2.a(i2, i3 + 1, i4);
        } else {
            e2.f2981b = i2;
        }
    }
}
