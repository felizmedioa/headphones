package d1;

import W0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final l f5038a;

    /* renamed from: b  reason: collision with root package name */
    public final List f5039b;

    /* renamed from: c  reason: collision with root package name */
    public final List f5040c;

    /* renamed from: d  reason: collision with root package name */
    public final float[] f5041d;

    /* renamed from: e  reason: collision with root package name */
    public final float[] f5042e;

    /* renamed from: f  reason: collision with root package name */
    public final float f5043f;

    /* renamed from: g  reason: collision with root package name */
    public final float f5044g;

    public m(l lVar, ArrayList arrayList, ArrayList arrayList2) {
        this.f5038a = lVar;
        this.f5039b = Collections.unmodifiableList(arrayList);
        this.f5040c = Collections.unmodifiableList(arrayList2);
        float f2 = ((l) arrayList.get(arrayList.size() - 1)).b().f5027a - lVar.b().f5027a;
        this.f5043f = f2;
        float f3 = lVar.d().f5027a - ((l) arrayList2.get(arrayList2.size() - 1)).d().f5027a;
        this.f5044g = f3;
        this.f5041d = d(f2, arrayList, true);
        this.f5042e = d(f3, arrayList2, false);
    }

    public static float[] d(float f2, ArrayList arrayList, boolean z2) {
        float f3;
        float f4;
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i2 = 1; i2 < size; i2++) {
            int i3 = i2 - 1;
            l lVar = (l) arrayList.get(i3);
            l lVar2 = (l) arrayList.get(i2);
            if (z2) {
                f3 = lVar2.b().f5027a - lVar.b().f5027a;
            } else {
                f3 = lVar.d().f5027a - lVar2.d().f5027a;
            }
            float f5 = f3 / f2;
            if (i2 == size - 1) {
                f4 = 1.0f;
            } else {
                f4 = fArr[i3] + f5;
            }
            fArr[i2] = f4;
        }
        return fArr;
    }

    public static l e(l lVar, int i2, int i3, float f2, int i4, int i5, float f3) {
        boolean z2;
        l lVar2 = lVar;
        ArrayList arrayList = new ArrayList(lVar2.f5035b);
        arrayList.add(i3, (k) arrayList.remove(i2));
        j jVar = new j(lVar2.f5034a, f3);
        float f4 = f2;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            k kVar = (k) arrayList.get(i6);
            float f5 = kVar.f5030d;
            float f6 = (f5 / 2.0f) + f4;
            int i7 = i5;
            if (i6 < i4 || i6 > i7) {
                z2 = false;
            } else {
                z2 = true;
            }
            jVar.b(f6, kVar.f5029c, f5, z2, kVar.f5031e, kVar.f5032f, 0.0f, 0.0f);
            f4 += kVar.f5030d;
        }
        return jVar.d();
    }

    public static l f(l lVar, float f2, float f3, boolean z2, float f4) {
        float f5;
        int i2;
        boolean z3;
        l lVar2 = lVar;
        List<k> list = lVar2.f5035b;
        ArrayList arrayList = new ArrayList(list);
        float f6 = lVar2.f5034a;
        j jVar = new j(f6, f3);
        int i3 = 0;
        for (k kVar : list) {
            if (kVar.f5031e) {
                i3++;
            }
        }
        float size = f2 / ((float) (list.size() - i3));
        if (z2) {
            f5 = f2;
        } else {
            f5 = 0.0f;
        }
        float f7 = f5;
        int i4 = 0;
        while (i4 < arrayList.size()) {
            k kVar2 = (k) arrayList.get(i4);
            if (kVar2.f5031e) {
                int i5 = i4;
                float f8 = kVar2.f5028b;
                float f9 = kVar2.f5029c;
                int i6 = i5;
                float f10 = f9;
                i2 = i6;
                jVar.b(f8, f10, kVar2.f5030d, false, true, kVar2.f5032f, 0.0f, 0.0f);
            } else {
                i2 = i4;
                if (i2 < lVar2.f5036c || i2 > lVar2.f5037d) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                float f11 = kVar2.f5030d - size;
                float a3 = C0400i.a(f11, f6, f4);
                float f12 = (f11 / 2.0f) + f7;
                float f13 = f12 - kVar2.f5028b;
                float f14 = f13;
                if (!z2) {
                    f13 = 0.0f;
                }
                if (z2) {
                    f14 = 0.0f;
                }
                jVar.b(f12, a3, f11, z3, false, kVar2.f5032f, f13, f14);
                f7 += f11;
            }
            i4 = i2 + 1;
        }
        return jVar.d();
    }

    public final l a() {
        List list = this.f5040c;
        return (l) list.get(list.size() - 1);
    }

    public final l b(float f2, float f3, float f4) {
        float[] fArr;
        List list;
        float f5;
        float[] fArr2;
        float f6 = f2;
        float f7 = f3;
        float f8 = f4;
        float f9 = this.f5043f;
        float f10 = f7 + f9;
        float f11 = this.f5044g;
        float f12 = f8 - f11;
        float f13 = c().a().f5033g;
        float f14 = a().c().h;
        if (f9 == f13) {
            f10 += f13;
        }
        if (f11 == f14) {
            f12 -= f14;
        }
        if (f6 < f10) {
            f5 = a.b(1.0f, 0.0f, f7, f10, f6);
            list = this.f5039b;
            fArr = this.f5041d;
        } else if (f6 <= f12) {
            return this.f5038a;
        } else {
            f5 = a.b(0.0f, 1.0f, f12, f8, f6);
            list = this.f5040c;
            fArr = this.f5042e;
        }
        int size = list.size();
        float f15 = fArr[0];
        int i2 = 1;
        while (true) {
            if (i2 >= size) {
                fArr2 = new float[]{0.0f, 0.0f, 0.0f};
                break;
            }
            float f16 = fArr[i2];
            if (f5 <= f16) {
                fArr2 = new float[]{a.b(0.0f, 1.0f, f15, f16, f5), (float) (i2 - 1), (float) i2};
                break;
            }
            i2++;
            f15 = f16;
        }
        l lVar = (l) list.get((int) fArr2[1]);
        l lVar2 = (l) list.get((int) fArr2[2]);
        float f17 = fArr2[0];
        if (lVar.f5034a == lVar2.f5034a) {
            List list2 = lVar.f5035b;
            int size2 = list2.size();
            List list3 = lVar2.f5035b;
            if (size2 == list3.size()) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    k kVar = (k) list2.get(i3);
                    k kVar2 = (k) list3.get(i3);
                    arrayList.add(new k(a.a(kVar.f5027a, kVar2.f5027a, f17), a.a(kVar.f5028b, kVar2.f5028b, f17), a.a(kVar.f5029c, kVar2.f5029c, f17), a.a(kVar.f5030d, kVar2.f5030d, f17), false, 0.0f, 0.0f, 0.0f));
                }
                return new l(lVar.f5034a, arrayList, a.c(lVar.f5036c, lVar2.f5036c, f17), a.c(lVar.f5037d, lVar2.f5037d, f17));
            }
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
    }

    public final l c() {
        List list = this.f5039b;
        return (l) list.get(list.size() - 1);
    }
}
