package androidx.fragment.app;

import java.util.ArrayList;

/* renamed from: androidx.fragment.app.i0  reason: case insensitive filesystem */
public final class C0265i0 implements C0263h0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3279a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3280b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3281c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ FragmentManager f3282d;

    public C0265i0(FragmentManager fragmentManager, String str, int i2, int i3) {
        this.f3282d = fragmentManager;
        this.f3279a = str;
        this.f3280b = i2;
        this.f3281c = i3;
    }

    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        D d3 = this.f3282d.f3181y;
        if (d3 != null && this.f3280b < 0 && this.f3279a == null && d3.d().O(-1, 0)) {
            return false;
        }
        return this.f3282d.P(arrayList, arrayList2, this.f3279a, this.f3280b, this.f3281c);
    }
}
