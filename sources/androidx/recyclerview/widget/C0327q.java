package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* renamed from: androidx.recyclerview.widget.q  reason: case insensitive filesystem */
public final class C0327q implements L {

    /* renamed from: a  reason: collision with root package name */
    public int f3870a;

    /* renamed from: b  reason: collision with root package name */
    public int f3871b;

    /* renamed from: c  reason: collision with root package name */
    public int[] f3872c;

    /* renamed from: d  reason: collision with root package name */
    public int f3873d;

    public final void a(RecyclerView recyclerView, boolean z2) {
        this.f3873d = 0;
        int[] iArr = this.f3872c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        RecyclerView.f fVar = recyclerView.f3605m;
        if (recyclerView.f3603l != null && fVar != null && fVar.f3646j) {
            if (z2) {
                if (!recyclerView.f3588d.g()) {
                    fVar.collectInitialPrefetchPositions(recyclerView.f3603l.a(), this);
                }
            } else if (!recyclerView.J()) {
                fVar.collectAdjacentPrefetchPositions(this.f3870a, this.f3871b, recyclerView.f3593f0, this);
            }
            int i2 = this.f3873d;
            if (i2 > fVar.f3647k) {
                fVar.f3647k = i2;
                fVar.f3648l = z2;
                recyclerView.f3584b.k();
            }
        }
    }

    public void addPosition(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        } else if (i3 >= 0) {
            int i4 = this.f3873d;
            int i5 = i4 * 2;
            int[] iArr = this.f3872c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f3872c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i5 >= iArr.length) {
                int[] iArr3 = new int[(i4 * 4)];
                this.f3872c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f3872c;
            iArr4[i5] = i2;
            iArr4[i5 + 1] = i3;
            this.f3873d++;
        } else {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
    }
}
