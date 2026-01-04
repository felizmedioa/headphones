package G1;

import Q1.l;
import java.util.Arrays;
import java.util.Comparator;

public class i extends h {
    public static final void a(Object[] objArr, Object[] objArr2, int i2, int i3, int i4) {
        l.checkNotNullParameter(objArr, "<this>");
        l.checkNotNullParameter(objArr2, "destination");
        System.arraycopy(objArr, i3, objArr2, i2, i4 - i3);
    }

    public static final <T> void fill(T[] tArr, T t2, int i2, int i3) {
        l.checkNotNullParameter(tArr, "<this>");
        Arrays.fill(tArr, i2, i3, t2);
    }

    public static /* synthetic */ void fill$default(Object[] objArr, Object obj, int i2, int i3, int i4, Object obj2) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = objArr.length;
        }
        fill((T[]) objArr, obj, i2, i3);
    }

    public static final void sort(int[] iArr) {
        l.checkNotNullParameter(iArr, "<this>");
        if (iArr.length > 1) {
            Arrays.sort(iArr);
        }
    }

    public static /* synthetic */ void sort$default(Comparable[] comparableArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = comparableArr.length;
        }
        sort((T[]) comparableArr, i2, i3);
    }

    public static final <T> void sortWith(T[] tArr, Comparator<? super T> comparator) {
        l.checkNotNullParameter(tArr, "<this>");
        l.checkNotNullParameter(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }

    public static /* synthetic */ void sortWith$default(Object[] objArr, Comparator comparator, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = objArr.length;
        }
        sortWith(objArr, comparator, i2, i3);
    }

    public static final void fill(byte[] bArr, byte b3, int i2, int i3) {
        l.checkNotNullParameter(bArr, "<this>");
        Arrays.fill(bArr, i2, i3, b3);
    }

    public static /* synthetic */ void fill$default(byte[] bArr, byte b3, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = bArr.length;
        }
        fill(bArr, b3, i2, i3);
    }

    public static final void sort(long[] jArr) {
        l.checkNotNullParameter(jArr, "<this>");
        if (jArr.length > 1) {
            Arrays.sort(jArr);
        }
    }

    public static /* synthetic */ void sort$default(byte[] bArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = bArr.length;
        }
        sort(bArr, i2, i3);
    }

    public static final <T> void sortWith(T[] tArr, Comparator<? super T> comparator, int i2, int i3) {
        l.checkNotNullParameter(tArr, "<this>");
        l.checkNotNullParameter(comparator, "comparator");
        Arrays.sort(tArr, i2, i3, comparator);
    }

    public static final void fill(short[] sArr, short s2, int i2, int i3) {
        l.checkNotNullParameter(sArr, "<this>");
        Arrays.fill(sArr, i2, i3, s2);
    }

    public static /* synthetic */ void fill$default(short[] sArr, short s2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = sArr.length;
        }
        fill(sArr, s2, i2, i3);
    }

    public static final void sort(byte[] bArr) {
        l.checkNotNullParameter(bArr, "<this>");
        if (bArr.length > 1) {
            Arrays.sort(bArr);
        }
    }

    public static /* synthetic */ void sort$default(short[] sArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = sArr.length;
        }
        sort(sArr, i2, i3);
    }

    public static final void fill(int[] iArr, int i2, int i3, int i4) {
        l.checkNotNullParameter(iArr, "<this>");
        Arrays.fill(iArr, i3, i4, i2);
    }

    public static /* synthetic */ void fill$default(int[] iArr, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = iArr.length;
        }
        fill(iArr, i2, i3, i4);
    }

    public static final void sort(short[] sArr) {
        l.checkNotNullParameter(sArr, "<this>");
        if (sArr.length > 1) {
            Arrays.sort(sArr);
        }
    }

    public static /* synthetic */ void sort$default(int[] iArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = iArr.length;
        }
        sort(iArr, i2, i3);
    }

    public static final void fill(long[] jArr, long j2, int i2, int i3) {
        l.checkNotNullParameter(jArr, "<this>");
        Arrays.fill(jArr, i2, i3, j2);
    }

    public static /* synthetic */ void fill$default(long[] jArr, long j2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = jArr.length;
        }
        fill(jArr, j2, i2, i3);
    }

    public static final void sort(double[] dArr) {
        l.checkNotNullParameter(dArr, "<this>");
        if (dArr.length > 1) {
            Arrays.sort(dArr);
        }
    }

    public static /* synthetic */ void sort$default(long[] jArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = jArr.length;
        }
        sort(jArr, i2, i3);
    }

    public static final void fill(float[] fArr, float f2, int i2, int i3) {
        l.checkNotNullParameter(fArr, "<this>");
        Arrays.fill(fArr, i2, i3, f2);
    }

    public static /* synthetic */ void fill$default(float[] fArr, float f2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = fArr.length;
        }
        fill(fArr, f2, i2, i3);
    }

    public static final void sort(float[] fArr) {
        l.checkNotNullParameter(fArr, "<this>");
        if (fArr.length > 1) {
            Arrays.sort(fArr);
        }
    }

    public static /* synthetic */ void sort$default(float[] fArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = fArr.length;
        }
        sort(fArr, i2, i3);
    }

    public static final void fill(double[] dArr, double d3, int i2, int i3) {
        l.checkNotNullParameter(dArr, "<this>");
        Arrays.fill(dArr, i2, i3, d3);
    }

    public static /* synthetic */ void fill$default(double[] dArr, double d3, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = dArr.length;
        }
        fill(dArr, d3, i2, i3);
    }

    public static final void sort(char[] cArr) {
        l.checkNotNullParameter(cArr, "<this>");
        if (cArr.length > 1) {
            Arrays.sort(cArr);
        }
    }

    public static /* synthetic */ void sort$default(double[] dArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = dArr.length;
        }
        sort(dArr, i2, i3);
    }

    public static final void fill(boolean[] zArr, boolean z2, int i2, int i3) {
        l.checkNotNullParameter(zArr, "<this>");
        Arrays.fill(zArr, i2, i3, z2);
    }

    public static /* synthetic */ void fill$default(boolean[] zArr, boolean z2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = zArr.length;
        }
        fill(zArr, z2, i2, i3);
    }

    public static final <T> void sort(T[] tArr) {
        l.checkNotNullParameter(tArr, "<this>");
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    public static /* synthetic */ void sort$default(char[] cArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = cArr.length;
        }
        sort(cArr, i2, i3);
    }

    public static final void fill(char[] cArr, char c3, int i2, int i3) {
        l.checkNotNullParameter(cArr, "<this>");
        Arrays.fill(cArr, i2, i3, c3);
    }

    public static /* synthetic */ void fill$default(char[] cArr, char c3, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = cArr.length;
        }
        fill(cArr, c3, i2, i3);
    }

    public static final <T extends Comparable<? super T>> void sort(T[] tArr, int i2, int i3) {
        l.checkNotNullParameter(tArr, "<this>");
        Arrays.sort(tArr, i2, i3);
    }

    public static /* synthetic */ void sort$default(Object[] objArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = objArr.length;
        }
        sort((T[]) objArr, i2, i3);
    }

    public static final void sort(byte[] bArr, int i2, int i3) {
        l.checkNotNullParameter(bArr, "<this>");
        Arrays.sort(bArr, i2, i3);
    }

    public static final void sort(short[] sArr, int i2, int i3) {
        l.checkNotNullParameter(sArr, "<this>");
        Arrays.sort(sArr, i2, i3);
    }

    public static final void sort(int[] iArr, int i2, int i3) {
        l.checkNotNullParameter(iArr, "<this>");
        Arrays.sort(iArr, i2, i3);
    }

    public static final void sort(long[] jArr, int i2, int i3) {
        l.checkNotNullParameter(jArr, "<this>");
        Arrays.sort(jArr, i2, i3);
    }

    public static final void sort(float[] fArr, int i2, int i3) {
        l.checkNotNullParameter(fArr, "<this>");
        Arrays.sort(fArr, i2, i3);
    }

    public static final void sort(double[] dArr, int i2, int i3) {
        l.checkNotNullParameter(dArr, "<this>");
        Arrays.sort(dArr, i2, i3);
    }

    public static final void sort(char[] cArr, int i2, int i3) {
        l.checkNotNullParameter(cArr, "<this>");
        Arrays.sort(cArr, i2, i3);
    }

    public static final <T> void sort(T[] tArr, int i2, int i3) {
        l.checkNotNullParameter(tArr, "<this>");
        Arrays.sort(tArr, i2, i3);
    }
}
