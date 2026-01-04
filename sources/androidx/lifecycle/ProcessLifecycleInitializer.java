package androidx.lifecycle;

import G1.o;
import Q1.l;
import android.content.Context;
import java.util.List;
import o0.C0608a;
import o0.C0609b;

public final class ProcessLifecycleInitializer implements C0609b {
    public final List a() {
        return o.f967a;
    }

    public final Object b(Context context) {
        l.checkNotNullParameter(context, "context");
        C0608a c3 = C0608a.c(context);
        l.checkNotNullExpressionValue(c3, "getInstance(context)");
        if (c3.f6377b.contains(ProcessLifecycleInitializer.class)) {
            C0305u.init(context);
            J.f3402i.init$lifecycle_process_release(context);
            return J.f3403j;
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
    }
}
