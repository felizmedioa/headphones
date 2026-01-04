package androidx.emoji2.text;

import R.g;
import android.graphics.Typeface;
import c0.C0361c;
import c0.C0362d;

public final class F {

    /* renamed from: a  reason: collision with root package name */
    public final C0362d f2984a;

    /* renamed from: b  reason: collision with root package name */
    public final char[] f2985b;

    /* renamed from: c  reason: collision with root package name */
    public final E f2986c = new E(1024);

    /* renamed from: d  reason: collision with root package name */
    public final Typeface f2987d;

    public F(Typeface typeface, C0362d dVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        int i6;
        this.f2987d = typeface;
        this.f2984a = dVar;
        int a3 = dVar.a(6);
        if (a3 != 0) {
            int i7 = a3 + dVar.f4066a;
            i2 = dVar.f4067b.getInt(dVar.f4067b.getInt(i7) + i7);
        } else {
            i2 = 0;
        }
        this.f2985b = new char[(i2 * 2)];
        int a4 = dVar.a(6);
        if (a4 != 0) {
            int i8 = a4 + dVar.f4066a;
            i3 = dVar.f4067b.getInt(dVar.f4067b.getInt(i8) + i8);
        } else {
            i3 = 0;
        }
        for (int i9 = 0; i9 < i3; i9++) {
            I i10 = new I(this, i9);
            C0361c b3 = i10.b();
            int a5 = b3.a(4);
            if (a5 != 0) {
                i4 = b3.f4067b.getInt(a5 + b3.f4066a);
            } else {
                i4 = 0;
            }
            Character.toChars(i4, this.f2985b, i9 * 2);
            C0361c b4 = i10.b();
            int a6 = b4.a(16);
            if (a6 != 0) {
                int i11 = a6 + b4.f4066a;
                i5 = b4.f4067b.getInt(b4.f4067b.getInt(i11) + i11);
            } else {
                i5 = 0;
            }
            if (i5 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            g.checkArgument(z2, "invalid metadata codepoint length");
            C0361c b5 = i10.b();
            int a7 = b5.a(16);
            if (a7 != 0) {
                int i12 = a7 + b5.f4066a;
                i6 = b5.f4067b.getInt(b5.f4067b.getInt(i12) + i12);
            } else {
                i6 = 0;
            }
            this.f2986c.a(i10, 0, i6 - 1);
        }
    }
}
