package androidx.constraintlayout.widget;

import android.util.Log;
import androidx.constraintlayout.widget.g;
import java.util.Arrays;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public int[] f2730a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f2731b;

    /* renamed from: c  reason: collision with root package name */
    public int f2732c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f2733d;

    /* renamed from: e  reason: collision with root package name */
    public float[] f2734e;

    /* renamed from: f  reason: collision with root package name */
    public int f2735f;

    /* renamed from: g  reason: collision with root package name */
    public int[] f2736g;
    public String[] h;

    /* renamed from: i  reason: collision with root package name */
    public int f2737i;

    /* renamed from: j  reason: collision with root package name */
    public int[] f2738j;

    /* renamed from: k  reason: collision with root package name */
    public boolean[] f2739k;

    /* renamed from: l  reason: collision with root package name */
    public int f2740l;

    public final void a(int i2, float f2) {
        int i3 = this.f2735f;
        int[] iArr = this.f2733d;
        if (i3 >= iArr.length) {
            this.f2733d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f2734e;
            this.f2734e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f2733d;
        int i4 = this.f2735f;
        iArr2[i4] = i2;
        float[] fArr2 = this.f2734e;
        this.f2735f = i4 + 1;
        fArr2[i4] = f2;
    }

    public final void b(int i2, int i3) {
        int i4 = this.f2732c;
        int[] iArr = this.f2730a;
        if (i4 >= iArr.length) {
            this.f2730a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f2731b;
            this.f2731b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f2730a;
        int i5 = this.f2732c;
        iArr3[i5] = i2;
        int[] iArr4 = this.f2731b;
        this.f2732c = i5 + 1;
        iArr4[i5] = i3;
    }

    public final void c(int i2, String str) {
        int i3 = this.f2737i;
        int[] iArr = this.f2736g;
        if (i3 >= iArr.length) {
            this.f2736g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.h;
            this.h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f2736g;
        int i4 = this.f2737i;
        iArr2[i4] = i2;
        String[] strArr2 = this.h;
        this.f2737i = i4 + 1;
        strArr2[i4] = str;
    }

    public final void d(int i2, boolean z2) {
        int i3 = this.f2740l;
        int[] iArr = this.f2738j;
        if (i3 >= iArr.length) {
            this.f2738j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f2739k;
            this.f2739k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f2738j;
        int i4 = this.f2740l;
        iArr2[i4] = i2;
        boolean[] zArr2 = this.f2739k;
        this.f2740l = i4 + 1;
        zArr2[i4] = z2;
    }

    public final void e(g.a aVar) {
        for (int i2 = 0; i2 < this.f2732c; i2++) {
            int i3 = this.f2730a[i2];
            int i4 = this.f2731b[i2];
            int[] iArr = g.h;
            if (i3 == 6) {
                aVar.f2754e.f2761D = i4;
            } else if (i3 == 7) {
                aVar.f2754e.f2762E = i4;
            } else if (i3 == 8) {
                aVar.f2754e.f2768K = i4;
            } else if (i3 == 27) {
                aVar.f2754e.f2763F = i4;
            } else if (i3 == 28) {
                aVar.f2754e.f2765H = i4;
            } else if (i3 == 41) {
                aVar.f2754e.f2779W = i4;
            } else if (i3 == 42) {
                aVar.f2754e.f2780X = i4;
            } else if (i3 == 61) {
                aVar.f2754e.f2758A = i4;
            } else if (i3 == 62) {
                aVar.f2754e.f2759B = i4;
            } else if (i3 == 72) {
                aVar.f2754e.f2796g0 = i4;
            } else if (i3 == 73) {
                aVar.f2754e.f2797h0 = i4;
            } else if (i3 == 2) {
                aVar.f2754e.f2767J = i4;
            } else if (i3 == 31) {
                aVar.f2754e.f2769L = i4;
            } else if (i3 == 34) {
                aVar.f2754e.f2766I = i4;
            } else if (i3 == 38) {
                aVar.f2750a = i4;
            } else if (i3 == 64) {
                aVar.f2753d.f2826b = i4;
            } else if (i3 == 66) {
                aVar.f2753d.f2830f = i4;
            } else if (i3 == 76) {
                aVar.f2753d.f2829e = i4;
            } else if (i3 == 78) {
                aVar.f2752c.f2839c = i4;
            } else if (i3 == 97) {
                aVar.f2754e.f2813p0 = i4;
            } else if (i3 == 93) {
                aVar.f2754e.f2770M = i4;
            } else if (i3 != 94) {
                switch (i3) {
                    case 11:
                        aVar.f2754e.f2773Q = i4;
                        break;
                    case 12:
                        aVar.f2754e.f2774R = i4;
                        break;
                    case 13:
                        aVar.f2754e.N = i4;
                        break;
                    case 14:
                        aVar.f2754e.f2772P = i4;
                        break;
                    case 15:
                        aVar.f2754e.f2775S = i4;
                        break;
                    case 16:
                        aVar.f2754e.f2771O = i4;
                        break;
                    case 17:
                        aVar.f2754e.f2791e = i4;
                        break;
                    case 18:
                        aVar.f2754e.f2793f = i4;
                        break;
                    default:
                        switch (i3) {
                            case 21:
                                aVar.f2754e.f2789d = i4;
                                break;
                            case 22:
                                aVar.f2752c.f2838b = i4;
                                break;
                            case 23:
                                aVar.f2754e.f2787c = i4;
                                break;
                            case 24:
                                aVar.f2754e.f2764G = i4;
                                break;
                            default:
                                switch (i3) {
                                    case 54:
                                        aVar.f2754e.f2781Y = i4;
                                        break;
                                    case 55:
                                        aVar.f2754e.f2782Z = i4;
                                        break;
                                    case 56:
                                        aVar.f2754e.f2784a0 = i4;
                                        break;
                                    case 57:
                                        aVar.f2754e.f2786b0 = i4;
                                        break;
                                    case 58:
                                        aVar.f2754e.f2788c0 = i4;
                                        break;
                                    case 59:
                                        aVar.f2754e.f2790d0 = i4;
                                        break;
                                    default:
                                        switch (i3) {
                                            case 82:
                                                aVar.f2753d.f2827c = i4;
                                                break;
                                            case 83:
                                                aVar.f2755f.f2850i = i4;
                                                break;
                                            case 84:
                                                aVar.f2753d.f2833j = i4;
                                                break;
                                            default:
                                                switch (i3) {
                                                    case 87:
                                                        break;
                                                    case 88:
                                                        aVar.f2753d.f2835l = i4;
                                                        break;
                                                    case 89:
                                                        aVar.f2753d.f2836m = i4;
                                                        break;
                                                    default:
                                                        Log.w("ConstraintSet", "Unknown attribute 0x");
                                                        break;
                                                }
                                        }
                                }
                        }
                }
            } else {
                aVar.f2754e.f2776T = i4;
            }
        }
        for (int i5 = 0; i5 < this.f2735f; i5++) {
            int i6 = this.f2733d[i5];
            float f2 = this.f2734e[i5];
            int[] iArr2 = g.h;
            if (i6 == 19) {
                aVar.f2754e.f2795g = f2;
            } else if (i6 == 20) {
                aVar.f2754e.f2821x = f2;
            } else if (i6 == 37) {
                aVar.f2754e.f2822y = f2;
            } else if (i6 == 60) {
                aVar.f2755f.f2844b = f2;
            } else if (i6 == 63) {
                aVar.f2754e.f2760C = f2;
            } else if (i6 == 79) {
                aVar.f2753d.f2831g = f2;
            } else if (i6 == 85) {
                aVar.f2753d.f2832i = f2;
            } else if (i6 != 87) {
                if (i6 == 39) {
                    aVar.f2754e.f2778V = f2;
                } else if (i6 != 40) {
                    switch (i6) {
                        case 43:
                            aVar.f2752c.f2840d = f2;
                            break;
                        case 44:
                            g.e eVar = aVar.f2755f;
                            eVar.f2855n = f2;
                            eVar.f2854m = true;
                            break;
                        case 45:
                            aVar.f2755f.f2845c = f2;
                            break;
                        case 46:
                            aVar.f2755f.f2846d = f2;
                            break;
                        case 47:
                            aVar.f2755f.f2847e = f2;
                            break;
                        case 48:
                            aVar.f2755f.f2848f = f2;
                            break;
                        case 49:
                            aVar.f2755f.f2849g = f2;
                            break;
                        case 50:
                            aVar.f2755f.h = f2;
                            break;
                        case 51:
                            aVar.f2755f.f2851j = f2;
                            break;
                        case 52:
                            aVar.f2755f.f2852k = f2;
                            break;
                        case 53:
                            aVar.f2755f.f2853l = f2;
                            break;
                        default:
                            switch (i6) {
                                case 67:
                                    aVar.f2753d.h = f2;
                                    break;
                                case 68:
                                    aVar.f2752c.f2841e = f2;
                                    break;
                                case 69:
                                    aVar.f2754e.f2792e0 = f2;
                                    break;
                                case 70:
                                    aVar.f2754e.f2794f0 = f2;
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x");
                                    break;
                            }
                    }
                } else {
                    aVar.f2754e.f2777U = f2;
                }
            }
        }
        for (int i7 = 0; i7 < this.f2737i; i7++) {
            int i8 = this.f2736g[i7];
            String str = this.h[i7];
            int[] iArr3 = g.h;
            if (i8 == 5) {
                aVar.f2754e.f2823z = str;
            } else if (i8 == 65) {
                aVar.f2753d.f2828d = str;
            } else if (i8 == 74) {
                g.b bVar = aVar.f2754e;
                bVar.f2803k0 = str;
                bVar.f2801j0 = null;
            } else if (i8 == 77) {
                aVar.f2754e.f2805l0 = str;
            } else if (i8 != 87) {
                if (i8 != 90) {
                    Log.w("ConstraintSet", "Unknown attribute 0x");
                } else {
                    aVar.f2753d.f2834k = str;
                }
            }
        }
        for (int i9 = 0; i9 < this.f2740l; i9++) {
            int i10 = this.f2738j[i9];
            boolean z2 = this.f2739k[i9];
            int[] iArr4 = g.h;
            if (i10 == 44) {
                aVar.f2755f.f2854m = z2;
            } else if (i10 == 75) {
                aVar.f2754e.f2811o0 = z2;
            } else if (i10 != 87) {
                if (i10 == 80) {
                    aVar.f2754e.f2807m0 = z2;
                } else if (i10 != 81) {
                    Log.w("ConstraintSet", "Unknown attribute 0x");
                } else {
                    aVar.f2754e.f2809n0 = z2;
                }
            }
        }
    }
}
