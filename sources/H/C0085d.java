package H;

import I.i;
import android.app.Activity;
import android.content.ContextWrapper;
import android.content.LocusId;
import android.os.Bundle;
import android.view.Display;

/* renamed from: H.d  reason: case insensitive filesystem */
public abstract class C0085d {
    public static Display a(ContextWrapper contextWrapper) {
        return contextWrapper.getDisplay();
    }

    public static void b(Activity activity, i iVar, Bundle bundle) {
        LocusId locusId;
        if (iVar == null) {
            locusId = null;
        } else {
            locusId = iVar.f1114b;
        }
        activity.setLocusContext(locusId, bundle);
    }
}
