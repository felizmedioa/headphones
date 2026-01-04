package androidx.activity;

import android.os.Bundle;
import androidx.lifecycle.N;
import n0.C0597b;

/* renamed from: androidx.activity.f  reason: case insensitive filesystem */
public final /* synthetic */ class C0235f implements C0597b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2192a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2193b;

    public /* synthetic */ C0235f(int i2, Object obj) {
        this.f2192a = i2;
        this.f2193b = obj;
    }

    public final Bundle a() {
        switch (this.f2192a) {
            case 0:
                return ComponentActivity.c((ComponentActivity) this.f2193b);
            default:
                return N.a((N) this.f2193b);
        }
    }
}
