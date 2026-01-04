package G1;

import H1.a;
import P1.p;
import Q1.l;
import S1.d;
import U1.b;
import U1.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class j extends i {
    public static List b(Object[] objArr) {
        l.checkNotNullParameter(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            return o.f967a;
        }
        if (length != 1) {
            l.checkNotNullParameter(objArr, "<this>");
            l.checkNotNullParameter(objArr, "<this>");
            return new ArrayList(new e(objArr, false));
        }
        List singletonList = Collections.singletonList(objArr[0]);
        l.checkNotNullExpressionValue(singletonList, "singletonList(element)");
        return singletonList;
    }

    public static final <T> void forEach(T[] tArr, P1.l lVar) {
        l.checkNotNullParameter(tArr, "<this>");
        l.checkNotNullParameter(lVar, "action");
        for (T g2 : tArr) {
            lVar.g(g2);
        }
    }

    public static final <T> void forEachIndexed(T[] tArr, p pVar) {
        l.checkNotNullParameter(tArr, "<this>");
        l.checkNotNullParameter(pVar, "action");
        int length = tArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            pVar.f(Integer.valueOf(i3), tArr[i2]);
            i2++;
            i3++;
        }
    }

    public static final <T> void reverse(T[] tArr) {
        l.checkNotNullParameter(tArr, "<this>");
        int length = (tArr.length / 2) - 1;
        if (length >= 0) {
            l.checkNotNullParameter(tArr, "<this>");
            int length2 = tArr.length - 1;
            b a3 = new c(0, length).iterator();
            while (a3.f1762c) {
                int a4 = a3.a();
                T t2 = tArr[a4];
                tArr[a4] = tArr[length2];
                tArr[length2] = t2;
                length2--;
            }
        }
    }

    public static final void shuffle(byte[] bArr, d dVar) {
        l.checkNotNullParameter(bArr, "<this>");
        l.checkNotNullParameter(dVar, "random");
        l.checkNotNullParameter(bArr, "<this>");
        for (int length = bArr.length - 1; length > 0; length--) {
            int c3 = dVar.c(length + 1);
            byte b3 = bArr[length];
            bArr[length] = bArr[c3];
            bArr[c3] = b3;
        }
    }

    public static final <T, R extends Comparable<? super R>> void sortBy(T[] tArr, P1.l lVar) {
        l.checkNotNullParameter(tArr, "<this>");
        l.checkNotNullParameter(lVar, "selector");
        if (tArr.length > 1) {
            i.sortWith(tArr, new a(lVar));
        }
    }

    public static final <T, R extends Comparable<? super R>> void sortByDescending(T[] tArr, P1.l lVar) {
        l.checkNotNullParameter(tArr, "<this>");
        l.checkNotNullParameter(lVar, "selector");
        if (tArr.length > 1) {
            i.sortWith(tArr, new H1.b(lVar));
        }
    }

    public static final <T extends Comparable<? super T>> void sortDescending(T[] tArr) {
        l.checkNotNullParameter(tArr, "<this>");
        H1.c cVar = H1.c.f1110c;
        l.checkNotNull(cVar, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder>{ kotlin.TypeAliasesKt.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder> }");
        i.sortWith(tArr, cVar);
    }

    public static final void forEach(byte[] bArr, P1.l lVar) {
        l.checkNotNullParameter(bArr, "<this>");
        l.checkNotNullParameter(lVar, "action");
        for (byte valueOf : bArr) {
            lVar.g(Byte.valueOf(valueOf));
        }
    }

    public static final void forEachIndexed(byte[] bArr, p pVar) {
        l.checkNotNullParameter(bArr, "<this>");
        l.checkNotNullParameter(pVar, "action");
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            pVar.f(Integer.valueOf(i3), Byte.valueOf(bArr[i2]));
            i2++;
            i3++;
        }
    }

    public static final void forEach(short[] sArr, P1.l lVar) {
        l.checkNotNullParameter(sArr, "<this>");
        l.checkNotNullParameter(lVar, "action");
        for (short valueOf : sArr) {
            lVar.g(Short.valueOf(valueOf));
        }
    }

    public static final void forEachIndexed(short[] sArr, p pVar) {
        l.checkNotNullParameter(sArr, "<this>");
        l.checkNotNullParameter(pVar, "action");
        int length = sArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            pVar.f(Integer.valueOf(i3), Short.valueOf(sArr[i2]));
            i2++;
            i3++;
        }
    }

    public static final <T extends Comparable<? super T>> void sortDescending(T[] tArr, int i2, int i3) {
        l.checkNotNullParameter(tArr, "<this>");
        H1.c cVar = H1.c.f1110c;
        l.checkNotNull(cVar, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder>{ kotlin.TypeAliasesKt.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder> }");
        i.sortWith(tArr, cVar, i2, i3);
    }

    public static final void forEach(int[] iArr, P1.l lVar) {
        l.checkNotNullParameter(iArr, "<this>");
        l.checkNotNullParameter(lVar, "action");
        for (int valueOf : iArr) {
            lVar.g(Integer.valueOf(valueOf));
        }
    }

    public static final void forEachIndexed(int[] iArr, p pVar) {
        l.checkNotNullParameter(iArr, "<this>");
        l.checkNotNullParameter(pVar, "action");
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            pVar.f(Integer.valueOf(i3), Integer.valueOf(iArr[i2]));
            i2++;
            i3++;
        }
    }

    public static final void forEach(long[] jArr, P1.l lVar) {
        l.checkNotNullParameter(jArr, "<this>");
        l.checkNotNullParameter(lVar, "action");
        for (long valueOf : jArr) {
            lVar.g(Long.valueOf(valueOf));
        }
    }

    public static final void forEachIndexed(long[] jArr, p pVar) {
        l.checkNotNullParameter(jArr, "<this>");
        l.checkNotNullParameter(pVar, "action");
        int length = jArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            pVar.f(Integer.valueOf(i3), Long.valueOf(jArr[i2]));
            i2++;
            i3++;
        }
    }

    public static final void sortDescending(byte[] bArr) {
        l.checkNotNullParameter(bArr, "<this>");
        if (bArr.length > 1) {
            i.sort(bArr);
            reverse(bArr);
        }
    }

    public static final void forEach(float[] fArr, P1.l lVar) {
        l.checkNotNullParameter(fArr, "<this>");
        l.checkNotNullParameter(lVar, "action");
        for (float valueOf : fArr) {
            lVar.g(Float.valueOf(valueOf));
        }
    }

    public static final void forEachIndexed(float[] fArr, p pVar) {
        l.checkNotNullParameter(fArr, "<this>");
        l.checkNotNullParameter(pVar, "action");
        int length = fArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            pVar.f(Integer.valueOf(i3), Float.valueOf(fArr[i2]));
            i2++;
            i3++;
        }
    }

    public static final void forEach(double[] dArr, P1.l lVar) {
        l.checkNotNullParameter(dArr, "<this>");
        l.checkNotNullParameter(lVar, "action");
        for (double valueOf : dArr) {
            lVar.g(Double.valueOf(valueOf));
        }
    }

    public static final void forEachIndexed(double[] dArr, p pVar) {
        l.checkNotNullParameter(dArr, "<this>");
        l.checkNotNullParameter(pVar, "action");
        int length = dArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            pVar.f(Integer.valueOf(i3), Double.valueOf(dArr[i2]));
            i2++;
            i3++;
        }
    }

    public static final void shuffle(char[] cArr, d dVar) {
        l.checkNotNullParameter(cArr, "<this>");
        l.checkNotNullParameter(dVar, "random");
        l.checkNotNullParameter(cArr, "<this>");
        for (int length = cArr.length - 1; length > 0; length--) {
            int c3 = dVar.c(length + 1);
            char c4 = cArr[length];
            cArr[length] = cArr[c3];
            cArr[c3] = c4;
        }
    }

    public static final void forEach(boolean[] zArr, P1.l lVar) {
        l.checkNotNullParameter(zArr, "<this>");
        l.checkNotNullParameter(lVar, "action");
        for (boolean valueOf : zArr) {
            lVar.g(Boolean.valueOf(valueOf));
        }
    }

    public static final void forEachIndexed(boolean[] zArr, p pVar) {
        l.checkNotNullParameter(zArr, "<this>");
        l.checkNotNullParameter(pVar, "action");
        int length = zArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            pVar.f(Integer.valueOf(i3), Boolean.valueOf(zArr[i2]));
            i2++;
            i3++;
        }
    }

    public static final void sortDescending(short[] sArr) {
        l.checkNotNullParameter(sArr, "<this>");
        if (sArr.length > 1) {
            i.sort(sArr);
            reverse(sArr);
        }
    }

    public static final void forEach(char[] cArr, P1.l lVar) {
        l.checkNotNullParameter(cArr, "<this>");
        l.checkNotNullParameter(lVar, "action");
        for (char valueOf : cArr) {
            lVar.g(Character.valueOf(valueOf));
        }
    }

    public static final void forEachIndexed(char[] cArr, p pVar) {
        l.checkNotNullParameter(cArr, "<this>");
        l.checkNotNullParameter(pVar, "action");
        int length = cArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            pVar.f(Integer.valueOf(i3), Character.valueOf(cArr[i2]));
            i2++;
            i3++;
        }
    }

    public static final void reverse(byte[] bArr) {
        l.checkNotNullParameter(bArr, "<this>");
        int length = (bArr.length / 2) - 1;
        if (length >= 0) {
            l.checkNotNullParameter(bArr, "<this>");
            int length2 = bArr.length - 1;
            b a3 = new c(0, length).iterator();
            while (a3.f1762c) {
                int a4 = a3.a();
                byte b3 = bArr[a4];
                bArr[a4] = bArr[length2];
                bArr[length2] = b3;
                length2--;
            }
        }
    }

    public static final void sortDescending(int[] iArr) {
        l.checkNotNullParameter(iArr, "<this>");
        if (iArr.length > 1) {
            i.sort(iArr);
            reverse(iArr);
        }
    }

    public static final void shuffle(double[] dArr, d dVar) {
        l.checkNotNullParameter(dArr, "<this>");
        l.checkNotNullParameter(dVar, "random");
        l.checkNotNullParameter(dArr, "<this>");
        for (int length = dArr.length - 1; length > 0; length--) {
            int c3 = dVar.c(length + 1);
            double d3 = dArr[length];
            dArr[length] = dArr[c3];
            dArr[c3] = d3;
        }
    }

    public static final void sortDescending(long[] jArr) {
        l.checkNotNullParameter(jArr, "<this>");
        if (jArr.length > 1) {
            i.sort(jArr);
            reverse(jArr);
        }
    }

    public static final void sortDescending(float[] fArr) {
        l.checkNotNullParameter(fArr, "<this>");
        if (fArr.length > 1) {
            i.sort(fArr);
            reverse(fArr);
        }
    }

    public static final void reverse(short[] sArr) {
        l.checkNotNullParameter(sArr, "<this>");
        int length = (sArr.length / 2) - 1;
        if (length >= 0) {
            l.checkNotNullParameter(sArr, "<this>");
            int length2 = sArr.length - 1;
            b a3 = new c(0, length).iterator();
            while (a3.f1762c) {
                int a4 = a3.a();
                short s2 = sArr[a4];
                sArr[a4] = sArr[length2];
                sArr[length2] = s2;
                length2--;
            }
        }
    }

    public static final void shuffle(float[] fArr, d dVar) {
        l.checkNotNullParameter(fArr, "<this>");
        l.checkNotNullParameter(dVar, "random");
        l.checkNotNullParameter(fArr, "<this>");
        for (int length = fArr.length - 1; length > 0; length--) {
            int c3 = dVar.c(length + 1);
            float f2 = fArr[length];
            fArr[length] = fArr[c3];
            fArr[c3] = f2;
        }
    }

    public static final void sortDescending(double[] dArr) {
        l.checkNotNullParameter(dArr, "<this>");
        if (dArr.length > 1) {
            i.sort(dArr);
            reverse(dArr);
        }
    }

    public static final void sortDescending(char[] cArr) {
        l.checkNotNullParameter(cArr, "<this>");
        if (cArr.length > 1) {
            i.sort(cArr);
            reverse(cArr);
        }
    }

    public static final void shuffle(int[] iArr, d dVar) {
        l.checkNotNullParameter(iArr, "<this>");
        l.checkNotNullParameter(dVar, "random");
        l.checkNotNullParameter(iArr, "<this>");
        for (int length = iArr.length - 1; length > 0; length--) {
            int c3 = dVar.c(length + 1);
            int i2 = iArr[length];
            iArr[length] = iArr[c3];
            iArr[c3] = i2;
        }
    }

    public static final void sortDescending(byte[] bArr, int i2, int i3) {
        l.checkNotNullParameter(bArr, "<this>");
        i.sort(bArr, i2, i3);
        reverse(bArr, i2, i3);
    }

    public static final void reverse(int[] iArr) {
        l.checkNotNullParameter(iArr, "<this>");
        int length = (iArr.length / 2) - 1;
        if (length >= 0) {
            l.checkNotNullParameter(iArr, "<this>");
            int length2 = iArr.length - 1;
            b a3 = new c(0, length).iterator();
            while (a3.f1762c) {
                int a4 = a3.a();
                int i2 = iArr[a4];
                iArr[a4] = iArr[length2];
                iArr[length2] = i2;
                length2--;
            }
        }
    }

    public static final void sortDescending(short[] sArr, int i2, int i3) {
        l.checkNotNullParameter(sArr, "<this>");
        i.sort(sArr, i2, i3);
        reverse(sArr, i2, i3);
    }

    public static final void sortDescending(int[] iArr, int i2, int i3) {
        l.checkNotNullParameter(iArr, "<this>");
        i.sort(iArr, i2, i3);
        reverse(iArr, i2, i3);
    }

    public static final void shuffle(long[] jArr, d dVar) {
        l.checkNotNullParameter(jArr, "<this>");
        l.checkNotNullParameter(dVar, "random");
        l.checkNotNullParameter(jArr, "<this>");
        for (int length = jArr.length - 1; length > 0; length--) {
            int c3 = dVar.c(length + 1);
            long j2 = jArr[length];
            jArr[length] = jArr[c3];
            jArr[c3] = j2;
        }
    }

    public static final void sortDescending(long[] jArr, int i2, int i3) {
        l.checkNotNullParameter(jArr, "<this>");
        i.sort(jArr, i2, i3);
        reverse(jArr, i2, i3);
    }

    public static final void sortDescending(float[] fArr, int i2, int i3) {
        l.checkNotNullParameter(fArr, "<this>");
        i.sort(fArr, i2, i3);
        reverse(fArr, i2, i3);
    }

    public static final void sortDescending(double[] dArr, int i2, int i3) {
        l.checkNotNullParameter(dArr, "<this>");
        i.sort(dArr, i2, i3);
        reverse(dArr, i2, i3);
    }

    public static final void reverse(long[] jArr) {
        l.checkNotNullParameter(jArr, "<this>");
        int length = (jArr.length / 2) - 1;
        if (length >= 0) {
            l.checkNotNullParameter(jArr, "<this>");
            int length2 = jArr.length - 1;
            b a3 = new c(0, length).iterator();
            while (a3.f1762c) {
                int a4 = a3.a();
                long j2 = jArr[a4];
                jArr[a4] = jArr[length2];
                jArr[length2] = j2;
                length2--;
            }
        }
    }

    public static final <T> void shuffle(T[] tArr, d dVar) {
        l.checkNotNullParameter(tArr, "<this>");
        l.checkNotNullParameter(dVar, "random");
        l.checkNotNullParameter(tArr, "<this>");
        for (int length = tArr.length - 1; length > 0; length--) {
            int c3 = dVar.c(length + 1);
            T t2 = tArr[length];
            tArr[length] = tArr[c3];
            tArr[c3] = t2;
        }
    }

    public static final void sortDescending(char[] cArr, int i2, int i3) {
        l.checkNotNullParameter(cArr, "<this>");
        i.sort(cArr, i2, i3);
        reverse(cArr, i2, i3);
    }

    public static final void shuffle(short[] sArr, d dVar) {
        l.checkNotNullParameter(sArr, "<this>");
        l.checkNotNullParameter(dVar, "random");
        l.checkNotNullParameter(sArr, "<this>");
        for (int length = sArr.length - 1; length > 0; length--) {
            int c3 = dVar.c(length + 1);
            short s2 = sArr[length];
            sArr[length] = sArr[c3];
            sArr[c3] = s2;
        }
    }

    public static final void reverse(float[] fArr) {
        l.checkNotNullParameter(fArr, "<this>");
        int length = (fArr.length / 2) - 1;
        if (length >= 0) {
            l.checkNotNullParameter(fArr, "<this>");
            int length2 = fArr.length - 1;
            b a3 = new c(0, length).iterator();
            while (a3.f1762c) {
                int a4 = a3.a();
                float f2 = fArr[a4];
                fArr[a4] = fArr[length2];
                fArr[length2] = f2;
                length2--;
            }
        }
    }

    public static final void shuffle(boolean[] zArr, d dVar) {
        l.checkNotNullParameter(zArr, "<this>");
        l.checkNotNullParameter(dVar, "random");
        l.checkNotNullParameter(zArr, "<this>");
        for (int length = zArr.length - 1; length > 0; length--) {
            int c3 = dVar.c(length + 1);
            boolean z2 = zArr[length];
            zArr[length] = zArr[c3];
            zArr[c3] = z2;
        }
    }

    public static final void reverse(double[] dArr) {
        l.checkNotNullParameter(dArr, "<this>");
        int length = (dArr.length / 2) - 1;
        if (length >= 0) {
            l.checkNotNullParameter(dArr, "<this>");
            int length2 = dArr.length - 1;
            b a3 = new c(0, length).iterator();
            while (a3.f1762c) {
                int a4 = a3.a();
                double d3 = dArr[a4];
                dArr[a4] = dArr[length2];
                dArr[length2] = d3;
                length2--;
            }
        }
    }

    public static final <T> void shuffle(T[] tArr) {
        l.checkNotNullParameter(tArr, "<this>");
        shuffle(tArr, (d) d.f1691a);
    }

    public static final void shuffle(byte[] bArr) {
        l.checkNotNullParameter(bArr, "<this>");
        shuffle(bArr, (d) d.f1691a);
    }

    public static final void shuffle(short[] sArr) {
        l.checkNotNullParameter(sArr, "<this>");
        shuffle(sArr, (d) d.f1691a);
    }

    public static final void shuffle(int[] iArr) {
        l.checkNotNullParameter(iArr, "<this>");
        shuffle(iArr, (d) d.f1691a);
    }

    public static final void shuffle(long[] jArr) {
        l.checkNotNullParameter(jArr, "<this>");
        shuffle(jArr, (d) d.f1691a);
    }

    public static final void shuffle(float[] fArr) {
        l.checkNotNullParameter(fArr, "<this>");
        shuffle(fArr, (d) d.f1691a);
    }

    public static final void shuffle(double[] dArr) {
        l.checkNotNullParameter(dArr, "<this>");
        shuffle(dArr, (d) d.f1691a);
    }

    public static final void shuffle(boolean[] zArr) {
        l.checkNotNullParameter(zArr, "<this>");
        shuffle(zArr, (d) d.f1691a);
    }

    public static final void shuffle(char[] cArr) {
        l.checkNotNullParameter(cArr, "<this>");
        shuffle(cArr, (d) d.f1691a);
    }

    public static final void reverse(boolean[] zArr) {
        l.checkNotNullParameter(zArr, "<this>");
        int length = (zArr.length / 2) - 1;
        if (length >= 0) {
            l.checkNotNullParameter(zArr, "<this>");
            int length2 = zArr.length - 1;
            b a3 = new c(0, length).iterator();
            while (a3.f1762c) {
                int a4 = a3.a();
                boolean z2 = zArr[a4];
                zArr[a4] = zArr[length2];
                zArr[length2] = z2;
                length2--;
            }
        }
    }

    public static final void reverse(char[] cArr) {
        l.checkNotNullParameter(cArr, "<this>");
        int length = (cArr.length / 2) - 1;
        if (length >= 0) {
            l.checkNotNullParameter(cArr, "<this>");
            int length2 = cArr.length - 1;
            b a3 = new c(0, length).iterator();
            while (a3.f1762c) {
                int a4 = a3.a();
                char c3 = cArr[a4];
                cArr[a4] = cArr[length2];
                cArr[length2] = c3;
                length2--;
            }
        }
    }

    public static final <T> void reverse(T[] tArr, int i2, int i3) {
        l.checkNotNullParameter(tArr, "<this>");
        c.f958a.checkRangeIndexes$kotlin_stdlib(i2, i3, tArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 != i4) {
            int i5 = i3 - 1;
            while (i2 < i4) {
                T t2 = tArr[i2];
                tArr[i2] = tArr[i5];
                tArr[i5] = t2;
                i5--;
                i2++;
            }
        }
    }

    public static final void reverse(byte[] bArr, int i2, int i3) {
        l.checkNotNullParameter(bArr, "<this>");
        c.f958a.checkRangeIndexes$kotlin_stdlib(i2, i3, bArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 != i4) {
            int i5 = i3 - 1;
            while (i2 < i4) {
                byte b3 = bArr[i2];
                bArr[i2] = bArr[i5];
                bArr[i5] = b3;
                i5--;
                i2++;
            }
        }
    }

    public static final void reverse(short[] sArr, int i2, int i3) {
        l.checkNotNullParameter(sArr, "<this>");
        c.f958a.checkRangeIndexes$kotlin_stdlib(i2, i3, sArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 != i4) {
            int i5 = i3 - 1;
            while (i2 < i4) {
                short s2 = sArr[i2];
                sArr[i2] = sArr[i5];
                sArr[i5] = s2;
                i5--;
                i2++;
            }
        }
    }

    public static final void reverse(int[] iArr, int i2, int i3) {
        l.checkNotNullParameter(iArr, "<this>");
        c.f958a.checkRangeIndexes$kotlin_stdlib(i2, i3, iArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 != i4) {
            int i5 = i3 - 1;
            while (i2 < i4) {
                int i6 = iArr[i2];
                iArr[i2] = iArr[i5];
                iArr[i5] = i6;
                i5--;
                i2++;
            }
        }
    }

    public static final void reverse(long[] jArr, int i2, int i3) {
        l.checkNotNullParameter(jArr, "<this>");
        c.f958a.checkRangeIndexes$kotlin_stdlib(i2, i3, jArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 != i4) {
            int i5 = i3 - 1;
            while (i2 < i4) {
                long j2 = jArr[i2];
                jArr[i2] = jArr[i5];
                jArr[i5] = j2;
                i5--;
                i2++;
            }
        }
    }

    public static final void reverse(float[] fArr, int i2, int i3) {
        l.checkNotNullParameter(fArr, "<this>");
        c.f958a.checkRangeIndexes$kotlin_stdlib(i2, i3, fArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 != i4) {
            int i5 = i3 - 1;
            while (i2 < i4) {
                float f2 = fArr[i2];
                fArr[i2] = fArr[i5];
                fArr[i5] = f2;
                i5--;
                i2++;
            }
        }
    }

    public static final void reverse(double[] dArr, int i2, int i3) {
        l.checkNotNullParameter(dArr, "<this>");
        c.f958a.checkRangeIndexes$kotlin_stdlib(i2, i3, dArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 != i4) {
            int i5 = i3 - 1;
            while (i2 < i4) {
                double d3 = dArr[i2];
                dArr[i2] = dArr[i5];
                dArr[i5] = d3;
                i5--;
                i2++;
            }
        }
    }

    public static final void reverse(boolean[] zArr, int i2, int i3) {
        l.checkNotNullParameter(zArr, "<this>");
        c.f958a.checkRangeIndexes$kotlin_stdlib(i2, i3, zArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 != i4) {
            int i5 = i3 - 1;
            while (i2 < i4) {
                boolean z2 = zArr[i2];
                zArr[i2] = zArr[i5];
                zArr[i5] = z2;
                i5--;
                i2++;
            }
        }
    }

    public static final void reverse(char[] cArr, int i2, int i3) {
        l.checkNotNullParameter(cArr, "<this>");
        c.f958a.checkRangeIndexes$kotlin_stdlib(i2, i3, cArr.length);
        int i4 = (i2 + i3) / 2;
        if (i2 != i4) {
            int i5 = i3 - 1;
            while (i2 < i4) {
                char c3 = cArr[i2];
                cArr[i2] = cArr[i5];
                cArr[i5] = c3;
                i5--;
                i2++;
            }
        }
    }
}
