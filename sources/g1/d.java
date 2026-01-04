package G1;

import Q1.l;
import R1.a;
import java.util.AbstractList;
import java.util.List;

public abstract class d extends AbstractList implements List, a {
    public abstract void add(int i2, Object obj);

    public final Object remove(int i2) {
        f fVar = (f) this;
        c.f958a.checkElementIndex$kotlin_stdlib(i2, fVar.f965c);
        l.checkNotNullParameter(fVar, "<this>");
        if (i2 == fVar.size() - 1) {
            return fVar.removeLast();
        }
        if (i2 == 0) {
            return fVar.removeFirst();
        }
        int d3 = fVar.d(fVar.f963a + i2);
        Object[] objArr = fVar.f964b;
        Object obj = objArr[d3];
        if (i2 < (fVar.f965c >> 1)) {
            int i3 = fVar.f963a;
            if (d3 >= i3) {
                i.a(objArr, objArr, i3 + 1, i3, d3);
            } else {
                i.a(objArr, objArr, 1, 0, d3);
                Object[] objArr2 = fVar.f964b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i4 = fVar.f963a;
                i.a(objArr2, objArr2, i4 + 1, i4, objArr2.length - 1);
            }
            Object[] objArr3 = fVar.f964b;
            int i5 = fVar.f963a;
            objArr3[i5] = null;
            fVar.f963a = fVar.c(i5);
        } else {
            int i6 = fVar.f963a;
            l.checkNotNullParameter(fVar, "<this>");
            int d4 = fVar.d((fVar.size() - 1) + i6);
            if (d3 <= d4) {
                Object[] objArr4 = fVar.f964b;
                i.a(objArr4, objArr4, d3, d3 + 1, d4 + 1);
            } else {
                Object[] objArr5 = fVar.f964b;
                i.a(objArr5, objArr5, d3, d3 + 1, objArr5.length);
                Object[] objArr6 = fVar.f964b;
                objArr6[objArr6.length - 1] = objArr6[0];
                i.a(objArr6, objArr6, 0, 1, d4 + 1);
            }
            fVar.f964b[d4] = null;
        }
        fVar.f965c--;
        return obj;
    }

    public final int size() {
        return ((f) this).f965c;
    }
}
