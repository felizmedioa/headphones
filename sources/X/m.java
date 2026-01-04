package x;

import java.io.PrintStream;
import java.util.Arrays;
import v.c;

public class m {

    /* renamed from: a  reason: collision with root package name */
    public final int[] f7511a = new int[101];

    /* renamed from: b  reason: collision with root package name */
    public final c[] f7512b = new c[101];

    /* renamed from: c  reason: collision with root package name */
    public int f7513c;

    public m() {
        clear();
    }

    public final c a(int i2) {
        return this.f7512b[this.f7511a[i2]];
    }

    public void append(int i2, c cVar) {
        c[] cVarArr = this.f7512b;
        if (cVarArr[i2] != null) {
            remove(i2);
        }
        cVarArr[i2] = cVar;
        int i3 = this.f7513c;
        this.f7513c = i3 + 1;
        int[] iArr = this.f7511a;
        iArr[i3] = i2;
        Arrays.sort(iArr);
    }

    public void clear() {
        Arrays.fill(this.f7511a, 999);
        Arrays.fill(this.f7512b, (Object) null);
        this.f7513c = 0;
    }

    public void dump() {
        String str;
        PrintStream printStream = System.out;
        printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.f7511a, this.f7513c)));
        System.out.print("K: [");
        for (int i2 = 0; i2 < this.f7513c; i2++) {
            PrintStream printStream2 = System.out;
            StringBuilder sb = new StringBuilder();
            if (i2 == 0) {
                str = "";
            } else {
                str = ", ";
            }
            sb.append(str);
            sb.append(a(i2));
            printStream2.print(sb.toString());
        }
        System.out.println("]");
    }

    public void remove(int i2) {
        this.f7512b[i2] = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = this.f7513c;
            if (i3 < i5) {
                int[] iArr = this.f7511a;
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
                this.f7513c = i5 - 1;
                return;
            }
        }
    }
}
