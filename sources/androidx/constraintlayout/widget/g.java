package androidx.constraintlayout.widget;

import C.C0039b;
import C.H;
import C.J;
import D.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.j;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.xmlpull.v1.XmlPullParserException;
import x.C0779f;
import z.m;

public class g {
    public static final int[] h = {0, 4, 8};

    /* renamed from: i  reason: collision with root package name */
    public static final SparseIntArray f2741i;

    /* renamed from: j  reason: collision with root package name */
    public static final SparseIntArray f2742j;

    /* renamed from: a  reason: collision with root package name */
    public String f2743a;

    /* renamed from: b  reason: collision with root package name */
    public String f2744b = "";

    /* renamed from: c  reason: collision with root package name */
    public String[] f2745c = new String[0];

    /* renamed from: d  reason: collision with root package name */
    public int f2746d = 0;

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f2747e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public boolean f2748f = true;

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f2749g = new HashMap();

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f2750a;

        /* renamed from: b  reason: collision with root package name */
        public String f2751b;

        /* renamed from: c  reason: collision with root package name */
        public final d f2752c = new d();

        /* renamed from: d  reason: collision with root package name */
        public final c f2753d = new c();

        /* renamed from: e  reason: collision with root package name */
        public final b f2754e = new b();

        /* renamed from: f  reason: collision with root package name */
        public final e f2755f = new e();

        /* renamed from: g  reason: collision with root package name */
        public HashMap f2756g = new HashMap();
        public f h;

        /* renamed from: a */
        public final a clone() {
            a aVar = new a();
            aVar.f2754e.copyFrom(this.f2754e);
            aVar.f2753d.copyFrom(this.f2753d);
            aVar.f2752c.copyFrom(this.f2752c);
            aVar.f2755f.copyFrom(this.f2755f);
            aVar.f2750a = this.f2750a;
            aVar.h = this.h;
            return aVar;
        }

        public void applyDelta(a aVar) {
            f fVar = this.h;
            if (fVar != null) {
                fVar.e(aVar);
            }
        }

        public void applyTo(ConstraintLayout.a aVar) {
            b bVar = this.f2754e;
            aVar.f2678e = bVar.f2798i;
            aVar.f2680f = bVar.f2800j;
            aVar.f2682g = bVar.f2802k;
            aVar.h = bVar.f2804l;
            aVar.f2685i = bVar.f2806m;
            aVar.f2687j = bVar.f2808n;
            aVar.f2689k = bVar.f2810o;
            aVar.f2691l = bVar.f2812p;
            aVar.f2693m = bVar.f2814q;
            aVar.f2695n = bVar.f2815r;
            aVar.f2697o = bVar.f2816s;
            aVar.f2704s = bVar.f2817t;
            aVar.f2705t = bVar.f2818u;
            aVar.f2706u = bVar.f2819v;
            aVar.f2707v = bVar.f2820w;
            aVar.leftMargin = bVar.f2764G;
            aVar.rightMargin = bVar.f2765H;
            aVar.topMargin = bVar.f2766I;
            aVar.bottomMargin = bVar.f2767J;
            aVar.f2645A = bVar.f2775S;
            aVar.f2646B = bVar.f2774R;
            aVar.f2709x = bVar.f2771O;
            aVar.f2711z = bVar.f2773Q;
            aVar.f2649E = bVar.f2821x;
            aVar.f2650F = bVar.f2822y;
            aVar.f2699p = bVar.f2758A;
            aVar.f2701q = bVar.f2759B;
            aVar.f2703r = bVar.f2760C;
            aVar.f2651G = bVar.f2823z;
            aVar.f2663T = bVar.f2761D;
            aVar.f2664U = bVar.f2762E;
            aVar.f2653I = bVar.f2777U;
            aVar.f2652H = bVar.f2778V;
            aVar.f2655K = bVar.f2780X;
            aVar.f2654J = bVar.f2779W;
            aVar.f2666W = bVar.f2807m0;
            aVar.f2667X = bVar.f2809n0;
            aVar.f2656L = bVar.f2781Y;
            aVar.f2657M = bVar.f2782Z;
            aVar.f2659P = bVar.f2784a0;
            aVar.f2660Q = bVar.f2786b0;
            aVar.N = bVar.f2788c0;
            aVar.f2658O = bVar.f2790d0;
            aVar.f2661R = bVar.f2792e0;
            aVar.f2662S = bVar.f2794f0;
            aVar.f2665V = bVar.f2763F;
            aVar.f2674c = bVar.f2795g;
            aVar.f2670a = bVar.f2791e;
            aVar.f2672b = bVar.f2793f;
            aVar.width = bVar.f2787c;
            aVar.height = bVar.f2789d;
            String str = bVar.f2805l0;
            if (str != null) {
                aVar.f2668Y = str;
            }
            aVar.f2669Z = bVar.f2813p0;
            aVar.setMarginStart(bVar.f2769L);
            aVar.setMarginEnd(bVar.f2768K);
            aVar.validate();
        }

        public final void b(int i2, ConstraintLayout.a aVar) {
            this.f2750a = i2;
            int i3 = aVar.f2678e;
            b bVar = this.f2754e;
            bVar.f2798i = i3;
            bVar.f2800j = aVar.f2680f;
            bVar.f2802k = aVar.f2682g;
            bVar.f2804l = aVar.h;
            bVar.f2806m = aVar.f2685i;
            bVar.f2808n = aVar.f2687j;
            bVar.f2810o = aVar.f2689k;
            bVar.f2812p = aVar.f2691l;
            bVar.f2814q = aVar.f2693m;
            bVar.f2815r = aVar.f2695n;
            bVar.f2816s = aVar.f2697o;
            bVar.f2817t = aVar.f2704s;
            bVar.f2818u = aVar.f2705t;
            bVar.f2819v = aVar.f2706u;
            bVar.f2820w = aVar.f2707v;
            bVar.f2821x = aVar.f2649E;
            bVar.f2822y = aVar.f2650F;
            bVar.f2823z = aVar.f2651G;
            bVar.f2758A = aVar.f2699p;
            bVar.f2759B = aVar.f2701q;
            bVar.f2760C = aVar.f2703r;
            bVar.f2761D = aVar.f2663T;
            bVar.f2762E = aVar.f2664U;
            bVar.f2763F = aVar.f2665V;
            bVar.f2795g = aVar.f2674c;
            bVar.f2791e = aVar.f2670a;
            bVar.f2793f = aVar.f2672b;
            bVar.f2787c = aVar.width;
            bVar.f2789d = aVar.height;
            bVar.f2764G = aVar.leftMargin;
            bVar.f2765H = aVar.rightMargin;
            bVar.f2766I = aVar.topMargin;
            bVar.f2767J = aVar.bottomMargin;
            bVar.f2770M = aVar.f2648D;
            bVar.f2777U = aVar.f2653I;
            bVar.f2778V = aVar.f2652H;
            bVar.f2780X = aVar.f2655K;
            bVar.f2779W = aVar.f2654J;
            bVar.f2807m0 = aVar.f2666W;
            bVar.f2809n0 = aVar.f2667X;
            bVar.f2781Y = aVar.f2656L;
            bVar.f2782Z = aVar.f2657M;
            bVar.f2784a0 = aVar.f2659P;
            bVar.f2786b0 = aVar.f2660Q;
            bVar.f2788c0 = aVar.N;
            bVar.f2790d0 = aVar.f2658O;
            bVar.f2792e0 = aVar.f2661R;
            bVar.f2794f0 = aVar.f2662S;
            bVar.f2805l0 = aVar.f2668Y;
            bVar.f2771O = aVar.f2709x;
            bVar.f2773Q = aVar.f2711z;
            bVar.N = aVar.f2708w;
            bVar.f2772P = aVar.f2710y;
            bVar.f2775S = aVar.f2645A;
            bVar.f2774R = aVar.f2646B;
            bVar.f2776T = aVar.f2647C;
            bVar.f2813p0 = aVar.f2669Z;
            bVar.f2768K = aVar.getMarginEnd();
            bVar.f2769L = aVar.getMarginStart();
        }

        public final void c(int i2, j.a aVar) {
            b(i2, aVar);
            this.f2752c.f2840d = aVar.f2869r0;
            float f2 = aVar.f2872u0;
            e eVar = this.f2755f;
            eVar.f2844b = f2;
            eVar.f2845c = aVar.f2873v0;
            eVar.f2846d = aVar.f2874w0;
            eVar.f2847e = aVar.f2875x0;
            eVar.f2848f = aVar.f2876y0;
            eVar.f2849g = aVar.f2877z0;
            eVar.h = aVar.f2865A0;
            eVar.f2851j = aVar.f2866B0;
            eVar.f2852k = aVar.f2867C0;
            eVar.f2853l = aVar.f2868D0;
            eVar.f2855n = aVar.f2871t0;
            eVar.f2854m = aVar.f2870s0;
        }

        public final D.b d(String str, D.a aVar) {
            if (this.f2756g.containsKey(str)) {
                D.b bVar = (D.b) this.f2756g.get(str);
                if (bVar.f706c == aVar) {
                    return bVar;
                }
                throw new IllegalArgumentException("ConstraintAttribute is already a " + bVar.f706c.name());
            }
            D.b bVar2 = new D.b(str, aVar);
            this.f2756g.put(str, bVar2);
            return bVar2;
        }

