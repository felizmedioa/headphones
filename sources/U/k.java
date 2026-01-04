package u;

import F.c;
import java.util.Arrays;

public class k extends c {

    /* renamed from: f  reason: collision with root package name */
    public m[] f6974f = new m[128];

    /* renamed from: g  reason: collision with root package name */
    public m[] f6975g = new m[128];
    public int h = 0;

    /* renamed from: i  reason: collision with root package name */
    public final j f6976i = new j(this);

    public k(d dVar) {
        super(dVar);
    }

    public final m a(boolean[] zArr) {
        int i2 = -1;
        for (int i3 = 0; i3 < this.h; i3++) {
            m mVar = this.f6974f[i3];
            if (!zArr[mVar.f6984c]) {
                j jVar = this.f6976i;
                jVar.init(mVar);
                int i4 = 8;
                if (i2 != -1) {
                    m mVar2 = this.f6974f[i2];
                    while (true) {
                        if (i4 < 0) {
                            break;
                        }
                        float f2 = mVar2.f6989i[i4];
                        float f3 = jVar.f6972a.f6989i[i4];
                        if (f3 == f2) {
                            i4--;
                        } else if (f3 >= f2) {
                        }
                    }
                } else {
                    while (true) {
                        if (i4 < 0) {
                            break;
                        }
                        float f4 = jVar.f6972a.f6989i[i4];
                        if (f4 > 0.0f) {
                            break;
                        } else if (f4 < 0.0f) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                }
                i2 = i3;
            }
        }
        if (i2 == -1) {
            return null;
        }
        return this.f6974f[i2];
    }

    public void addError(m mVar) {
        j jVar = this.f6976i;
        jVar.init(mVar);
        jVar.reset();
        mVar.f6989i[mVar.f6986e] = 1.0f;
        i(mVar);
    }

    public void clear() {
        this.h = 0;
        this.f6938b = 0.0f;
    }

    public final boolean e() {
        if (this.h == 0) {
            return true;
        }
        return false;
    }

    public final void i(m mVar) {
        int i2;
        int i3 = this.h + 1;
        m[] mVarArr = this.f6974f;
        if (i3 > mVarArr.length) {
            m[] mVarArr2 = (m[]) Arrays.copyOf(mVarArr, mVarArr.length * 2);
            this.f6974f = mVarArr2;
            this.f6975g = (m[]) Arrays.copyOf(mVarArr2, mVarArr2.length * 2);
        }
        m[] mVarArr3 = this.f6974f;
        int i4 = this.h;
        mVarArr3[i4] = mVar;
        int i5 = i4 + 1;
        this.h = i5;
        if (i5 > 1 && mVarArr3[i4].f6984c > mVar.f6984c) {
            int i6 = 0;
            while (true) {
                i2 = this.h;
                if (i6 >= i2) {
                    break;
                }
                this.f6975g[i6] = this.f6974f[i6];
                i6++;
            }
            Arrays.sort(this.f6975g, 0, i2, new c(3));
            for (int i7 = 0; i7 < this.h; i7++) {
                this.f6974f[i7] = this.f6975g[i7];
            }
        }
        mVar.f6982a = true;
        mVar.addToRow(this);
    }

    public final void j(m mVar) {
        int i2 = 0;
        while (i2 < this.h) {
            if (this.f6974f[i2] == mVar) {
                while (true) {
                    int i3 = this.h;
                    if (i2 < i3 - 1) {
                        m[] mVarArr = this.f6974f;
                        int i4 = i2 + 1;
                        mVarArr[i2] = mVarArr[i4];
                        i2 = i4;
                    } else {
                        this.h = i3 - 1;
                        mVar.f6982a = false;
                        return;
                    }
                }
            } else {
                i2++;
            }
        }
    }

    public final String toString() {
        String str = " goal -> (" + this.f6938b + ") : ";
        for (int i2 = 0; i2 < this.h; i2++) {
            m mVar = this.f6974f[i2];
            j jVar = this.f6976i;
            jVar.init(mVar);
            str = str + jVar + " ";
        }
        return str;
    }

    public void updateFromRow(f fVar, c cVar, boolean z2) {
        c cVar2 = cVar;
        m mVar = cVar2.f6937a;
        if (mVar != null) {
            b bVar = cVar2.f6940d;
            int g2 = bVar.g();
            for (int i2 = 0; i2 < g2; i2++) {
                m d3 = bVar.d(i2);
                float a3 = bVar.a(i2);
                j jVar = this.f6976i;
                jVar.init(d3);
                boolean z3 = jVar.f6972a.f6982a;
                float[] fArr = mVar.f6989i;
                if (z3) {
                    boolean z4 = true;
                    for (int i3 = 0; i3 < 9; i3++) {
                        float[] fArr2 = jVar.f6972a.f6989i;
                        float f2 = (fArr[i3] * a3) + fArr2[i3];
                        fArr2[i3] = f2;
                        if (Math.abs(f2) < 1.0E-4f) {
                            jVar.f6972a.f6989i[i3] = 0.0f;
                        } else {
                            z4 = false;
                        }
                    }
                    if (z4) {
                        jVar.f6973b.j(jVar.f6972a);
                    }
                } else {
                    for (int i4 = 0; i4 < 9; i4++) {
                        float f3 = fArr[i4];
                        if (f3 != 0.0f) {
                            float f4 = f3 * a3;
                            if (Math.abs(f4) < 1.0E-4f) {
                                f4 = 0.0f;
                            }
                            jVar.f6972a.f6989i[i4] = f4;
                        } else {
                            jVar.f6972a.f6989i[i4] = 0.0f;
                        }
                    }
                    i(d3);
                }
                this.f6938b = (cVar2.f6938b * a3) + this.f6938b;
            }
            j(mVar);
        }
    }
}
