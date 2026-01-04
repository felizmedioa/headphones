package androidx.fragment.app;

import android.util.Log;
import c.C0349a;
import c.C0350b;

/* renamed from: androidx.fragment.app.b0  reason: case insensitive filesystem */
public final class C0251b0 implements C0350b {

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0267j0 f3249f;

    public C0251b0(C0267j0 j0Var) {
        this.f3249f = j0Var;
    }

    public void onActivityResult(C0349a aVar) {
        C0267j0 j0Var = this.f3249f;
        C0257e0 e0Var = (C0257e0) j0Var.f3147F.pollFirst();
        if (e0Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = e0Var.f3263a;
        D c3 = j0Var.f3160c.c(str);
        if (c3 == null) {
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
            return;
        }
        c3.onActivityResult(e0Var.f3264b, aVar.f4026a, aVar.f4027b);
    }
}
