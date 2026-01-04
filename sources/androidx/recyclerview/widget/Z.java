package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;
import m0.q;

public final class Z {

    /* renamed from: a  reason: collision with root package name */
    public int[] f3768a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f3769b;

    public final void a(int i2) {
        int[] iArr = this.f3768a;
        if (iArr == null) {
            int[] iArr2 = new int[(Math.max(i2, 10) + 1)];
            this.f3768a = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i2 >= iArr.length) {
            int length = iArr.length;
            while (length <= i2) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f3768a = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = this.f3768a;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public void addFullSpanItem(q qVar) {
        if (this.f3769b == null) {
            this.f3769b = new ArrayList();
        }
        int size = this.f3769b.size();
        for (int i2 = 0; i2 < size; i2++) {
            q qVar2 = (q) this.f3769b.get(i2);
            if (qVar2.f5912a == qVar.f5912a) {
                this.f3769b.remove(i2);
            }
            if (qVar2.f5912a >= qVar.f5912a) {
                this.f3769b.add(i2, qVar);
                return;
            }
        }
        this.f3769b.add(qVar);
    }

    public final void b(int i2) {
        ArrayList arrayList = this.f3769b;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((q) this.f3769b.get(size)).f5912a >= i2) {
                    this.f3769b.remove(size);
                }
            }
        }
        e(i2);
    }

    public final q c(int i2, int i3, int i4) {
        ArrayList arrayList = this.f3769b;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            q qVar = (q) this.f3769b.get(i5);
            int i6 = qVar.f5912a;
            if (i6 >= i3) {
                return null;
            }
            if (i6 >= i2 && (i4 == 0 || qVar.f5913b == i4 || qVar.f5915d)) {
                return qVar;
            }
        }
        return null;
    }

    public final q d(int i2) {
        ArrayList arrayList = this.f3769b;
        if (arrayList == null) {
            return null;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            q qVar = (q) this.f3769b.get(size);
            if (qVar.f5912a == i2) {
                return qVar;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0052  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int e(int r5) {
        /*
            r4 = this;
            int[] r0 = r4.f3768a
            r1 = -1
            if (r0 != 0) goto L_0x0006
            goto L_0x0009
        L_0x0006:
            int r0 = r0.length
            if (r5 < r0) goto L_0x000a
        L_0x0009:
            return r1
        L_0x000a:
            java.util.ArrayList r0 = r4.f3769b
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            r0 = -1
            goto L_0x0046
        L_0x0010:
            m0.q r0 = r4.d(r5)
            if (r0 == 0) goto L_0x001b
            java.util.ArrayList r2 = r4.f3769b
            r2.remove(r0)
        L_0x001b:
            java.util.ArrayList r0 = r4.f3769b
            int r0 = r0.size()
            r2 = 0
        L_0x0022:
            if (r2 >= r0) goto L_0x0034
            java.util.ArrayList r3 = r4.f3769b
            java.lang.Object r3 = r3.get(r2)
            m0.q r3 = (m0.q) r3
            int r3 = r3.f5912a
            if (r3 < r5) goto L_0x0031
            goto L_0x0035
        L_0x0031:
            int r2 = r2 + 1
            goto L_0x0022
        L_0x0034:
            r2 = -1
        L_0x0035:
            if (r2 == r1) goto L_0x000e
            java.util.ArrayList r0 = r4.f3769b
            java.lang.Object r0 = r0.get(r2)
            m0.q r0 = (m0.q) r0
            java.util.ArrayList r3 = r4.f3769b
            r3.remove(r2)
            int r0 = r0.f5912a
        L_0x0046:
            if (r0 != r1) goto L_0x0052
            int[] r0 = r4.f3768a
            int r2 = r0.length
            java.util.Arrays.fill(r0, r5, r2, r1)
            int[] r5 = r4.f3768a
            int r5 = r5.length
            return r5
        L_0x0052:
            int[] r2 = r4.f3768a
            int r0 = r0 + 1
            java.util.Arrays.fill(r2, r5, r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.Z.e(int):int");
    }

    public final void f(int i2, int i3) {
        int[] iArr = this.f3768a;
        if (iArr != null && i2 < iArr.length) {
            int i4 = i2 + i3;
            a(i4);
            int[] iArr2 = this.f3768a;
            System.arraycopy(iArr2, i2, iArr2, i4, (iArr2.length - i2) - i3);
            Arrays.fill(this.f3768a, i2, i4, -1);
            ArrayList arrayList = this.f3769b;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    q qVar = (q) this.f3769b.get(size);
                    int i5 = qVar.f5912a;
                    if (i5 >= i2) {
                        qVar.f5912a = i5 + i3;
                    }
                }
            }
        }
    }

    public final void g(int i2, int i3) {
        int[] iArr = this.f3768a;
        if (iArr != null && i2 < iArr.length) {
            int i4 = i2 + i3;
            a(i4);
            int[] iArr2 = this.f3768a;
            System.arraycopy(iArr2, i4, iArr2, i2, (iArr2.length - i2) - i3);
            int[] iArr3 = this.f3768a;
            Arrays.fill(iArr3, iArr3.length - i3, iArr3.length, -1);
            ArrayList arrayList = this.f3769b;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    q qVar = (q) this.f3769b.get(size);
                    int i5 = qVar.f5912a;
                    if (i5 >= i2) {
                        if (i5 < i4) {
                            this.f3769b.remove(size);
                        } else {
                            qVar.f5912a = i5 - i3;
                        }
                    }
                }
            }
        }
    }
}
