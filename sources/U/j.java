package u;

import I.c;
import java.util.Arrays;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public m f6972a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f6973b;

    public j(k kVar) {
        this.f6973b = kVar;
    }

    public void add(m mVar) {
        for (int i2 = 0; i2 < 9; i2++) {
            float[] fArr = this.f6972a.f6989i;
            float f2 = fArr[i2] + mVar.f6989i[i2];
            fArr[i2] = f2;
            if (Math.abs(f2) < 1.0E-4f) {
                this.f6972a.f6989i[i2] = 0.0f;
            }
        }
    }

    public void init(m mVar) {
        this.f6972a = mVar;
    }

    public void reset() {
        Arrays.fill(this.f6972a.f6989i, 0.0f);
    }

    public final String toString() {
        String str = "[ ";
        if (this.f6972a != null) {
            for (int i2 = 0; i2 < 9; i2++) {
                StringBuilder n2 = c.n(str);
                n2.append(this.f6972a.f6989i[i2]);
                n2.append(" ");
                str = n2.toString();
            }
        }
        return str + "] " + this.f6972a;
    }
}
