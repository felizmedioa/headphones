package u;

import I.c;
import java.io.PrintStream;
import java.util.Arrays;

/* renamed from: u.a  reason: case insensitive filesystem */
public final class C0729a implements b {

    /* renamed from: a  reason: collision with root package name */
    public int f6928a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final c f6929b;

    /* renamed from: c  reason: collision with root package name */
    public final d f6930c;

    /* renamed from: d  reason: collision with root package name */
    public int f6931d = 8;

    /* renamed from: e  reason: collision with root package name */
    public int[] f6932e = new int[8];

    /* renamed from: f  reason: collision with root package name */
    public int[] f6933f = new int[8];

    /* renamed from: g  reason: collision with root package name */
    public float[] f6934g = new float[8];
    public int h = -1;

    /* renamed from: i  reason: collision with root package name */
    public int f6935i = -1;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6936j = false;

    public C0729a(c cVar, d dVar) {
        this.f6929b = cVar;
        this.f6930c = dVar;
    }

    public final float a(int i2) {
        int i3 = this.h;
        int i4 = 0;
        while (i3 != -1 && i4 < this.f6928a) {
            if (i4 == i2) {
                return this.f6934g[i3];
            }
            i3 = this.f6933f[i3];
            i4++;
        }
        return 0.0f;
    }

