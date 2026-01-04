package i;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.StateSet;

public class o extends C0481k {

    /* renamed from: I  reason: collision with root package name */
    public int[][] f5557I;

    public o(o oVar, p pVar, Resources resources) {
        super(oVar, pVar, resources);
        if (oVar != null) {
            this.f5557I = oVar.f5557I;
        } else {
            this.f5557I = new int[this.f5513g.length][];
        }
    }

    public void e() {
        int[] iArr;
        int[][] iArr2 = this.f5557I;
        int[][] iArr3 = new int[iArr2.length][];
        for (int length = iArr2.length - 1; length >= 0; length--) {
            int[] iArr4 = this.f5557I[length];
            if (iArr4 != null) {
                iArr = (int[]) iArr4.clone();
            } else {
                iArr = null;
            }
            iArr3[length] = iArr;
        }
        this.f5557I = iArr3;
    }

    public final int f(int[] iArr) {
        int[][] iArr2 = this.f5557I;
        int i2 = this.h;
        for (int i3 = 0; i3 < i2; i3++) {
            if (StateSet.stateSetMatches(iArr2[i3], iArr)) {
                return i3;
            }
        }
        return -1;
    }

    public void growArray(int i2, int i3) {
        super.growArray(i2, i3);
        int[][] iArr = new int[i3][];
        System.arraycopy(this.f5557I, 0, iArr, 0, i2);
        this.f5557I = iArr;
    }

    public Drawable newDrawable() {
        return new p(this, (Resources) null);
    }

    public Drawable newDrawable(Resources resources) {
        return new p(this, resources);
    }
}