        public void printDelta(String str) {
            f fVar = this.h;
            if (fVar != null) {
                fVar.getClass();
                Log.v(str, "int");
                for (int i2 = 0; i2 < fVar.f2732c; i2++) {
                    Log.v(str, fVar.f2730a[i2] + " = " + fVar.f2731b[i2]);
                }
                Log.v(str, "float");
                for (int i3 = 0; i3 < fVar.f2735f; i3++) {
                    Log.v(str, fVar.f2733d[i3] + " = " + fVar.f2734e[i3]);
                }
                Log.v(str, "strings");
                for (int i4 = 0; i4 < fVar.f2737i; i4++) {
                    Log.v(str, fVar.f2736g[i4] + " = " + fVar.h[i4]);
                }
                Log.v(str, "boolean");
                for (int i5 = 0; i5 < fVar.f2740l; i5++) {
                    Log.v(str, fVar.f2738j[i5] + " = " + fVar.f2739k[i5]);
                }
                return;
            }
            Log.v(str, "DELTA IS NULL");
        }
    }

    public static class b {

        /* renamed from: q0  reason: collision with root package name */
        public static final SparseIntArray f2757q0;

        /* renamed from: A  reason: collision with root package name */
        public int f2758A = -1;

        /* renamed from: B  reason: collision with root package name */
        public int f2759B = 0;

        /* renamed from: C  reason: collision with root package name */
        public float f2760C = 0.0f;

        /* renamed from: D  reason: collision with root package name */
        public int f2761D = -1;

        /* renamed from: E  reason: collision with root package name */
        public int f2762E = -1;

        /* renamed from: F  reason: collision with root package name */
        public int f2763F = -1;

        /* renamed from: G  reason: collision with root package name */
        public int f2764G = 0;

        /* renamed from: H  reason: collision with root package name */
        public int f2765H = 0;

        /* renamed from: I  reason: collision with root package name */
        public int f2766I = 0;

        /* renamed from: J  reason: collision with root package name */
        public int f2767J = 0;

        /* renamed from: K  reason: collision with root package name */
        public int f2768K = 0;

        /* renamed from: L  reason: collision with root package name */
        public int f2769L = 0;

        /* renamed from: M  reason: collision with root package name */
        public int f2770M = 0;
        public int N = Integer.MIN_VALUE;

        /* renamed from: O  reason: collision with root package name */
        public int f2771O = Integer.MIN_VALUE;

        /* renamed from: P  reason: collision with root package name */
        public int f2772P = Integer.MIN_VALUE;

        /* renamed from: Q  reason: collision with root package name */
        public int f2773Q = Integer.MIN_VALUE;

        /* renamed from: R  reason: collision with root package name */
        public int f2774R = Integer.MIN_VALUE;

        /* renamed from: S  reason: collision with root package name */
        public int f2775S = Integer.MIN_VALUE;

        /* renamed from: T  reason: collision with root package name */
        public int f2776T = Integer.MIN_VALUE;

        /* renamed from: U  reason: collision with root package name */
        public float f2777U = -1.0f;

        /* renamed from: V  reason: collision with root package name */
        public float f2778V = -1.0f;

        /* renamed from: W  reason: collision with root package name */
        public int f2779W = 0;

        /* renamed from: X  reason: collision with root package name */
        public int f2780X = 0;

        /* renamed from: Y  reason: collision with root package name */
        public int f2781Y = 0;

        /* renamed from: Z  reason: collision with root package name */
        public int f2782Z = 0;

        /* renamed from: a  reason: collision with root package name */
        public boolean f2783a = false;

        /* renamed from: a0  reason: collision with root package name */
        public int f2784a0 = 0;

        /* renamed from: b  reason: collision with root package name */
        public boolean f2785b = false;

        /* renamed from: b0  reason: collision with root package name */
        public int f2786b0 = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f2787c;

        /* renamed from: c0  reason: collision with root package name */
        public int f2788c0 = 0;

        /* renamed from: d  reason: collision with root package name */
        public int f2789d;

        /* renamed from: d0  reason: collision with root package name */
        public int f2790d0 = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f2791e = -1;

        /* renamed from: e0  reason: collision with root package name */
        public float f2792e0 = 1.0f;

        /* renamed from: f  reason: collision with root package name */
        public int f2793f = -1;

        /* renamed from: f0  reason: collision with root package name */
        public float f2794f0 = 1.0f;

        /* renamed from: g  reason: collision with root package name */
        public float f2795g = -1.0f;

        /* renamed from: g0  reason: collision with root package name */
        public int f2796g0 = -1;
        public boolean h = true;

        /* renamed from: h0  reason: collision with root package name */
        public int f2797h0 = 0;

        /* renamed from: i  reason: collision with root package name */
        public int f2798i = -1;

        /* renamed from: i0  reason: collision with root package name */
        public int f2799i0 = -1;

        /* renamed from: j  reason: collision with root package name */
        public int f2800j = -1;

        /* renamed from: j0  reason: collision with root package name */
        public int[] f2801j0;

        /* renamed from: k  reason: collision with root package name */
        public int f2802k = -1;

        /* renamed from: k0  reason: collision with root package name */
        public String f2803k0;

        /* renamed from: l  reason: collision with root package name */
        public int f2804l = -1;

        /* renamed from: l0  reason: collision with root package name */
        public String f2805l0;

        /* renamed from: m  reason: collision with root package name */
        public int f2806m = -1;

        /* renamed from: m0  reason: collision with root package name */
        public boolean f2807m0 = false;

        /* renamed from: n  reason: collision with root package name */
        public int f2808n = -1;

        /* renamed from: n0  reason: collision with root package name */
        public boolean f2809n0 = false;

        /* renamed from: o  reason: collision with root package name */
        public int f2810o = -1;

        /* renamed from: o0  reason: collision with root package name */
        public boolean f2811o0 = true;

        /* renamed from: p  reason: collision with root package name */
        public int f2812p = -1;

        /* renamed from: p0  reason: collision with root package name */
        public int f2813p0 = 0;

        /* renamed from: q  reason: collision with root package name */
        public int f2814q = -1;

        /* renamed from: r  reason: collision with root package name */
        public int f2815r = -1;

        /* renamed from: s  reason: collision with root package name */
        public int f2816s = -1;

        /* renamed from: t  reason: collision with root package name */
        public int f2817t = -1;

        /* renamed from: u  reason: collision with root package name */
        public int f2818u = -1;

        /* renamed from: v  reason: collision with root package name */
        public int f2819v = -1;

        /* renamed from: w  reason: collision with root package name */
        public int f2820w = -1;

        /* renamed from: x  reason: collision with root package name */
        public float f2821x = 0.5f;

        /* renamed from: y  reason: collision with root package name */
        public float f2822y = 0.5f;

        /* renamed from: z  reason: collision with root package name */
        public String f2823z = null;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2757q0 = sparseIntArray;
            sparseIntArray.append(43, 24);
            sparseIntArray.append(44, 25);
            sparseIntArray.append(46, 28);
            sparseIntArray.append(47, 29);
            sparseIntArray.append(52, 35);
            sparseIntArray.append(51, 34);
            sparseIntArray.append(24, 4);
            sparseIntArray.append(23, 3);
            sparseIntArray.append(19, 1);
            sparseIntArray.append(61, 6);
            sparseIntArray.append(62, 7);
            sparseIntArray.append(31, 17);
            sparseIntArray.append(32, 18);
            sparseIntArray.append(33, 19);
            sparseIntArray.append(15, 90);
            sparseIntArray.append(0, 26);
            sparseIntArray.append(48, 31);
            sparseIntArray.append(49, 32);
            sparseIntArray.append(30, 10);
            sparseIntArray.append(29, 9);
            sparseIntArray.append(66, 13);
            sparseIntArray.append(69, 16);
            sparseIntArray.append(67, 14);
            sparseIntArray.append(64, 11);
            sparseIntArray.append(68, 15);
            sparseIntArray.append(65, 12);
            sparseIntArray.append(55, 38);
            sparseIntArray.append(41, 37);
            sparseIntArray.append(40, 39);
            sparseIntArray.append(54, 40);
            sparseIntArray.append(39, 20);
            sparseIntArray.append(53, 36);
            sparseIntArray.append(28, 5);
            sparseIntArray.append(42, 91);
            sparseIntArray.append(50, 91);
            sparseIntArray.append(45, 91);
            sparseIntArray.append(22, 91);
            sparseIntArray.append(18, 91);
            sparseIntArray.append(3, 23);
            sparseIntArray.append(5, 27);
            sparseIntArray.append(7, 30);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(4, 33);
            sparseIntArray.append(6, 2);
            sparseIntArray.append(1, 22);
            sparseIntArray.append(2, 21);
            sparseIntArray.append(56, 41);
            sparseIntArray.append(34, 42);
            sparseIntArray.append(17, 87);
            sparseIntArray.append(16, 88);
            sparseIntArray.append(71, 76);
            sparseIntArray.append(25, 61);
            sparseIntArray.append(27, 62);
            sparseIntArray.append(26, 63);
            sparseIntArray.append(60, 69);
            sparseIntArray.append(38, 70);
            sparseIntArray.append(12, 71);
            sparseIntArray.append(10, 72);
            sparseIntArray.append(11, 73);
            sparseIntArray.append(13, 74);
            sparseIntArray.append(9, 75);
            sparseIntArray.append(58, 84);
            sparseIntArray.append(59, 86);
            sparseIntArray.append(58, 83);
            sparseIntArray.append(37, 85);
            sparseIntArray.append(56, 87);
            sparseIntArray.append(34, 88);
            sparseIntArray.append(91, 89);
            sparseIntArray.append(15, 90);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f737l);
            this.f2785b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                SparseIntArray sparseIntArray = f2757q0;
                int i3 = sparseIntArray.get(index);
                switch (i3) {
                    case 1:
                        this.f2814q = g.i(obtainStyledAttributes, index, this.f2814q);
                        break;
                    case 2:
                        this.f2767J = obtainStyledAttributes.getDimensionPixelSize(index, this.f2767J);
                        break;
                    case 3:
                        this.f2812p = g.i(obtainStyledAttributes, index, this.f2812p);
                        break;
                    case 4:
                        this.f2810o = g.i(obtainStyledAttributes, index, this.f2810o);
                        break;
                    case 5:
                        this.f2823z = obtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.f2761D = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2761D);
                        break;
                    case 7:
                        this.f2762E = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2762E);
                        break;
                    case 8:
                        this.f2768K = obtainStyledAttributes.getDimensionPixelSize(index, this.f2768K);
                        break;
                    case 9:
                        this.f2820w = g.i(obtainStyledAttributes, index, this.f2820w);
                        break;
                    case 10:
                        this.f2819v = g.i(obtainStyledAttributes, index, this.f2819v);
                        break;
                    case 11:
                        this.f2773Q = obtainStyledAttributes.getDimensionPixelSize(index, this.f2773Q);
                        break;
                    case 12:
                        this.f2774R = obtainStyledAttributes.getDimensionPixelSize(index, this.f2774R);
                        break;
                    case 13:
                        this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                        break;
                    case 14:
                        this.f2772P = obtainStyledAttributes.getDimensionPixelSize(index, this.f2772P);
                        break;
                    case 15:
                        this.f2775S = obtainStyledAttributes.getDimensionPixelSize(index, this.f2775S);
                        break;
                    case 16:
                        this.f2771O = obtainStyledAttributes.getDimensionPixelSize(index, this.f2771O);
                        break;
                    case 17:
                        this.f2791e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2791e);
                        break;
                    case 18:
                        this.f2793f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f2793f);
                        break;
                    case 19:
                        this.f2795g = obtainStyledAttributes.getFloat(index, this.f2795g);
                        break;
                    case 20:
                        this.f2821x = obtainStyledAttributes.getFloat(index, this.f2821x);
                        break;
                    case 21:
                        this.f2789d = obtainStyledAttributes.getLayoutDimension(index, this.f2789d);
                        break;
                    case 22:
                        this.f2787c = obtainStyledAttributes.getLayoutDimension(index, this.f2787c);
                        break;
                    case 23:
                        this.f2764G = obtainStyledAttributes.getDimensionPixelSize(index, this.f2764G);
                        break;
                    case 24:
                        this.f2798i = g.i(obtainStyledAttributes, index, this.f2798i);
                        break;
                    case 25:
                        this.f2800j = g.i(obtainStyledAttributes, index, this.f2800j);
                        break;
                    case 26:
                        this.f2763F = obtainStyledAttributes.getInt(index, this.f2763F);
                        break;
                    case 27:
                        this.f2765H = obtainStyledAttributes.getDimensionPixelSize(index, this.f2765H);
                        break;
                    case 28:
                        this.f2802k = g.i(obtainStyledAttributes, index, this.f2802k);
                        break;
                    case 29:
                        this.f2804l = g.i(obtainStyledAttributes, index, this.f2804l);
                        break;
                    case 30:
                        this.f2769L = obtainStyledAttributes.getDimensionPixelSize(index, this.f2769L);
                        break;
                    case 31:
                        this.f2817t = g.i(obtainStyledAttributes, index, this.f2817t);
                        break;
                    case 32:
                        this.f2818u = g.i(obtainStyledAttributes, index, this.f2818u);
                        break;
                    case 33:
                        this.f2766I = obtainStyledAttributes.getDimensionPixelSize(index, this.f2766I);
                        break;
                    case 34:
                        this.f2808n = g.i(obtainStyledAttributes, index, this.f2808n);
                        break;
                    case 35:
                        this.f2806m = g.i(obtainStyledAttributes, index, this.f2806m);
                        break;
                    case 36:
                        this.f2822y = obtainStyledAttributes.getFloat(index, this.f2822y);
                        break;
                    case 37:
                        this.f2778V = obtainStyledAttributes.getFloat(index, this.f2778V);
                        break;
                    case 38:
                        this.f2777U = obtainStyledAttributes.getFloat(index, this.f2777U);
                        break;
                    case 39:
                        this.f2779W = obtainStyledAttributes.getInt(index, this.f2779W);
                        break;
                    case 40:
                        this.f2780X = obtainStyledAttributes.getInt(index, this.f2780X);
                        break;
                    case 41:
                        g.j(this, obtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        g.j(this, obtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i3) {
                            case 61:
                                this.f2758A = g.i(obtainStyledAttributes, index, this.f2758A);
                                break;
                            case 62:
                                this.f2759B = obtainStyledAttributes.getDimensionPixelSize(index, this.f2759B);
                                break;
                            case 63:
                                this.f2760C = obtainStyledAttributes.getFloat(index, this.f2760C);
                                break;
                            default:
                                switch (i3) {
                                    case 69:
                                        this.f2792e0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 70:
                                        this.f2794f0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        break;
                                    case 71:
                                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                        break;
                                    case 72:
                                        this.f2796g0 = obtainStyledAttributes.getInt(index, this.f2796g0);
                                        break;
                                    case 73:
                                        this.f2797h0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2797h0);
                                        break;
                                    case 74:
                                        this.f2803k0 = obtainStyledAttributes.getString(index);
                                        break;
                                    case 75:
                                        this.f2811o0 = obtainStyledAttributes.getBoolean(index, this.f2811o0);
                                        break;
                                    case 76:
                                        this.f2813p0 = obtainStyledAttributes.getInt(index, this.f2813p0);
                                        break;
                                    case 77:
                                        this.f2815r = g.i(obtainStyledAttributes, index, this.f2815r);
                                        break;
                                    case 78:
                                        this.f2816s = g.i(obtainStyledAttributes, index, this.f2816s);
                                        break;
                                    case 79:
                                        this.f2776T = obtainStyledAttributes.getDimensionPixelSize(index, this.f2776T);
                                        break;
                                    case 80:
                                        this.f2770M = obtainStyledAttributes.getDimensionPixelSize(index, this.f2770M);
                                        break;
                                    case 81:
                                        this.f2781Y = obtainStyledAttributes.getInt(index, this.f2781Y);
                                        break;
                                    case 82:
                                        this.f2782Z = obtainStyledAttributes.getInt(index, this.f2782Z);
                                        break;
                                    case 83:
                                        this.f2786b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2786b0);
                                        break;
                                    case 84:
                                        this.f2784a0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2784a0);
                                        break;
                                    case 85:
                                        this.f2790d0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2790d0);
                                        break;
                                    case 86:
                                        this.f2788c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f2788c0);
                                        break;
                                    case 87:
                                        this.f2807m0 = obtainStyledAttributes.getBoolean(index, this.f2807m0);
                                        break;
                                    case 88:
                                        this.f2809n0 = obtainStyledAttributes.getBoolean(index, this.f2809n0);
                                        break;
                                    case 89:
                                        this.f2805l0 = obtainStyledAttributes.getString(index);
                                        break;
                                    case 90:
                                        this.h = obtainStyledAttributes.getBoolean(index, this.h);
                                        break;
                                    case 91:
                                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                        break;
                                    default:
                                        Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                        break;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }

        public void copyFrom(b bVar) {
            this.f2783a = bVar.f2783a;
            this.f2787c = bVar.f2787c;
            this.f2785b = bVar.f2785b;
            this.f2789d = bVar.f2789d;
            this.f2791e = bVar.f2791e;
            this.f2793f = bVar.f2793f;
            this.f2795g = bVar.f2795g;
            this.h = bVar.h;
            this.f2798i = bVar.f2798i;
            this.f2800j = bVar.f2800j;
            this.f2802k = bVar.f2802k;
            this.f2804l = bVar.f2804l;
            this.f2806m = bVar.f2806m;
            this.f2808n = bVar.f2808n;
            this.f2810o = bVar.f2810o;
            this.f2812p = bVar.f2812p;
            this.f2814q = bVar.f2814q;
            this.f2815r = bVar.f2815r;
            this.f2816s = bVar.f2816s;
            this.f2817t = bVar.f2817t;
            this.f2818u = bVar.f2818u;
            this.f2819v = bVar.f2819v;
            this.f2820w = bVar.f2820w;
            this.f2821x = bVar.f2821x;
            this.f2822y = bVar.f2822y;
            this.f2823z = bVar.f2823z;
            this.f2758A = bVar.f2758A;
            this.f2759B = bVar.f2759B;
            this.f2760C = bVar.f2760C;
            this.f2761D = bVar.f2761D;
            this.f2762E = bVar.f2762E;
            this.f2763F = bVar.f2763F;
            this.f2764G = bVar.f2764G;
            this.f2765H = bVar.f2765H;
            this.f2766I = bVar.f2766I;
            this.f2767J = bVar.f2767J;
            this.f2768K = bVar.f2768K;
            this.f2769L = bVar.f2769L;
            this.f2770M = bVar.f2770M;
            this.N = bVar.N;
            this.f2771O = bVar.f2771O;
            this.f2772P = bVar.f2772P;
            this.f2773Q = bVar.f2773Q;
            this.f2774R = bVar.f2774R;
            this.f2775S = bVar.f2775S;
            this.f2776T = bVar.f2776T;
            this.f2777U = bVar.f2777U;
            this.f2778V = bVar.f2778V;
            this.f2779W = bVar.f2779W;
            this.f2780X = bVar.f2780X;
            this.f2781Y = bVar.f2781Y;
            this.f2782Z = bVar.f2782Z;
            this.f2784a0 = bVar.f2784a0;
            this.f2786b0 = bVar.f2786b0;
            this.f2788c0 = bVar.f2788c0;
            this.f2790d0 = bVar.f2790d0;
            this.f2792e0 = bVar.f2792e0;
            this.f2794f0 = bVar.f2794f0;
            this.f2796g0 = bVar.f2796g0;
            this.f2797h0 = bVar.f2797h0;
            this.f2799i0 = bVar.f2799i0;
            this.f2805l0 = bVar.f2805l0;
            int[] iArr = bVar.f2801j0;
            if (iArr == null || bVar.f2803k0 != null) {
                this.f2801j0 = null;
            } else {
                this.f2801j0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f2803k0 = bVar.f2803k0;
            this.f2807m0 = bVar.f2807m0;
            this.f2809n0 = bVar.f2809n0;
            this.f2811o0 = bVar.f2811o0;
            this.f2813p0 = bVar.f2813p0;
        }

        /* JADX WARNING: type inference failed for: r2v11, types: [java.lang.String] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void dump(C.J r12, java.lang.StringBuilder r13) {
            /*
                r11 = this;
                java.lang.Class r0 = r11.getClass()
                java.lang.reflect.Field[] r0 = r0.getDeclaredFields()
                java.lang.String r1 = "\n"
                r13.append(r1)
                r1 = 0
            L_0x000e:
                int r2 = r0.length
                if (r1 >= r2) goto L_0x00b0
                r2 = r0[r1]
                java.lang.String r3 = r2.getName()
                int r4 = r2.getModifiers()
                boolean r4 = java.lang.reflect.Modifier.isStatic(r4)
                if (r4 == 0) goto L_0x0023
                goto L_0x00ac
            L_0x0023:
                java.lang.Object r4 = r2.get(r11)     // Catch:{ IllegalAccessException -> 0x0083 }
                java.lang.Class r2 = r2.getType()     // Catch:{ IllegalAccessException -> 0x0083 }
                java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ IllegalAccessException -> 0x0083 }
                java.lang.String r6 = "\"\n"
                java.lang.String r7 = " = \""
                java.lang.String r8 = "    "
                if (r2 != r5) goto L_0x0085
                java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ IllegalAccessException -> 0x0083 }
                int r2 = r4.intValue()     // Catch:{ IllegalAccessException -> 0x0083 }
                r5 = -1
                if (r2 == r5) goto L_0x00ac
                int r2 = r4.intValue()     // Catch:{ IllegalAccessException -> 0x0083 }
                java.util.HashMap r5 = r12.f416i     // Catch:{ IllegalAccessException -> 0x0083 }
                java.util.Set r5 = r5.entrySet()     // Catch:{ IllegalAccessException -> 0x0083 }
                java.util.Iterator r5 = r5.iterator()     // Catch:{ IllegalAccessException -> 0x0083 }
            L_0x004c:
                boolean r9 = r5.hasNext()     // Catch:{ IllegalAccessException -> 0x0083 }
                if (r9 == 0) goto L_0x006e
                java.lang.Object r9 = r5.next()     // Catch:{ IllegalAccessException -> 0x0083 }
                java.util.Map$Entry r9 = (java.util.Map.Entry) r9     // Catch:{ IllegalAccessException -> 0x0083 }
                java.lang.Object r10 = r9.getValue()     // Catch:{ IllegalAccessException -> 0x0083 }
                java.lang.Integer r10 = (java.lang.Integer) r10     // Catch:{ IllegalAccessException -> 0x0083 }
                if (r10 != 0) goto L_0x0061
                goto L_0x004c
            L_0x0061:
                int r10 = r10.intValue()     // Catch:{ IllegalAccessException -> 0x0083 }
                if (r10 != r2) goto L_0x004c
                java.lang.Object r2 = r9.getKey()     // Catch:{ IllegalAccessException -> 0x0083 }
                java.lang.String r2 = (java.lang.String) r2     // Catch:{ IllegalAccessException -> 0x0083 }
                goto L_0x006f
            L_0x006e:
                r2 = 0
            L_0x006f:
                r13.append(r8)     // Catch:{ IllegalAccessException -> 0x0083 }
                r13.append(r3)     // Catch:{ IllegalAccessException -> 0x0083 }
                r13.append(r7)     // Catch:{ IllegalAccessException -> 0x0083 }
                if (r2 != 0) goto L_0x007b
                goto L_0x007c
            L_0x007b:
                r4 = r2
            L_0x007c:
                r13.append(r4)     // Catch:{ IllegalAccessException -> 0x0083 }
                r13.append(r6)     // Catch:{ IllegalAccessException -> 0x0083 }
                goto L_0x00ac
            L_0x0083:
                r2 = move-exception
                goto L_0x00a5
            L_0x0085:
                java.lang.Class r5 = java.lang.Float.TYPE     // Catch:{ IllegalAccessException -> 0x0083 }
                if (r2 != r5) goto L_0x00ac
                java.lang.Float r4 = (java.lang.Float) r4     // Catch:{ IllegalAccessException -> 0x0083 }
                float r2 = r4.floatValue()     // Catch:{ IllegalAccessException -> 0x0083 }
                r5 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r2 == 0) goto L_0x00ac
                r13.append(r8)     // Catch:{ IllegalAccessException -> 0x0083 }
                r13.append(r3)     // Catch:{ IllegalAccessException -> 0x0083 }
                r13.append(r7)     // Catch:{ IllegalAccessException -> 0x0083 }
                r13.append(r4)     // Catch:{ IllegalAccessException -> 0x0083 }
                r13.append(r6)     // Catch:{ IllegalAccessException -> 0x0083 }
                goto L_0x00ac
            L_0x00a5:
                java.lang.String r3 = "ConstraintSet"
                java.lang.String r4 = "Error accessing ConstraintSet field"
                android.util.Log.e(r3, r4, r2)
            L_0x00ac:
                int r1 = r1 + 1
                goto L_0x000e
            L_0x00b0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.g.b.dump(C.J, java.lang.StringBuilder):void");
        }
    }

    public static class c {

        /* renamed from: n  reason: collision with root package name */
        public static final SparseIntArray f2824n;

        /* renamed from: a  reason: collision with root package name */
        public boolean f2825a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f2826b = -1;

        /* renamed from: c  reason: collision with root package name */
        public int f2827c = 0;

        /* renamed from: d  reason: collision with root package name */
        public String f2828d = null;

        /* renamed from: e  reason: collision with root package name */
        public int f2829e = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f2830f = 0;

        /* renamed from: g  reason: collision with root package name */
        public float f2831g = Float.NaN;
        public float h = Float.NaN;

        /* renamed from: i  reason: collision with root package name */
        public float f2832i = Float.NaN;

        /* renamed from: j  reason: collision with root package name */
        public int f2833j = -1;

        /* renamed from: k  reason: collision with root package name */
        public String f2834k = null;

        /* renamed from: l  reason: collision with root package name */
        public int f2835l = -3;

        /* renamed from: m  reason: collision with root package name */
        public int f2836m = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2824n = sparseIntArray;
            sparseIntArray.append(3, 1);
            sparseIntArray.append(5, 2);
            sparseIntArray.append(9, 3);
            sparseIntArray.append(2, 4);
            sparseIntArray.append(1, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(4, 7);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(7, 9);
            sparseIntArray.append(6, 10);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f738m);
            this.f2825a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                switch (f2824n.get(index)) {
                    case 1:
                        this.h = obtainStyledAttributes.getFloat(index, this.h);
                        break;
                    case 2:
                        this.f2829e = obtainStyledAttributes.getInt(index, this.f2829e);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type != 3) {
                            this.f2828d = C0779f.f7487c[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        } else {
                            this.f2828d = obtainStyledAttributes.getString(index);
                            break;
                        }
                    case 4:
                        this.f2830f = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f2826b = g.i(obtainStyledAttributes, index, this.f2826b);
                        break;
                    case 6:
                        this.f2827c = obtainStyledAttributes.getInteger(index, this.f2827c);
                        break;
                    case 7:
                        this.f2831g = obtainStyledAttributes.getFloat(index, this.f2831g);
                        break;
                    case 8:
                        this.f2833j = obtainStyledAttributes.getInteger(index, this.f2833j);
                        break;
                    case 9:
                        this.f2832i = obtainStyledAttributes.getFloat(index, this.f2832i);
                        break;
                    case 10:
                        int i3 = obtainStyledAttributes.peekValue(index).type;
                        if (i3 != 1) {
                            if (i3 != 3) {
                                this.f2835l = obtainStyledAttributes.getInteger(index, this.f2836m);
                                break;
                            } else {
                                String string = obtainStyledAttributes.getString(index);
                                this.f2834k = string;
                                if (string.indexOf("/") <= 0) {
                                    this.f2835l = -1;
                                    break;
                                } else {
                                    this.f2836m = obtainStyledAttributes.getResourceId(index, -1);
                                    this.f2835l = -2;
                                    break;
                                }
                            }
                        } else {
                            int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                            this.f2836m = resourceId;
                            if (resourceId == -1) {
                                break;
                            } else {
                                this.f2835l = -2;
                                break;
                            }
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }

        public void copyFrom(c cVar) {
            this.f2825a = cVar.f2825a;
            this.f2826b = cVar.f2826b;
            this.f2828d = cVar.f2828d;
            this.f2829e = cVar.f2829e;
            this.f2830f = cVar.f2830f;
            this.h = cVar.h;
            this.f2831g = cVar.f2831g;
        }
    }

    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public boolean f2837a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f2838b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f2839c = 0;

        /* renamed from: d  reason: collision with root package name */
        public float f2840d = 1.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f2841e = Float.NaN;

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f744s);
            this.f2837a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 1) {
                    this.f2840d = obtainStyledAttributes.getFloat(index, this.f2840d);
                } else if (index == 0) {
                    int i3 = obtainStyledAttributes.getInt(index, this.f2838b);
                    this.f2838b = i3;
                    this.f2838b = g.h[i3];
                } else if (index == 4) {
                    this.f2839c = obtainStyledAttributes.getInt(index, this.f2839c);
                } else if (index == 3) {
                    this.f2841e = obtainStyledAttributes.getFloat(index, this.f2841e);
                }
            }
            obtainStyledAttributes.recycle();
        }

        public void copyFrom(d dVar) {
            this.f2837a = dVar.f2837a;
            this.f2838b = dVar.f2838b;
            this.f2840d = dVar.f2840d;
            this.f2841e = dVar.f2841e;
            this.f2839c = dVar.f2839c;
        }
    }

    public static class e {

        /* renamed from: o  reason: collision with root package name */
        public static final SparseIntArray f2842o;

        /* renamed from: a  reason: collision with root package name */
        public boolean f2843a = false;

        /* renamed from: b  reason: collision with root package name */
        public float f2844b = 0.0f;

        /* renamed from: c  reason: collision with root package name */
        public float f2845c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        public float f2846d = 0.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f2847e = 1.0f;

        /* renamed from: f  reason: collision with root package name */
        public float f2848f = 1.0f;

        /* renamed from: g  reason: collision with root package name */
        public float f2849g = Float.NaN;
        public float h = Float.NaN;

        /* renamed from: i  reason: collision with root package name */
        public int f2850i = -1;

        /* renamed from: j  reason: collision with root package name */
        public float f2851j = 0.0f;

        /* renamed from: k  reason: collision with root package name */
        public float f2852k = 0.0f;

        /* renamed from: l  reason: collision with root package name */
        public float f2853l = 0.0f;

        /* renamed from: m  reason: collision with root package name */
        public boolean f2854m = false;

        /* renamed from: n  reason: collision with root package name */
        public float f2855n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2842o = sparseIntArray;
            sparseIntArray.append(6, 1);
            sparseIntArray.append(7, 2);
            sparseIntArray.append(8, 3);
            sparseIntArray.append(4, 4);
            sparseIntArray.append(5, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(1, 7);
            sparseIntArray.append(2, 8);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(10, 11);
            sparseIntArray.append(11, 12);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.f747v);
            this.f2843a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                switch (f2842o.get(index)) {
                    case 1:
                        this.f2844b = obtainStyledAttributes.getFloat(index, this.f2844b);
                        break;
                    case 2:
                        this.f2845c = obtainStyledAttributes.getFloat(index, this.f2845c);
                        break;
                    case 3:
                        this.f2846d = obtainStyledAttributes.getFloat(index, this.f2846d);
                        break;
                    case 4:
                        this.f2847e = obtainStyledAttributes.getFloat(index, this.f2847e);
                        break;
                    case 5:
                        this.f2848f = obtainStyledAttributes.getFloat(index, this.f2848f);
                        break;
                    case 6:
                        this.f2849g = obtainStyledAttributes.getDimension(index, this.f2849g);
                        break;
                    case 7:
                        this.h = obtainStyledAttributes.getDimension(index, this.h);
                        break;
                    case 8:
                        this.f2851j = obtainStyledAttributes.getDimension(index, this.f2851j);
                        break;
                    case 9:
                        this.f2852k = obtainStyledAttributes.getDimension(index, this.f2852k);
                        break;
                    case 10:
                        this.f2853l = obtainStyledAttributes.getDimension(index, this.f2853l);
                        break;
                    case 11:
                        this.f2854m = true;
                        this.f2855n = obtainStyledAttributes.getDimension(index, this.f2855n);
                        break;
                    case 12:
                        this.f2850i = g.i(obtainStyledAttributes, index, this.f2850i);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }

        public void copyFrom(e eVar) {
            this.f2843a = eVar.f2843a;
            this.f2844b = eVar.f2844b;
            this.f2845c = eVar.f2845c;
            this.f2846d = eVar.f2846d;
            this.f2847e = eVar.f2847e;
            this.f2848f = eVar.f2848f;
            this.f2849g = eVar.f2849g;
            this.h = eVar.h;
            this.f2850i = eVar.f2850i;
            this.f2851j = eVar.f2851j;
            this.f2852k = eVar.f2852k;
            this.f2853l = eVar.f2853l;
            this.f2854m = eVar.f2854m;
            this.f2855n = eVar.f2855n;
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2741i = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f2742j = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static a c(Context context, XmlResourceParser xmlResourceParser) {
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(asAttributeSet, h.f730d);
        l(aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    public static int[] d(a aVar, String str) {
        int i2;
        HashMap hashMap;
        String[] split = str.split(",");
        Context context = aVar.getContext();
        int[] iArr = new int[split.length];
        int i3 = 0;
        int i4 = 0;
        while (i3 < split.length) {
            String trim = split[i3].trim();
            Object obj = null;
            try {
                i2 = D.g.class.getField(trim).getInt((Object) null);
            } catch (Exception unused) {
                i2 = 0;
            }
            if (i2 == 0) {
                i2 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i2 == 0 && aVar.isInEditMode() && (aVar.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) aVar.getParent();
                constraintLayout.getClass();
                if ((trim instanceof String) && (hashMap = constraintLayout.f2640m) != null && hashMap.containsKey(trim)) {
                    obj = constraintLayout.f2640m.get(trim);
                }
                if (obj != null && (obj instanceof Integer)) {
                    i2 = ((Integer) obj).intValue();
                }
            }
            iArr[i4] = i2;
            i3++;
            i4++;
        }
        if (i4 != split.length) {
            return Arrays.copyOf(iArr, i4);
        }
        return iArr;
    }

    public static a f(Context context, AttributeSet attributeSet, boolean z2) {
        int[] iArr;
        a aVar = new a();
        if (z2) {
            iArr = h.f730d;
        } else {
            iArr = h.f727a;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (z2) {
            l(aVar, obtainStyledAttributes);
        } else {
            int indexCount = obtainStyledAttributes.getIndexCount();
            int i2 = 0;
            while (true) {
                b bVar = aVar.f2754e;
                if (i2 < indexCount) {
                    int index = obtainStyledAttributes.getIndex(i2);
                    d dVar = aVar.f2752c;
                    e eVar = aVar.f2755f;
                    c cVar = aVar.f2753d;
                    if (!(index == 1 || 23 == index || 24 == index)) {
                        cVar.f2825a = true;
                        bVar.f2785b = true;
                        dVar.f2837a = true;
                        eVar.f2843a = true;
                    }
                    SparseIntArray sparseIntArray = f2741i;
                    switch (sparseIntArray.get(index)) {
                        case 1:
                            bVar.f2814q = i(obtainStyledAttributes, index, bVar.f2814q);
                            break;
                        case 2:
                            bVar.f2767J = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2767J);
                            break;
                        case 3:
                            bVar.f2812p = i(obtainStyledAttributes, index, bVar.f2812p);
                            break;
                        case 4:
                            bVar.f2810o = i(obtainStyledAttributes, index, bVar.f2810o);
                            break;
                        case 5:
                            bVar.f2823z = obtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            bVar.f2761D = obtainStyledAttributes.getDimensionPixelOffset(index, bVar.f2761D);
                            break;
                        case 7:
                            bVar.f2762E = obtainStyledAttributes.getDimensionPixelOffset(index, bVar.f2762E);
                            break;
                        case 8:
                            bVar.f2768K = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2768K);
                            break;
                        case 9:
                            bVar.f2820w = i(obtainStyledAttributes, index, bVar.f2820w);
                            break;
                        case 10:
                            bVar.f2819v = i(obtainStyledAttributes, index, bVar.f2819v);
                            break;
                        case 11:
                            bVar.f2773Q = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2773Q);
                            break;
                        case 12:
                            bVar.f2774R = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2774R);
                            break;
                        case 13:
                            bVar.N = obtainStyledAttributes.getDimensionPixelSize(index, bVar.N);
                            break;
                        case 14:
                            bVar.f2772P = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2772P);
                            break;
                        case 15:
                            bVar.f2775S = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2775S);
                            break;
                        case 16:
                            bVar.f2771O = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2771O);
                            break;
                        case 17:
                            bVar.f2791e = obtainStyledAttributes.getDimensionPixelOffset(index, bVar.f2791e);
                            break;
                        case 18:
                            bVar.f2793f = obtainStyledAttributes.getDimensionPixelOffset(index, bVar.f2793f);
                            break;
                        case 19:
                            bVar.f2795g = obtainStyledAttributes.getFloat(index, bVar.f2795g);
                            break;
                        case 20:
                            bVar.f2821x = obtainStyledAttributes.getFloat(index, bVar.f2821x);
                            break;
                        case 21:
                            bVar.f2789d = obtainStyledAttributes.getLayoutDimension(index, bVar.f2789d);
                            break;
                        case 22:
                            int i3 = obtainStyledAttributes.getInt(index, dVar.f2838b);
                            dVar.f2838b = i3;
                            dVar.f2838b = h[i3];
                            break;
                        case 23:
                            bVar.f2787c = obtainStyledAttributes.getLayoutDimension(index, bVar.f2787c);
                            break;
                        case 24:
                            bVar.f2764G = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2764G);
                            break;
                        case 25:
                            bVar.f2798i = i(obtainStyledAttributes, index, bVar.f2798i);
                            break;
                        case 26:
                            bVar.f2800j = i(obtainStyledAttributes, index, bVar.f2800j);
                            break;
                        case 27:
                            bVar.f2763F = obtainStyledAttributes.getInt(index, bVar.f2763F);
                            break;
                        case 28:
                            bVar.f2765H = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2765H);
                            break;
                        case 29:
                            bVar.f2802k = i(obtainStyledAttributes, index, bVar.f2802k);
                            break;
                        case 30:
                            bVar.f2804l = i(obtainStyledAttributes, index, bVar.f2804l);
                            break;
                        case 31:
                            bVar.f2769L = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2769L);
                            break;
                        case 32:
                            bVar.f2817t = i(obtainStyledAttributes, index, bVar.f2817t);
                            break;
                        case 33:
                            bVar.f2818u = i(obtainStyledAttributes, index, bVar.f2818u);
                            break;
                        case 34:
                            bVar.f2766I = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2766I);
                            break;
                        case 35:
                            bVar.f2808n = i(obtainStyledAttributes, index, bVar.f2808n);
                            break;
                        case 36:
                            bVar.f2806m = i(obtainStyledAttributes, index, bVar.f2806m);
                            break;
                        case 37:
                            bVar.f2822y = obtainStyledAttributes.getFloat(index, bVar.f2822y);
                            break;
                        case 38:
                            aVar.f2750a = obtainStyledAttributes.getResourceId(index, aVar.f2750a);
                            break;
                        case 39:
                            bVar.f2778V = obtainStyledAttributes.getFloat(index, bVar.f2778V);
                            break;
                        case 40:
                            bVar.f2777U = obtainStyledAttributes.getFloat(index, bVar.f2777U);
                            break;
                        case 41:
                            bVar.f2779W = obtainStyledAttributes.getInt(index, bVar.f2779W);
                            break;
                        case 42:
                            bVar.f2780X = obtainStyledAttributes.getInt(index, bVar.f2780X);
                            break;
                        case 43:
                            dVar.f2840d = obtainStyledAttributes.getFloat(index, dVar.f2840d);
                            break;
                        case 44:
                            eVar.f2854m = true;
                            eVar.f2855n = obtainStyledAttributes.getDimension(index, eVar.f2855n);
                            break;
                        case 45:
                            eVar.f2845c = obtainStyledAttributes.getFloat(index, eVar.f2845c);
                            break;
                        case 46:
                            eVar.f2846d = obtainStyledAttributes.getFloat(index, eVar.f2846d);
                            break;
                        case 47:
                            eVar.f2847e = obtainStyledAttributes.getFloat(index, eVar.f2847e);
                            break;
                        case 48:
                            eVar.f2848f = obtainStyledAttributes.getFloat(index, eVar.f2848f);
                            break;
                        case 49:
                            eVar.f2849g = obtainStyledAttributes.getDimension(index, eVar.f2849g);
                            break;
                        case 50:
                            eVar.h = obtainStyledAttributes.getDimension(index, eVar.h);
                            break;
                        case 51:
                            eVar.f2851j = obtainStyledAttributes.getDimension(index, eVar.f2851j);
                            break;
                        case 52:
                            eVar.f2852k = obtainStyledAttributes.getDimension(index, eVar.f2852k);
                            break;
                        case 53:
                            eVar.f2853l = obtainStyledAttributes.getDimension(index, eVar.f2853l);
                            break;
                        case 54:
                            bVar.f2781Y = obtainStyledAttributes.getInt(index, bVar.f2781Y);
                            break;
                        case 55:
                            bVar.f2782Z = obtainStyledAttributes.getInt(index, bVar.f2782Z);
                            break;
                        case 56:
                            bVar.f2784a0 = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2784a0);
                            break;
                        case 57:
                            bVar.f2786b0 = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2786b0);
                            break;
                        case 58:
                            bVar.f2788c0 = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2788c0);
                            break;
                        case 59:
                            bVar.f2790d0 = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2790d0);
                            break;
                        case 60:
                            eVar.f2844b = obtainStyledAttributes.getFloat(index, eVar.f2844b);
                            break;
                        case 61:
                            bVar.f2758A = i(obtainStyledAttributes, index, bVar.f2758A);
                            break;
                        case 62:
                            bVar.f2759B = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2759B);
                            break;
                        case 63:
                            bVar.f2760C = obtainStyledAttributes.getFloat(index, bVar.f2760C);
                            break;
                        case 64:
                            cVar.f2826b = i(obtainStyledAttributes, index, cVar.f2826b);
                            break;
                        case 65:
                            if (obtainStyledAttributes.peekValue(index).type != 3) {
                                cVar.f2828d = C0779f.f7487c[obtainStyledAttributes.getInteger(index, 0)];
                                break;
                            } else {
                                cVar.f2828d = obtainStyledAttributes.getString(index);
                                break;
                            }
                        case 66:
                            cVar.f2830f = obtainStyledAttributes.getInt(index, 0);
                            break;
                        case 67:
                            cVar.h = obtainStyledAttributes.getFloat(index, cVar.h);
                            break;
                        case 68:
                            dVar.f2841e = obtainStyledAttributes.getFloat(index, dVar.f2841e);
                            break;
                        case 69:
                            bVar.f2792e0 = obtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 70:
                            bVar.f2794f0 = obtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 71:
                            Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                            break;
                        case 72:
                            bVar.f2796g0 = obtainStyledAttributes.getInt(index, bVar.f2796g0);
                            break;
                        case 73:
                            bVar.f2797h0 = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2797h0);
                            break;
                        case 74:
                            bVar.f2803k0 = obtainStyledAttributes.getString(index);
                            break;
                        case 75:
                            bVar.f2811o0 = obtainStyledAttributes.getBoolean(index, bVar.f2811o0);
                            break;
                        case 76:
                            cVar.f2829e = obtainStyledAttributes.getInt(index, cVar.f2829e);
                            break;
                        case 77:
                            bVar.f2805l0 = obtainStyledAttributes.getString(index);
                            break;
                        case 78:
                            dVar.f2839c = obtainStyledAttributes.getInt(index, dVar.f2839c);
                            break;
                        case 79:
                            cVar.f2831g = obtainStyledAttributes.getFloat(index, cVar.f2831g);
                            break;
                        case 80:
                            bVar.f2807m0 = obtainStyledAttributes.getBoolean(index, bVar.f2807m0);
                            break;
                        case 81:
                            bVar.f2809n0 = obtainStyledAttributes.getBoolean(index, bVar.f2809n0);
                            break;
                        case 82:
                            cVar.f2827c = obtainStyledAttributes.getInteger(index, cVar.f2827c);
                            break;
                        case 83:
                            eVar.f2850i = i(obtainStyledAttributes, index, eVar.f2850i);
                            break;
                        case 84:
                            cVar.f2833j = obtainStyledAttributes.getInteger(index, cVar.f2833j);
                            break;
                        case 85:
                            cVar.f2832i = obtainStyledAttributes.getFloat(index, cVar.f2832i);
                            break;
                        case 86:
                            int i4 = obtainStyledAttributes.peekValue(index).type;
                            if (i4 != 1) {
                                if (i4 != 3) {
                                    cVar.f2835l = obtainStyledAttributes.getInteger(index, cVar.f2836m);
                                    break;
                                } else {
                                    String string = obtainStyledAttributes.getString(index);
                                    cVar.f2834k = string;
                                    if (string.indexOf("/") <= 0) {
                                        cVar.f2835l = -1;
                                        break;
                                    } else {
                                        cVar.f2836m = obtainStyledAttributes.getResourceId(index, -1);
                                        cVar.f2835l = -2;
                                        break;
                                    }
                                }
                            } else {
                                int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                                cVar.f2836m = resourceId;
                                if (resourceId == -1) {
                                    break;
                                } else {
                                    cVar.f2835l = -2;
                                    break;
                                }
                            }
                        case 87:
                            Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                            break;
                        case 91:
                            bVar.f2815r = i(obtainStyledAttributes, index, bVar.f2815r);
                            break;
                        case 92:
                            bVar.f2816s = i(obtainStyledAttributes, index, bVar.f2816s);
                            break;
                        case 93:
                            bVar.f2770M = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2770M);
                            break;
                        case 94:
                            bVar.f2776T = obtainStyledAttributes.getDimensionPixelSize(index, bVar.f2776T);
                            break;
                        case 95:
                            j(bVar, obtainStyledAttributes, index, 0);
                            break;
                        case 96:
                            j(bVar, obtainStyledAttributes, index, 1);
                            break;
                        case 97:
                            bVar.f2813p0 = obtainStyledAttributes.getInt(index, bVar.f2813p0);
                            break;
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                            break;
                    }
                    i2++;
                } else if (bVar.f2803k0 != null) {
                    bVar.f2801j0 = null;
                }
            }
        }
        obtainStyledAttributes.recycle();
        return aVar;
    }

    public static int i(TypedArray typedArray, int i2, int i3) {
        int resourceId = typedArray.getResourceId(i2, i3);
        if (resourceId == -1) {
            return typedArray.getInt(i2, -1);
        }
        return resourceId;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0024, code lost:
        if (r8 == -1) goto L_0x0028;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0043  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void j(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) {
        /*
            if (r7 != 0) goto L_0x0004
            goto L_0x0170
        L_0x0004:
            android.util.TypedValue r0 = r8.peekValue(r9)
            int r0 = r0.type
            r1 = 3
            r2 = 23
            r3 = 21
            r4 = 1
            r5 = 5
            r6 = 0
            if (r0 == r1) goto L_0x006f
            if (r0 == r5) goto L_0x002c
            int r8 = r8.getInt(r9, r6)
            r9 = -4
            r0 = -2
            if (r8 == r9) goto L_0x002a
            r9 = -3
            if (r8 == r9) goto L_0x0026
            if (r8 == r0) goto L_0x0028
            r9 = -1
            if (r8 == r9) goto L_0x0028
        L_0x0026:
            r4 = 0
            goto L_0x0031
        L_0x0028:
            r6 = r8
            goto L_0x0026
        L_0x002a:
            r6 = -2
            goto L_0x0031
        L_0x002c:
            int r8 = r8.getDimensionPixelSize(r9, r6)
            goto L_0x0028
        L_0x0031:
            boolean r8 = r7 instanceof androidx.constraintlayout.widget.ConstraintLayout.a
            if (r8 == 0) goto L_0x0043
            androidx.constraintlayout.widget.ConstraintLayout$a r7 = (androidx.constraintlayout.widget.ConstraintLayout.a) r7
            if (r10 != 0) goto L_0x003e
            r7.width = r6
            r7.f2666W = r4
            return
        L_0x003e:
            r7.height = r6
            r7.f2667X = r4
            return
        L_0x0043:
            boolean r8 = r7 instanceof androidx.constraintlayout.widget.g.b
            if (r8 == 0) goto L_0x0055
            androidx.constraintlayout.widget.g$b r7 = (androidx.constraintlayout.widget.g.b) r7
            if (r10 != 0) goto L_0x0050
            r7.f2787c = r6
            r7.f2807m0 = r4
            return
        L_0x0050:
            r7.f2789d = r6
            r7.f2809n0 = r4
            return
        L_0x0055:
            boolean r8 = r7 instanceof androidx.constraintlayout.widget.f
            if (r8 == 0) goto L_0x0170
            androidx.constraintlayout.widget.f r7 = (androidx.constraintlayout.widget.f) r7
            if (r10 != 0) goto L_0x0066
            r7.b(r2, r6)
            r8 = 80
            r7.d(r8, r4)
            return
        L_0x0066:
            r7.b(r3, r6)
            r8 = 81
            r7.d(r8, r4)
            return
        L_0x006f:
            java.lang.String r8 = r8.getString(r9)
            if (r8 != 0) goto L_0x0077
            goto L_0x0170
        L_0x0077:
            r9 = 61
            int r9 = r8.indexOf(r9)
            int r0 = r8.length()
            if (r9 <= 0) goto L_0x0170
            int r0 = r0 - r4
            if (r9 >= r0) goto L_0x0170
            java.lang.String r0 = r8.substring(r6, r9)
            int r9 = r9 + r4
            java.lang.String r8 = r8.substring(r9)
            int r9 = r8.length()
            if (r9 <= 0) goto L_0x0170
            java.lang.String r9 = r0.trim()
            java.lang.String r8 = r8.trim()
            java.lang.String r0 = "ratio"
            boolean r0 = r0.equalsIgnoreCase(r9)
            if (r0 == 0) goto L_0x00c9
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.ConstraintLayout.a
            if (r9 == 0) goto L_0x00b6
            androidx.constraintlayout.widget.ConstraintLayout$a r7 = (androidx.constraintlayout.widget.ConstraintLayout.a) r7
            if (r10 != 0) goto L_0x00b0
            r7.width = r6
            goto L_0x00b2
        L_0x00b0:
            r7.height = r6
        L_0x00b2:
            k(r7, r8)
            return
        L_0x00b6:
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.g.b
            if (r9 == 0) goto L_0x00bf
            androidx.constraintlayout.widget.g$b r7 = (androidx.constraintlayout.widget.g.b) r7
            r7.f2823z = r8
            return
        L_0x00bf:
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.f
            if (r9 == 0) goto L_0x0170
            androidx.constraintlayout.widget.f r7 = (androidx.constraintlayout.widget.f) r7
            r7.c(r5, r8)
            return
        L_0x00c9:
            java.lang.String r0 = "weight"
            boolean r0 = r0.equalsIgnoreCase(r9)
            if (r0 == 0) goto L_0x0113
            float r8 = java.lang.Float.parseFloat(r8)     // Catch:{ NumberFormatException -> 0x0170 }
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.ConstraintLayout.a     // Catch:{ NumberFormatException -> 0x0170 }
            if (r9 == 0) goto L_0x00e7
            androidx.constraintlayout.widget.ConstraintLayout$a r7 = (androidx.constraintlayout.widget.ConstraintLayout.a) r7     // Catch:{ NumberFormatException -> 0x0170 }
            if (r10 != 0) goto L_0x00e2
            r7.width = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2652H = r8     // Catch:{ NumberFormatException -> 0x0170 }
            return
        L_0x00e2:
            r7.height = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2653I = r8     // Catch:{ NumberFormatException -> 0x0170 }
            return
        L_0x00e7:
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.g.b     // Catch:{ NumberFormatException -> 0x0170 }
            if (r9 == 0) goto L_0x00f9
            androidx.constraintlayout.widget.g$b r7 = (androidx.constraintlayout.widget.g.b) r7     // Catch:{ NumberFormatException -> 0x0170 }
            if (r10 != 0) goto L_0x00f4
            r7.f2787c = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2778V = r8     // Catch:{ NumberFormatException -> 0x0170 }
            return
        L_0x00f4:
            r7.f2789d = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2777U = r8     // Catch:{ NumberFormatException -> 0x0170 }
            return
        L_0x00f9:
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.f     // Catch:{ NumberFormatException -> 0x0170 }
            if (r9 == 0) goto L_0x0170
            androidx.constraintlayout.widget.f r7 = (androidx.constraintlayout.widget.f) r7     // Catch:{ NumberFormatException -> 0x0170 }
            if (r10 != 0) goto L_0x010a
            r7.b(r2, r6)     // Catch:{ NumberFormatException -> 0x0170 }
            r9 = 39
            r7.a(r9, r8)     // Catch:{ NumberFormatException -> 0x0170 }
            return
        L_0x010a:
            r7.b(r3, r6)     // Catch:{ NumberFormatException -> 0x0170 }
            r9 = 40
            r7.a(r9, r8)     // Catch:{ NumberFormatException -> 0x0170 }
            return
        L_0x0113:
            java.lang.String r0 = "parent"
            boolean r9 = r0.equalsIgnoreCase(r9)
            if (r9 == 0) goto L_0x0170
            float r8 = java.lang.Float.parseFloat(r8)     // Catch:{ NumberFormatException -> 0x0170 }
            r9 = 1065353216(0x3f800000, float:1.0)
            float r8 = java.lang.Math.min(r9, r8)     // Catch:{ NumberFormatException -> 0x0170 }
            r9 = 0
            float r8 = java.lang.Math.max(r9, r8)     // Catch:{ NumberFormatException -> 0x0170 }
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.ConstraintLayout.a     // Catch:{ NumberFormatException -> 0x0170 }
            r0 = 2
            if (r9 == 0) goto L_0x0141
            androidx.constraintlayout.widget.ConstraintLayout$a r7 = (androidx.constraintlayout.widget.ConstraintLayout.a) r7     // Catch:{ NumberFormatException -> 0x0170 }
            if (r10 != 0) goto L_0x013a
            r7.width = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2661R = r8     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2656L = r0     // Catch:{ NumberFormatException -> 0x0170 }
            return
        L_0x013a:
            r7.height = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2662S = r8     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2657M = r0     // Catch:{ NumberFormatException -> 0x0170 }
            return
        L_0x0141:
            boolean r9 = r7 instanceof androidx.constraintlayout.widget.g.b     // Catch:{ NumberFormatException -> 0x0170 }
            if (r9 == 0) goto L_0x0157
            androidx.constraintlayout.widget.g$b r7 = (androidx.constraintlayout.widget.g.b) r7     // Catch:{ NumberFormatException -> 0x0170 }
            if (r10 != 0) goto L_0x0150
            r7.f2787c = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2792e0 = r8     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2781Y = r0     // Catch:{ NumberFormatException -> 0x0170 }
            return
        L_0x0150:
            r7.f2789d = r6     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2794f0 = r8     // Catch:{ NumberFormatException -> 0x0170 }
            r7.f2782Z = r0     // Catch:{ NumberFormatException -> 0x0170 }
            return
        L_0x0157:
            boolean r8 = r7 instanceof androidx.constraintlayout.widget.f     // Catch:{ NumberFormatException -> 0x0170 }
            if (r8 == 0) goto L_0x0170
            androidx.constraintlayout.widget.f r7 = (androidx.constraintlayout.widget.f) r7     // Catch:{ NumberFormatException -> 0x0170 }
            if (r10 != 0) goto L_0x0168
            r7.b(r2, r6)     // Catch:{ NumberFormatException -> 0x0170 }
            r8 = 54
            r7.b(r8, r0)     // Catch:{ NumberFormatException -> 0x0170 }
            return
        L_0x0168:
            r7.b(r3, r6)     // Catch:{ NumberFormatException -> 0x0170 }
            r8 = 55
            r7.b(r8, r0)     // Catch:{ NumberFormatException -> 0x0170 }
        L_0x0170:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.g.j(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void k(ConstraintLayout.a aVar, String str) {
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            char c3 = 65535;
            int i2 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    c3 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    c3 = 1;
                }
                i2 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                String substring2 = str.substring(i2);
                if (substring2.length() > 0) {
                    Float.parseFloat(substring2);
                }
            } else {
                String substring3 = str.substring(i2, indexOf2);
                String substring4 = str.substring(indexOf2 + 1);
                if (substring3.length() > 0 && substring4.length() > 0) {
                    try {
                        float parseFloat = Float.parseFloat(substring3);
                        float parseFloat2 = Float.parseFloat(substring4);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            if (c3 == 1) {
                                Math.abs(parseFloat2 / parseFloat);
                            } else {
                                Math.abs(parseFloat / parseFloat2);
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        aVar.f2651G = str;
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [androidx.constraintlayout.widget.f, java.lang.Object] */
    public static void l(a aVar, TypedArray typedArray) {
        a aVar2 = aVar;
        TypedArray typedArray2 = typedArray;
        int indexCount = typedArray2.getIndexCount();
        ? obj = new Object();
        obj.f2730a = new int[10];
        obj.f2731b = new int[10];
        obj.f2732c = 0;
        obj.f2733d = new int[10];
        obj.f2734e = new float[10];
        obj.f2735f = 0;
        obj.f2736g = new int[5];
        obj.h = new String[5];
        obj.f2737i = 0;
        obj.f2738j = new int[4];
        obj.f2739k = new boolean[4];
        obj.f2740l = 0;
        aVar2.h = obj;
        c cVar = aVar2.f2753d;
        cVar.f2825a = false;
        b bVar = aVar2.f2754e;
        bVar.f2785b = false;
        d dVar = aVar2.f2752c;
        dVar.f2837a = false;
        e eVar = aVar2.f2755f;
        eVar.f2843a = false;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArray2.getIndex(i2);
            int i3 = f2742j.get(index);
            SparseIntArray sparseIntArray = f2741i;
            switch (i3) {
                case 2:
                    obj.b(2, typedArray2.getDimensionPixelSize(index, bVar.f2767J));
                    continue;
                case 5:
                    obj.c(5, typedArray2.getString(index));
                    continue;
                case 6:
                    obj.b(6, typedArray2.getDimensionPixelOffset(index, bVar.f2761D));
                    break;
                case 7:
                    obj.b(7, typedArray2.getDimensionPixelOffset(index, bVar.f2762E));
                    break;
                case 8:
                    obj.b(8, typedArray2.getDimensionPixelSize(index, bVar.f2768K));
                    break;
                case 11:
                    obj.b(11, typedArray2.getDimensionPixelSize(index, bVar.f2773Q));
                    break;
                case 12:
                    obj.b(12, typedArray2.getDimensionPixelSize(index, bVar.f2774R));
                    break;
                case 13:
                    obj.b(13, typedArray2.getDimensionPixelSize(index, bVar.N));
                    break;
                case 14:
                    obj.b(14, typedArray2.getDimensionPixelSize(index, bVar.f2772P));
                    break;
                case 15:
                    obj.b(15, typedArray2.getDimensionPixelSize(index, bVar.f2775S));
                    break;
                case 16:
                    obj.b(16, typedArray2.getDimensionPixelSize(index, bVar.f2771O));
                    break;
                case 17:
                    obj.b(17, typedArray2.getDimensionPixelOffset(index, bVar.f2791e));
                    break;
                case 18:
                    obj.b(18, typedArray2.getDimensionPixelOffset(index, bVar.f2793f));
                    break;
                case 19:
                    obj.a(19, typedArray2.getFloat(index, bVar.f2795g));
                    break;
                case 20:
                    obj.a(20, typedArray2.getFloat(index, bVar.f2821x));
                    break;
                case 21:
                    obj.b(21, typedArray2.getLayoutDimension(index, bVar.f2789d));
                    break;
                case 22:
                    obj.b(22, h[typedArray2.getInt(index, dVar.f2838b)]);
                    break;
                case 23:
                    obj.b(23, typedArray2.getLayoutDimension(index, bVar.f2787c));
                    break;
                case 24:
                    obj.b(24, typedArray2.getDimensionPixelSize(index, bVar.f2764G));
                    break;
                case 27:
                    obj.b(27, typedArray2.getInt(index, bVar.f2763F));
                    break;
                case 28:
                    obj.b(28, typedArray2.getDimensionPixelSize(index, bVar.f2765H));
                    break;
                case 31:
                    obj.b(31, typedArray2.getDimensionPixelSize(index, bVar.f2769L));
                    break;
                case 34:
                    obj.b(34, typedArray2.getDimensionPixelSize(index, bVar.f2766I));
                    break;
                case 37:
                    obj.a(37, typedArray2.getFloat(index, bVar.f2822y));
                    break;
                case 38:
                    int resourceId = typedArray2.getResourceId(index, aVar2.f2750a);
                    aVar2.f2750a = resourceId;
                    obj.b(38, resourceId);
                    break;
                case 39:
                    obj.a(39, typedArray2.getFloat(index, bVar.f2778V));
                    break;
                case 40:
                    obj.a(40, typedArray2.getFloat(index, bVar.f2777U));
                    break;
                case 41:
                    obj.b(41, typedArray2.getInt(index, bVar.f2779W));
                    break;
                case 42:
                    obj.b(42, typedArray2.getInt(index, bVar.f2780X));
                    break;
                case 43:
                    obj.a(43, typedArray2.getFloat(index, dVar.f2840d));
                    break;
                case 44:
                    obj.d(44, true);
                    obj.a(44, typedArray2.getDimension(index, eVar.f2855n));
                    break;
                case 45:
                    obj.a(45, typedArray2.getFloat(index, eVar.f2845c));
                    break;
                case 46:
                    obj.a(46, typedArray2.getFloat(index, eVar.f2846d));
                    break;
                case 47:
                    obj.a(47, typedArray2.getFloat(index, eVar.f2847e));
                    break;
                case 48:
                    obj.a(48, typedArray2.getFloat(index, eVar.f2848f));
                    break;
                case 49:
                    obj.a(49, typedArray2.getDimension(index, eVar.f2849g));
                    break;
                case 50:
                    obj.a(50, typedArray2.getDimension(index, eVar.h));
                    break;
                case 51:
                    obj.a(51, typedArray2.getDimension(index, eVar.f2851j));
                    break;
                case 52:
                    obj.a(52, typedArray2.getDimension(index, eVar.f2852k));
                    break;
                case 53:
                    obj.a(53, typedArray2.getDimension(index, eVar.f2853l));
                    break;
                case 54:
                    obj.b(54, typedArray2.getInt(index, bVar.f2781Y));
                    break;
                case 55:
                    obj.b(55, typedArray2.getInt(index, bVar.f2782Z));
                    break;
                case 56:
                    obj.b(56, typedArray2.getDimensionPixelSize(index, bVar.f2784a0));
                    break;
                case 57:
                    obj.b(57, typedArray2.getDimensionPixelSize(index, bVar.f2786b0));
                    break;
                case 58:
                    obj.b(58, typedArray2.getDimensionPixelSize(index, bVar.f2788c0));
                    break;
                case 59:
                    obj.b(59, typedArray2.getDimensionPixelSize(index, bVar.f2790d0));
                    break;
                case 60:
                    obj.a(60, typedArray2.getFloat(index, eVar.f2844b));
                    break;
                case 62:
                    obj.b(62, typedArray2.getDimensionPixelSize(index, bVar.f2759B));
                    break;
                case 63:
                    obj.a(63, typedArray2.getFloat(index, bVar.f2760C));
                    break;
                case 64:
                    obj.b(64, i(typedArray2, index, cVar.f2826b));
                    break;
                case 65:
                    if (typedArray2.peekValue(index).type != 3) {
                        obj.c(65, C0779f.f7487c[typedArray2.getInteger(index, 0)]);
                        break;
                    } else {
                        obj.c(65, typedArray2.getString(index));
                        break;
                    }
                case 66:
                    obj.b(66, typedArray2.getInt(index, 0));
                    break;
                case 67:
                    obj.a(67, typedArray2.getFloat(index, cVar.h));
                    break;
                case 68:
                    obj.a(68, typedArray2.getFloat(index, dVar.f2841e));
                    break;
                case 69:
                    obj.a(69, typedArray2.getFloat(index, 1.0f));
                    break;
                case 70:
                    obj.a(70, typedArray2.getFloat(index, 1.0f));
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    obj.b(72, typedArray2.getInt(index, bVar.f2796g0));
                    break;
                case 73:
                    obj.b(73, typedArray2.getDimensionPixelSize(index, bVar.f2797h0));
                    break;
                case 74:
                    obj.c(74, typedArray2.getString(index));
                    break;
                case 75:
                    obj.d(75, typedArray2.getBoolean(index, bVar.f2811o0));
                    break;
                case 76:
                    obj.b(76, typedArray2.getInt(index, cVar.f2829e));
                    break;
                case 77:
                    obj.c(77, typedArray2.getString(index));
                    break;
                case 78:
                    obj.b(78, typedArray2.getInt(index, dVar.f2839c));
                    break;
                case 79:
                    obj.a(79, typedArray2.getFloat(index, cVar.f2831g));
                    break;
                case 80:
                    obj.d(80, typedArray2.getBoolean(index, bVar.f2807m0));
                    break;
                case 81:
                    obj.d(81, typedArray2.getBoolean(index, bVar.f2809n0));
                    break;
                case 82:
                    obj.b(82, typedArray2.getInteger(index, cVar.f2827c));
                    break;
                case 83:
                    obj.b(83, i(typedArray2, index, eVar.f2850i));
                    break;
                case 84:
                    obj.b(84, typedArray2.getInteger(index, cVar.f2833j));
                    break;
                case 85:
                    obj.a(85, typedArray2.getFloat(index, cVar.f2832i));
                    break;
                case 86:
                    int i4 = typedArray2.peekValue(index).type;
                    if (i4 != 1) {
                        if (i4 != 3) {
                            int integer = typedArray2.getInteger(index, cVar.f2836m);
                            cVar.f2835l = integer;
                            obj.b(88, integer);
                            break;
                        } else {
                            String string = typedArray2.getString(index);
                            cVar.f2834k = string;
                            obj.c(90, string);
                            if (cVar.f2834k.indexOf("/") <= 0) {
                                cVar.f2835l = -1;
                                obj.b(88, -1);
                                break;
                            } else {
                                int resourceId2 = typedArray2.getResourceId(index, -1);
                                cVar.f2836m = resourceId2;
                                obj.b(89, resourceId2);
                                cVar.f2835l = -2;
                                obj.b(88, -2);
                                break;
                            }
                        }
                    } else {
                        int resourceId3 = typedArray2.getResourceId(index, -1);
                        cVar.f2836m = resourceId3;
                        obj.b(89, resourceId3);
                        if (cVar.f2836m != -1) {
                            cVar.f2835l = -2;
                            obj.b(88, -2);
                            break;
                        }
                    }
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
                case 93:
                    obj.b(93, typedArray2.getDimensionPixelSize(index, bVar.f2770M));
                    break;
                case 94:
                    obj.b(94, typedArray2.getDimensionPixelSize(index, bVar.f2776T));
                    break;
                case 95:
                    j(obj, typedArray2, index, 0);
                    break;
                case 96:
                    j(obj, typedArray2, index, 1);
                    break;
                case 97:
                    obj.b(97, typedArray2.getInt(index, bVar.f2813p0));
                    break;
                case 98:
                    if (!H.f320O0) {
                        if (typedArray2.peekValue(index).type != 3) {
                            aVar2.f2750a = typedArray2.getResourceId(index, aVar2.f2750a);
                            break;
                        } else {
                            aVar2.f2751b = typedArray2.getString(index);
                            break;
                        }
                    } else {
                        int resourceId4 = typedArray2.getResourceId(index, aVar2.f2750a);
                        aVar2.f2750a = resourceId4;
                        if (resourceId4 == -1) {
                            aVar2.f2751b = typedArray2.getString(index);
                            break;
                        }
                    }
                    break;
                case 99:
                    obj.d(99, typedArray2.getBoolean(index, bVar.h));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
            }
        }
    }

    public static String m(int i2) {
        switch (i2) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public final void a(D.a aVar, String... strArr) {
        D.a aVar2;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            HashMap hashMap = this.f2747e;
            if (hashMap.containsKey(strArr[i2])) {
                D.b bVar = (D.b) hashMap.get(strArr[i2]);
                if (!(bVar == null || (aVar2 = bVar.f706c) == aVar)) {
                    throw new IllegalArgumentException("ConstraintAttribute is already a " + aVar2.name());
                }
            } else {
                hashMap.put(strArr[i2], new D.b(strArr[i2], aVar));
            }
        }
    }

    public void addColorAttributes(String... strArr) {
        a(D.a.f698c, strArr);
    }

    public void addFloatAttributes(String... strArr) {
        a(D.a.f697b, strArr);
    }

    public void addIntAttributes(String... strArr) {
        a(D.a.f696a, strArr);
    }

    public void addStringAttributes(String... strArr) {
        a(D.a.f700e, strArr);
    }

    public void addToHorizontalChain(int i2, int i3, int i4) {
        int i5;
        int i6;
        if (i3 == 0) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        connect(i2, 1, i3, i5, 0);
        if (i4 == 0) {
            i6 = 2;
        } else {
            i6 = 1;
        }
        connect(i2, 2, i4, i6, 0);
        if (i3 != 0) {
            connect(i3, 2, i2, 1, 0);
        }
        if (i4 != 0) {
            connect(i4, 1, i2, 2, 0);
        }
    }

    public void addToHorizontalChainRTL(int i2, int i3, int i4) {
        int i5;
        int i6;
        if (i3 == 0) {
            i5 = 6;
        } else {
            i5 = 7;
        }
        connect(i2, 6, i3, i5, 0);
        if (i4 == 0) {
            i6 = 7;
        } else {
            i6 = 6;
        }
        connect(i2, 7, i4, i6, 0);
        if (i3 != 0) {
            connect(i3, 7, i2, 6, 0);
        }
        if (i4 != 0) {
            connect(i4, 6, i2, 7, 0);
        }
    }

    public void addToVerticalChain(int i2, int i3, int i4) {
        int i5;
        int i6;
        if (i3 == 0) {
            i5 = 3;
        } else {
            i5 = 4;
        }
        connect(i2, 3, i3, i5, 0);
        if (i4 == 0) {
            i6 = 4;
        } else {
            i6 = 3;
        }
        connect(i2, 4, i4, i6, 0);
        if (i3 != 0) {
            connect(i3, 4, i2, 3, 0);
        }
        if (i4 != 0) {
            connect(i4, 3, i2, 4, 0);
        }
    }

    public void applyCustomAttributes(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            HashMap hashMap = this.f2749g;
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + C0039b.d(childAt));
            } else if (this.f2748f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (hashMap.containsKey(Integer.valueOf(id)) && (aVar = (a) hashMap.get(Integer.valueOf(id))) != null) {
                D.b.setAttributes(childAt, aVar.f2756g);
            }
        }
    }

    public void applyDeltaFrom(g gVar) {
        for (a aVar : gVar.f2749g.values()) {
            if (aVar.h != null) {
                if (aVar.f2751b == null) {
                    aVar.h.e(h(aVar.f2750a));
                } else {
                    for (Integer intValue : this.f2749g.keySet()) {
                        a h2 = h(intValue.intValue());
                        String str = h2.f2754e.f2805l0;
                        if (str != null && aVar.f2751b.matches(str)) {
                            aVar.h.e(h2);
                            h2.f2756g.putAll((HashMap) aVar.f2756g.clone());
                        }
                    }
                }
            }
        }
    }

    public void applyTo(ConstraintLayout constraintLayout) {
        b(constraintLayout, true);
        constraintLayout.setConstraintSet((g) null);
        constraintLayout.requestLayout();
    }

    public void applyToHelper(b bVar, z.g gVar, ConstraintLayout.a aVar, SparseArray<z.g> sparseArray) {
        a aVar2;
        int id = bVar.getId();
        HashMap hashMap = this.f2749g;
        if (hashMap.containsKey(Integer.valueOf(id)) && (aVar2 = (a) hashMap.get(Integer.valueOf(id))) != null && (gVar instanceof m)) {
            bVar.loadParameters(aVar2, (m) gVar, aVar, sparseArray);
        }
    }

    public void applyToLayoutParams(int i2, ConstraintLayout.a aVar) {
        a aVar2;
        HashMap hashMap = this.f2749g;
        if (hashMap.containsKey(Integer.valueOf(i2)) && (aVar2 = (a) hashMap.get(Integer.valueOf(i2))) != null) {
            aVar2.applyTo(aVar);
        }
    }

    public void applyToWithoutCustom(ConstraintLayout constraintLayout) {
        b(constraintLayout, false);
        constraintLayout.setConstraintSet((g) null);
    }

    public final void b(ConstraintLayout constraintLayout, boolean z2) {
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap = this.f2749g;
        HashSet hashSet = new HashSet(hashMap.keySet());
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + C0039b.d(childAt));
            } else if (this.f2748f && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (id != -1) {
                if (hashMap.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    a aVar = (a) hashMap.get(Integer.valueOf(id));
                    if (aVar != null) {
                        if (childAt instanceof a) {
                            b bVar = aVar.f2754e;
                            bVar.f2799i0 = 1;
                            a aVar2 = (a) childAt;
                            aVar2.setId(id);
                            aVar2.setType(bVar.f2796g0);
                            aVar2.setMargin(bVar.f2797h0);
                            aVar2.setAllowsGoneWidget(bVar.f2811o0);
                            int[] iArr = bVar.f2801j0;
                            if (iArr != null) {
                                aVar2.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f2803k0;
                                if (str != null) {
                                    int[] d3 = d(aVar2, str);
                                    bVar.f2801j0 = d3;
                                    aVar2.setReferencedIds(d3);
                                }
                            }
                        }
                        ConstraintLayout.a aVar3 = (ConstraintLayout.a) childAt.getLayoutParams();
                        aVar3.validate();
                        aVar.applyTo(aVar3);
                        if (z2) {
                            D.b.setAttributes(childAt, aVar.f2756g);
                        }
                        childAt.setLayoutParams(aVar3);
                        d dVar = aVar.f2752c;
                        if (dVar.f2839c == 0) {
                            childAt.setVisibility(dVar.f2838b);
                        }
                        childAt.setAlpha(dVar.f2840d);
                        e eVar = aVar.f2755f;
                        childAt.setRotation(eVar.f2844b);
                        childAt.setRotationX(eVar.f2845c);
                        childAt.setRotationY(eVar.f2846d);
                        childAt.setScaleX(eVar.f2847e);
                        childAt.setScaleY(eVar.f2848f);
                        if (eVar.f2850i != -1) {
                            View findViewById = ((View) childAt.getParent()).findViewById(eVar.f2850i);
                            if (findViewById != null) {
                                float bottom = ((float) (findViewById.getBottom() + findViewById.getTop())) / 2.0f;
                                float right = ((float) (findViewById.getRight() + findViewById.getLeft())) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    childAt.setPivotX(right - ((float) childAt.getLeft()));
                                    childAt.setPivotY(bottom - ((float) childAt.getTop()));
                                }
                            }
                        } else {
                            if (!Float.isNaN(eVar.f2849g)) {
                                childAt.setPivotX(eVar.f2849g);
                            }
                            if (!Float.isNaN(eVar.h)) {
                                childAt.setPivotY(eVar.h);
                            }
                        }
                        childAt.setTranslationX(eVar.f2851j);
                        childAt.setTranslationY(eVar.f2852k);
                        childAt.setTranslationZ(eVar.f2853l);
                        if (eVar.f2854m) {
                            childAt.setElevation(eVar.f2855n);
                        }
                    }
                } else {
                    Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            a aVar4 = (a) hashMap.get(num);
            if (aVar4 != null) {
                b bVar2 = aVar4.f2754e;
                if (bVar2.f2799i0 == 1) {
                    a aVar5 = new a(constraintLayout.getContext());
                    aVar5.setId(num.intValue());
                    int[] iArr2 = bVar2.f2801j0;
                    if (iArr2 != null) {
                        aVar5.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar2.f2803k0;
                        if (str2 != null) {
                            int[] d4 = d(aVar5, str2);
                            bVar2.f2801j0 = d4;
                            aVar5.setReferencedIds(d4);
                        }
                    }
                    aVar5.setType(bVar2.f2796g0);
                    aVar5.setMargin(bVar2.f2797h0);
                    D.j jVar = ConstraintLayout.f2628r;
                    ConstraintLayout.a aVar6 = new ConstraintLayout.a(-2, -2);
                    aVar5.validateParams();
                    aVar4.applyTo(aVar6);
                    constraintLayout.addView(aVar5, aVar6);
                }
                if (bVar2.f2783a) {
                    k kVar = new k(constraintLayout.getContext());
                    kVar.setId(num.intValue());
                    D.j jVar2 = ConstraintLayout.f2628r;
                    ConstraintLayout.a aVar7 = new ConstraintLayout.a(-2, -2);
                    aVar4.applyTo(aVar7);
                    constraintLayout.addView(kVar, aVar7);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = constraintLayout.getChildAt(i3);
            if (childAt2 instanceof b) {
                ((b) childAt2).e(constraintLayout);
            }
        }
    }

    public void center(int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f2) {
        int i9 = i4;
        float f3 = f2;
        if (i5 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (i8 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (f3 <= 0.0f || f3 > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        } else {
            HashMap hashMap = this.f2749g;
            if (i9 == 1 || i9 == 2) {
                connect(i2, 1, i3, i4, i5);
                connect(i2, 2, i6, i7, i8);
                a aVar = (a) hashMap.get(Integer.valueOf(i2));
                if (aVar != null) {
                    aVar.f2754e.f2821x = f3;
                }
            } else if (i9 == 6 || i9 == 7) {
                connect(i2, 6, i3, i4, i5);
                connect(i2, 7, i6, i7, i8);
                a aVar2 = (a) hashMap.get(Integer.valueOf(i2));
                if (aVar2 != null) {
                    aVar2.f2754e.f2821x = f3;
                }
            } else {
                connect(i2, 3, i3, i9, i5);
                connect(i2, 4, i6, i7, i8);
                a aVar3 = (a) hashMap.get(Integer.valueOf(i2));
                if (aVar3 != null) {
                    aVar3.f2754e.f2822y = f3;
                }
            }
        }
    }

    public void centerHorizontally(int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f2) {
        int i9 = i2;
        connect(i9, 1, i3, i4, i5);
        int i10 = i9;
        connect(i10, 2, i6, i7, i8);
        a aVar = (a) this.f2749g.get(Integer.valueOf(i10));
        if (aVar != null) {
            aVar.f2754e.f2821x = f2;
        }
    }

    public void centerHorizontallyRtl(int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f2) {
        int i9 = i2;
        connect(i9, 6, i3, i4, i5);
        int i10 = i9;
        connect(i10, 7, i6, i7, i8);
        a aVar = (a) this.f2749g.get(Integer.valueOf(i10));
        if (aVar != null) {
            aVar.f2754e.f2821x = f2;
        }
    }

    public void centerVertically(int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f2) {
        int i9 = i2;
        connect(i9, 3, i3, i4, i5);
        int i10 = i9;
        connect(i10, 4, i6, i7, i8);
        a aVar = (a) this.f2749g.get(Integer.valueOf(i10));
        if (aVar != null) {
            aVar.f2754e.f2822y = f2;
        }
    }

    public void clear(int i2) {
        this.f2749g.remove(Integer.valueOf(i2));
    }

    public void clone(Context context, int i2) {
        clone((ConstraintLayout) LayoutInflater.from(context).inflate(i2, (ViewGroup) null));
    }

    public void connect(int i2, int i3, int i4, int i5, int i6) {
        HashMap hashMap = this.f2749g;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new a());
        }
        a aVar = (a) hashMap.get(Integer.valueOf(i2));
        if (aVar != null) {
            b bVar = aVar.f2754e;
            switch (i3) {
                case 1:
                    if (i5 == 1) {
                        bVar.f2798i = i4;
                        bVar.f2800j = -1;
                    } else if (i5 == 2) {
                        bVar.f2800j = i4;
                        bVar.f2798i = -1;
                    } else {
                        throw new IllegalArgumentException("Left to " + m(i5) + " undefined");
                    }
                    bVar.f2764G = i6;
                    return;
                case 2:
                    if (i5 == 1) {
                        bVar.f2802k = i4;
                        bVar.f2804l = -1;
                    } else if (i5 == 2) {
                        bVar.f2804l = i4;
                        bVar.f2802k = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + m(i5) + " undefined");
                    }
                    bVar.f2765H = i6;
                    return;
                case 3:
                    if (i5 == 3) {
                        bVar.f2806m = i4;
                        bVar.f2808n = -1;
                        bVar.f2814q = -1;
                        bVar.f2815r = -1;
                        bVar.f2816s = -1;
                    } else if (i5 == 4) {
                        bVar.f2808n = i4;
                        bVar.f2806m = -1;
                        bVar.f2814q = -1;
                        bVar.f2815r = -1;
                        bVar.f2816s = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + m(i5) + " undefined");
                    }
                    bVar.f2766I = i6;
                    return;
                case 4:
                    if (i5 == 4) {
                        bVar.f2812p = i4;
                        bVar.f2810o = -1;
                        bVar.f2814q = -1;
                        bVar.f2815r = -1;
                        bVar.f2816s = -1;
                    } else if (i5 == 3) {
                        bVar.f2810o = i4;
                        bVar.f2812p = -1;
                        bVar.f2814q = -1;
                        bVar.f2815r = -1;
                        bVar.f2816s = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + m(i5) + " undefined");
                    }
                    bVar.f2767J = i6;
                    return;
                case 5:
                    if (i5 == 5) {
                        bVar.f2814q = i4;
                        bVar.f2812p = -1;
                        bVar.f2810o = -1;
                        bVar.f2806m = -1;
                        bVar.f2808n = -1;
                        return;
                    } else if (i5 == 3) {
                        bVar.f2815r = i4;
                        bVar.f2812p = -1;
                        bVar.f2810o = -1;
                        bVar.f2806m = -1;
                        bVar.f2808n = -1;
                        return;
                    } else if (i5 == 4) {
                        bVar.f2816s = i4;
                        bVar.f2812p = -1;
                        bVar.f2810o = -1;
                        bVar.f2806m = -1;
                        bVar.f2808n = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + m(i5) + " undefined");
                    }
                case 6:
                    if (i5 == 6) {
                        bVar.f2818u = i4;
                        bVar.f2817t = -1;
                    } else if (i5 == 7) {
                        bVar.f2817t = i4;
                        bVar.f2818u = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + m(i5) + " undefined");
                    }
                    bVar.f2769L = i6;
                    return;
                case 7:
                    if (i5 == 7) {
                        bVar.f2820w = i4;
                        bVar.f2819v = -1;
                    } else if (i5 == 6) {
                        bVar.f2819v = i4;
                        bVar.f2820w = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + m(i5) + " undefined");
                    }
                    bVar.f2768K = i6;
                    return;
                default:
                    throw new IllegalArgumentException(m(i3) + " to " + m(i5) + " unknown");
            }
        }
    }

    public void constrainCircle(int i2, int i3, int i4, float f2) {
        b bVar = g(i2).f2754e;
        bVar.f2758A = i3;
        bVar.f2759B = i4;
        bVar.f2760C = f2;
    }

    public void constrainDefaultHeight(int i2, int i3) {
        g(i2).f2754e.f2782Z = i3;
    }

    public void constrainDefaultWidth(int i2, int i3) {
        g(i2).f2754e.f2781Y = i3;
    }

    public void constrainHeight(int i2, int i3) {
        g(i2).f2754e.f2789d = i3;
    }

    public void constrainMaxHeight(int i2, int i3) {
        g(i2).f2754e.f2786b0 = i3;
    }

    public void constrainMaxWidth(int i2, int i3) {
        g(i2).f2754e.f2784a0 = i3;
    }

    public void constrainMinHeight(int i2, int i3) {
        g(i2).f2754e.f2790d0 = i3;
    }

    public void constrainMinWidth(int i2, int i3) {
        g(i2).f2754e.f2788c0 = i3;
    }

    public void constrainPercentHeight(int i2, float f2) {
        g(i2).f2754e.f2794f0 = f2;
    }

    public void constrainPercentWidth(int i2, float f2) {
        g(i2).f2754e.f2792e0 = f2;
    }

    public void constrainWidth(int i2, int i3) {
        g(i2).f2754e.f2787c = i3;
    }

    public void constrainedHeight(int i2, boolean z2) {
        g(i2).f2754e.f2809n0 = z2;
    }

    public void constrainedWidth(int i2, boolean z2) {
        g(i2).f2754e.f2807m0 = z2;
    }

    public void create(int i2, int i3) {
        b bVar = g(i2).f2754e;
        bVar.f2783a = true;
        bVar.f2763F = i3;
    }

    public void createBarrier(int i2, int i3, int i4, int... iArr) {
        b bVar = g(i2).f2754e;
        bVar.f2799i0 = 1;
        bVar.f2796g0 = i3;
        bVar.f2797h0 = i4;
        bVar.f2783a = false;
        bVar.f2801j0 = iArr;
    }

    public void createHorizontalChain(int i2, int i3, int i4, int i5, int[] iArr, float[] fArr, int i6) {
        e(i2, i3, i4, i5, iArr, fArr, i6, 1, 2);
    }

    public void createHorizontalChainRtl(int i2, int i3, int i4, int i5, int[] iArr, float[] fArr, int i6) {
        e(i2, i3, i4, i5, iArr, fArr, i6, 6, 7);
    }

    public void createVerticalChain(int i2, int i3, int i4, int i5, int[] iArr, float[] fArr, int i6) {
        int[] iArr2 = iArr;
        float[] fArr2 = fArr;
        if (iArr2.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        } else if (fArr2 == null || fArr2.length == iArr2.length) {
            if (fArr2 != null) {
                g(iArr2[0]).f2754e.f2777U = fArr2[0];
            }
            g(iArr2[0]).f2754e.f2780X = i6;
            connect(iArr2[0], 3, i2, i3, 0);
            for (int i7 = 1; i7 < iArr2.length; i7++) {
                int i8 = i7 - 1;
                connect(iArr2[i7], 3, iArr2[i8], 4, 0);
                connect(iArr2[i8], 4, iArr2[i7], 3, 0);
                if (fArr2 != null) {
                    g(iArr2[i7]).f2754e.f2777U = fArr2[i7];
                }
            }
            connect(iArr2[iArr2.length - 1], 4, i4, i5, 0);
        } else {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
    }

    public void dump(J j2, int... iArr) {
        HashSet hashSet;
        HashMap hashMap = this.f2749g;
        Set keySet = hashMap.keySet();
        if (iArr.length != 0) {
            hashSet = new HashSet();
            for (int valueOf : iArr) {
                hashSet.add(Integer.valueOf(valueOf));
            }
        } else {
            hashSet = new HashSet(keySet);
        }
        System.out.println(hashSet.size() + " constraints");
        StringBuilder sb = new StringBuilder();
        for (Integer num : (Integer[]) hashSet.toArray(new Integer[0])) {
            a aVar = (a) hashMap.get(num);
            if (aVar != null) {
                sb.append("<Constraint id=");
                sb.append(num);
                sb.append(" \n");
                aVar.f2754e.dump(j2, sb);
                sb.append("/>\n");
            }
        }
        System.out.println(sb.toString());
    }

    public final void e(int i2, int i3, int i4, int i5, int[] iArr, float[] fArr, int i6, int i7, int i8) {
        int[] iArr2 = iArr;
        float[] fArr2 = fArr;
        if (iArr2.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        } else if (fArr2 == null || fArr2.length == iArr2.length) {
            if (fArr2 != null) {
                g(iArr2[0]).f2754e.f2778V = fArr2[0];
            }
            g(iArr2[0]).f2754e.f2779W = i6;
            connect(iArr2[0], i7, i2, i3, -1);
            for (int i9 = 1; i9 < iArr2.length; i9++) {
                int i10 = i9 - 1;
                connect(iArr2[i9], i7, iArr2[i10], i8, -1);
                connect(iArr2[i10], i8, iArr2[i9], i7, -1);
                if (fArr2 != null) {
                    g(iArr2[i9]).f2754e.f2778V = fArr2[i9];
                }
            }
            connect(iArr2[iArr2.length - 1], i8, i4, i5, -1);
        } else {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
    }

    public final a g(int i2) {
        HashMap hashMap = this.f2749g;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new a());
        }
        return (a) hashMap.get(Integer.valueOf(i2));
    }

    public final a h(int i2) {
        HashMap hashMap = this.f2749g;
        if (hashMap.containsKey(Integer.valueOf(i2))) {
            return (a) hashMap.get(Integer.valueOf(i2));
        }
        return null;
    }

    public void load(Context context, int i2) {
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    a f2 = f(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        f2.f2754e.f2783a = true;
                    }
                    this.f2749g.put(Integer.valueOf(f2.f2750a), f2);
                }
            }
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintSet", "Error parsing resource: " + i2, e2);
        } catch (IOException e3) {
            Log.e("ConstraintSet", "Error parsing resource: " + i2, e3);
        }
    }

    public void parseColorAttributes(a aVar, String str) {
        String[] split = str.split(",");
        for (int i2 = 0; i2 < split.length; i2++) {
            String[] split2 = split[i2].split("=");
            if (split2.length != 2) {
                Log.w("ConstraintSet", " Unable to parse " + split[i2]);
            } else {
                String str2 = split2[0];
                aVar.d(str2, D.a.f698c).setColorValue(Color.parseColor(split2[1]));
            }
        }
    }

    public void parseFloatAttributes(a aVar, String str) {
        String[] split = str.split(",");
        for (int i2 = 0; i2 < split.length; i2++) {
            String[] split2 = split[i2].split("=");
            if (split2.length != 2) {
                Log.w("ConstraintSet", " Unable to parse " + split[i2]);
            } else {
                String str2 = split2[0];
                aVar.d(str2, D.a.f697b).setFloatValue(Float.parseFloat(split2[1]));
            }
        }
    }

    public void parseIntAttributes(a aVar, String str) {
        String[] split = str.split(",");
        for (int i2 = 0; i2 < split.length; i2++) {
            String[] split2 = split[i2].split("=");
            if (split2.length != 2) {
                Log.w("ConstraintSet", " Unable to parse " + split[i2]);
            } else {
                aVar.d(split2[0], D.a.f697b).setFloatValue((float) Integer.decode(split2[1]).intValue());
            }
        }
    }

    public void parseStringAttributes(a aVar, String str) {
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        boolean z2 = false;
        for (int i3 = 0; i3 < charArray.length; i3++) {
            char c3 = charArray[i3];
            if (c3 == ',' && !z2) {
                arrayList.add(new String(charArray, i2, i3 - i2));
                i2 = i3 + 1;
            } else if (c3 == '\"') {
                z2 = !z2;
            }
        }
        arrayList.add(new String(charArray, i2, charArray.length - i2));
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        for (int i4 = 0; i4 < strArr.length; i4++) {
            String[] split = strArr[i4].split("=");
            Log.w("ConstraintSet", " Unable to parse " + strArr[i4]);
            aVar.d(split[0], D.a.f700e).setStringValue(split[1]);
        }
    }

    public void readFallback(g gVar) {
        for (Integer num : gVar.f2749g.keySet()) {
            num.getClass();
            a aVar = (a) gVar.f2749g.get(num);
            HashMap hashMap = this.f2749g;
            if (!hashMap.containsKey(num)) {
                hashMap.put(num, new a());
            }
            a aVar2 = (a) hashMap.get(num);
            if (aVar2 != null) {
                b bVar = aVar2.f2754e;
                if (!bVar.f2785b) {
                    bVar.copyFrom(aVar.f2754e);
                }
                d dVar = aVar2.f2752c;
                if (!dVar.f2837a) {
                    dVar.copyFrom(aVar.f2752c);
                }
                e eVar = aVar2.f2755f;
                if (!eVar.f2843a) {
                    eVar.copyFrom(aVar.f2755f);
                }
                c cVar = aVar2.f2753d;
                if (!cVar.f2825a) {
                    cVar.copyFrom(aVar.f2753d);
                }
                for (String str : aVar.f2756g.keySet()) {
                    if (!aVar2.f2756g.containsKey(str)) {
                        aVar2.f2756g.put(str, (D.b) aVar.f2756g.get(str));
                    }
                }
            }
        }
    }

    public void removeAttribute(String str) {
        this.f2747e.remove(str);
    }

    public void removeFromHorizontalChain(int i2) {
        a aVar;
        HashMap hashMap = this.f2749g;
        if (!hashMap.containsKey(Integer.valueOf(i2)) || (aVar = (a) hashMap.get(Integer.valueOf(i2))) == null) {
            return;
        }
        b bVar = aVar.f2754e;
        int i3 = bVar.f2800j;
        int i4 = bVar.f2802k;
        if (i3 == -1 && i4 == -1) {
            int i5 = bVar.f2817t;
            int i6 = bVar.f2819v;
            if (!(i5 == -1 && i6 == -1)) {
                if (i5 != -1 && i6 != -1) {
                    connect(i5, 7, i6, 6, 0);
                    connect(i6, 6, i3, 7, 0);
                } else if (i6 != -1) {
                    int i7 = bVar.f2804l;
                    if (i7 != -1) {
                        connect(i3, 7, i7, 7, 0);
                    } else {
                        int i8 = bVar.f2798i;
                        if (i8 != -1) {
                            connect(i6, 6, i8, 6, 0);
                            clear(i2, 6);
                            clear(i2, 7);
                            return;
                        }
                    }
                }
            }
            clear(i2, 6);
            clear(i2, 7);
            return;
        }
        if (i3 == -1 || i4 == -1) {
            int i9 = i4;
            int i10 = bVar.f2804l;
            if (i10 != -1) {
                connect(i3, 2, i10, 2, 0);
            } else {
                int i11 = bVar.f2798i;
                if (i11 != -1) {
                    int i12 = i9;
                    connect(i12, 1, i11, 1, 0);
                }
            }
        } else {
            connect(i3, 2, i4, 1, 0);
            int i13 = i4;
            int i14 = i3;
            connect(i13, 1, i14, 2, 0);
        }
        clear(i2, 1);
        clear(i2, 2);
    }

    public void removeFromVerticalChain(int i2) {
        HashMap hashMap = this.f2749g;
        if (hashMap.containsKey(Integer.valueOf(i2))) {
            a aVar = (a) hashMap.get(Integer.valueOf(i2));
            if (aVar != null) {
                b bVar = aVar.f2754e;
                int i3 = bVar.f2808n;
                int i4 = bVar.f2810o;
                if (!(i3 == -1 && i4 == -1)) {
                    if (i3 == -1 || i4 == -1) {
                        int i5 = i4;
                        int i6 = bVar.f2812p;
                        if (i6 != -1) {
                            connect(i3, 4, i6, 4, 0);
                        } else {
                            int i7 = bVar.f2806m;
                            if (i7 != -1) {
                                int i8 = i5;
                                connect(i8, 3, i7, 3, 0);
                            }
                        }
                        clear(i2, 3);
                        clear(i2, 4);
                    }
                    connect(i3, 4, i4, 3, 0);
                    int i9 = i4;
                    int i10 = i3;
                    connect(i9, 3, i10, 4, 0);
                    clear(i2, 3);
                    clear(i2, 4);
                }
            } else {
                return;
            }
        }
        clear(i2, 3);
        clear(i2, 4);
    }

    public void setAlpha(int i2, float f2) {
        g(i2).f2752c.f2840d = f2;
    }

    public void setApplyElevation(int i2, boolean z2) {
        g(i2).f2755f.f2854m = z2;
    }

    public void setBarrierType(int i2, int i3) {
        g(i2).f2754e.f2799i0 = i3;
    }

    public void setColorValue(int i2, String str, int i3) {
        g(i2).d(str, D.a.f698c).setColorValue(i3);
    }

    public void setDimensionRatio(int i2, String str) {
        g(i2).f2754e.f2823z = str;
    }

    public void setEditorAbsoluteX(int i2, int i3) {
        g(i2).f2754e.f2761D = i3;
    }

    public void setEditorAbsoluteY(int i2, int i3) {
        g(i2).f2754e.f2762E = i3;
    }

    public void setElevation(int i2, float f2) {
        g(i2).f2755f.f2855n = f2;
        g(i2).f2755f.f2854m = true;
    }

    public void setFloatValue(int i2, String str, float f2) {
        g(i2).d(str, D.a.f697b).setFloatValue(f2);
    }

    public void setForceId(boolean z2) {
        this.f2748f = z2;
    }

    public void setGoneMargin(int i2, int i3, int i4) {
        a g2 = g(i2);
        switch (i3) {
            case 1:
                g2.f2754e.N = i4;
                return;
            case 2:
                g2.f2754e.f2772P = i4;
                return;
            case 3:
                g2.f2754e.f2771O = i4;
                return;
            case 4:
                g2.f2754e.f2773Q = i4;
                return;
            case 5:
                g2.f2754e.f2776T = i4;
                return;
            case 6:
                g2.f2754e.f2775S = i4;
                return;
            case 7:
                g2.f2754e.f2774R = i4;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void setGuidelineBegin(int i2, int i3) {
        g(i2).f2754e.f2791e = i3;
        g(i2).f2754e.f2793f = -1;
        g(i2).f2754e.f2795g = -1.0f;
    }

    public void setGuidelineEnd(int i2, int i3) {
        g(i2).f2754e.f2793f = i3;
        g(i2).f2754e.f2791e = -1;
        g(i2).f2754e.f2795g = -1.0f;
    }

    public void setGuidelinePercent(int i2, float f2) {
        g(i2).f2754e.f2795g = f2;
        g(i2).f2754e.f2793f = -1;
        g(i2).f2754e.f2791e = -1;
    }

    public void setHorizontalBias(int i2, float f2) {
        g(i2).f2754e.f2821x = f2;
    }

    public void setHorizontalChainStyle(int i2, int i3) {
        g(i2).f2754e.f2779W = i3;
    }

    public void setHorizontalWeight(int i2, float f2) {
        g(i2).f2754e.f2778V = f2;
    }

    public void setIntValue(int i2, String str, int i3) {
        g(i2).d(str, D.a.f696a).setIntValue(i3);
    }

    public void setLayoutWrapBehavior(int i2, int i3) {
        if (i3 >= 0 && i3 <= 3) {
            g(i2).f2754e.f2813p0 = i3;
        }
    }

    public void setMargin(int i2, int i3, int i4) {
        a g2 = g(i2);
        switch (i3) {
            case 1:
                g2.f2754e.f2764G = i4;
                return;
            case 2:
                g2.f2754e.f2765H = i4;
                return;
            case 3:
                g2.f2754e.f2766I = i4;
                return;
            case 4:
                g2.f2754e.f2767J = i4;
                return;
            case 5:
                g2.f2754e.f2770M = i4;
                return;
            case 6:
                g2.f2754e.f2769L = i4;
                return;
            case 7:
                g2.f2754e.f2768K = i4;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void setReferencedIds(int i2, int... iArr) {
        g(i2).f2754e.f2801j0 = iArr;
    }

    public void setRotation(int i2, float f2) {
        g(i2).f2755f.f2844b = f2;
    }

    public void setRotationX(int i2, float f2) {
        g(i2).f2755f.f2845c = f2;
    }

    public void setRotationY(int i2, float f2) {
        g(i2).f2755f.f2846d = f2;
    }

    public void setScaleX(int i2, float f2) {
        g(i2).f2755f.f2847e = f2;
    }

    public void setScaleY(int i2, float f2) {
        g(i2).f2755f.f2848f = f2;
    }

    public void setStateLabels(String str) {
        this.f2745c = str.split(",");
        int i2 = 0;
        while (true) {
            String[] strArr = this.f2745c;
            if (i2 < strArr.length) {
                strArr[i2] = strArr[i2].trim();
                i2++;
            } else {
                return;
            }
        }
    }

    public void setStateLabelsList(String... strArr) {
        this.f2745c = strArr;
        int i2 = 0;
        while (true) {
            String[] strArr2 = this.f2745c;
            if (i2 < strArr2.length) {
                strArr2[i2] = strArr2[i2].trim();
                i2++;
            } else {
                return;
            }
        }
    }

    public void setStringValue(int i2, String str, String str2) {
        g(i2).d(str, D.a.f700e).setStringValue(str2);
    }

    public void setTransformPivot(int i2, float f2, float f3) {
        e eVar = g(i2).f2755f;
        eVar.h = f3;
        eVar.f2849g = f2;
    }

    public void setTransformPivotX(int i2, float f2) {
        g(i2).f2755f.f2849g = f2;
    }

    public void setTransformPivotY(int i2, float f2) {
        g(i2).f2755f.h = f2;
    }

    public void setTranslation(int i2, float f2, float f3) {
        e eVar = g(i2).f2755f;
        eVar.f2851j = f2;
        eVar.f2852k = f3;
    }

    public void setTranslationX(int i2, float f2) {
        g(i2).f2755f.f2851j = f2;
    }

    public void setTranslationY(int i2, float f2) {
        g(i2).f2755f.f2852k = f2;
    }

    public void setTranslationZ(int i2, float f2) {
        g(i2).f2755f.f2853l = f2;
    }

    public void setValidateOnParse(boolean z2) {
    }

    public void setVerticalBias(int i2, float f2) {
        g(i2).f2754e.f2822y = f2;
    }

    public void setVerticalChainStyle(int i2, int i3) {
        g(i2).f2754e.f2780X = i3;
    }

    public void setVerticalWeight(int i2, float f2) {
        g(i2).f2754e.f2777U = f2;
    }

    public void setVisibility(int i2, int i3) {
        g(i2).f2752c.f2838b = i3;
    }

    public void setVisibilityMode(int i2, int i3) {
        g(i2).f2752c.f2839c = i3;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, androidx.constraintlayout.widget.h] */
    /* JADX WARNING: type inference failed for: r3v4, types: [java.lang.Object, androidx.constraintlayout.widget.i] */
    public void writeState(Writer writer, ConstraintLayout constraintLayout, int i2) {
        String str;
        String str2;
        String str3;
        Writer writer2 = writer;
        String str4 = "\n---------------------------------------------\n";
        writer2.write(str4);
        int i3 = i2 & 1;
        HashMap hashMap = this.f2749g;
        String str5 = "[";
        if (i3 == 1) {
            ? obj = new Object();
            obj.f2862c = 0;
            obj.f2863d = new HashMap();
            obj.f2860a = writer2;
            obj.f2861b = constraintLayout.getContext();
            Writer writer3 = obj.f2860a;
            writer3.write("\n<ConstraintSet>\n");
            Iterator it = hashMap.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                String a3 = obj.a(num.intValue());
                writer3.write("  <Constraint");
                writer3.write("\n       android:id=\"" + a3 + "\"");
                b bVar = ((a) hashMap.get(num)).f2754e;
                obj.b(bVar.f2787c, "android:layout_width");
                obj.b(bVar.f2789d, "android:layout_height");
                obj.g("app:layout_constraintGuide_begin", (float) bVar.f2791e, -1.0f);
                obj.g("app:layout_constraintGuide_end", (float) bVar.f2793f, -1.0f);
                obj.g("app:layout_constraintGuide_percent", bVar.f2795g, -1.0f);
                obj.g("app:layout_constraintHorizontal_bias", bVar.f2821x, 0.5f);
                obj.g("app:layout_constraintVertical_bias", bVar.f2822y, 0.5f);
                obj.h("app:layout_constraintDimensionRatio", bVar.f2823z);
                obj.i(bVar.f2758A, "app:layout_constraintCircle");
                obj.g("app:layout_constraintCircleRadius", (float) bVar.f2759B, 0.0f);
                obj.g("app:layout_constraintCircleAngle", bVar.f2760C, 0.0f);
                obj.g("android:orientation", (float) bVar.f2763F, -1.0f);
                obj.g("app:layout_constraintVertical_weight", bVar.f2777U, -1.0f);
                obj.g("app:layout_constraintHorizontal_weight", bVar.f2778V, -1.0f);
                obj.g("app:layout_constraintHorizontal_chainStyle", (float) bVar.f2779W, 0.0f);
                obj.g("app:layout_constraintVertical_chainStyle", (float) bVar.f2780X, 0.0f);
                String str6 = str5;
                obj.g("app:barrierDirection", (float) bVar.f2796g0, -1.0f);
                Iterator it2 = it;
                obj.g("app:barrierMargin", (float) bVar.f2797h0, 0.0f);
                obj.d("app:layout_marginLeft", bVar.f2764G, 0);
                obj.d("app:layout_goneMarginLeft", bVar.N, Integer.MIN_VALUE);
                obj.d("app:layout_marginRight", bVar.f2765H, 0);
                obj.d("app:layout_goneMarginRight", bVar.f2772P, Integer.MIN_VALUE);
                obj.d("app:layout_marginStart", bVar.f2769L, 0);
                obj.d("app:layout_goneMarginStart", bVar.f2775S, Integer.MIN_VALUE);
                obj.d("app:layout_marginEnd", bVar.f2768K, 0);
                obj.d("app:layout_goneMarginEnd", bVar.f2774R, Integer.MIN_VALUE);
                obj.d("app:layout_marginTop", bVar.f2766I, 0);
                obj.d("app:layout_goneMarginTop", bVar.f2771O, Integer.MIN_VALUE);
                obj.d("app:layout_marginBottom", bVar.f2767J, 0);
                obj.d("app:layout_goneMarginBottom", bVar.f2773Q, Integer.MIN_VALUE);
                obj.d("app:goneBaselineMargin", bVar.f2776T, Integer.MIN_VALUE);
                obj.d("app:baselineMargin", bVar.f2770M, 0);
                obj.c("app:layout_constrainedWidth", bVar.f2807m0, false);
                obj.c("app:layout_constrainedHeight", bVar.f2809n0, false);
                obj.c("app:barrierAllowsGoneWidgets", bVar.f2811o0, true);
                obj.g("app:layout_wrapBehaviorInParent", (float) bVar.f2813p0, 0.0f);
                obj.i(bVar.f2814q, "app:baselineToBaseline");
                obj.i(bVar.f2816s, "app:baselineToBottom");
                obj.i(bVar.f2815r, "app:baselineToTop");
                obj.i(bVar.f2812p, "app:layout_constraintBottom_toBottomOf");
                obj.i(bVar.f2810o, "app:layout_constraintBottom_toTopOf");
                obj.i(bVar.f2820w, "app:layout_constraintEnd_toEndOf");
                obj.i(bVar.f2819v, "app:layout_constraintEnd_toStartOf");
                obj.i(bVar.f2798i, "app:layout_constraintLeft_toLeftOf");
                obj.i(bVar.f2800j, "app:layout_constraintLeft_toRightOf");
                obj.i(bVar.f2802k, "app:layout_constraintRight_toLeftOf");
                obj.i(bVar.f2804l, "app:layout_constraintRight_toRightOf");
                obj.i(bVar.f2817t, "app:layout_constraintStart_toEndOf");
                obj.i(bVar.f2818u, "app:layout_constraintStart_toStartOf");
                obj.i(bVar.f2808n, "app:layout_constraintTop_toBottomOf");
                obj.i(bVar.f2806m, "app:layout_constraintTop_toTopOf");
                String[] strArr = {"spread", "wrap", "percent"};
                String str7 = str4;
                obj.e("app:layout_constraintHeight_default", bVar.f2782Z, strArr, 0);
                obj.g("app:layout_constraintHeight_percent", bVar.f2794f0, 1.0f);
                obj.d("app:layout_constraintHeight_min", bVar.f2790d0, 0);
                obj.d("app:layout_constraintHeight_max", bVar.f2786b0, 0);
                obj.c("android:layout_constrainedHeight", bVar.f2809n0, false);
                obj.e("app:layout_constraintWidth_default", bVar.f2781Y, strArr, 0);
                obj.g("app:layout_constraintWidth_percent", bVar.f2792e0, 1.0f);
                obj.d("app:layout_constraintWidth_min", bVar.f2788c0, 0);
                obj.d("app:layout_constraintWidth_max", bVar.f2784a0, 0);
                obj.c("android:layout_constrainedWidth", bVar.f2807m0, false);
                obj.g("app:layout_constraintVertical_weight", bVar.f2777U, -1.0f);
                obj.g("app:layout_constraintHorizontal_weight", bVar.f2778V, -1.0f);
                obj.f(bVar.f2779W, "app:layout_constraintHorizontal_chainStyle");
                obj.f(bVar.f2780X, "app:layout_constraintVertical_chainStyle");
                obj.e("app:barrierDirection", bVar.f2796g0, new String[]{"left", "right", "top", "bottom", "start", "end"}, -1);
                obj.h("app:layout_constraintTag", bVar.f2805l0);
                int[] iArr = bVar.f2801j0;
                if (iArr != null) {
                    writer3.write("\n       'ReferenceIds'");
                    writer3.write(":");
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        StringBuilder sb = new StringBuilder();
                        if (i4 == 0) {
                            str3 = str6;
                        } else {
                            str3 = ", ";
                        }
                        sb.append(str3);
                        sb.append(obj.a(iArr[i4]));
                        writer3.write(sb.toString());
                    }
                    writer3.write("],\n");
                }
                writer3.write(" />\n");
                str4 = str7;
                str5 = str6;
                it = it2;
            }
            str = str4;
            writer3.write("</ConstraintSet>\n");
        } else {
            str = str4;
            String str8 = str5;
            ? obj2 = new Object();
            obj2.f2858c = 0;
            obj2.f2859d = new HashMap();
            obj2.f2856a = writer2;
            obj2.f2857b = constraintLayout.getContext();
            Writer writer4 = obj2.f2856a;
            writer4.write("\n'ConstraintSet':{\n");
            h hVar = obj2;
            for (Integer num2 : hashMap.keySet()) {
                String a4 = hVar.a(num2.intValue());
                writer4.write(a4 + ":{\n");
                b bVar2 = ((a) hashMap.get(num2)).f2754e;
                h hVar2 = hVar;
                hVar2.c("height", bVar2.f2789d, bVar2.f2782Z, bVar2.f2794f0, bVar2.f2790d0, bVar2.f2786b0);
                hVar2.c("width", bVar2.f2787c, bVar2.f2781Y, bVar2.f2792e0, bVar2.f2788c0, bVar2.f2784a0);
                h hVar3 = hVar2;
                hVar3.b(bVar2.f2798i, "'left'", "'left'", bVar2.f2764G);
                hVar3.b(bVar2.f2800j, "'left'", "'right'", bVar2.f2764G);
                hVar3.b(bVar2.f2802k, "'right'", "'left'", bVar2.f2765H);
                hVar3.b(bVar2.f2804l, "'right'", "'right'", bVar2.f2765H);
                hVar3.b(bVar2.f2814q, "'baseline'", "'baseline'", -1);
                hVar3.b(bVar2.f2815r, "'baseline'", "'top'", -1);
                hVar3.b(bVar2.f2816s, "'baseline'", "'bottom'", -1);
                hVar3.b(bVar2.f2808n, "'top'", "'bottom'", bVar2.f2766I);
                hVar3.b(bVar2.f2806m, "'top'", "'top'", bVar2.f2766I);
                hVar3.b(bVar2.f2812p, "'bottom'", "'bottom'", bVar2.f2767J);
                hVar3.b(bVar2.f2810o, "'bottom'", "'top'", bVar2.f2767J);
                hVar3.b(bVar2.f2818u, "'start'", "'start'", bVar2.f2769L);
                hVar3.b(bVar2.f2817t, "'start'", "'end'", bVar2.f2769L);
                hVar3.b(bVar2.f2819v, "'end'", "'start'", bVar2.f2768K);
                hVar3.b(bVar2.f2820w, "'end'", "'end'", bVar2.f2768K);
                hVar3.g("'horizontalBias'", bVar2.f2821x);
                hVar3.g("'verticalBias'", bVar2.f2822y);
                int i5 = bVar2.f2758A;
                float f2 = bVar2.f2760C;
                int i6 = bVar2.f2759B;
                if (i5 != -1) {
                    writer4.write("       circle");
                    writer4.write(":[");
                    writer4.write(hVar3.a(i5));
                    writer4.write(", " + f2);
                    writer4.write(i6 + "]");
                }
                int i7 = bVar2.f2763F;
                int i8 = bVar2.f2791e;
                int i9 = bVar2.f2793f;
                float f3 = bVar2.f2795g;
                hVar3.d(i7, "'orientation'");
                hVar3.d(i8, "'guideBegin'");
                hVar3.d(i9, "'guideEnd'");
                hVar3.e("'guidePercent'", f3);
                hVar3.f("'dimensionRatio'", bVar2.f2823z);
                hVar3.d(bVar2.f2797h0, "'barrierMargin'");
                hVar3.d(bVar2.f2799i0, "'type'");
                hVar3.f("'ReferenceId'", bVar2.f2803k0);
                boolean z2 = bVar2.f2811o0;
                if (!z2) {
                    writer4.write("       'mBarrierAllowsGoneWidgets'");
                    writer4.write(": " + z2);
                    writer4.write(",\n");
                }
                hVar3.d(bVar2.f2813p0, "'WrapBehavior'");
                hVar3.e("'verticalWeight'", bVar2.f2777U);
                hVar3.e("'horizontalWeight'", bVar2.f2778V);
                hVar3.d(bVar2.f2779W, "'horizontalChainStyle'");
                hVar3.d(bVar2.f2780X, "'verticalChainStyle'");
                hVar3.d(bVar2.f2796g0, "'barrierDirection'");
                int[] iArr2 = bVar2.f2801j0;
                if (iArr2 != null) {
                    writer4.write("       'ReferenceIds'");
                    writer4.write(": ");
                    for (int i10 = 0; i10 < iArr2.length; i10++) {
                        StringBuilder sb2 = new StringBuilder();
                        if (i10 == 0) {
                            str2 = str8;
                        } else {
                            str2 = ", ";
                        }
                        sb2.append(str2);
                        sb2.append(hVar3.a(iArr2[i10]));
                        writer4.write(sb2.toString());
                    }
                    writer4.write("],\n");
                }
                writer4.write("}\n");
                hVar = hVar3;
            }
            writer4.write("}\n");
        }
        writer2.write(str);
    }

    public void clear(int i2, int i3) {
        a aVar;
        HashMap hashMap = this.f2749g;
        if (hashMap.containsKey(Integer.valueOf(i2)) && (aVar = (a) hashMap.get(Integer.valueOf(i2))) != null) {
            b bVar = aVar.f2754e;
            switch (i3) {
                case 1:
                    bVar.f2800j = -1;
                    bVar.f2798i = -1;
                    bVar.f2764G = -1;
                    bVar.N = Integer.MIN_VALUE;
                    return;
                case 2:
                    bVar.f2804l = -1;
                    bVar.f2802k = -1;
                    bVar.f2765H = -1;
                    bVar.f2772P = Integer.MIN_VALUE;
                    return;
                case 3:
                    bVar.f2808n = -1;
                    bVar.f2806m = -1;
                    bVar.f2766I = 0;
                    bVar.f2771O = Integer.MIN_VALUE;
                    return;
                case 4:
                    bVar.f2810o = -1;
                    bVar.f2812p = -1;
                    bVar.f2767J = 0;
                    bVar.f2773Q = Integer.MIN_VALUE;
                    return;
                case 5:
                    bVar.f2814q = -1;
                    bVar.f2815r = -1;
                    bVar.f2816s = -1;
                    bVar.f2770M = 0;
                    bVar.f2776T = Integer.MIN_VALUE;
                    return;
                case 6:
                    bVar.f2817t = -1;
                    bVar.f2818u = -1;
                    bVar.f2769L = 0;
                    bVar.f2775S = Integer.MIN_VALUE;
                    return;
                case 7:
                    bVar.f2819v = -1;
                    bVar.f2820w = -1;
                    bVar.f2768K = 0;
                    bVar.f2774R = Integer.MIN_VALUE;
                    return;
                case 8:
                    bVar.f2760C = -1.0f;
                    bVar.f2759B = -1;
                    bVar.f2758A = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public void clone(g gVar) {
        HashMap hashMap = this.f2749g;
        hashMap.clear();
        for (Integer num : gVar.f2749g.keySet()) {
            a aVar = (a) gVar.f2749g.get(num);
            if (aVar != null) {
                hashMap.put(num, aVar.clone());
            }
        }
    }

    public void centerHorizontally(int i2, int i3) {
        if (i3 == 0) {
            center(i2, 0, 1, 0, 0, 2, 0, 0.5f);
            return;
        }
        center(i2, i3, 2, 0, i3, 1, 0, 0.5f);
    }

    public void centerHorizontallyRtl(int i2, int i3) {
        if (i3 == 0) {
            center(i2, 0, 6, 0, 0, 7, 0, 0.5f);
            return;
        }
        center(i2, i3, 7, 0, i3, 6, 0, 0.5f);
    }

    public void centerVertically(int i2, int i3) {
        if (i3 == 0) {
            center(i2, 0, 3, 0, 0, 4, 0, 0.5f);
            return;
        }
        center(i2, i3, 4, 0, i3, 3, 0, 0.5f);
    }

    public void clone(ConstraintLayout constraintLayout) {
        HashMap hashMap;
        int i2;
        int i3;
        int i4;
        g gVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap2 = gVar.f2749g;
        hashMap2.clear();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = constraintLayout.getChildAt(i5);
            ConstraintLayout.a aVar = (ConstraintLayout.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!gVar.f2748f || id != -1) {
                if (!hashMap2.containsKey(Integer.valueOf(id))) {
                    hashMap2.put(Integer.valueOf(id), new a());
                }
                a aVar2 = (a) hashMap2.get(Integer.valueOf(id));
                if (aVar2 == null) {
                    i2 = childCount;
                    hashMap = hashMap2;
                    i3 = i5;
                } else {
                    HashMap hashMap3 = gVar.f2747e;
                    HashMap hashMap4 = new HashMap();
                    Class<?> cls = childAt.getClass();
                    for (String str : hashMap3.keySet()) {
                        D.b bVar = (D.b) hashMap3.get(str);
                        int i6 = childCount;
                        try {
                            if (str.equals("BackgroundColor")) {
                                hashMap = hashMap2;
                                try {
                                    hashMap4.put(str, new D.b(bVar, (Object) Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                                    i4 = i5;
                                } catch (NoSuchMethodException e2) {
                                    e = e2;
                                    i4 = i5;
                                    Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e);
                                    i5 = i4;
                                    childCount = i6;
                                    hashMap2 = hashMap;
                                } catch (IllegalAccessException e3) {
                                    e = e3;
                                    i4 = i5;
                                    Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e);
                                    i5 = i4;
                                    childCount = i6;
                                    hashMap2 = hashMap;
                                } catch (InvocationTargetException e4) {
                                    e = e4;
                                    i4 = i5;
                                    Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e);
                                    i5 = i4;
                                    childCount = i6;
                                    hashMap2 = hashMap;
                                }
                            } else {
                                hashMap = hashMap2;
                                i4 = i5;
                                try {
                                    hashMap4.put(str, new D.b(bVar, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
                                } catch (NoSuchMethodException e5) {
                                    e = e5;
                                } catch (IllegalAccessException e6) {
                                    e = e6;
                                    Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e);
                                    i5 = i4;
                                    childCount = i6;
                                    hashMap2 = hashMap;
                                } catch (InvocationTargetException e7) {
                                    e = e7;
                                    Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e);
                                    i5 = i4;
                                    childCount = i6;
                                    hashMap2 = hashMap;
                                }
                            }
                        } catch (NoSuchMethodException e8) {
                            e = e8;
                            hashMap = hashMap2;
                            i4 = i5;
                            Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e);
                            i5 = i4;
                            childCount = i6;
                            hashMap2 = hashMap;
                        } catch (IllegalAccessException e9) {
                            e = e9;
                            hashMap = hashMap2;
                            i4 = i5;
                            Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e);
                            i5 = i4;
                            childCount = i6;
                            hashMap2 = hashMap;
                        } catch (InvocationTargetException e10) {
                            e = e10;
                            hashMap = hashMap2;
                            i4 = i5;
                            Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e);
                            i5 = i4;
                            childCount = i6;
                            hashMap2 = hashMap;
                        }
                        i5 = i4;
                        childCount = i6;
                        hashMap2 = hashMap;
                    }
                    i2 = childCount;
                    hashMap = hashMap2;
                    i3 = i5;
                    aVar2.f2756g = hashMap4;
                    aVar2.b(id, aVar);
                    int visibility = childAt.getVisibility();
                    d dVar = aVar2.f2752c;
                    dVar.f2838b = visibility;
                    dVar.f2840d = childAt.getAlpha();
                    float rotation = childAt.getRotation();
                    e eVar = aVar2.f2755f;
                    eVar.f2844b = rotation;
                    eVar.f2845c = childAt.getRotationX();
                    eVar.f2846d = childAt.getRotationY();
                    eVar.f2847e = childAt.getScaleX();
                    eVar.f2848f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(((double) pivotX) == 0.0d && ((double) pivotY) == 0.0d)) {
                        eVar.f2849g = pivotX;
                        eVar.h = pivotY;
                    }
                    eVar.f2851j = childAt.getTranslationX();
                    eVar.f2852k = childAt.getTranslationY();
                    eVar.f2853l = childAt.getTranslationZ();
                    if (eVar.f2854m) {
                        eVar.f2855n = childAt.getElevation();
                    }
                    if (childAt instanceof a) {
                        a aVar3 = (a) childAt;
                        boolean allowsGoneWidget = aVar3.getAllowsGoneWidget();
                        b bVar2 = aVar2.f2754e;
                        bVar2.f2811o0 = allowsGoneWidget;
                        bVar2.f2801j0 = aVar3.getReferencedIds();
                        bVar2.f2796g0 = aVar3.getType();
                        bVar2.f2797h0 = aVar3.getMargin();
                    }
                }
                i5 = i3 + 1;
                gVar = this;
                childCount = i2;
                hashMap2 = hashMap;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:119:0x01d2, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void load(android.content.Context r12, org.xmlpull.v1.XmlPullParser r13) {
        /*
            r11 = this;
            java.lang.String r0 = "Error parsing XML resource"
            java.lang.String r1 = "ConstraintSet"
            int r2 = r13.getEventType()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3 = 0
            r4 = r3
        L_0x000a:
            r5 = 1
            if (r2 == r5) goto L_0x01df
            if (r2 == 0) goto L_0x01cf
            r6 = -1
            r7 = 3
            r8 = 2
            r9 = 0
            if (r2 == r8) goto L_0x0070
            if (r2 == r7) goto L_0x0019
            goto L_0x01d2
        L_0x0019:
            java.lang.String r2 = r13.getName()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.util.Locale r10 = java.util.Locale.ROOT     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.String r2 = r2.toLowerCase(r10)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r10 = r2.hashCode()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            switch(r10) {
                case -2075718416: goto L_0x004f;
                case -190376483: goto L_0x0045;
                case 426575017: goto L_0x003b;
                case 2146106725: goto L_0x002b;
                default: goto L_0x002a;
            }     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x002a:
            goto L_0x0058
        L_0x002b:
            java.lang.String r10 = "constraintset"
            boolean r2 = r2.equals(r10)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x0058
            r6 = 0
            goto L_0x0058
        L_0x0035:
            r12 = move-exception
            goto L_0x01d8
        L_0x0038:
            r12 = move-exception
            goto L_0x01dc
        L_0x003b:
            java.lang.String r9 = "constraintoverride"
            boolean r2 = r2.equals(r9)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x0058
            r6 = 2
            goto L_0x0058
        L_0x0045:
            java.lang.String r9 = "constraint"
            boolean r2 = r2.equals(r9)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x0058
            r6 = 1
            goto L_0x0058
        L_0x004f:
            java.lang.String r9 = "guideline"
            boolean r2 = r2.equals(r9)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x0058
            r6 = 3
        L_0x0058:
            if (r6 == 0) goto L_0x01df
            if (r6 == r5) goto L_0x0062
            if (r6 == r8) goto L_0x0062
            if (r6 == r7) goto L_0x0062
            goto L_0x01d2
        L_0x0062:
            java.util.HashMap r2 = r11.f2749g     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r5 = r4.f2750a     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.put(r5, r4)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r4 = r3
            goto L_0x01d2
        L_0x0070:
            java.lang.String r2 = r13.getName()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r10 = r2.hashCode()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            switch(r10) {
                case -2025855158: goto L_0x00d9;
                case -1984451626: goto L_0x00cf;
                case -1962203927: goto L_0x00c5;
                case -1269513683: goto L_0x00bb;
                case -1238332596: goto L_0x00b1;
                case -71750448: goto L_0x00a7;
                case 366511058: goto L_0x009c;
                case 1331510167: goto L_0x0092;
                case 1791837707: goto L_0x0087;
                case 1803088381: goto L_0x007d;
                default: goto L_0x007b;
            }     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x007b:
            goto L_0x00e2
        L_0x007d:
            java.lang.String r7 = "Constraint"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e2
            r6 = 0
            goto L_0x00e2
        L_0x0087:
            java.lang.String r7 = "CustomAttribute"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e2
            r6 = 8
            goto L_0x00e2
        L_0x0092:
            java.lang.String r8 = "Barrier"
            boolean r2 = r2.equals(r8)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e2
            r6 = 3
            goto L_0x00e2
        L_0x009c:
            java.lang.String r7 = "CustomMethod"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e2
            r6 = 9
            goto L_0x00e2
        L_0x00a7:
            java.lang.String r7 = "Guideline"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e2
            r6 = 2
            goto L_0x00e2
        L_0x00b1:
            java.lang.String r7 = "Transform"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e2
            r6 = 5
            goto L_0x00e2
        L_0x00bb:
            java.lang.String r7 = "PropertySet"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e2
            r6 = 4
            goto L_0x00e2
        L_0x00c5:
            java.lang.String r7 = "ConstraintOverride"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e2
            r6 = 1
            goto L_0x00e2
        L_0x00cf:
            java.lang.String r7 = "Motion"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e2
            r6 = 7
            goto L_0x00e2
        L_0x00d9:
            java.lang.String r7 = "Layout"
            boolean r2 = r2.equals(r7)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            if (r2 == 0) goto L_0x00e2
            r6 = 6
        L_0x00e2:
            java.lang.String r2 = "XML parser error must be within a Constraint "
            switch(r6) {
                case 0: goto L_0x01c6;
                case 1: goto L_0x01bd;
                case 2: goto L_0x01ae;
                case 3: goto L_0x01a1;
                case 4: goto L_0x017c;
                case 5: goto L_0x0157;
                case 6: goto L_0x0131;
                case 7: goto L_0x010b;
                case 8: goto L_0x00e9;
                case 9: goto L_0x00e9;
                default: goto L_0x00e7;
            }
        L_0x00e7:
            goto L_0x01d2
        L_0x00e9:
            if (r4 == 0) goto L_0x00f2
            java.util.HashMap r2 = r4.f2756g     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            D.b.parse(r12, r13, r2)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d2
        L_0x00f2:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r2)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r13 = r13.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.String r13 = r3.toString()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r12.<init>(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            throw r12     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x010b:
            if (r4 == 0) goto L_0x0118
            androidx.constraintlayout.widget.g$c r2 = r4.f2753d     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            android.util.AttributeSet r5 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.a(r12, r5)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d2
        L_0x0118:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r2)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r13 = r13.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.String r13 = r3.toString()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r12.<init>(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            throw r12     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x0131:
            if (r4 == 0) goto L_0x013e
            androidx.constraintlayout.widget.g$b r2 = r4.f2754e     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            android.util.AttributeSet r5 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.a(r12, r5)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d2
        L_0x013e:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r2)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r13 = r13.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.String r13 = r3.toString()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r12.<init>(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            throw r12     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x0157:
            if (r4 == 0) goto L_0x0163
            androidx.constraintlayout.widget.g$e r2 = r4.f2755f     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            android.util.AttributeSet r5 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.a(r12, r5)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d2
        L_0x0163:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r2)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r13 = r13.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.String r13 = r3.toString()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r12.<init>(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            throw r12     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x017c:
            if (r4 == 0) goto L_0x0188
            androidx.constraintlayout.widget.g$d r2 = r4.f2752c     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            android.util.AttributeSet r5 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.a(r12, r5)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d2
        L_0x0188:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r2)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            int r13 = r13.getLineNumber()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r3.append(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            java.lang.String r13 = r3.toString()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r12.<init>(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            throw r12     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x01a1:
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            androidx.constraintlayout.widget.g$a r4 = f(r12, r2, r9)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            androidx.constraintlayout.widget.g$b r2 = r4.f2754e     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.f2799i0 = r5     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d2
        L_0x01ae:
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            androidx.constraintlayout.widget.g$a r4 = f(r12, r2, r9)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            androidx.constraintlayout.widget.g$b r2 = r4.f2754e     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.f2783a = r5     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            r2.f2785b = r5     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d2
        L_0x01bd:
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            androidx.constraintlayout.widget.g$a r4 = f(r12, r2, r5)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d2
        L_0x01c6:
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r13)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            androidx.constraintlayout.widget.g$a r4 = f(r12, r2, r9)     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x01d2
        L_0x01cf:
            r13.getName()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
        L_0x01d2:
            int r2 = r13.next()     // Catch:{ XmlPullParserException -> 0x0038, IOException -> 0x0035 }
            goto L_0x000a
        L_0x01d8:
            android.util.Log.e(r1, r0, r12)
            goto L_0x01df
        L_0x01dc:
            android.util.Log.e(r1, r0, r12)
        L_0x01df:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.g.load(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public void readFallback(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = constraintLayout.getChildAt(i2);
            ConstraintLayout.a aVar = (ConstraintLayout.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!this.f2748f || id != -1) {
                HashMap hashMap = this.f2749g;
                if (!hashMap.containsKey(Integer.valueOf(id))) {
                    hashMap.put(Integer.valueOf(id), new a());
                }
                a aVar2 = (a) hashMap.get(Integer.valueOf(id));
                if (aVar2 != null) {
                    b bVar = aVar2.f2754e;
                    if (!bVar.f2785b) {
                        aVar2.b(id, aVar);
                        if (childAt instanceof b) {
                            bVar.f2801j0 = ((b) childAt).getReferencedIds();
                            if (childAt instanceof a) {
                                a aVar3 = (a) childAt;
                                bVar.f2811o0 = aVar3.getAllowsGoneWidget();
                                bVar.f2796g0 = aVar3.getType();
                                bVar.f2797h0 = aVar3.getMargin();
                            }
                        }
                        bVar.f2785b = true;
                    }
                    d dVar = aVar2.f2752c;
                    if (!dVar.f2837a) {
                        dVar.f2838b = childAt.getVisibility();
                        dVar.f2840d = childAt.getAlpha();
                        dVar.f2837a = true;
                    }
                    e eVar = aVar2.f2755f;
                    if (!eVar.f2843a) {
                        eVar.f2843a = true;
                        eVar.f2844b = childAt.getRotation();
                        eVar.f2845c = childAt.getRotationX();
                        eVar.f2846d = childAt.getRotationY();
                        eVar.f2847e = childAt.getScaleX();
                        eVar.f2848f = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (!(((double) pivotX) == 0.0d && ((double) pivotY) == 0.0d)) {
                            eVar.f2849g = pivotX;
                            eVar.h = pivotY;
                        }
                        eVar.f2851j = childAt.getTranslationX();
                        eVar.f2852k = childAt.getTranslationY();
                        eVar.f2853l = childAt.getTranslationZ();
                        if (eVar.f2854m) {
                            eVar.f2855n = childAt.getElevation();
                        }
                    }
                }
                i2++;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public void clone(j jVar) {
        int childCount = jVar.getChildCount();
        HashMap hashMap = this.f2749g;
        hashMap.clear();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = jVar.getChildAt(i2);
            j.a aVar = (j.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!this.f2748f || id != -1) {
                if (!hashMap.containsKey(Integer.valueOf(id))) {
                    hashMap.put(Integer.valueOf(id), new a());
                }
                a aVar2 = (a) hashMap.get(Integer.valueOf(id));
                if (aVar2 != null) {
                    if (childAt instanceof b) {
                        b bVar = (b) childAt;
                        aVar2.c(id, aVar);
                        if (bVar instanceof a) {
                            b bVar2 = aVar2.f2754e;
                            bVar2.f2799i0 = 1;
                            a aVar3 = (a) bVar;
                            bVar2.f2796g0 = aVar3.getType();
                            bVar2.f2801j0 = aVar3.getReferencedIds();
                            bVar2.f2797h0 = aVar3.getMargin();
                        }
                    }
                    aVar2.c(id, aVar);
                }
                i2++;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public void connect(int i2, int i3, int i4, int i5) {
        HashMap hashMap = this.f2749g;
        if (!hashMap.containsKey(Integer.valueOf(i2))) {
            hashMap.put(Integer.valueOf(i2), new a());
        }
        a aVar = (a) hashMap.get(Integer.valueOf(i2));
        if (aVar != null) {
            b bVar = aVar.f2754e;
            switch (i3) {
                case 1:
                    if (i5 == 1) {
                        bVar.f2798i = i4;
                        bVar.f2800j = -1;
                        return;
                    } else if (i5 == 2) {
                        bVar.f2800j = i4;
                        bVar.f2798i = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("left to " + m(i5) + " undefined");
                    }
                case 2:
                    if (i5 == 1) {
                        bVar.f2802k = i4;
                        bVar.f2804l = -1;
                        return;
                    } else if (i5 == 2) {
                        bVar.f2804l = i4;
                        bVar.f2802k = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + m(i5) + " undefined");
                    }
                case 3:
                    if (i5 == 3) {
                        bVar.f2806m = i4;
                        bVar.f2808n = -1;
                        bVar.f2814q = -1;
                        bVar.f2815r = -1;
                        bVar.f2816s = -1;
                        return;
                    } else if (i5 == 4) {
                        bVar.f2808n = i4;
                        bVar.f2806m = -1;
                        bVar.f2814q = -1;
                        bVar.f2815r = -1;
                        bVar.f2816s = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + m(i5) + " undefined");
                    }
                case 4:
                    if (i5 == 4) {
                        bVar.f2812p = i4;
                        bVar.f2810o = -1;
                        bVar.f2814q = -1;
                        bVar.f2815r = -1;
                        bVar.f2816s = -1;
                        return;
                    } else if (i5 == 3) {
                        bVar.f2810o = i4;
                        bVar.f2812p = -1;
                        bVar.f2814q = -1;
                        bVar.f2815r = -1;
                        bVar.f2816s = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + m(i5) + " undefined");
                    }
                case 5:
                    if (i5 == 5) {
                        bVar.f2814q = i4;
                        bVar.f2812p = -1;
                        bVar.f2810o = -1;
                        bVar.f2806m = -1;
                        bVar.f2808n = -1;
                        return;
                    } else if (i5 == 3) {
                        bVar.f2815r = i4;
                        bVar.f2812p = -1;
                        bVar.f2810o = -1;
                        bVar.f2806m = -1;
                        bVar.f2808n = -1;
                        return;
                    } else if (i5 == 4) {
                        bVar.f2816s = i4;
                        bVar.f2812p = -1;
                        bVar.f2810o = -1;
                        bVar.f2806m = -1;
                        bVar.f2808n = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + m(i5) + " undefined");
                    }
                case 6:
                    if (i5 == 6) {
                        bVar.f2818u = i4;
                        bVar.f2817t = -1;
                        return;
                    } else if (i5 == 7) {
                        bVar.f2817t = i4;
                        bVar.f2818u = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + m(i5) + " undefined");
                    }
                case 7:
                    if (i5 == 7) {
                        bVar.f2820w = i4;
                        bVar.f2819v = -1;
                        return;
                    } else if (i5 == 6) {
                        bVar.f2819v = i4;
                        bVar.f2820w = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + m(i5) + " undefined");
                    }
                default:
                    throw new IllegalArgumentException(m(i3) + " to " + m(i5) + " unknown");
            }
        }
    }
}