    public void add(m mVar, float f2, boolean z2) {
        if (f2 <= -0.001f || f2 >= 0.001f) {
            int i2 = this.h;
            c cVar = this.f6929b;
            if (i2 == -1) {
                this.h = 0;
                this.f6934g[0] = f2;
                this.f6932e[0] = mVar.f6984c;
                this.f6933f[0] = -1;
                mVar.f6993m++;
                mVar.addToRow(cVar);
                this.f6928a++;
                if (!this.f6936j) {
                    int i3 = this.f6935i + 1;
                    this.f6935i = i3;
                    int[] iArr = this.f6932e;
                    if (i3 >= iArr.length) {
                        this.f6936j = true;
                        this.f6935i = iArr.length - 1;
                        return;
                    }
                    return;
                }
                return;
            }
            int i4 = 0;
            int i5 = -1;
            while (i2 != -1 && i4 < this.f6928a) {
                int i6 = this.f6932e[i2];
                int i7 = mVar.f6984c;
                if (i6 == i7) {
                    float[] fArr = this.f6934g;
                    float f3 = fArr[i2] + f2;
                    if (f3 > -0.001f && f3 < 0.001f) {
                        f3 = 0.0f;
                    }
                    fArr[i2] = f3;
                    if (f3 == 0.0f) {
                        if (i2 == this.h) {
                            this.h = this.f6933f[i2];
                        } else {
                            int[] iArr2 = this.f6933f;
                            iArr2[i5] = iArr2[i2];
                        }
                        if (z2) {
                            mVar.removeFromRow(cVar);
                        }
                        if (this.f6936j) {
                            this.f6935i = i2;
                        }
                        mVar.f6993m--;
                        this.f6928a--;
                        return;
                    }
                    return;
                }
                if (i6 < i7) {
                    i5 = i2;
                }
                i2 = this.f6933f[i2];
                i4++;
            }
            int i8 = this.f6935i;
            int i9 = i8 + 1;
            if (this.f6936j) {
                int[] iArr3 = this.f6932e;
                if (iArr3[i8] != -1) {
                    i8 = iArr3.length;
                }
            } else {
                i8 = i9;
            }
            int[] iArr4 = this.f6932e;
            if (i8 >= iArr4.length && this.f6928a < iArr4.length) {
                int i10 = 0;
                while (true) {
                    int[] iArr5 = this.f6932e;
                    if (i10 >= iArr5.length) {
                        break;
                    } else if (iArr5[i10] == -1) {
                        i8 = i10;
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            int[] iArr6 = this.f6932e;
            if (i8 >= iArr6.length) {
                i8 = iArr6.length;
                int i11 = this.f6931d * 2;
                this.f6931d = i11;
                this.f6936j = false;
                this.f6935i = i8 - 1;
                this.f6934g = Arrays.copyOf(this.f6934g, i11);
                this.f6932e = Arrays.copyOf(this.f6932e, this.f6931d);
                this.f6933f = Arrays.copyOf(this.f6933f, this.f6931d);
            }
            this.f6932e[i8] = mVar.f6984c;
            this.f6934g[i8] = f2;
            if (i5 != -1) {
                int[] iArr7 = this.f6933f;
                iArr7[i8] = iArr7[i5];
                iArr7[i5] = i8;
            } else {
                this.f6933f[i8] = this.h;
                this.h = i8;
            }
            mVar.f6993m++;
            mVar.addToRow(cVar);
            this.f6928a++;
            if (!this.f6936j) {
                this.f6935i++;
            }
            int i12 = this.f6935i;
            int[] iArr8 = this.f6932e;
            if (i12 >= iArr8.length) {
                this.f6936j = true;
                this.f6935i = iArr8.length - 1;
            }
        }
    }

    public final boolean b(m mVar) {
        int i2 = this.h;
        if (i2 != -1) {
            int i3 = 0;
            while (i2 != -1 && i3 < this.f6928a) {
                if (this.f6932e[i2] == mVar.f6984c) {
                    return true;
                }
                i2 = this.f6933f[i2];
                i3++;
            }
        }
        return false;
    }

    public final float c(m mVar) {
        int i2 = this.h;
        int i3 = 0;
        while (i2 != -1 && i3 < this.f6928a) {
            if (this.f6932e[i2] == mVar.f6984c) {
                return this.f6934g[i2];
            }
            i2 = this.f6933f[i2];
            i3++;
        }
        return 0.0f;
    }

    public final void clear() {
        int i2 = this.h;
        int i3 = 0;
        while (i2 != -1 && i3 < this.f6928a) {
            m mVar = this.f6930c.f6944c[this.f6932e[i2]];
            if (mVar != null) {
                mVar.removeFromRow(this.f6929b);
            }
            i2 = this.f6933f[i2];
            i3++;
        }
        this.h = -1;
        this.f6935i = -1;
        this.f6936j = false;
        this.f6928a = 0;
    }

    public final m d(int i2) {
        int i3 = this.h;
        int i4 = 0;
        while (i3 != -1 && i4 < this.f6928a) {
            if (i4 == i2) {
                return this.f6930c.f6944c[this.f6932e[i3]];
            }
            i3 = this.f6933f[i3];
            i4++;
        }
        return null;
    }

    public void display() {
        int i2 = this.f6928a;
        System.out.print("{ ");
        for (int i3 = 0; i3 < i2; i3++) {
            m d3 = d(i3);
            if (d3 != null) {
                PrintStream printStream = System.out;
                printStream.print(d3 + " = " + a(i3) + " ");
            }
        }
        System.out.println(" }");
    }

    public void divideByAmount(float f2) {
        int i2 = this.h;
        int i3 = 0;
        while (i2 != -1 && i3 < this.f6928a) {
            float[] fArr = this.f6934g;
            fArr[i2] = fArr[i2] / f2;
            i2 = this.f6933f[i2];
            i3++;
        }
    }

    public final float e(m mVar, boolean z2) {
        int i2 = this.h;
        if (i2 == -1) {
            return 0.0f;
        }
        int i3 = 0;
        int i4 = -1;
        while (i2 != -1 && i3 < this.f6928a) {
            if (this.f6932e[i2] == mVar.f6984c) {
                if (i2 == this.h) {
                    this.h = this.f6933f[i2];
                } else {
                    int[] iArr = this.f6933f;
                    iArr[i4] = iArr[i2];
                }
                if (z2) {
                    mVar.removeFromRow(this.f6929b);
                }
                mVar.f6993m--;
                this.f6928a--;
                this.f6932e[i2] = -1;
                if (this.f6936j) {
                    this.f6935i = i2;
                }
                return this.f6934g[i2];
            }
            i3++;
            i4 = i2;
            i2 = this.f6933f[i2];
        }
        return 0.0f;
    }

    public final float f(c cVar, boolean z2) {
        float c3 = c(cVar.f6937a);
        e(cVar.f6937a, z2);
        b bVar = cVar.f6940d;
        int g2 = bVar.g();
        for (int i2 = 0; i2 < g2; i2++) {
            m d3 = bVar.d(i2);
            add(d3, bVar.c(d3) * c3, z2);
        }
        return c3;
    }

    public final int g() {
        return this.f6928a;
    }

    public void invert() {
        int i2 = this.h;
        int i3 = 0;
        while (i2 != -1 && i3 < this.f6928a) {
            float[] fArr = this.f6934g;
            fArr[i2] = fArr[i2] * -1.0f;
            i2 = this.f6933f[i2];
            i3++;
        }
    }

    public final void put(m mVar, float f2) {
        if (f2 == 0.0f) {
            e(mVar, true);
            return;
        }
        int i2 = this.h;
        c cVar = this.f6929b;
        if (i2 == -1) {
            this.h = 0;
            this.f6934g[0] = f2;
            this.f6932e[0] = mVar.f6984c;
            this.f6933f[0] = -1;
            mVar.f6993m++;
            mVar.addToRow(cVar);
            this.f6928a++;
            if (!this.f6936j) {
                int i3 = this.f6935i + 1;
                this.f6935i = i3;
                int[] iArr = this.f6932e;
                if (i3 >= iArr.length) {
                    this.f6936j = true;
                    this.f6935i = iArr.length - 1;
                    return;
                }
                return;
            }
            return;
        }
        int i4 = 0;
        int i5 = -1;
        while (i2 != -1 && i4 < this.f6928a) {
            int i6 = this.f6932e[i2];
            int i7 = mVar.f6984c;
            if (i6 == i7) {
                this.f6934g[i2] = f2;
                return;
            }
            if (i6 < i7) {
                i5 = i2;
            }
            i2 = this.f6933f[i2];
            i4++;
        }
        int i8 = this.f6935i;
        int i9 = i8 + 1;
        if (this.f6936j) {
            int[] iArr2 = this.f6932e;
            if (iArr2[i8] != -1) {
                i8 = iArr2.length;
            }
        } else {
            i8 = i9;
        }
        int[] iArr3 = this.f6932e;
        if (i8 >= iArr3.length && this.f6928a < iArr3.length) {
            int i10 = 0;
            while (true) {
                int[] iArr4 = this.f6932e;
                if (i10 >= iArr4.length) {
                    break;
                } else if (iArr4[i10] == -1) {
                    i8 = i10;
                    break;
                } else {
                    i10++;
                }
            }
        }
        int[] iArr5 = this.f6932e;
        if (i8 >= iArr5.length) {
            i8 = iArr5.length;
            int i11 = this.f6931d * 2;
            this.f6931d = i11;
            this.f6936j = false;
            this.f6935i = i8 - 1;
            this.f6934g = Arrays.copyOf(this.f6934g, i11);
            this.f6932e = Arrays.copyOf(this.f6932e, this.f6931d);
            this.f6933f = Arrays.copyOf(this.f6933f, this.f6931d);
        }
        this.f6932e[i8] = mVar.f6984c;
        this.f6934g[i8] = f2;
        if (i5 != -1) {
            int[] iArr6 = this.f6933f;
            iArr6[i8] = iArr6[i5];
            iArr6[i5] = i8;
        } else {
            this.f6933f[i8] = this.h;
            this.h = i8;
        }
        mVar.f6993m++;
        mVar.addToRow(cVar);
        int i12 = this.f6928a + 1;
        this.f6928a = i12;
        if (!this.f6936j) {
            this.f6935i++;
        }
        int[] iArr7 = this.f6932e;
        if (i12 >= iArr7.length) {
            this.f6936j = true;
        }
        if (this.f6935i >= iArr7.length) {
            this.f6936j = true;
            this.f6935i = iArr7.length - 1;
        }
    }

    public final String toString() {
        int i2 = this.h;
        String str = "";
        int i3 = 0;
        while (i2 != -1 && i3 < this.f6928a) {
            StringBuilder n2 = c.n(c.k(str, " -> "));
            n2.append(this.f6934g[i2]);
            n2.append(" : ");
            StringBuilder n3 = c.n(n2.toString());
            n3.append(this.f6930c.f6944c[this.f6932e[i2]]);
            str = n3.toString();
            i2 = this.f6933f[i2];
            i3++;
        }
        return str;
    }
}
