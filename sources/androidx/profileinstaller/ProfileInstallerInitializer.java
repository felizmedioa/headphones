package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;
import k0.i;
import o0.C0609b;

public class ProfileInstallerInitializer implements C0609b {

    public static class a {
    }

    public final List a() {
        return Collections.EMPTY_LIST;
    }

    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new a();
        }
        Choreographer.getInstance().postFrameCallback(new i(this, context.getApplicationContext()));
        return new a();
    }
}
