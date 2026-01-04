package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import c0.C0361c;
import c0.C0362d;
import java.nio.ByteBuffer;

public final class I {

    /* renamed from: d  reason: collision with root package name */
    public static final ThreadLocal f2992d = new ThreadLocal();

    /* renamed from: a  reason: collision with root package name */
    public final int f2993a;

    /* renamed from: b  reason: collision with root package name */
    public final F f2994b;

    /* renamed from: c  reason: collision with root package name */
    public volatile int f2995c = 0;

    public I(F f2, int i2) {
        this.f2994b = f2;
        this.f2993a = i2;
    }

    public final int a(int i2) {
        C0361c b3 = b();
        int a3 = b3.a(16);
        if (a3 == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b3.f4067b;
        int i3 = a3 + b3.f4066a;
        return byteBuffer.getInt((i2 * 4) + byteBuffer.getInt(i3) + i3 + 4);
    }

    public final C0361c b() {
        ThreadLocal threadLocal = f2992d;
        C0361c cVar = (C0361c) threadLocal.get();
        if (cVar == null) {
            cVar = new C0361c();
            threadLocal.set(cVar);
        }
        C0362d dVar = this.f2994b.f2984a;
        int a3 = dVar.a(6);
        if (a3 != 0) {
            int i2 = a3 + dVar.f4066a;
            int i3 = (this.f2993a * 4) + dVar.f4067b.getInt(i2) + i2 + 4;
            cVar.__init(dVar.f4067b.getInt(i3) + i3, dVar.f4067b);
        }
        return cVar;
    }

    public void draw(Canvas canvas, float f2, float f3, Paint paint) {
        F f4 = this.f2994b;
        Typeface typeface = f4.f2987d;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        Canvas canvas2 = canvas;
        Paint paint2 = paint;
        canvas2.drawText(f4.f2985b, this.f2993a * 2, 2, f2, f3, paint2);
        paint2.setTypeface(typeface2);
    }

    public void resetHasGlyphCache() {
        if ((this.f2995c & 4) > 0) {
            this.f2995c = 4;
        } else {
            this.f2995c = 0;
        }
    }

    public void setExclusion(boolean z2) {
        int i2 = this.f2995c & 3;
        if (z2) {
            this.f2995c = i2 | 4;
        } else {
            this.f2995c = i2;
        }
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setHasGlyph(boolean z2) {
        int i2;
        int i3 = this.f2995c & 4;
        if (z2) {
            i2 = i3 | 2;
        } else {
            i2 = i3 | 1;
        }
        this.f2995c = i2;
    }

    public final String toString() {
        int i2;
        int i3;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C0361c b3 = b();
        int a3 = b3.a(4);
        if (a3 != 0) {
            i2 = b3.f4067b.getInt(a3 + b3.f4066a);
        } else {
            i2 = 0;
        }
        sb.append(Integer.toHexString(i2));
        sb.append(", codepoints:");
        C0361c b4 = b();
        int a4 = b4.a(16);
        if (a4 != 0) {
            int i4 = a4 + b4.f4066a;
            i3 = b4.f4067b.getInt(b4.f4067b.getInt(i4) + i4);
        } else {
            i3 = 0;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            sb.append(Integer.toHexString(a(i5)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
