package a1;

import S.C0123b;
import T.h;
import android.os.Bundle;
import android.view.View;
import com.google.android.material.bottomsheet.e;

/* renamed from: a1.i  reason: case insensitive filesystem */
public final class C0222i extends C0123b {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ e f2091d;

    public C0222i(e eVar) {
        this.f2091d = eVar;
    }

    public final boolean d(View view, int i2, Bundle bundle) {
        if (i2 == 1048576) {
            e eVar = this.f2091d;
            if (eVar.f4480k) {
                eVar.cancel();
                return true;
            }
        }
        return super.d(view, i2, bundle);
    }

    public void onInitializeAccessibilityNodeInfo(View view, h hVar) {
        super.onInitializeAccessibilityNodeInfo(view, hVar);
        if (this.f2091d.f4480k) {
            hVar.addAction(1048576);
            hVar.setDismissable(true);
            return;
        }
        hVar.setDismissable(false);
    }
}
