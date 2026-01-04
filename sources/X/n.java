package x;

import java.io.PrintStream;
import java.util.Arrays;

public final class n {

    /* renamed from: a  reason: collision with root package name */
    public int[] f7514a;

    /* renamed from: b  reason: collision with root package name */
    public float[][] f7515b;

    /* renamed from: c  reason: collision with root package name */
    public int f7516c;

    public void append(int i2, float[] fArr) {
        float[][] fArr2 = this.f7515b;
        if (fArr2[i2] != null) {
            remove(i2);
        }
        fArr2[i2] = fArr;
        int i3 = this.f7516c;
        this.f7516c = i3 + 1;
        int[] iArr = this.f7514a;
        iArr[i3] = i2;
        Arrays.sort(iArr);
    }

    public void clear() {
        Arrays.fill(this.f7514a, 999);
        Arrays.fill(this.f7515b, (Object) null);
        this.f7516c = 0;
    }

    public void dump() {
        String str;
        PrintStream printStream = System.out;
        printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.f7514a, this.f7516c)));
        System.out.print("K: [");
        for (int i2 = 0; i2 < this.f7516c; i2++) {
            PrintStream printStream2 = System.out;
            StringBuilder sb = new StringBuilder();
            if (i2 == 0) {
                str = "";
            } else {
                str = ", ";
            }
            sb.append(str);
            sb.append(Arrays.toString(this.f7515b[this.f7514a[i2]]));
            printStream2.print(sb.toString());
        }
        System.out.println("]");
    }

    public void remove(int i2) {
        this.f7515b[i2] = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = this.f7516c;
            if (i3 < i5) {
                int[] iArr = this.f7514a;
                if (i2 == iArr[i3]) {
                    iArr[i3] = 999;
                    i4++;
                }
                if (i3 != i4) {
                    iArr[i3] = iArr[i4];
                }
                i4++;
                i3++;
            } else {
                this.f7516c = i5 - 1;
                return;
            }
        }
    }
}
