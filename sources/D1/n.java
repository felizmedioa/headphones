package d1;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.d;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.syrstore.buds3prosamsung.R;

public final class n extends C0400i {

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f5045d = {1};

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f5046e = {1, 0};

    /* renamed from: c  reason: collision with root package name */
    public int f5047c = 0;

    public final l b(CarouselLayoutManager carouselLayoutManager, View view) {
        float f2;
        boolean z2;
        CarouselLayoutManager carouselLayoutManager2 = carouselLayoutManager;
        float f3 = (float) carouselLayoutManager2.f3652p;
        if (carouselLayoutManager2.l0()) {
            f3 = (float) carouselLayoutManager2.f3651o;
        }
        float f4 = f3;
        RecyclerView.g gVar = (RecyclerView.g) view.getLayoutParams();
        float f5 = (float) (gVar.topMargin + gVar.bottomMargin);
        float measuredHeight = (float) view.getMeasuredHeight();
        if (carouselLayoutManager2.l0()) {
            f5 = (float) (gVar.leftMargin + gVar.rightMargin);
            measuredHeight = (float) view.getMeasuredWidth();
        }
        float f6 = f5;
        float f7 = this.f5017a + f6;
        float max = Math.max(this.f5018b + f6, f7);
        float min = Math.min(measuredHeight + f6, f4);
        float f8 = (measuredHeight / 3.0f) + f6;
        float f9 = f7 + f6;
        float f10 = max + f6;
        if (f8 < f9) {
            f8 = f9;
        } else if (f8 > f10) {
            f8 = f10;
        }
        float f11 = (min + f8) / 2.0f;
        int[] iArr = f5045d;
        if (f4 < f7 * 2.0f) {
            iArr = new int[]{0};
        }
        int[] iArr2 = f5046e;
        if (carouselLayoutManager2.f4517E == 1) {
            int length = iArr.length;
            int[] iArr3 = new int[length];
            f2 = 2.0f;
            for (int i2 = 0; i2 < length; i2++) {
                iArr3[i2] = iArr[i2] * 2;
            }
            int[] iArr4 = new int[2];
            for (int i3 = 0; i3 < 2; i3++) {
                iArr4[i3] = iArr2[i3] * 2;
            }
            iArr2 = iArr4;
            iArr = iArr3;
        } else {
            f2 = 2.0f;
        }
        int i4 = Integer.MIN_VALUE;
        for (int i5 : iArr2) {
            if (i5 > i4) {
                i4 = i5;
            }
        }
        float f12 = f4 - (((float) i4) * f11);
        int i6 = Integer.MIN_VALUE;
        for (int i7 : iArr) {
            if (i7 > i6) {
                i6 = i7;
            }
        }
        int ceil = (int) Math.ceil((double) (f4 / min));
        int max2 = (ceil - ((int) Math.max(1.0d, Math.floor((double) ((f12 - (((float) i6) * max)) / min))))) + 1;
        int[] iArr5 = new int[max2];
        for (int i8 = 0; i8 < max2; i8++) {
            iArr5[i8] = ceil - i8;
        }
        float f13 = f8;
        float f14 = f7;
        float f15 = f13;
        C0392a a3 = C0392a.a(f4, f15, f14, max, iArr, f11, iArr2, min, iArr5);
        int i9 = a3.f5002c + a3.f5003d;
        int i10 = a3.f5006g;
        this.f5047c = i9 + i10;
        int w2 = carouselLayoutManager2.w();
        int i11 = a3.f5002c;
        int i12 = a3.f5003d;
        int i13 = ((i11 + i12) + i10) - w2;
        if (i13 <= 0 || (i11 <= 0 && i12 <= 1)) {
            z2 = false;
        } else {
            z2 = true;
        }
        while (i13 > 0) {
            int i14 = a3.f5002c;
            if (i14 > 0) {
                a3.f5002c = i14 - 1;
            } else {
                int i15 = a3.f5003d;
                if (i15 > 1) {
                    a3.f5003d = i15 - 1;
                }
            }
            i13--;
        }
        if (z2) {
            a3 = C0392a.a(f4, f15, f14, max, new int[]{a3.f5002c}, f11, new int[]{a3.f5003d}, min, new int[]{i10});
        }
        Context context = view.getContext();
        if (carouselLayoutManager2.f4517E == 1) {
            float min2 = Math.min(context.getResources().getDimension(R.dimen.m3_carousel_gone_size) + f6, a3.f5005f);
            float f16 = min2 / f2;
            float f17 = 0.0f - f16;
            float b3 = d.b(a3.f5002c, 0.0f, a3.f5001b);
            float b02 = d.b0(0.0f, d.a((int) Math.floor((double) (((float) a3.f5002c) / f2)), b3, a3.f5001b), a3.f5001b, a3.f5002c);
            float b4 = d.b(a3.f5003d, b02, a3.f5004e);
            float b03 = d.b0(b02, d.a((int) Math.floor((double) (((float) a3.f5003d) / f2)), b4, a3.f5004e), a3.f5004e, a3.f5003d);
            float f18 = a3.f5005f;
            int i16 = a3.f5006g;
            float b5 = d.b(i16, b03, f18);
            float b04 = d.b0(b03, d.a(i16, b5, a3.f5005f), a3.f5005f, i16);
            float b6 = d.b(a3.f5003d, b04, a3.f5004e);
            float b7 = d.b(a3.f5002c, d.b0(b04, d.a((int) Math.ceil((double) (((float) a3.f5003d) / f2)), b6, a3.f5004e), a3.f5004e, a3.f5003d), a3.f5001b);
            float f19 = f16 + f4;
            float a4 = C0400i.a(min2, a3.f5005f, f6);
            float a5 = C0400i.a(a3.f5001b, a3.f5005f, f6);
            float a6 = C0400i.a(a3.f5004e, a3.f5005f, f6);
            j jVar = new j(a3.f5005f, f4);
            jVar.a(f17, a4, min2, false, true);
            j jVar2 = jVar;
            int i17 = a3.f5002c;
            if (i17 > 0) {
                jVar2.c(b3, a5, a3.f5001b, (int) Math.floor((double) (((float) i17) / f2)), false);
            }
            float f20 = a5;
            int i18 = a3.f5003d;
            if (i18 > 0) {
                jVar2.c(b4, a6, a3.f5004e, (int) Math.floor((double) (((float) i18) / f2)), false);
            }
            jVar2.c(b5, 0.0f, a3.f5005f, a3.f5006g, true);
            int i19 = a3.f5003d;
            if (i19 > 0) {
                jVar2.c(b6, a6, a3.f5004e, (int) Math.ceil((double) (((float) i19) / f2)), false);
            }
            int i20 = a3.f5002c;
            if (i20 > 0) {
                jVar2.c(b7, f20, a3.f5001b, (int) Math.ceil((double) (((float) i20) / f2)), false);
            }
            jVar2.a(f19, a4, min2, false, true);
            return jVar2.d();
        }
        float min3 = Math.min(context.getResources().getDimension(R.dimen.m3_carousel_gone_size) + f6, a3.f5005f);
        float f21 = min3 / f2;
        float f22 = 0.0f - f21;
        float f23 = a3.f5005f;
        int i21 = a3.f5006g;
        float b8 = d.b(i21, 0.0f, f23);
        float b05 = d.b0(0.0f, d.a(i21, b8, a3.f5005f), a3.f5005f, i21);
        float b9 = d.b(a3.f5003d, b05, a3.f5004e);
        float b10 = d.b(a3.f5002c, d.b0(b05, b9, a3.f5004e, a3.f5003d), a3.f5001b);
        float f24 = f21 + f4;
        float a7 = C0400i.a(min3, a3.f5005f, f6);
        float a8 = C0400i.a(a3.f5001b, a3.f5005f, f6);
        float a9 = C0400i.a(a3.f5004e, a3.f5005f, f6);
        j jVar3 = new j(a3.f5005f, f4);
        jVar3.a(f22, a7, min3, false, true);
        jVar3.c(b8, 0.0f, a3.f5005f, a3.f5006g, true);
        if (a3.f5003d > 0) {
            jVar3.a(b9, a9, a3.f5004e, false, false);
        }
        int i22 = a3.f5002c;
        if (i22 > 0) {
            jVar3.c(b10, a8, a3.f5001b, i22, false);
        }
        jVar3.a(f24, a7, min3, false, true);
        return jVar3.d();
    }

    public final boolean c(CarouselLayoutManager carouselLayoutManager, int i2) {
        if (i2 < this.f5047c && carouselLayoutManager.w() >= this.f5047c) {
            return true;
        }
        if (i2 < this.f5047c || carouselLayoutManager.w() >= this.f5047c) {
            return false;
        }
        return true;
    }
}
