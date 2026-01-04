package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.util.Log;
import c.C0350b;
import java.util.ArrayList;
import java.util.Map;

public final class U implements C0350b {

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0267j0 f3225f;

    public U(C0267j0 j0Var) {
        this.f3225f = j0Var;
    }

    @SuppressLint({"SyntheticAccessor"})
    public void onActivityResult(Map<String, Boolean> map) {
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            iArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue() ? 0 : -1;
        }
        C0267j0 j0Var = this.f3225f;
        C0257e0 e0Var = (C0257e0) j0Var.f3147F.pollFirst();
        if (e0Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = e0Var.f3263a;
        D c3 = j0Var.f3160c.c(str);
        if (c3 == null) {
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            return;
        }
        c3.onRequestPermissionsResult(e0Var.f3264b, strArr, iArr);
    }
}
